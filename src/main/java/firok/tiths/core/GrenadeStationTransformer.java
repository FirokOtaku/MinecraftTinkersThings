package firok.tiths.core;

import net.minecraft.launchwrapper.IClassTransformer;
import org.apache.logging.log4j.LogManager;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.*;

/** Hooks the shared Tool Station container layout found in TConstruct 2.13.0.171 and 2.13.0.183. */
public final class GrenadeStationTransformer implements IClassTransformer, Opcodes
{
    private static final String STATION = "slimeknights/tconstruct/tools/common/inventory/ContainerToolStation";
    private static final String BUILDER = "slimeknights/tconstruct/library/utils/ToolBuilder";
    private static final String TOOL = "Lslimeknights/tconstruct/library/tools/ToolCore;";
    private static final String STACK_NAME = "net/minecraft/item/ItemStack";
    private static final String STACK = "L" + STACK_NAME + ";";
    private static final String INVENTORY = "Lnet/minecraft/inventory/IInventory;";
    private static final String PLAYER = "Lnet/minecraft/entity/player/EntityPlayer;";
    private static final String HOOKS = "firok/tiths/grenade/GrenadeStationHooks";
    private static final String VANILLA_BUILD = "(Lnet/minecraft/util/NonNullList;Ljava/lang/String;Ljava/util/Collection;)" + STACK;

    @Override
    public byte[] transform(String name, String transformedName, byte[] bytes)
    {
        if (bytes == null || !STATION.replace('/', '.').equals(transformedName)) return bytes;
        try
        {
            ClassNode station = new ClassNode();
            new ClassReader(bytes).accept(station, 0);
            MethodNode build = method(station, "buildTool", "()" + STACK);
            MethodNode repair = method(station, "repairTool", "(Z)" + STACK);
            MethodNode replace = method(station, "replaceToolParts", "(Z)" + STACK);
            MethodNode modify = method(station, "modifyTool", "(Z)" + STACK);
            MethodNode rename = method(station, "renameTool", "()" + STACK);
            MethodNode setName = method(station, "setToolName", "(Ljava/lang/String;)V");
            MethodNode selection = method(station, "setToolSelection", "(" + TOOL + "I)V");
            MethodInsnNode buildCall = call(build, INVOKESTATIC, BUILDER, "tryBuildTool", VANILLA_BUILD);
            MethodInsnNode refresh = call(setName, INVOKEVIRTUAL, STATION, null, "(" + INVENTORY + ")V");
            call(repair, INVOKESTATIC, BUILDER, "tryRepairTool", "(Lnet/minecraft/util/NonNullList;" + STACK + "Z)" + STACK);
            if (!("onCraftMatrixChanged".equals(refresh.name) || "func_75130_a".equals(refresh.name)))
                throw new IllegalStateException("Unrecognized station refresh: " + refresh.name);
            if (!station.fields.stream().anyMatch(field -> field.name.equals("selectedTool") && field.desc.equals(TOOL))
                    || !station.fields.stream().anyMatch(field -> field.name.equals("player") && field.desc.equals(PLAYER)))
                throw new IllegalStateException("Unrecognized station fields");

            InsnList selected = new InsnList();
            selected.add(new VarInsnNode(ALOAD, 0));
            selected.add(new FieldInsnNode(GETFIELD, STATION, "selectedTool", TOOL));
            build.instructions.insertBefore(buildCall, selected);
            build.instructions.set(buildCall, hook("build", VANILLA_BUILD.replace(")", TOOL + ")")));

            InsnList repairCode = loadInventory();
            repairCode.add(new VarInsnNode(ALOAD, 0));
            repairCode.add(new FieldInsnNode(GETFIELD, STATION, "player", PLAYER));
            repairCode.add(new VarInsnNode(ILOAD, 1));
            repairCode.add(hook("repair", "(" + INVENTORY + PLAYER + "Z)" + STACK));
            addNullableReturn(repairCode);
            repair.instructions.insert(repairCode);

            for (MethodNode action : new MethodNode[] { replace, modify, rename })
            {
                InsnList guard = loadInventory();
                guard.add(hook("checkToolAction", "(" + INVENTORY + ")" + STACK));
                addNullableReturn(guard);
                action.instructions.insert(guard);
            }

            // Tinkers applies the text field to every result after refreshing. Preserve grenade NBT.
            InsnList preserveName = loadInventory();
            LabelNode ordinaryName = new LabelNode();
            preserveName.add(hook("isGrenadeInput", "(" + INVENTORY + ")Z"));
            preserveName.add(new JumpInsnNode(IFEQ, ordinaryName));
            preserveName.add(new InsnNode(RETURN));
            preserveName.add(ordinaryName);
            preserveName.add(new FrameNode(F_SAME, 0, null, 0, null));
            setName.instructions.insert(refresh, preserveName);

            AbstractInsnNode end = uniqueReturn(selection);
            InsnList selectionCode = new InsnList();
            selectionCode.add(new VarInsnNode(ALOAD, 0));
            selectionCode.add(new VarInsnNode(ALOAD, 1));
            selectionCode.add(hook("selectionChanged", "(L" + STATION + ";" + TOOL + ")V"));
            selection.instructions.insertBefore(end, selectionCode);

            ClassWriter writer = new ClassWriter(ClassWriter.COMPUTE_MAXS);
            station.accept(writer);
            LogManager.getLogger("TithsGrenadeStation").info("Installed Tinkers station assembly and repair hooks");
            return writer.toByteArray();
        }
        catch (RuntimeException failure)
        {
            LogManager.getLogger("TithsGrenadeStation").error("Unsupported Tinkers station layout. Grenade station hooks were skipped.", failure);
            return bytes;
        }
    }

