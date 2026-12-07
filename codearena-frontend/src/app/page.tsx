import Image from "next/image";

interface problemes
{
    id:number,
    title:string,
    description:string,

}

async function getProblemes(): Promise<problemes[]> {
  const res = await fetch('http://localhost:8080/api/problemes', {
    cache: 'no-store', // Use 'force-cache' or { next: { revalidate: 60 } } for caching
  });

  if (!res.ok) {
    throw new Error(`Failed to fetch users: ${res.status}`);
  }

  return res.json();
}

export default async function Home() {
  const problemes = await getProblemes();
  return (
     <main>
      <h1>Problemes</h1>
      <ul>
        {problemes.map((problemes) => (
          <li key={problemes.id}>
            {problemes.title} ({problemes.description})
          </li>
        ))}
      </ul>
    </main>
  );
}
