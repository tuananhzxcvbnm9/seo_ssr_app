import { fetchPosts } from '@/services/post-service';
import { PostCard } from '@/components/post-card';
import { JsonLd } from '@/components/json-ld';
import { env } from '@/lib/env';

export const revalidate = 120;

export default async function HomePage() {
  const posts = await fetchPosts('size=6');

  return (
    <div className="space-y-6">
      <h1 className="text-3xl font-bold">Latest Articles</h1>
      <JsonLd data={{
        '@context': 'https://schema.org', '@type': 'WebSite', name: 'SEO SSR News', url: env.siteUrl
      }} />
      <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
        {posts.content.map((post) => <PostCard key={post.id} post={post} />)}
      </div>
    </div>
  );
}
