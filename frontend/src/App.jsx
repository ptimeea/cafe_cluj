import { useEffect, useState } from "react";
import CafeMap from "./CafeMap";

function App() {
    const [cafes, setCafes] = useState([]);
    const [wifi, setWifi] = useState(false);
    const [sockets, setSockets] = useState(false);

    useEffect(() => {
        const params = new URLSearchParams();
        if (wifi) params.set("wifi", "true");
        if (sockets) params.set("sockets", "true");

        fetch(`/api/cafes?${params}`)
            .then((response) => response.json())
            .then((data) => setCafes(data));
    }, [wifi, sockets]);

    return (
        <main>
            <h1>Café Cluj</h1>

            <label>
                <input
                    type="checkbox"
                    checked={wifi}
                    onChange={(event) => setWifi(event.target.checked)}
                />
                Wi-Fi
            </label>

            <label>
                <input
                    type="checkbox"
                    checked={sockets}
                    onChange={(event) => setSockets(event.target.checked)}
                />
                Sockets
            </label>

            <p>{cafes.length} cafés found</p>
            <CafeMap cafes={cafes} />
        </main>
    );
}

export default App;