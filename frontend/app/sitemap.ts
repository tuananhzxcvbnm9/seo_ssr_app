import { MetadataRoute } from 'next';
import { env } from '@/lib/env';
import { fetchPosts } from '@/services/post-service';

export default async function sitemap(): Promise<MetadataRoute.Sitemap> {
  const posts = await fetchPosts('size=100');
  const staticRoutes: MetadataRoute.Sitemap = [
    { url: `${env.siteUrl}/`, changeFrequency: 'daily', priority: 1 },
    { url: `${env.siteUrl}/posts`, changeFrequency: 'daily', priority: 0.9 },
    { url: `${env.siteUrl}/search`, changeFrequency: 'weekly', priority: 0.6 }
  ];

  const postRoutes = posts.content.map((post) => ({
    url: `${env.siteUrl}/posts/${post.slug}`,
    changeFrequency: 'weekly' as const,
    priority: 0.8,
    lastModified: post.createdAt
  }));

  return [...staticRoutes, ...postRoutes];
}
