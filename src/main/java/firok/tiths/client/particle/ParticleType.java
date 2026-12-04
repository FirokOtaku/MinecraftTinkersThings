package firok.tiths.client.particle;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static firok.tiths.TinkersThings.resource;

/**
 * 所有粒子类型
 */
@SideOnly(Side.CLIENT)
public final class ParticleType
{
    // types 必须先于 STAR / SMOKE_BALL 初始化, 否则构造函数 types.add 会 NPE
    static List<ParticleType> types = new ArrayList<>();
    public static ParticleType STAR = new ParticleType("star", ParticleStar::new);
    public static ParticleType SMOKE_BALL = new ParticleType("smoke_ball", ParticleSmokeBall::new);
    public static ParticleType INKY_DRIP = new ParticleType("inky_drip", ParticleInkyDrip::new);
    private static final ResourceLocation SOLID_TEXTURE = resource("particles/solid");
    public static final ParticleType WAVE = new ParticleType("wave", SOLID_TEXTURE, ParticleShape::wave);
    public static final ParticleType RING = new ParticleType("ring", ParticleShape::ring);
    public static final ParticleType RECTANGLE = new ParticleType("rectangle", SOLID_TEXTURE, ParticleShape::rectangle);

    public final ResourceLocation rlMain; // 用于召唤粒子用的
    public final ResourceLocation rlTexture; // 用于注册材质用的
    public final IParticleFactory factory;

    private ParticleType(String name, IParticleFactory factory)
    {
        this(name, resource("particles/" + name), factory);
    }

    private ParticleType(String name, ResourceLocation texture, IParticleFactory factory)
    {
        this.rlMain = resource(Objects.requireNonNull(name));
        this.rlTexture = Objects.requireNonNull(texture);
        this.factory = Objects.requireNonNull(factory);

        ParticleFactory.addParticleFactory(this, this.factory);
        types.add(this);
    }

    public static void onTextureRegisterEvent(TextureStitchEvent.Pre event)
    {
        types.stream().map(type -> type.rlTexture).distinct().forEach(event.getMap()::registerSprite);
    }
}
