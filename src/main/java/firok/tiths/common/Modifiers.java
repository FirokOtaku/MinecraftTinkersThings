package firok.tiths.common;

import firok.tiths.modifiers.ModDrilled;
import firok.tiths.modifiers.ModHardened;
import firok.tiths.modifiers.ModHoeing;
import firok.tiths.modifiers.ModPolished;
import slimeknights.tconstruct.tools.modifiers.ToolModifier;

public final class Modifiers
{
    public static final ToolModifier drilled = new ModDrilled(); // 打孔
    public static final ToolModifier hardened = new ModHardened(); // 硬化
    public static final ToolModifier polished = new ModPolished();// 打磨
    public static final ModHoeing hoeing = new ModHoeing(); // 耕耘

    static
    {
        drilled.addItem(Items.driller);
        hardened.addItem(Items.hardener);
        polished.addItem(Items.polisher);
        // hoeing 的强化材料 (铁锄头) 在构造方法里添加
    }

    private Modifiers() {}

    public static void log()
    {
    }
}
