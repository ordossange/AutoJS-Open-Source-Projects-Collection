import { useState, useEffect, useCallback, useMemo } from "react";
import type { Question } from "@/types";
import { shuffleArray } from "@/lib/utils";

/**
 * 单题交互逻辑。
 * 维护：当前选中、是否提交、整体正误、选项乱序。
 * 题型：X 为多选，其余（A1/A2/A3/B/C）均为单选。
 */
export function useQuizLogic(quiz: Question) {
  const initial = useMemo(() => {
    return quiz.type === "X" ? ([] as string[]) : "";
  }, [quiz]);

  const [selected, setSelected] = useState<string | string[]>(initial);
  const [submitted, setSubmitted] = useState(false);
  const [isCorrect, setIsCorrect] = useState(false);
  const [subCorrectness] = useState<Record<number, boolean>>({});
  const [shuffledOptions, setShuffledOptions] = useState<
    Record<string, { label: string; content: string }[]>
  >({});

  // 题目切换时重置
  useEffect(() => {
    setSelected(initial);
    setSubmitted(false);
    setIsCorrect(false);
  }, [quiz.id, initial]);

  // 生成乱序选项（每题一次）
  useEffect(() => {
    const map: Record<string, { label: string; content: string }[]> = {};
    map[`${quiz.id}`] = shuffleArray(quiz.options);
    setShuffledOptions(map);
  }, [quiz.id]);

  const getShuffled = useCallback(
    (options: { label: string; content: string }[], key: string | number) => {
      const id = key === "" ? `${quiz.id}` : `${quiz.id}-${key}`;
      return shuffledOptions[id] ?? options;
    },
    [quiz.id, shuffledOptions],
  );

  const handleOptionSelect = useCallback(
    (label: string, _subId?: number) => {
      if (submitted) return;
      if (quiz.type === "X") {
        setSelected((prev) => {
          const arr = prev as string[];
          return arr.includes(label) ? arr.filter((x) => x !== label) : [...arr, label];
        });
      } else {
        setSelected(label);
      }
    },
    [quiz.type, submitted],
  );

  const hasSelection = useCallback((): boolean => {
    if (quiz.type === "X") return (selected as string[]).length > 0;
    return selected !== "";
  }, [quiz, selected]);

  const calculateCorrectness = useCallback(() => {
    if (quiz.type === "X") {
      const a = [...(selected as string[])].sort().join("");
      const b = [...quiz.answer].sort().join("");
      return a === b;
    }
    return selected === quiz.answer;
  }, [quiz, selected]);

  const handleSubmit = useCallback(() => {
    if (!hasSelection()) return false;
    setSubmitted(true);
    const correct = calculateCorrectness();
    setIsCorrect(correct);
    return correct;
  }, [hasSelection, calculateCorrectness]);

  return {
    selected,
    submitted,
    isCorrect,
    subCorrectness,
    getShuffled,
    handleOptionSelect,
    hasSelection,
    handleSubmit,
  };
}
