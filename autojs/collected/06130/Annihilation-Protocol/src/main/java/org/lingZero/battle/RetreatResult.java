package org.lingZero.battle;

/**
 * 撤退请求的判定结果（方案《费用与撤退》§6/§7）。与 {@link DeployResult} 分开成两个枚举：
 * 撤退的失败原因集合与部署不同（没有"区域/标记方块/占格"这些落点约束，多了"不在参与者里"），
 * 硬塞进 {@link DeployResult} 会让两边都出现永远不可能被返回的分支。
 *
 * <p>文案键 {@code msg.annihilation_protocol.retreat.<枚举名>} 已随网络通道（第 3 步）落到
 * {@code lang/en_us.json} / {@code lang/zh_cn.json}；消费方是第 4 步的部署 UI——
 * 网络层只把结果存进 {@code ClientBattleState}，不自己弹提示。
 */
public enum RetreatResult {
    SUCCESS,
    /** 该维度没有关卡会话（与 {@link DeployResult#NO_SESSION} 同口径）。 */
    NO_SESSION,
    /** 当前状态不允许撤退：IDLE（没有进行中的一局）或已结束（胜/负）。 */
    INVALID_STATE,
    /** 该槽位没有在场干员（空槽、冷却中、槽位号越界都归这里）。 */
    SLOT_NOT_ON_FIELD,
    /** 发起者不在本局参与者名单里（旁观者/中途进服且未开局）。 */
    NOT_PARTICIPANT,
    /** 服务端内部失败（缺少玩家、意外异常），与玩家操作无关。 */
    SERVER_ERROR
}
