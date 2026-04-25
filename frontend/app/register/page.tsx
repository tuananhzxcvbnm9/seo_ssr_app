import type { Metadata } from 'next';

export const metadata: Metadata = { title: 'Register', robots: 'noindex,nofollow' };

export default function RegisterPage() {
  return <div className="max-w-md mx-auto bg-white p-6 border rounded">Register form (CSR implementation).</div>;
}
