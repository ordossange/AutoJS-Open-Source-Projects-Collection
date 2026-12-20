import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "../App.css";
import API_URL from "../api";

function AddVehicle() {
  const navigate = useNavigate();

  const [vehicle, setVehicle] = useState({
    brand: "",
    model: "",
    variant: "",
    registrationNumber: "",
    fuelType: "Petrol",
    transmission: "Manual",
    color: "",
    manufacturingYear: "",
    odometer: ""
  });

  const [message, setMessage] = useState("");

  const handleChange = (e) => {
    setVehicle({
      ...vehicle,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setMessage("");

    try {
      const response = await fetch(
        `${API_URL}/api/vehicles`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            ...vehicle,
            manufacturingYear: Number(vehicle.manufacturingYear),
            odometer: Number(vehicle.odometer)
          })
        }
      );

      if (!response.ok) {
        throw new Error("Unable to save vehicle");
      }

      setMessage("Vehicle added successfully!");

      setVehicle({
        brand: "",
        model: "",
        variant: "",
        registrationNumber: "",
        fuelType: "Petrol",
        transmission: "Manual",
        color: "",
        manufacturingYear: "",
        odometer: ""
      });
    } catch (error) {
      console.error(error);
      setMessage("Failed to add vehicle. Please try again.");
    }
  };

  return (
    <div className="login-page">
      <div className="login-card">
        <div className="login-logo">🚗 AutoX</div>

        <h2>Add Vehicle</h2>

        <p className="login-subtitle">
          Enter your vehicle details
        </p>

        <form onSubmit={handleSubmit}>
          <label>Brand</label>
          <input
            name="brand"
            placeholder="e.g. Hyundai"
            value={vehicle.brand}
            onChange={handleChange}
            required
          />

          <label>Model</label>
          <input
            name="model"
            placeholder="e.g. Creta"
            value={vehicle.model}
            onChange={handleChange}
            required
          />

          <label>Variant</label>
          <input
            name="variant"
            placeholder="e.g. SX"
            value={vehicle.variant}
            onChange={handleChange}
            required
          />

          <label>Registration Number</label>
          <input
            name="registrationNumber"
            placeholder="e.g. TS09AB1234"
            value={vehicle.registrationNumber}
            onChange={handleChange}
            required
          />

          <label>Fuel Type</label>
          <select
            name="fuelType"
            value={vehicle.fuelType}
            onChange={handleChange}
          >
            <option value="Petrol">Petrol</option>
            <option value="Diesel">Diesel</option>
            <option value="Electric">Electric</option>
            <option value="Hybrid">Hybrid</option>
            <option value="CNG">CNG</option>
          </select>

          <label>Transmission</label>
          <select
            name="transmission"
            value={vehicle.transmission}
            onChange={handleChange}
          >
            <option value="Manual">Manual</option>
            <option value="Automatic">Automatic</option>
          </select>

          <label>Color</label>
          <input
            name="color"
            placeholder="e.g. White"
            value={vehicle.color}
            onChange={handleChange}
            required
          />

          <label>Manufacturing Year</label>
          <input
            type="number"
            name="manufacturingYear"
            min="1900"
            max={new Date().getFullYear()}
            value={vehicle.manufacturingYear}
            onChange={handleChange}
            required
          />

          <label>Odometer (km)</label>
          <input
            type="number"
            name="odometer"
            min="0"
            placeholder="e.g. 15000"
            value={vehicle.odometer}
            onChange={handleChange}
            required
          />

          <button
            type="submit"
            className="primary-btn"
          >
            Save Vehicle
          </button>
        </form>

        {message && <p className="register-text">{message}</p>}

        <button
          type="button"
          className="primary-btn"
          onClick={() => navigate("/vehicles")}
        >
          Back to My Vehicles
        </button>
      </div>
    </div>
  );
}

export default AddVehicle;