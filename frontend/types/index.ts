export type PostSummary = {
  id: number;
  title: string;
  slug: string;
  excerpt: string;
  thumbnail: string;
  thumbnailAlt: string;
  category: string;
  tags: string[];
  author: string;
  viewCount: number;
  createdAt: string;
};

export type PostDetail = PostSummary & {
  content: string;
  categorySlug: string;
  tagSlugs: string[];
  updatedAt: string;
  seo: {
    seoTitle?: string;
    seoDescription?: string;
    seoKeywords?: string;
    canonicalUrl?: string;
    ogImage?: string;
    robotsDirective?: string;
  };
};
