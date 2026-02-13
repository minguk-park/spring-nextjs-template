import Link from "next/link";
import { Post } from "../lib/types";
import { getPosts } from "../lib/services/postService";

export default async function PostsPage() {
  let posts: Post[] = [];
  let totalElements = 0;

  try {
    const data = await getPosts();
    posts = data.content;
    totalElements = data.totalElements;
  } catch {
    // 백엔드 연결 실패
  }

  return (
    <div>
      <div className="flex items-center justify-between">
        <h1 className="text-3xl font-bold text-zinc-900 dark:text-zinc-100">
          게시판
        </h1>
        <div className="flex items-center gap-4">
          <span className="text-sm text-zinc-500 dark:text-zinc-400">
            총 {totalElements}건
          </span>
          <Link
            href="/posts/new"
            className="rounded-lg bg-zinc-900 px-4 py-2 text-sm font-medium text-white hover:bg-zinc-700 dark:bg-zinc-100 dark:text-zinc-900 dark:hover:bg-zinc-300"
          >
            글쓰기
          </Link>
        </div>
      </div>

      {posts.length === 0 ? (
        <div className="mt-12 text-center">
          <p className="text-zinc-500 dark:text-zinc-400">
            아직 게시글이 없습니다.
          </p>
        </div>
      ) : (
        <ul className="mt-8 divide-y divide-zinc-200 dark:divide-zinc-800">
          {posts.map((post) => (
            <li key={post.id}>
              <Link
                href={`/posts/${post.id}`}
                className="block rounded-lg px-4 py-5 -mx-4 transition-colors hover:bg-zinc-50 dark:hover:bg-zinc-900"
              >
                <h2 className="text-lg font-semibold text-zinc-900 dark:text-zinc-100">
                  {post.title}
                </h2>
                <p className="mt-1 line-clamp-2 text-sm text-zinc-600 dark:text-zinc-400">
                  {post.content}
                </p>
                <div className="mt-2 text-sm text-zinc-500">
                  {post.author} · {new Date(post.createdAt).toLocaleDateString("ko-KR")}
                </div>
              </Link>
            </li>
          ))}
        </ul>
      )}
    </div>
  );
}
