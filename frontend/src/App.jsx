import { useEffect, useState } from "react";

function App() {
  const [cafes, setCafes] = useState([]);

  useEffect(() => {
    fetch("/api/cafes")
        .then((response) => response.json())
        .then((data) => setCafes(data));
  }, []);

  return (
      <main>
        <h1>Café Cluj</h1>
        <p>{cafes.length} cafés found</p>
        <ul>
          {cafes.map((cafe) => (
              <li key={cafe.id}>
                {cafe.name}: latte {cafe.lattePrice} lei,
                quietness {cafe.quietness}/5
                {cafe.hasWifi ? ", Wi-Fi" : ", no Wi-Fi"}
                {cafe.hasSockets ? ", sockets" : ", no sockets"}
              </li>
          ))}
        </ul>
      </main>
  );
}

export default App;