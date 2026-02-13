import Link from "next/link";
import PostForm from "../components/PostForm";

export default function NewPostPage() {
  return (
    <div>
      <Link
        href="/posts"
        className="text-sm text-zinc-500 hover:text-zinc-900 dark:text-zinc-400 dark:hover:text-zinc-100"
      >
        &larr; 목록으로
      </Link>

      <h1 className="mt-6 text-3xl font-bold text-zinc-900 dark:text-zinc-100">
        글쓰기
      </h1>

      <PostForm />
    </div>
  );
}
