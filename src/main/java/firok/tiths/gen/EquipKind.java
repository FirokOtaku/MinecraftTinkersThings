package firok.tiths.gen;


import firok.tiths.common.config.GameplayConfigs;

/**
 * 生成成品类型: 工具 / 武器 / 护甲.
 */
public enum EquipKind
{
    TOOL,
    WEAPON,
    ARMOR,
    ;

    public String[] getBonusModifierIds()
    {
        switch (this)
        {
            case TOOL:
                return GameplayConfigs.bonus_modifier_ids_tool;
            case WEAPON:
                return GameplayConfigs.bonus_modifier_ids_weapon;
            case ARMOR:
                return GameplayConfigs.bonus_modifier_ids_armor;
            default:
                return new String[0];
        }
    }
}