    private static InsnList loadInventory()
    {
        InsnList code = new InsnList();
        code.add(new VarInsnNode(ALOAD, 0));
        code.add(new MethodInsnNode(INVOKEVIRTUAL, STATION, "getTile", "()Lnet/minecraft/tileentity/TileEntity;", false));
        code.add(new TypeInsnNode(CHECKCAST, "net/minecraft/inventory/IInventory"));
        return code;
    }

    private static void addNullableReturn(InsnList code)
    {
        LabelNode fallback = new LabelNode();
        code.add(new InsnNode(DUP));
        code.add(new JumpInsnNode(IFNULL, fallback));
        code.add(new InsnNode(ARETURN));
        code.add(fallback);
        code.add(new FrameNode(F_SAME1, 0, null, 1, new Object[] { STACK_NAME }));
        code.add(new InsnNode(POP));
    }

    private static MethodInsnNode hook(String name, String descriptor)
    {
        return new MethodInsnNode(INVOKESTATIC, HOOKS, name, descriptor, false);
    }

    private static MethodNode method(ClassNode owner, String name, String descriptor)
    {
        return owner.methods.stream().filter(method -> method.name.equals(name) && method.desc.equals(descriptor))
                .findFirst().orElseThrow(() -> new IllegalStateException("Missing station method " + name + descriptor));
    }

    private static MethodInsnNode call(MethodNode method, int opcode, String owner, String name, String descriptor)
    {
        MethodInsnNode result = null;
        for (AbstractInsnNode instruction : method.instructions.toArray())
        {
            if (!(instruction instanceof MethodInsnNode) || instruction.getOpcode() != opcode) continue;
            MethodInsnNode candidate = (MethodInsnNode) instruction;
            if (!candidate.owner.equals(owner) || !candidate.desc.equals(descriptor) || (name != null && !candidate.name.equals(name))) continue;
            if (result != null) throw new IllegalStateException("Ambiguous call in " + method.name);
            result = candidate;
        }
        if (result == null) throw new IllegalStateException("Missing call in " + method.name + " to " + owner + "." + name + descriptor);
        return result;
    }

    private static AbstractInsnNode uniqueReturn(MethodNode method)
    {
        AbstractInsnNode result = null;
        for (AbstractInsnNode instruction : method.instructions.toArray())
        {
            if (instruction.getOpcode() != RETURN) continue;
            if (result != null) throw new IllegalStateException("Ambiguous return in " + method.name);
            result = instruction;
        }
        if (result == null) throw new IllegalStateException("Missing return in " + method.name);
        return result;
    }
}
