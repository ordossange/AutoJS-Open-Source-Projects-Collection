import "./App.css";
import { Link } from "react-router-dom";

function App() {
  return (
    <div className="app">

      {/* Navigation Bar */}
      <header className="navbar">

        <div className="logo">
          🚗 AutoX
        </div>

        <nav>
          <a href="#home">Home</a>
          <a href="#services">Services</a>
          <a href="#about">About</a>
        </nav>

        <div className="nav-buttons">

          <Link to="/login" className="login-btn">
            Login
          </Link>

          <Link to="/register" className="register-btn">
            Register
          </Link>

        </div>

      </header>


      {/* Home Section */}
      <section className="hero" id="home">

        <div className="hero-content">

          <p className="subtitle">
            VEHICLE SERVICE MANAGEMENT
          </p>

          <h1>
            Your Car.
            <br />
            <span>Our Care.</span>
          </h1>

          <p className="description">
            Manage your vehicle services, book appointments,
            track repairs and keep your complete service history
            in one place.
          </p>

          <Link to="/login" className="primary-btn">
            Book a Service →
          </Link>

        </div>

        <div className="hero-car">
          🚘
        </div>

      </section>


      {/* Services Section */}
      <section className="services" id="services">

        <div className="section-title">

          <p>OUR SERVICES</p>

          <h2>
            Everything Your Vehicle Needs
          </h2>

          <span>
            Simple and reliable vehicle service management.
          </span>

        </div>


        <div className="service-container">

          <div className="service-card">

            <div className="icon">
              🔧
            </div>

            <h3>
              Vehicle Service
            </h3>

            <p>
              Regular maintenance to keep your vehicle
              running smoothly.
            </p>

          </div>


          <div className="service-card">

            <div className="icon">
              🛠️
            </div>

            <h3>
              Vehicle Repair
            </h3>

            <p>
              Manage repair services and track the progress
              of your vehicle.
            </p>

          </div>


          <div className="service-card">

            <div className="icon">
              🔍
            </div>

            <h3>
              Vehicle Inspection
            </h3>

            <p>
              Get detailed information about your vehicle
              condition.
            </p>

          </div>


          <div className="service-card">

            <div className="icon">
              📋
            </div>

            <h3>
              Service History
            </h3>

            <p>
              View and maintain your complete vehicle
              service history.
            </p>

          </div>

        </div>

      </section>


      {/* About Section */}
      <section className="about" id="about">

        <div className="about-content">

          <p className="subtitle">
            ABOUT AUTOX
          </p>

          <h2>
            A Simple Way to
            <span> Manage Your Vehicle</span>
          </h2>

          <p>
            AutoX is a vehicle service management system that
            connects customers, garages and mechanics through
            one platform.
          </p>


          <div className="features">

            <p>✓ Easy service booking</p>

            <p>✓ Track service status</p>

            <p>✓ Manage vehicle information</p>

            <p>✓ Maintain digital service history</p>

          </div>


          <Link to="/login" className="primary-btn">
            Get Started →
          </Link>

        </div>

      </section>


      {/* Footer */}
      <footer>

        <div className="footer-logo">
          🚗 AutoX
        </div>

        <p>
          Vehicle Service Management System
        </p>

        <span>
          © 2026 AutoX. All rights reserved.
        </span>

      </footer>

    </div>
  );
}

export default App;