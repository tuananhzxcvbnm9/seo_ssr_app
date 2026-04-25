import { fetchPosts } from '@/services/post-service';
import { PostCard } from '@/components/post-card';

export default async function SearchPage({ searchParams }: { searchParams: { q?: string } }) {
  const q = searchParams.q || '';
  const posts = await fetchPosts(q ? `search=${encodeURIComponent(q)}` : '');
  return (
    <div className="space-y-4">
      <h1 className="text-3xl font-bold">Search</h1>
      <form className="flex gap-2" action="/search">
        <input name="q" defaultValue={q} className="border rounded px-3 py-2 flex-1" placeholder="Search posts..." />
        <button className="bg-black text-white px-4 py-2 rounded">Search</button>
      </form>
      <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">{posts.content.map((p) => <PostCard key={p.id} post={p} />)}</div>
    </div>
  );
}
