package firok.tiths.common;

import firok.tiths.entity.EntityActivatedClayGolem;
import firok.tiths.entity.EntityBloodyClayGolem;
import firok.tiths.entity.EntityFriendlyBlueSlime;
import firok.tiths.entity.EntityFriendlyGreenSlime;
import firok.tiths.entity.EntityFriendlyLavaSlime;
import firok.tiths.entity.EntityFriendlyPurpleSlime;
import firok.tiths.entity.item.EntityItemSoul;
import firok.tiths.entity.projectile.GrenadeProjectile;
import firok.tiths.entity.projectile.ProjectileDashingStar;
import firok.tiths.entity.projectile.ProjectileLightBall;
import firok.tiths.entity.special.EnderBeacon;
import firok.tiths.entity.special.LogicSearing;
import firok.tiths.entity.trans.Alchemy;
import firok.tiths.util.reg.RegEntity;

@SuppressWarnings("all")
public final class Entities
{
    //	@RegEntity(network=250)
//	public static ProjectileJavelin projectile_javelin;
    @RegEntity(network = 251)
    public static ProjectileDashingStar projectile_dashing_star;
    //	@RegEntity(network=252)
//	public static ProjectileItemPotionTransform item_potion_transform;
    @RegEntity(network = 253)
    public static ProjectileLightBall projectile_light_ball;
    //
//	@RegEntity(network=301)
//	public static TransformingCloud transforming_cloud;
    @RegEntity(network = 302)
    public static Alchemy alchemy;
    @RegEntity(network = 350)
    public static EnderBeacon ender_beacon;
    @RegEntity(network = 351)
    public static LogicSearing logic_searing;
    @RegEntity(network = 400, tracker = 24, updateFrequency = 5)
    public static EntityItemSoul entity_item_soul;

    @RegEntity(network = 401, tracker = 80)
    public static EntityActivatedClayGolem activated_clay_golem;

    @RegEntity(network = 402, tracker = 128, updateFrequency = 1)
    public static GrenadeProjectile grenade_projectile;

    @RegEntity(network = 403, tracker = 80)
    public static EntityBloodyClayGolem bloody_clay_golem;

    @RegEntity(network = 404, tracker = 80)
    public static EntityFriendlyGreenSlime friendly_green_slime;

    @RegEntity(network = 405, tracker = 80)
    public static EntityFriendlyBlueSlime friendly_blue_slime;

    @RegEntity(network = 406, tracker = 80)
    public static EntityFriendlyPurpleSlime friendly_purple_slime;

    @RegEntity(network = 407, tracker = 80)
    public static EntityFriendlyLavaSlime friendly_lava_slime;

    private Entities() {}
}
