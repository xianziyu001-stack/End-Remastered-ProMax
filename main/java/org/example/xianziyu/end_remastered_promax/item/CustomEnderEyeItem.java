package org.example.xianziyu.end_remastered_promax.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.EyeOfEnder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import com.mojang.datafixers.util.Pair;

public class CustomEnderEyeItem extends Item {

    public CustomEnderEyeItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        player.startUsingItem(hand);

        if (level instanceof ServerLevel serverlevel) {
            var structureHolderSet = serverlevel.registryAccess()
                    .registryOrThrow(Registries.STRUCTURE)
                    .getTag(StructureTags.EYE_OF_ENDER_LOCATED);
            if (structureHolderSet.isEmpty()) return InteractionResultHolder.consume(itemstack);

            Pair<BlockPos, net.minecraft.core.Holder<net.minecraft.world.level.levelgen.structure.Structure>> result =
                    serverlevel.getChunkSource().getGenerator()
                            .findNearestMapStructure(serverlevel, structureHolderSet.get(), player.blockPosition(), 100, false);

            if (result != null) {
                BlockPos blockpos = result.getFirst();

                EyeOfEnder eyeofender = new EyeOfEnder(level, player.getX(), player.getY(0.5D), player.getZ());
                eyeofender.setItem(itemstack);
                eyeofender.signalTo(blockpos);
                level.gameEvent(GameEvent.PROJECTILE_SHOOT, eyeofender.position(), GameEvent.Context.of(player));
                level.addFreshEntity(eyeofender);
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.ENDER_EYE_LAUNCH, SoundSource.NEUTRAL, 0.5F,
                        0.4F / (level.getRandom().nextFloat() * 0.4F + 0.8F));
                level.levelEvent(null, 1003, player.blockPosition(), 0);

                if (!player.getAbilities().instabuild) {
                    itemstack.shrink(1);
                }

                player.awardStat(Stats.ITEM_USED.get(this));
                return InteractionResultHolder.success(itemstack);
            }
        }

        return InteractionResultHolder.consume(itemstack);
    }
}