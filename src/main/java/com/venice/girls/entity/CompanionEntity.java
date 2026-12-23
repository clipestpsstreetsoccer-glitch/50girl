package com.venice.girls.entity;

import com.venice.girls.client.JiggleController;
import com.venice.girls.data.*;
import com.venice.girls.util.SceneManager;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.*;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.*;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class CompanionEntity extends PathfinderMob implements GeoEntity {
    private static final EntityDataAccessor<Integer> DATA_ID =
        SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> DATA_EXPR =
        SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Byte> DATA_SCENE =
        SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Float> DATA_AROUSAL =
        SynchedEntityData.defineId(CompanionEntity.class, EntityDataSerializers.FLOAT);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int exprTicks = 0;
    private int sceneTicks = 0;
    private int aftercareTicks = 0;
    private int autoMountTimer = 60;

    public CompanionEntity(EntityType<? extends PathfinderMob> type, Level level, GirlProfile profile) {
        super(type, level);
        this.entityData.set(DATA_ID, profile.id());
        setPersistenceRequired();
    }

    public GirlProfile profile() { return GirlRegistry.byId(entityData.get(DATA_ID)); }

    public Expression expression() { return Expression.values()[entityData.get(DATA_EXPR)]; }
    public void setExpression(Expression e) {
        if (expression() == e) return;
        entityData.set(DATA_EXPR, (byte) e.ordinal());
        exprTicks = e.duration;
    }
    public float arousal() { return entityData.get(DATA_AROUSAL); }
    public void addArousal(float f) {
        entityData.set(DATA_AROUSAL, Math.max(0f, Math.min(100f, arousal() + f)));
    }

    public Scene scene() { return Scene.values()[entityData.get(DATA_SCENE)]; }
    public void setScene(Scene s) { entityData.set(DATA_SCENE, (byte) s.ordinal()); }
    public void resetTimers() { sceneTicks = 0; aftercareTicks = 0; }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_ID, 1);
        entityData.define(DATA_EXPR, (byte) 0);
        entityData.define(DATA_SCENE, (byte) 0);
        entityData.define(DATA_AROUSAL, 0f);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor acc, DifficultyInstance diff,
                                        MobSpawnType type, SpawnGroupData data, CompoundTag tag) {
        if (type == MobSpawnType.NATURAL && !ruleAllows(acc)) discard();
        setCustomName(Component.literal(profile().name()));
        setCustomNameVisible(true);
        return super.finalizeSpawn(acc, diff, type, data, tag);
    }

    /** Confere bioma e hora. Noturna e caverna ja foram filtradas pela luz. */
    private boolean ruleAllows(ServerLevelAccessor acc) {
        BlockPos pos = blockPosition();
        var biome = acc.getBiome(pos);
        return switch (profile().rule()) {
            case DAY   -> acc.getLevel().canSeeSky(pos) && acc.getLevel().isDay();
            case SNOW  -> biome.value().coldEnoughToSnow(pos);
            case FOREST -> biome.is(net.minecraft.tags.BiomeTags.IS_FOREST);
            case VILLAGE -> biome.is(net.minecraft.tags.BiomeTags.HAS_VILLAGE_PLAINS)
                         || biome.is(net.minecraft.tags.BiomeTags.HAS_VILLAGE_SAVANNA)
                         || biome.is(net.minecraft.tags.BiomeTags.HAS_VILLAGE_SNOWY)
                         || biome.is(net.minecraft.tags.BiomeTags.HAS_VILLAGE_TAIGA)
                         || biome.is(net.minecraft.tags.BiomeTags.HAS_VILLAGE_DESERT);
            case END   -> biome.is(net.minecraft.tags.BiomeTags.IS_END);
            default    -> true;
        };
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("GirlId", entityData.get(DATA_ID));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("GirlId")) entityData.set(DATA_ID, tag.getInt("GirlId"));
    }

    @Override
    public void tick() {
        super.tick();
        if (level().isClientSide) return;

        if (exprTicks > 0 && --exprTicks == 0) setExpression(Expression.NEUTRAL);
        if (arousal() > 0 && tickCount % 20 == 0) addArousal(-1f);

        // [Aiko] te empurra e monta sozinha
        if (profile().name().equals("Aiko") && scene() == Scene.NONE && --autoMountTimer <= 0) {
            Player near = level().getNearestPlayer(this, 4.0);
            if (near != null && near.onGround()) {
                SceneManager.start(this, near, Scene.COWGIRL);
                autoMountTimer = 200;
            }
        }
        // [Jinx / Trix] fumaca
        if ((profile().name().equals("Jinx") || profile().name().equals("Trix")) && tickCount % 100 == 0) {
            level().addParticle(net.minecraft.core.particles.ParticleTypes.SMOKE,
                getX(), getY() + 1.2, getZ(), 0, 0.02, 0);
        }

        // maquina de estado da cena
        if (scene() != Scene.NONE) {
            if (scene() == Scene.AFTERCARE) {
                if (++aftercareTicks > 160) { SceneManager.stop(this, null); resetTimers(); }
                else SceneManager.tick(this, aftercareTicks);
            } else {
                sceneTicks++;
                if (sceneTicks >= scene().length) { setScene(Scene.AFTERCARE); aftercareTicks = 0; }
                else SceneManager.tick(this, sceneTicks);
            }
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (profile().name().equals("Kitty") && level().isClientSide) {
            playSound(SoundEvents.CAT_AMBIENT, 1f, 1.4f);
        }
        if (level().isClientSide) return InteractionResult.CONSUME;

        if (player.isShiftKeyDown()) {
            Scene[] all = Scene.values();
            Scene next = all[(scene().ordinal() + 1) % all.length];
            if (next == Scene.NONE) SceneManager.stop(this, player);
            else SceneManager.start(this, player, next);
            return InteractionResult.CONSUME;
        }
        SceneManager.start(this, player, Scene.COWGIRL);
        return InteractionResult.CONSUME;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar reg) {
        reg.add(new AnimationController<>(this, "main", 4, this::mainAnim));
        reg.add(new AnimationController<>(this, "expr", 2, this::exprAnim));
        reg.add(new JiggleController(this));
    }

    private PlayState mainAnim(software.bernie.geckolib.core.animation.AnimationState<CompanionEntity> s) {
        if (scene() != Scene.NONE) {
            s.getController().setAnimation(RawAnimation.begin().thenLoop("scene_" + scene().name().toLowerCase()));
            return PlayState.CONTINUE;
        }
        if (s.isMoving()) {
            s.getController().setAnimation(RawAnimation.begin().thenLoop("walk"));
            return PlayState.CONTINUE;
        }
        s.getController().setAnimation(RawAnimation.begin().thenLoop("idle"));
        return PlayState.CONTINUE;
    }

    private PlayState exprAnim(software.bernie.geckolib.core.animation.AnimationState<CompanionEntity> s) {
        Expression e = expression();
        if (e == Expression.NEUTRAL) return PlayState.STOP;
        s.getController().setAnimation(RawAnimation.begin().thenLoop("face_" + e.suffix));
        return PlayState.CONTINUE;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new net.minecraft.world.entity.ai.goal.FloatGoal(this));
        goalSelector.addGoal(2, new net.minecraft.world.entity.ai.goal.LookAtPlayerGoal(this, Player.class, 8f));
        goalSelector.addGoal(3, new net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal(this, 0.7));
    }

    public static boolean checkGirlSpawnRules(EntityType<CompanionEntity> type, ServerLevelAccessor lvl,
                                              MobSpawnType spawnType, BlockPos pos, RandomSource rnd) {
        com.venice.girls.data.GirlProfile p = com.venice.girls.registry.ModEntities.profileOf(type);
        if (p == null) return true;
        return switch (p.rule()) {
            case NIGHT, CAVE -> lvl.getRawBrightness(pos, 0) < 8;
            default -> true;
        };
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 40)
            .add(Attributes.MOVEMENT_SPEED, 0.28);
    }
}
