import type { Metadata } from 'next';

export const metadata: Metadata = { title: 'Login', robots: 'noindex,nofollow' };

export default function LoginPage() {
  return <div className="max-w-md mx-auto bg-white p-6 border rounded">Login form (CSR implementation for JWT token).</div>;
}
