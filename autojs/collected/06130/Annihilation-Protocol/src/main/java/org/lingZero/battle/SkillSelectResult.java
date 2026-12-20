package org.lingZero.battle;

/** 技能选择命令的返回值；网络传输时枚举顺序即协议，追加只能加在末尾。 */
public enum SkillSelectResult {
    SUCCESS,
    NOT_IDLE,
    NO_DECK,
    EMPTY_SLOT,
    UNKNOWN_SKILL,
    SKILL_NOT_ALLOWED,
    NO_SESSION
}
