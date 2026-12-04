package firok.tiths.common.tool;

import firok.tiths.TinkersThings;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public final class GrenadeParticlesMessage implements IMessage
{
    private static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("tiths_grenade_fx");

    private Vec3d center;
    private int shellColor;
    private int[] fragmentColors;

    public GrenadeParticlesMessage() {}

    public GrenadeParticlesMessage(Vec3d center, ItemStack grenade)
    {
        this.center = center;
        shellColor = GrenadeData.shell(grenade).materialTextColor & 0xFFFFFF;
        fragmentColors = GrenadeData.shards(grenade).stream()
                .mapToInt(material -> material.materialTextColor & 0xFFFFFF).toArray();
    }

    public static void register()
    {
        CHANNEL.registerMessage(Handler.class, GrenadeParticlesMessage.class, 0, Side.CLIENT);
    }

    public void sendTo(EntityPlayerMP player)
    {
        CHANNEL.sendTo(this, player);
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        center = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        shellColor = buf.readInt();
        int count = buf.readUnsignedByte();
        if (count > 4) throw new IllegalArgumentException("Invalid grenade fragment count: " + count);
        fragmentColors = new int[count];
        for (int i = 0; i < count; i++) fragmentColors[i] = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeDouble(center.x).writeDouble(center.y).writeDouble(center.z);
        buf.writeInt(shellColor).writeByte(fragmentColors.length);
        for (int color : fragmentColors) buf.writeInt(color);
    }

    public static final class Handler implements IMessageHandler<GrenadeParticlesMessage, IMessage>
    {
        @Override
        public IMessage onMessage(GrenadeParticlesMessage message, MessageContext context)
        {
            TinkersThings.proxy.showGrenadeParticles(message.center, message.shellColor, message.fragmentColors);
            return null;
        }
    }
}
