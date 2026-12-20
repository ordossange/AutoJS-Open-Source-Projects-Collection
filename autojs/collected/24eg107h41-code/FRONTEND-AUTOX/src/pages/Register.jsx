import { useState } from "react";
import "../App.css";
import API_URL from "../api";

function Register() {

  const [name, setName] = useState("");
  const [role, setRole] = useState("USER");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const [message, setMessage] = useState("");

  const handleRegister = async (e) => {

    e.preventDefault();

    try {

      const response = await fetch(
        `${API_URL}/employee/register`,
        {
          method: "POST",

          headers: {
            "Content-Type": "application/json"
          },

          body: JSON.stringify({
            name: name,
            role: role,
            email: email,
            password: password
          })
        }
      );

      const data = await response.text();

      if (response.ok) {

        setMessage("Registration successful!");

        setName("");
        setEmail("");
        setPassword("");

      } else {

        setMessage(data || "Registration failed");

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

        <h2>Create Account</h2>

        <p className="login-subtitle">
          Register to manage your vehicle services
        </p>


        <form onSubmit={handleRegister}>

          {/* Name */}

          <label>Name</label>

          <input
            type="text"
            placeholder="Enter your name"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />


          {/* Role */}

          <label>Role</label>

          <select
            value={role}
            onChange={(e) => setRole(e.target.value)}
            required
          >

            <option value="USER">
              User
            </option>

            <option value="EMPLOYEE">
              Employee
            </option>

            <option value="ADMIN">
              Admin
            </option>

          </select>


          {/* Email */}

          <label>Email</label>

          <input
            type="email"
            placeholder="Enter your email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />


          {/* Password */}

          <label>Password</label>

          <input
            type="password"
            placeholder="Enter your password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
          />


          {/* Register button */}

          <button
            type="submit"
            className="primary-btn login-submit"
          >
            Register
          </button>

        </form>


        {/* Message */}

        {message && (
          <p className="register-text">
            {message}
          </p>
        )}


        <p className="register-text">

          Already have an account?

          <a
            href="/login"
            className="link-btn"
          >
            Login
          </a>

        </p>

      </div>

    </div>
  );
}

export default Register;