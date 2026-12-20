package org.lingZero.battle;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Function;

/**
 * 多技能选择规则（纯逻辑，可被裸 JVM selftest 覆盖）。
 *
 * <p>选择按玩家 + 槽位；同一 defId 的多槽互不共享。规则本身不持有 Deck / 关卡状态，
 * 允许清单由 runtime 通过函数注入（通常是 Definitions.skillsFor）。
 *
 * <p>单技能自动：允许清单只有 1 个且玩家未显式选择时，effectiveSkill 返回该技能；
 * 多技能未选/选择不在清单内由 validate 报 Issue，start 必须拒绝。
 */
public final class SkillSelectionRules {
    private SkillSelectionRules() {
    }

    public enum IssueKind {
        /** 多技能槽未选择。 */
        MISSING,
        /** 选择的技能不在该干员允许清单内（含技能已被移除）。 */
        NOT_ALLOWED
    }

    /** 一条启动前选择错误；由 runtime/command 负责转成带玩家名的 lang 文案。 */
    public record Issue(UUID playerId, int slot, String defId, String selectedSkillId, IssueKind kind) {
        public Issue {
            Objects.requireNonNull(playerId, "playerId");
            Objects.requireNonNull(defId, "defId");
            Objects.requireNonNull(selectedSkillId, "selectedSkillId");
            Objects.requireNonNull(kind, "kind");
        }
    }

    /** 只有 IDLE 允许修改选择；与 Deck/config 的编辑门控同一口径。 */
    public static boolean canEdit(LevelState state) {
        return state == LevelState.IDLE;
    }

    /**
     * 校验本次参与者的所有非空槽位。
     *
     * <p>参与者之外的 Deck 不检查；没有 Deck 的玩家跳过（其后续部署仍会走正常部署/空卡组路径）。
     */
    public static List<Issue> validate(Map<UUID, Deck> decks, Collection<UUID> participants,
            Function<String, List<String>> allowedSkillsForDef) {
        Objects.requireNonNull(decks, "decks");
        Objects.requireNonNull(participants, "participants");
        Objects.requireNonNull(allowedSkillsForDef, "allowedSkillsForDef");
        List<Issue> issues = new ArrayList<>();
        for (UUID player : participants) {
            Deck deck = decks.get(player);
            if (deck == null) {
                continue;
            }
            for (int slot = 0; slot < deck.slotCount(); slot++) {
                String defId = deck.defIdAt(slot);
                if (defId.isEmpty()) {
                    continue;
                }
                List<String> allowed = normalize(allowedSkillsForDef.apply(defId));
                String selected = deck.skillIdAt(slot);
                if (allowed.isEmpty()) {
                    if (!selected.isEmpty()) {
                        issues.add(new Issue(player, slot, defId, selected, IssueKind.NOT_ALLOWED));
                    }
                    continue;
                }
                if (selected.isEmpty()) {
                    if (allowed.size() > 1) {
                        issues.add(new Issue(player, slot, defId, "", IssueKind.MISSING));
                    }
                    continue;
                }
                if (!allowed.contains(selected)) {
                    issues.add(new Issue(player, slot, defId, selected, IssueKind.NOT_ALLOWED));
                }
            }
        }
        return List.copyOf(issues);
    }

    /**
     * 本槽实际生效的技能 id：
     * 显式选择且合法 → 该选择；单技能未选 → 唯一技能；其余 → 空串。
     */
    public static String effectiveSkill(String selectedSkillId, List<String> allowedSkills) {
        List<String> allowed = normalize(allowedSkills);
        String selected = selectedSkillId == null ? "" : selectedSkillId.trim();
        if (allowed.isEmpty()) {
            return "";
        }
        if (!selected.isEmpty()) {
            return allowed.contains(selected) ? selected : "";
        }
        return allowed.size() == 1 ? allowed.get(0) : "";
    }

    private static List<String> normalize(List<String> allowed) {
        if (allowed == null || allowed.isEmpty()) {
            return List.of();
        }
        List<String> result = new ArrayList<>(allowed.size());
        for (String id : allowed) {
            if (id != null && !id.isBlank() && !result.contains(id)) {
                result.add(id);
            }
        }
        return List.copyOf(result);
    }
}
