package firok.tiths.recipe;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import slimeknights.mantle.util.RecipeMatch;
import slimeknights.tconstruct.tools.TinkerMaterials;
import slimeknights.tconstruct.tools.TinkerTools;

import java.util.List;
import java.util.Optional;

/**
 * 浇筑台上的木棍: 原版木棍, 或材质为木头的匠魂工具杆。
 * 其它材质的工具杆不匹配。
 */
public final class WoodenStickCastMatch extends RecipeMatch
{
    public WoodenStickCastMatch()
    {
        super(1, 1);
    }

    @Override
    public List<ItemStack> getInputs()
    {
        return ImmutableList.of(
                new ItemStack(net.minecraft.init.Items.STICK),
                TinkerTools.toolRod.getItemstackWithMaterial(TinkerMaterials.wood)
        );
    }

    @Override
    public Optional<Match> matches(NonNullList<ItemStack> stacks)
    {
        for (ItemStack stack : stacks)
        {
            if (stack.isEmpty() || !isWoodenStick(stack)) continue;
            ItemStack copy = stack.copy();
            copy.setCount(1);
            return Optional.of(new Match(Lists.newArrayList(copy), amountMatched));
        }
        return Optional.empty();
    }

    public static boolean isWoodenStick(ItemStack stack)
    {
        if (stack.getItem() == net.minecraft.init.Items.STICK)
        {
            return true;
        }
        if (stack.getItem() != TinkerTools.toolRod || !stack.hasTagCompound())
        {
            return false;
        }
        return "wood".equals(stack.getTagCompound().getString("Material"));
    }
}
