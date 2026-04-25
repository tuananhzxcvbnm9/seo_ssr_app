import { apiGet } from '@/lib/api';
import { PostDetail, PostSummary } from '@/types';

export async function fetchPosts(query = '') {
  return apiGet<{ content: PostSummary[]; totalPages: number }>(`/posts${query ? `?${query}` : ''}`);
}

export async function fetchPostBySlug(slug: string) {
  return apiGet<PostDetail>(`/posts/${slug}`);
}
