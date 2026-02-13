"use client";

import { useRouter } from "next/navigation";
import { useState } from "react";

interface PostFormProps {
  postId?: number;
  initialData?: {
    title: string;
    content: string;
    author: string;
  };
}

export default function PostForm({ postId, initialData }: PostFormProps) {
  const router = useRouter();
  const [loading, setLoading] = useState(false);
  const isEdit = !!postId;

  async function handleSubmit(e: React.FormEvent<HTMLFormElement>) {
    e.preventDefault();
    setLoading(true);

    const formData = new FormData(e.currentTarget);

    const url = isEdit ? `/api/posts/${postId}` : "/api/posts";
    const method = isEdit ? "PUT" : "POST";

    const res = await fetch(url, {
      method,
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        title: formData.get("title"),
        content: formData.get("content"),
        author: formData.get("author"),
      }),
    });

    if (res.ok) {
      router.push(isEdit ? `/posts/${postId}` : "/posts");
    } else {
      alert(isEdit ? "수정에 실패했습니다." : "작성에 실패했습니다.");
      setLoading(false);
    }
  }

  return (
    <form onSubmit={handleSubmit} className="mt-8 space-y-6">
      <div>
        <label
          htmlFor="title"
          className="block text-sm font-medium text-zinc-700 dark:text-zinc-300"
        >
          제목
        </label>
        <input
          id="title"
          name="title"
          type="text"
          required
          defaultValue={initialData?.title}
          className="mt-1 block w-full rounded-lg border border-zinc-300 px-4 py-2 text-zinc-900 focus:border-zinc-500 focus:outline-none dark:border-zinc-700 dark:bg-zinc-900 dark:text-zinc-100"
        />
      </div>

      <div>
        <label
          htmlFor="author"
          className="block text-sm font-medium text-zinc-700 dark:text-zinc-300"
        >
          작성자
        </label>
        <input
          id="author"
          name="author"
          type="text"
          required
          defaultValue={initialData?.author}
          className="mt-1 block w-full rounded-lg border border-zinc-300 px-4 py-2 text-zinc-900 focus:border-zinc-500 focus:outline-none dark:border-zinc-700 dark:bg-zinc-900 dark:text-zinc-100"
        />
      </div>

      <div>
        <label
          htmlFor="content"
          className="block text-sm font-medium text-zinc-700 dark:text-zinc-300"
        >
          내용
        </label>
        <textarea
          id="content"
          name="content"
          rows={10}
          required
          defaultValue={initialData?.content}
          className="mt-1 block w-full rounded-lg border border-zinc-300 px-4 py-2 text-zinc-900 focus:border-zinc-500 focus:outline-none dark:border-zinc-700 dark:bg-zinc-900 dark:text-zinc-100"
        />
      </div>

      <button
        type="submit"
        disabled={loading}
        className="rounded-lg bg-zinc-900 px-6 py-2 text-sm font-medium text-white hover:bg-zinc-700 disabled:opacity-50 dark:bg-zinc-100 dark:text-zinc-900 dark:hover:bg-zinc-300"
      >
        {loading ? (isEdit ? "수정 중..." : "작성 중...") : (isEdit ? "수정하기" : "작성하기")}
      </button>
    </form>
  );
}
