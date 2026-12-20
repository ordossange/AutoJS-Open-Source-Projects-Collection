import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import "../App.css";
import API_URL from "../api";

function Vehicle() {
  const [vehicles, setVehicles] = useState([]);
  const [error, setError] = useState("");

  const navigate = useNavigate();

  useEffect(() => {
    fetch(`${API_URL}/api/vehicles`)
      .then((response) => {
        if (!response.ok) {
          throw new Error("Unable to load vehicles");
        }
        return response.json();
      })
      .then((data) => setVehicles(data))
      .catch(() => setError("Could not load vehicles. Please try again."));
  }, []);

  return (
    <div className="login-page">
      <div className="login-card">
        <div className="login-logo">🚗 AutoX</div>

        <h2>User Dashboard</h2>

        <p className="login-subtitle">
          Manage your vehicles and services
        </p>

        <button
          className="primary-btn"
          onClick={() => navigate("/")}
        >
          Home
        </button>

        <h3>My Vehicles</h3>

        {error && <p>{error}</p>}

        {!error && vehicles.length === 0 && (
          <p>No vehicles available.</p>
        )}

        {vehicles.map((vehicle) => (
          <div key={vehicle.id} className="vehicle-card">
            <h3>
              {vehicle.brand} {vehicle.model}
            </h3>

            <p>
              <b>Registration:</b> {vehicle.registrationNumber}
            </p>

            <p>
              <b>Fuel:</b> {vehicle.fuelType}
            </p>

            <p>
              <b>Year:</b> {vehicle.manufacturingYear}
            </p>

            <p>
              <b>Odometer:</b> {vehicle.odometer} km
            </p>
          </div>
        ))}

        <button
          className="primary-btn"
          onClick={() => navigate("/login")}
        >
          Logout
        </button>
      </div>
    </div>
  );
}

export default Vehicle;