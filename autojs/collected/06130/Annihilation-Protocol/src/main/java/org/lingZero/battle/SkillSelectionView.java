package org.lingZero.battle;

import java.util.List;
import java.util.Objects;

/**
 * 技能选择的服务端视图（命令与 UI 共用；不是落盘格式）。
 *
 * <p>allowedSkills 只用于显示/补全；客户端或命令层不得据此跳过服务端校验。
 * selectedSkill 是有效选择：单技能未显式选择时自动显示唯一技能。
 */
public record SkillSelectionView(List<Slot> slots, boolean editable) {
    public SkillSelectionView {
        slots = List.copyOf(Objects.requireNonNull(slots, "slots"));
    }

    public record Slot(int slot, String defId, List<String> allowedSkills, String selectedSkill) {
        public Slot {
            Objects.requireNonNull(defId, "defId");
            allowedSkills = List.copyOf(Objects.requireNonNull(allowedSkills, "allowedSkills"));
            selectedSkill = selectedSkill == null ? "" : selectedSkill;
        }
    }
}
