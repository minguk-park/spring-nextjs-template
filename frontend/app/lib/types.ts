export interface Post {
  id: number;
  title: string;
  author: string;
  content: string;
  createdAt: string;
}

export interface Comment {
  id: number;
  content: string;
  author: string;
  createdAt: string;
}

export interface PageData<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
}
