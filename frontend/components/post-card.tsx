import Image from 'next/image';
import Link from 'next/link';
import { PostSummary } from '@/types';

export function PostCard({ post }: { post: PostSummary }) {
  return (
    <article className="bg-white rounded-lg border overflow-hidden">
      {post.thumbnail && (
        <Image src={post.thumbnail} alt={post.thumbnailAlt || post.title} width={800} height={450} className="w-full h-48 object-cover" />
      )}
      <div className="p-4">
        <Link href={`/posts/${post.slug}`} className="text-xl font-semibold hover:underline">{post.title}</Link>
        <p className="text-slate-600 mt-2 line-clamp-2">{post.excerpt}</p>
      </div>
    </article>
  );
}
