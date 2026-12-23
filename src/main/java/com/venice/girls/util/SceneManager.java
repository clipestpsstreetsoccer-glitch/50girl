package com.venice.girls.util;

import com.venice.girls.entity.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.phys.Vec3;

public final class SceneManager {

    public static void start(CompanionEntity girl, net.minecraft.world.entity.player.Player player, Scene scene) {
        girl.setScene(scene);
        girl.setExpression(Expression.BLUSH);
        girl.addArousal(25f);
        girl.getNavigation().stop();

        // deita o jogador e posiciona a menina
        if (scene != Scene.STANDING) {
            player.setForcedPose(Pose.SLEEPING);
            girl.setForcedPose(Pose.STANDING);
            girl.teleportTo(player.getX(), player.getY(), player.getZ());
            girl.getLookControl().setLookAt(player);
            player.setYRot(0);
            player.setYHeadRot(0);
        }
        player.playSound(SoundEvents.ARMOR_EQUIP_LEATHER, 0.6f, 1.1f);
    }

    public static void tick(CompanionEntity girl, int t) {
        Scene s = girl.scene();
        float prog = (float) t / s.length;

        // escada de expressao conforme a cena avanca
        if (prog > 0.85f && girl.profile().personality() == com.venice.girls.data.Personality.SUBMISSIVE)
            girl.setExpression(Expression.CRIED);
        else if (prog > 0.6f)  girl.setExpression(Expression.MOAN);
        else if (prog > 0.35f) girl.setExpression(Expression.PANT);
        else                   girl.setExpression(Expression.BLUSH);

        if (girl.profile().personality() == com.venice.girls.data.Personality.WILD && t % 12 == 0)
            girl.setExpression(Expression.LUNATIC);

        if (t % 10 == 0) girl.addArousal(2f);

        if (t >= s.length) {
            girl.setScene(Scene.AFTERCARE);
            girl.setExpression(Expression.PANT);
        }
        if (girl.scene() == Scene.AFTERCARE && t > 0 && t % 160 == 0) stop(girl, null);
    }

    public static void stop(CompanionEntity girl, net.minecraft.world.entity.player.Player player) {
        girl.setScene(Scene.NONE);
        girl.setExpression(Expression.NEUTRAL);
        girl.setForcedPose(null);
        if (player != null) {
            player.setForcedPose(null);
            Vec3 back = girl.position().add(girl.getLookAngle().scale(-1.2));
            player.teleportTo(back.x, girl.getY(), back.z);
        }
    }
}
