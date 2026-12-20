import { useState } from "react";
import "../App.css";
import { useNavigate } from "react-router-dom";
import API_URL from "../api";

function Login() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState("");

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const response = await fetch(
        `${API_URL}/employee/login`,
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            email: email,
            password: password
          })
        }
      );

      const data = await response.text();

      if (response.ok) {
  setMessage("Login successful!");
  console.log("Logged in user:", data);

  navigate("/vehicles");
}
       else {
        setMessage(data || "Login failed");
      }

    } catch (error) {
      console.error(error);
      setMessage(
        "Cannot connect to backend. Make sure Spring Boot is running."
      );
    }
  };

  return (
    <div className="login-page">

      <div className="login-card">

        <div className="login-logo">
          🚗 AutoX
        </div>

        <h2>Welcome Back</h2>

        <p className="login-subtitle">
          Login to manage your vehicle services
        </p>

        <form onSubmit={handleLogin}>

          <label>Email</label>

          <input
            type="email"
            placeholder="Enter your email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />

          <label>Password</label>

          <input
            type="password"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />

          <button
            type="submit"
            className="primary-btn login-submit"
          >
            Login
          </button>

        </form>

        {message && (
          <p className="register-text">
            {message}
          </p>
        )}

        <p className="register-text">
          Don't have an account?

          <a href="/register" className="link-btn">
            Register
          </a>
        </p>

      </div>

    </div>
  );
}

export default Login;