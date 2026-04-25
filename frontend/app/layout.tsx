import type { Metadata } from 'next';
import './globals.css';
import { Navbar } from '@/components/navbar';
import { Footer } from '@/components/footer';
import { env } from '@/lib/env';

export const metadata: Metadata = {
  metadataBase: new URL(env.siteUrl),
  title: { default: 'SEO SSR News Platform', template: '%s | SEO SSR News' },
  description: 'Production-ready fullstack demo with SEO + SSR using Next.js and Spring Boot.',
  openGraph: {
    type: 'website',
    title: 'SEO SSR News Platform',
    description: 'SEO-friendly blog platform demo',
    url: env.siteUrl
  },
  twitter: { card: 'summary_large_image' }
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en">
      <body>
        <Navbar />
        <main className="container-app py-8">{children}</main>
        <Footer />
      </body>
    </html>
  );
}
