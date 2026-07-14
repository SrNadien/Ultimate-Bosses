package net.nadiendev.ultimatebosses.world;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.ambient.Bat;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;


public class InfectedMobsHandler {

    private static final double INFECTION_CHANCE = 0.03D;

    @SubscribeEvent
    public void onEntityJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (event.loadedFromDisk()) return; // avoid re-rolling entities loaded from saved chunks

        boolean eligible = event.getEntity() instanceof Villager
                || event.getEntity() instanceof Animal
                || event.getEntity() instanceof Wolf
                || event.getEntity() instanceof Bat;

        if (!eligible || !(event.getEntity() instanceof Mob mob)) return;
        if (mob.getRandom().nextDouble() > INFECTION_CHANCE) return;

        mob.setGlowingTag(true);
        if (mob instanceof PathfinderMob pathfinderMob) {
            pathfinderMob.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(pathfinderMob, Player.class, true));
        }
    }
}
