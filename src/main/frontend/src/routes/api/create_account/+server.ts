import { json } from '@sveltejs/kit';
import { PUBLIC_API_URL } from '$env/static/public';

export const POST = async ({ request, fetch }) => {
  const { username, password } = await request.json();

  const response = await fetch(`http://localhost:8080/api/create_account`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ username, password })
  });

  console.log('Status:', response.status); // ← Ajouter ceci

  const data = await response.json();

  console.log('Data:', data);
  if (!response.ok) {
    return new Response(
      JSON.stringify({ message: 'Identifiants incorrects' }),
      { status: 430 }
    );
  }

//   const data = await response.json();
  return json(data);
};

