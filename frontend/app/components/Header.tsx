import Link from "next/link";

export default function Header() {
  return (
    <header className="border-b border-zinc-200 bg-white dark:border-zinc-800 dark:bg-zinc-900">
      <div className="mx-auto flex h-16 max-w-4xl items-center justify-between px-6">
        <Link href="/" className="text-xl font-bold text-zinc-900 dark:text-zinc-100">
          Spring Blog
        </Link>
        <nav className="flex gap-6">
          <Link
            href="/"
            className="text-zinc-600 hover:text-zinc-900 dark:text-zinc-400 dark:hover:text-zinc-100"
          >
            홈
          </Link>
          <Link
            href="/posts"
            className="text-zinc-600 hover:text-zinc-900 dark:text-zinc-400 dark:hover:text-zinc-100"
          >
            게시판
          </Link>
        </nav>
      </div>
    </header>
  );
}
