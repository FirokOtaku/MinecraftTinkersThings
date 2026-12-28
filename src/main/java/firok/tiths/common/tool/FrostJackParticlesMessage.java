package firok.tiths.common.tool;

import firok.tiths.TinkersThings;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

/** Server-authoritative Frost Jack impact particle effect. */
public final class FrostJackParticlesMessage implements IMessage
{
    private static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("tiths_frost_jack_fx");
    private Vec3d center;
    private int color;

    public FrostJackParticlesMessage() {}

    public FrostJackParticlesMessage(Vec3d center, int color)
    {
        this.center = center;
        this.color = color;
    }

    public static void register()
    {
        CHANNEL.registerMessage(Handler.class, FrostJackParticlesMessage.class, 0, Side.CLIENT);
    }

    public static void send(Vec3d center, int color, int dimension)
    {
        CHANNEL.sendToAllAround(new FrostJackParticlesMessage(center, color),
                new NetworkRegistry.TargetPoint(dimension, center.x, center.y, center.z, 48));
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        center = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        color = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeDouble(center.x).writeDouble(center.y).writeDouble(center.z);
        buf.writeInt(color);
    }

    public static final class Handler implements IMessageHandler<FrostJackParticlesMessage, IMessage>
    {
        @Override
        public IMessage onMessage(FrostJackParticlesMessage message, MessageContext context)
        {
            TinkersThings.proxy.showFrostJackParticles(message.center, message.color);
            return null;
        }
    }
}
