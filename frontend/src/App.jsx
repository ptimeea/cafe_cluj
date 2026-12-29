import { useEffect, useState } from "react";
import CafeMap from "./CafeMap";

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
          <CafeMap cafes={cafes} />
      </main>
  );
}

export default App;