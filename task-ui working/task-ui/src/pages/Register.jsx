import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import api from "../api/api";
import "../styles/Register.css";

export default function Register() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [info, setInfo] = useState("");
  const [error, setError] = useState("");

  const handleRegister = async () => {
    setInfo("");
    setError("");

    if (!email || !password) {
      setInfo("Email and password are required");
      return;
    }

    if (!email.includes("@")) {
      setInfo("Enter a valid email address");
      return;
    }

    if (password.length < 6) {
      setInfo("Password must be at least 6 characters");
      return;
    }

    try {
      await api.post("/auth/register", { email, password });
      navigate("/login");
    } catch {
      setError("Registration failed. User may already exist.");
    }
  };

  return (
    <div className="register-page">
      <div className="register-card">
        <h2>Create your account</h2>

        {info && <p className="info-msg">{info}</p>}
        {error && <p className="error-msg">{error}</p>}

        <input
          type="email"
          placeholder="Email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button onClick={handleRegister}>Register</button>

        <p className="login-link">
          Already have an account?{" "}
          <Link to="/login">Login</Link>
        </p>
      </div>
    </div>
  );
}