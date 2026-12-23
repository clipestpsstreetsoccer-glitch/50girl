package com.venice.girls.client;

import com.venice.girls.entity.CompanionEntity;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;

public class JiggleController extends AnimationController<CompanionEntity> {

    public JiggleController(CompanionEntity animatable) {
        super(animatable, "jiggle", 0, JiggleController::predicate);
    }

    private static PlayState predicate(AnimationState<CompanionEntity> state) {
        CompanionEntity g = state.getAnimatable();
        state.getController().setAnimation(RawAnimation.begin().thenLoop("jiggle"));
        return PlayState.CONTINUE;
    }

    /** Amplitude atual. Chamada pelo renderer a cada frame. */
    public static float amplitude(CompanionEntity g) {
        float speed = (float) g.getDeltaMovement().horizontalDistance();
        float thrust = g.scene().ordinal() != 0 ? 0.85f : 0f;
        float a = speed * 6f + thrust + (g.arousal() / 100f) * 0.5f;
        return Math.min(1.4f, a);
    }
}
