import { MapContainer, Marker, Popup, TileLayer } from "react-leaflet";
import L from "leaflet";
import "leaflet/dist/leaflet.css";

const CLUJ_CENTER = [46.7694, 23.5899];

const cupIcon = L.divIcon({
    html: '<span style="font-size: 28px">☕</span>',
    className: "cafe-pin",
    iconSize: [32, 32],
});

function CafeMap({ cafes }) {
    return (
        <MapContainer center={CLUJ_CENTER} zoom={13} style={{ height: "500px" }}>
            <TileLayer
                attribution='&copy; <a href="https://www.openstreetmap.org/copyright">OpenStreetMap</a> contributors'
                url="https://tile.openstreetmap.org/{z}/{x}/{y}.png"
            />
            {cafes.map((cafe) => (
                <Marker key={cafe.id} position={[cafe.latitude, cafe.longitude]} icon={cupIcon}>
                    <Popup>
                        <strong>{cafe.name}</strong>
                        <br />
                        Latte: {cafe.lattePrice} lei
                        <br />
                        Quietness: {cafe.quietness}/5
                    </Popup>
                </Marker>
            ))}
        </MapContainer>
    );
}

export default CafeMap;