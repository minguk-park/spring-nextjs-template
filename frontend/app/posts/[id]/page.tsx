import Link from "next/link";
import { notFound } from "next/navigation";
import { Post, Comment } from "../../lib/types";
import { getPost, getComments } from "../../lib/services/postService";

export default async function PostDetailPage({
  params,
}: {
  params: Promise<{ id: string }>;
}) {
  const { id } = await params;

  let post: Post;
  let comments: Comment[] = [];

  try {
    post = await getPost(id);
  } catch {
    notFound();
  }

  try {
    comments = await getComments(id);
  } catch {
    // 댓글 로드 실패해도 게시글은 보여줌
  }

  return (
    <div>
      <Link
        href="/posts"
        className="text-sm text-zinc-500 hover:text-zinc-900 dark:text-zinc-400 dark:hover:text-zinc-100"
      >
        &larr; 목록으로
      </Link>

      <article className="mt-6">
        <h1 className="text-3xl font-bold text-zinc-900 dark:text-zinc-100">
          {post.title}
        </h1>
        <div className="mt-2 flex items-center gap-4 text-sm text-zinc-500 dark:text-zinc-400">
          <span>{post.author} · {new Date(post.createdAt).toLocaleDateString("ko-KR")}</span>
          <Link
            href={`/posts/${id}/edit`}
            className="text-zinc-500 hover:text-zinc-900 dark:text-zinc-400 dark:hover:text-zinc-100"
          >
            수정
          </Link>
        </div>
        <div className="mt-8 whitespace-pre-wrap leading-7 text-zinc-700 dark:text-zinc-300">
          {post.content}
        </div>
      </article>

      <hr className="my-10 border-zinc-200 dark:border-zinc-800" />

      <section>
        <h2 className="text-lg font-semibold text-zinc-900 dark:text-zinc-100">
          댓글 {comments.length}개
        </h2>

        {comments.length === 0 ? (
          <p className="mt-4 text-sm text-zinc-500 dark:text-zinc-400">
            아직 댓글이 없습니다.
          </p>
        ) : (
          <ul className="mt-4 space-y-4">
            {comments.map((comment) => (
              <li
                key={comment.id}
                className="rounded-lg border border-zinc-200 p-4 dark:border-zinc-800"
              >
                <p className="text-zinc-700 dark:text-zinc-300">
                  {comment.content}
                </p>
                <div className="mt-2 text-sm text-zinc-500 dark:text-zinc-400">
                  {comment.author} ·{" "}
                  {new Date(comment.createdAt).toLocaleDateString("ko-KR")}
                </div>
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  );
}
