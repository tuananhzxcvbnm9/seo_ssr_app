import Link from 'next/link';

export function Navbar() {
  return (
    <header className="border-b bg-white">
      <div className="container-app py-4 flex justify-between">
        <Link href="/" className="font-bold text-xl">SEO SSR News</Link>
        <nav className="space-x-4 text-sm">
          <Link href="/posts">Posts</Link>
          <Link href="/search">Search</Link>
          <Link href="/login">Login</Link>
          <Link href="/admin" className="font-semibold">Admin</Link>
        </nav>
      </div>
    </header>
  );
}
