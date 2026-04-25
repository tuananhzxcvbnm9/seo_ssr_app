import { fetchPosts } from '@/services/post-service';
import { PostCard } from '@/components/post-card';

export default async function CategoryPage({ params }: { params: { slug: string } }) {
  const posts = await fetchPosts(`category=${params.slug}`);
  return (
    <div>
      <h1 className="text-3xl font-bold mb-4">Category: {params.slug}</h1>
      <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">{posts.content.map((p) => <PostCard key={p.id} post={p} />)}</div>
    </div>
  );
}
