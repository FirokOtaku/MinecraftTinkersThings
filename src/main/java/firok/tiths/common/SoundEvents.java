package firok.tiths.common;

import firok.tiths.TinkersThings;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = TinkersThings.MOD_ID)
public final class SoundEvents
{
    private static final List<SoundEvent> sounds = new ArrayList<>();
    public static final SoundEvent recordTinkersEfforts = $(Keys.soundTinkersEfforts);
    public static final SoundEvent recordTinkersWill = $(Keys.soundTinkersWill);
    public static final SoundEvent recordTinkersImagination = $(Keys.soundTinkersImagination);
    public static final SoundEvent effectHeal = $(Keys.soundHealEffect);
    public static final SoundEvent effectShake = $(Keys.soundShakeEffect);
    public static final SoundEvent effectFire = $(Keys.soundFireEffect);
    public static final SoundEvent effectSwing = $(Keys.soundSwingEffect);
    public static final SoundEvent effectTransforming = $(Keys.soundTransformingEffect);
    public static final SoundEvent effectForward = $(Keys.soundForwardEffect);
    public static final SoundEvent effectForceField = $(Keys.soundForceFieldEffect);
    public static final SoundEvent effectBubble = $(Keys.soundBubbleEffect);
    public static final SoundEvent effectFriction = $(Keys.soundFrictionEffect);
    public static final SoundEvent effectIceCrack = $(Keys.soundIceCrackEffect);
    public static final SoundEvent effectIgniting = $(Keys.soundIgnitingEffect);
    public static final SoundEvent effectLuckyCoin = $(Keys.soundLuckyCoinEffect);
    public static final SoundEvent effectTidebringer = $(Keys.soundTidebringerEffect);
    public static final SoundEvent activatedClayGolemStep = $("entity.activated_clay_golem.step");
    public static final SoundEvent activatedClayGolemAttack = $("entity.activated_clay_golem.attack");
    public static final SoundEvent activatedClayGolemHurt = $("entity.activated_clay_golem.hurt");
    public static final SoundEvent activatedClayGolemDeath = $("entity.activated_clay_golem.death");
    private SoundEvents() {}

    /**
     * @see net.minecraft.util.SoundCategory
     */
    public static SoundEvent $(String key)
    {
        ResourceLocation resource = new ResourceLocation(TinkersThings.MOD_ID, key);
        SoundEvent sound = new SoundEvent(resource);
        sound.setRegistryName(TinkersThings.MOD_ID, key);
        sounds.add(sound);
        return sound;
    }

    @SubscribeEvent
    public static void registerSoundEvent(RegistryEvent.Register<SoundEvent> event)
    {
        IForgeRegistry<SoundEvent> registry = event.getRegistry();

        // SoundManager sndManager;
//		try
//		{
//			SoundManager manager=(SoundManager) InnerActions.get(SoundHandler.class,"sndManager",Minecraft.getMinecraft().getSoundHandler());
//		}
//		catch (Exception e)
//		{
//			e.printStackTrace();
//		}

        sounds.forEach(registry::register);
    }
}
