package org.lingZero.battle;

/** 暂停原因：只有 AUTO 会被自动恢复；MANUAL 必须手动 resume。 */
public enum PauseCause {
    /** 未暂停（或已恢复）。 */
    NONE,
    /** 参与者不在关卡维度内触发的暂停。 */
    AUTO,
    /** 玩家执行 /ap pause 触发的暂停。 */
    MANUAL;

    public static PauseCause parse(String name) {
        for (PauseCause cause : values()) {
            if (cause.name().equals(name)) {
                return cause;
            }
        }
        return NONE;
    }
}
