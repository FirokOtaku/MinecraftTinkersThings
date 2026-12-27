package firok.tiths.network;

import firok.tiths.TinkersThings;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

/** Server-authoritative hit positions; each receiving client chooses its own particle count. */
public final class TidebringerParticlesMessage implements IMessage
{
    private static final SimpleNetworkWrapper CHANNEL = NetworkRegistry.INSTANCE.newSimpleChannel("tiths_tide_fx");
    private Vec3d center;
    private Vec3d direction;
    private float width;
    private float height;

    public TidebringerParticlesMessage() {}

    public static void register()
    {
        CHANNEL.registerMessage(Handler.class, TidebringerParticlesMessage.class, 0, Side.CLIENT);
    }

    public static void send(EntityLivingBase victim, Vec3d direction)
    {
        TidebringerParticlesMessage message = new TidebringerParticlesMessage();
        message.center = new Vec3d(victim.posX, victim.posY, victim.posZ);
        message.direction = direction;
        message.width = victim.width;
        message.height = victim.height;
        CHANNEL.sendToAllAround(message, new NetworkRegistry.TargetPoint(victim.dimension,
                victim.posX, victim.posY, victim.posZ, 48));
    }

    @Override
    public void fromBytes(ByteBuf buf)
    {
        center = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        direction = new Vec3d(buf.readDouble(), buf.readDouble(), buf.readDouble());
        width = buf.readFloat();
        height = buf.readFloat();
    }

    @Override
    public void toBytes(ByteBuf buf)
    {
        buf.writeDouble(center.x).writeDouble(center.y).writeDouble(center.z);
        buf.writeDouble(direction.x).writeDouble(direction.y).writeDouble(direction.z);
        buf.writeFloat(width).writeFloat(height);
    }

    public static final class Handler implements IMessageHandler<TidebringerParticlesMessage, IMessage>
    {
        @Override
        public IMessage onMessage(TidebringerParticlesMessage message, MessageContext context)
        {
            TinkersThings.proxy.showTidebringerSplash(message.center, message.direction, message.width, message.height);
            return null;
        }
    }
}
