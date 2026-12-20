export type Question = {
  id: string;
  question: string;
  status: "unused" | "used";
  createdAt: string;
  postId?: string;
};

export type Instruction = {
  id: string;
  text: string;
  enabled: boolean;
};

export type Post = {
  id: string;
  createdAt: string;
  questionId: string;
  question: string;
  answer: string;
  caption: string;
  images: string[];
};

export type PostIndexEntry = {
  id: string;
  createdAt: string;
};