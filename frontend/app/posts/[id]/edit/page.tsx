import Link from "next/link";
import { notFound } from "next/navigation";
import { getPost } from "../../../lib/services/postService";
import PostForm from "../../components/PostForm";

export default async function EditPostPage({
  params,
}: {
  params: Promise<{ id: string }>;
}) {
  const { id } = await params;

  let post;
  try {
    post = await getPost(id);
  } catch {
    notFound();
  }

  return (
    <div>
      <Link
        href={`/posts/${id}`}
        className="text-sm text-zinc-500 hover:text-zinc-900 dark:text-zinc-400 dark:hover:text-zinc-100"
      >
        &larr; 돌아가기
      </Link>

      <h1 className="mt-6 text-3xl font-bold text-zinc-900 dark:text-zinc-100">
        글 수정
      </h1>

      <PostForm
        postId={post.id}
        initialData={{
          title: post.title,
          content: post.content,
          author: post.author,
        }}
      />
    </div>
  );
}
