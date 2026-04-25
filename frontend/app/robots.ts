import { MetadataRoute } from 'next';
import { env } from '@/lib/env';

export default function robots(): MetadataRoute.Robots {
  return {
    rules: [
      { userAgent: '*', allow: ['/', '/posts', '/category/', '/tag/', '/search'], disallow: ['/admin', '/login', '/register'] }
    ],
    sitemap: `${env.siteUrl}/sitemap.xml`
  };
}
