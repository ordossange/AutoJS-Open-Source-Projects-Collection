package org.lingZero.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.lingZero.Config;
import org.lingZero.battle.AttackModifier;
import org.lingZero.battle.DamageKind;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * 干员：固定站位，不移动，只攻击自己被阻挡的敌人。阻挡关系由关卡会话维护。
 */
public class OperatorEntity extends Mob implements GeoEntity {
    private static final EntityDataAccessor<String> DATA_DEF_ID = SynchedEntityData.defineId(OperatorEntity.class, EntityDataSerializers.STRING);

    private static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("idle");
    private static final RawAnimation ATTACK_ANIM = RawAnimation.begin().thenPlay("attack");

    private static final String KEY_DEF_ID = "DefId";
    private static final String KEY_LEVEL_ID = "LevelId";
    private static final String KEY_RUN_GENERATION = "RunGeneration";

    private final AnimatableInstanceCache animatableCache = GeckoLibUtil.createInstanceCache(this);
    private final Set<EnemyEntity> blockedEnemies = Collections.newSetFromMap(new IdentityHashMap<>());
    /** 运行期攻击修正；不落盘，由技能/临时效果上层添加和移除。 */
    private final List<AttackModifier> attackModifiers = new ArrayList<>();
    private int attackCooldown;
    /** 归属关卡（落盘）：接管时用它判断"这个干员是不是本关卡的"。 */
    @Nullable
    private UUID levelId;
    /** 运行代际（落盘）：接管时只认同代实体；缺键 / 旧存档 ⇒ 0。 */
    private long runGeneration;
    /** 运行期投影：暂停时冻结攻击冷却，不落盘。 */
    private boolean paused;
    /** 本槽选择的技能 id；运行期投影，真值在 Deck，不落盘。 */
    private String selectedSkillId = "";
    @Nullable
    private OperatorDefinition definitionCache;

