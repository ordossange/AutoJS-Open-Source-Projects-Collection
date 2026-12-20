import type { Question, SingleChoice, MultiChoice } from "@/types";
import { OptionItem } from "./OptionItem";
import { stripOptionPrefix } from "@/lib/utils";

interface QuizContentProps {
  quiz: Question;
  selected: string | string[] | Record<number, string>;
  submitted: boolean;
  subCorrectness: Record<number, boolean>;
  onSelect: (label: string, subId?: number) => void;
  getShuffled: (
    options: { label: string; content: string }[],
    key: string | number,
  ) => { label: string; content: string }[];
}

/** 题型分发渲染：A1/A2 单选、X 多选、A3 案例。移植自 MedQuiz。 */
export function QuizContent({
  quiz,
  selected,
  submitted,
  onSelect,
  getShuffled,
}: QuizContentProps) {
  const renderSingle = (q: SingleChoice) => (
    <>
      <p className="text-base mb-3 whitespace-pre-wrap leading-relaxed">{q.stem}</p>
      <div>
        {getShuffled(q.options, "").map((opt) => (
          <OptionItem
            key={opt.label}
            selected={selected === opt.label}
            correct={q.answer === opt.label}
            submitted={submitted}
            onClick={() => onSelect(opt.label)}
          >
            <span className="mr-2 font-medium">{opt.label}.</span>
            <span>{stripOptionPrefix(opt.content)}</span>
          </OptionItem>
        ))}
      </div>
    </>
  );

  const renderMulti = (q: MultiChoice) => (
    <>
      <p className="text-base mb-3 whitespace-pre-wrap leading-relaxed">{q.stem}</p>
      <div>
        {getShuffled(q.options, "").map((opt) => (
          <OptionItem
            key={opt.label}
            selected={(selected as string[]).includes(opt.label)}
            correct={q.answer.includes(opt.label)}
            submitted={submitted}
            multi
            onClick={() => onSelect(opt.label)}
          >
            <span className="mr-2 font-medium">{opt.label}.</span>
            <span>{stripOptionPrefix(opt.content)}</span>
          </OptionItem>
        ))}
      </div>
    </>
  );

  if (quiz.type === "X") return <>{renderMulti(quiz)}</>;
  return <>{renderSingle(quiz)}</>;
}
