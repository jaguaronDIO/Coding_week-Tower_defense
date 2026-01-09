import { json } from '@sveltejs/kit';
import { PUBLIC_API_URL } from '$env/static/public';

export const POST = async ({ request }) => {
  const { username, password } = await request.json();

  const response = await fetch(`${PUBLIC_API_URL}/api/login`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });

  if (!response.ok) {
    return new Response(
      JSON.stringify({ message: 'Identifiants incorrects' }),
      { status: 401 }
    );
  }

  const data = await response.json();
  return json(data);
};