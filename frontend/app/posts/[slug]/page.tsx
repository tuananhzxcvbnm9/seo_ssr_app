import { notFound } from 'next/navigation';
import Image from 'next/image';
import { fetchPostBySlug } from '@/services/post-service';
import { JsonLd } from '@/components/json-ld';
import { env } from '@/lib/env';
import type { Metadata } from 'next';

export async function generateMetadata({ params }: { params: { slug: string } }): Promise<Metadata> {
  try {
    const post = await fetchPostBySlug(params.slug);
    const canonical = post.seo.canonicalUrl || `${env.siteUrl}/posts/${params.slug}`;
    return {
      title: post.seo.seoTitle || post.title,
      description: post.seo.seoDescription || post.excerpt,
      keywords: post.seo.seoKeywords,
      alternates: { canonical },
      robots: post.seo.robotsDirective || 'index,follow',
      openGraph: {
        type: 'article',
        url: canonical,
        title: post.seo.seoTitle || post.title,
        description: post.seo.seoDescription || post.excerpt,
        images: post.seo.ogImage ? [post.seo.ogImage] : undefined
      },
      twitter: {
        card: 'summary_large_image',
        title: post.seo.seoTitle || post.title,
        description: post.seo.seoDescription || post.excerpt
      }
    };
  } catch {
    return { title: 'Post not found', robots: 'noindex,nofollow' };
  }
}

export const revalidate = 300;

export default async function PostDetailPage({ params }: { params: { slug: string } }) {
  let post;
  try {
    post = await fetchPostBySlug(params.slug);
  } catch {
    notFound();
  }

  const jsonLd = {
    '@context': 'https://schema.org',
    '@type': 'Article',
    headline: post.title,
    description: post.excerpt,
    author: { '@type': 'Person', name: post.author },
    datePublished: post.createdAt,
    dateModified: post.updatedAt,
    image: post.seo.ogImage || post.thumbnail,
    mainEntityOfPage: `${env.siteUrl}/posts/${post.slug}`
  };

  return (
    <article className="max-w-3xl mx-auto space-y-4">
      <JsonLd data={jsonLd} />
      <h1 className="text-4xl font-bold">{post.title}</h1>
      {post.thumbnail && <Image src={post.thumbnail} alt={post.thumbnailAlt || post.title} width={1200} height={630} className="rounded-lg" />}
      <div dangerouslySetInnerHTML={{ __html: post.content }} className="prose max-w-none" />
    </article>
  );
}