    public OperatorEntity(EntityType<? extends OperatorEntity> entityType, Level level) {
        super(entityType, level);
        this.setNoAi(true);
        this.setNoGravity(true);
        this.setPersistenceRequired();
        this.setDefId(Definitions.OPERATOR_GUARD.id());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_DEF_ID, Definitions.OPERATOR_GUARD.id());
    }

    public String getDefId() {
        return this.entityData.get(DATA_DEF_ID);
    }

    public void setDefId(String defId) {
        this.entityData.set(DATA_DEF_ID, Definitions.operator(defId).map(OperatorDefinition::id).orElse(Definitions.OPERATOR_GUARD.id()));
        this.definitionCache = null;
    }

    public OperatorDefinition definition() {
        if (this.definitionCache == null) {
            this.definitionCache = Definitions.operator(this.getDefId()).orElse(Definitions.OPERATOR_GUARD);
        }
        return this.definitionCache;
    }

    /** 由关卡会话在生成后调用，按定义修正血量。 */
    public void applyDefinition() {
        OperatorDefinition definition = this.definition();
        var maxHealth = this.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.setBaseValue(definition.maxHp());
        }
        this.setHealth(definition.maxHp());
        this.setYBodyRot(this.getYRot());
        this.yHeadRot = this.getYRot();
    }

    @Nullable
    public UUID levelId() {
        return this.levelId;
    }

    public void setLevelId(@Nullable UUID levelId) {
        this.levelId = levelId;
    }

    public long runGeneration() {
        return this.runGeneration;
    }

    /** 由会话在实体加入世界**之前**写入；加入事件会拿它和记录代际比对。 */
    public void setRunGeneration(long runGeneration) {
        this.runGeneration = runGeneration;
    }

    public boolean isPaused() {
        return this.paused;
    }

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    public String selectedSkillId() {
        return selectedSkillId;
    }

    public void setSelectedSkillId(String selectedSkillId) {
        this.selectedSkillId = selectedSkillId == null ? "" : selectedSkillId.trim();
    }

    public float getAttackDamage() {
        return this.definition().attackDamage();
    }

    /** 伤害类型（结算口径），战斗系统只读。 */
    public DamageKind damageKind() {
        return this.definition().damageKind();
    }

    /** 防御（物理固定值减免），战斗系统只读。 */
    public double defense() {
        return this.definition().def();
    }

    /** 法抗（法术百分比减免），战斗系统只读。 */
    public double resistance() {
        return this.definition().res();
    }

    public Set<EnemyEntity> blockedEnemies() {
        return this.blockedEnemies;
    }

    public int remainingCapacity() {
        int used = 0;
        for (EnemyEntity enemy : this.blockedEnemies) {
            used += enemy.getBlockCost();
        }
        return this.definition().blockCapacity() - used;
    }

    public boolean addBlocked(EnemyEntity enemy) {
        return this.blockedEnemies.add(enemy);
    }

    public void removeBlocked(EnemyEntity enemy) {
        this.blockedEnemies.remove(enemy);
    }

    public void clearBlocked() {
        this.blockedEnemies.clear();
    }

    private void updateHpTag() {
        if (!Config.showHpNameTag) {
            this.setCustomNameVisible(false);
            return;
        }
        this.setCustomName(Component.translatable("msg.annihilation_protocol.hp_tag",
                (int) Math.ceil(this.getHealth()), (int) this.definition().maxHp()));
        this.setCustomNameVisible(true);
    }

    @Override
    public void setHealth(float health) {
        super.setHealth(health);
        if (!this.level().isClientSide) {
            this.updateHpTag();
        }
    }

    /** 当前生效的攻击修正；只读视图，修改必须走 add/remove/clear。 */
    public List<AttackModifier> activeAttackModifiers() {
        return List.copyOf(this.attackModifiers);
    }

    public void addAttackModifier(AttackModifier modifier) {
        AttackModifier value = Objects.requireNonNull(modifier, "modifier");
        // 同一 modifier 不重复叠加；技能投影丢失后重新挂载时不会永久叠层。
        if (!this.attackModifiers.contains(value)) {
            this.attackModifiers.add(value);
        }
    }

    public void removeAttackModifier(AttackModifier modifier) {
        this.attackModifiers.remove(modifier);
    }

    public void clearAttackModifiers() {
        this.attackModifiers.clear();
    }

    public boolean readyToAttack() {
        return this.attackCooldown <= 0;
    }

    public void afterAttack() {
        this.attackCooldown = this.definition().attackIntervalTicks();
        this.triggerAnim("main", "attack");
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        return source.getEntity() instanceof Player || super.isInvulnerableTo(source);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide && !this.paused && this.attackCooldown > 0) {
            this.attackCooldown--;
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString(KEY_DEF_ID, this.getDefId());
        if (this.levelId != null) {
            tag.putUUID(KEY_LEVEL_ID, this.levelId);
        }
        tag.putLong(KEY_RUN_GENERATION, this.runGeneration);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains(KEY_DEF_ID)) {
            this.setDefId(tag.getString(KEY_DEF_ID));
        }
        this.levelId = tag.hasUUID(KEY_LEVEL_ID) ? tag.getUUID(KEY_LEVEL_ID) : null;
        this.runGeneration = tag.contains(KEY_RUN_GENERATION) ? tag.getLong(KEY_RUN_GENERATION) : 0L;
    }

    @Override
    public void travel(Vec3 travelVector) {
    }

    @Override
    public void pushEntities() {
    }

    @Override
    protected void doPush(Entity entity) {
    }

    @Override
    public void knockback(double strength, double x, double z) {
    }

    @Override
    public void checkDespawn() {
    }

    @Override
    public boolean isPersistenceRequired() {
        return true;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main", 5, state -> {
            state.getController().setAnimation(IDLE_ANIM);
            return PlayState.CONTINUE;
        }).triggerableAnim("attack", ATTACK_ANIM));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.animatableCache;
    }
}
