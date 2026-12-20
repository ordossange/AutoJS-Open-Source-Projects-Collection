package org.lingZero.battle;

/**
 * 部署请求的判定结果。失败原因全部由服务端产生，客户端只负责展示。
 *
 * <p>可部署位 = 可部署区（查找范围）∩ `deploy_tile` 标记方块，所以"放不了"有两种原因，
 * 分别给 NOT_IN_REGION / MISSING_MARKER，让作者一眼看出该补范围还是该摆方块。
 *
 * <p>两类失败原因不要混：**格子约束**是 OCCUPIED（该格已有干员），
 * **槽位约束**是 SLOT_EMPTY / SLOT_ON_FIELD / SLOT_COOLDOWN（该槽位没干员 / 干员还在场 / 还在冷却）。
 * 距离校验已删除（决策 R1：旁观者 + 部署面板下无意义），故不再有 TOO_FAR。
 */
public enum DeployResult {
    SUCCESS,
    NO_SESSION,
    NOT_CONFIGURED,
    INVALID_STATE,
    WRONG_DIMENSION,
    /** 该格不在可部署区（查找范围）内。 */
    NOT_IN_REGION,
    /** 该格在可部署区内，但没有摆放 `deploy_tile` 标记方块。 */
    MISSING_MARKER,
    /** 该格已有干员（格子约束，与槽位无关）。 */
    OCCUPIED,
    /** 该槽位没有配置干员。 */
    SLOT_EMPTY,
    /** 该槽位的干员仍在场上。 */
    SLOT_ON_FIELD,
    /** 该槽位处于再部署冷却中（剩余 tick 由 {@link SlotState#remainingTicks()} 携带）。 */
    SLOT_COOLDOWN,
    /** 已达同时在场干员上限。 */
    DEPLOY_LIMIT,
    INVALID_TYPE,
    /** 服务端内部失败（实体创建/加入世界失败），与玩家操作无关。 */
    SERVER_ERROR,
    /**
     * DP（部署点数）不足以支付该干员的费用；判定位置在 DEPLOY_LIMIT 之后、实体创建之前。
     *
     * <p>**新增值只能继续追加在末尾**：前面每一条的序号（ordinal）都是既有值，插在中间会让
     * SERVER_ERROR 之类的旧值整体后移——这个枚举会过网络层，序号漂移就是新旧端互相认错结果。
     */
    INSUFFICIENT_DP,
    /**
     * 发起者不在本局参与者名单里（且名单非空）。
     *
     * <p>**必须继续追加在末尾**：这个枚举过网络层，前面所有值的 ordinal 都不能动。
     */
    NOT_PARTICIPANT
}
