import type { Metadata } from 'next';

export const metadata: Metadata = { title: 'Admin Dashboard', robots: 'noindex,nofollow' };

export default function AdminPage() {
  return (
    <div className="space-y-3">
      <h1 className="text-3xl font-bold">Admin Dashboard</h1>
      <p>Manage posts, categories, tags, comments, users.</p>
    </div>
  );
}
