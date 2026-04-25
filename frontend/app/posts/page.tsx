import { fetchPosts } from '@/services/post-service';
import { PostCard } from '@/components/post-card';

export const dynamic = 'force-dynamic';

export default async function PostsPage({ searchParams }: { searchParams: { page?: string } }) {
  const page = Number(searchParams.page || 0);
  const data = await fetchPosts(`page=${page}&size=9`);

  if (!data.content.length) return <p>No posts found.</p>;

  return (
    <section>
      <h1 className="text-3xl font-bold mb-6">All Posts</h1>
      <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
        {data.content.map((post) => <PostCard key={post.id} post={post} />)}
      </div>
    </section>
  );
}
