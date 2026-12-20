package org.lingZero.network;

public final class APChannels {
    public static final String BATTLE_SNAPSHOT = "annihilation_protocol:battle_snapshot";

    /**
     * per-player 的**整卡组镜像**：一个字符串，不是列表（LDLib2 RPC 不支持 Collection / Map / 数组，
     * 见 AGENTS.md「框架红线 · LDLib2 端点」）。
     *
     * <p>格式：{@code <slot>:<defId>:<state>:<cooldown>:<cost>:<skill>}（第 4 步起 5 段，schema 13 起固定 6 段；冷却段恒存在、
     * 末段是服务端下发的部署费用），槽位之间用 {@code |} 分隔，编码/解码在 {@code battle/DeckCodec}。示例：
     * {@code 0:operator_guard:READY:0:10|1:operator_caster:COOLDOWN:120:12|2::READY:0:0}
     *
     * <p>per-player 而不是广播：每个玩家一份卡组（决策 E2）。只在卡组结构变化、槽位状态变化
     * 与登录时推——它已经带上每个槽位的状态与费用，所以卡面不需要第二条"选中槽位"通道。
     */
    public static final String DECK_STATE_SYNC = "annihilation_protocol:deck_state_sync";
    public static final String DEPLOY_REQUEST = "annihilation_protocol:deploy_request";

    /**
     * 部署结果：**只有** `DeployResult` 一个枚举参数（客户端只拿它拼一条动作栏提示）。
     *
     * <p>曾经还带一个 {@code int remainingCooldown}（负哨兵表示"与冷却无关"），但客户端没有任何地方
     * 读它——剩余冷却已经随 {@link #DECK_STATE_SYNC} 的整卡组镜像下发到每个槽位，再算一遍纯属重复，
     * 所以那个参数已删除（协议少一个 int）。
     */
    public static final String DEPLOY_RESULT = "annihilation_protocol:deploy_result";

    /**
     * per-player 的 DP（部署点数）镜像（S→C）：参数是**一个标量** {@code double balance}，不传集合。
     *
     * <p>共享模式（默认）下所有人同值，独立模式下每人一份——两种情况对客户端都只是"我现在有多少点"：
     * 池子归属在服务端解析（{@code DpRules#balanceFor}），客户端不做二次判断。
     * 推送时机见 {@code BattleSession#sendDpTo}：结构变化即时推，RUNNING 期间按 20 tick 节流补推。
     */
    public static final String DP_SYNC = "annihilation_protocol:dp_sync";

    /**
     * 撤退请求（C→S）：参数是**一个标量** {@code int slot}，不传集合。
     *
     * <p>只带槽位号：撤退作用在**发送者自己的**槽位上，主体由 {@code RPCSender} 决定，
     * 与 {@link #DEPLOY_REQUEST} 同口径（服务端一律重新校验，不信任客户端送来的任何值）。
     */
    public static final String RETREAT_REQUEST = "annihilation_protocol:retreat_request";

    /**
     * 撤退结果（S→C）：参数是**一个枚举** {@code RetreatResult}（LDLib2 按序号传输，见
     * {@code DeployResult#INSUFFICIENT_DP} 的注记：枚举顺序即协议）。
     *
     * <p>只回给**发起者**，不按维度广播：结果里没有任何别人的信息，广播只是把别人的回执塞给你。
     */
    public static final String RETREAT_RESULT = "annihilation_protocol:retreat_result";

    /**
     * 技能选择请求（C→S）：int slot + String skillId，没有 Collection。
     * 服务端按玩家身份、IDLE、槽位、允许清单重新校验。
     */
    public static final String SKILL_SELECT_REQUEST = "annihilation_protocol:skill_select_request";

    /** 技能选择回执（S→C）：SkillSelectResult 枚举。 */
    public static final String SKILL_SELECT_RESULT = "annihilation_protocol:skill_select_result";

    /**
     * {@code DEPLOY_REQUEST} 的 slot 参数取该值时表示"用发送者的**当前选中槽位**"。
     *
     * <p>选中槽位是服务端 per-player 的内存态（决策 E2），客户端读不到，所以物品右键只能发这个哨兵，
     * 由 {@code APPackets#onDeployRequest} 解析成具体槽号。负值不会与真实槽号（>= 0）冲突。
     */
    public static final int SLOT_CURRENT = -1;

    private APChannels() {
    }
}
