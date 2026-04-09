import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import api from "../api/api";
import "../styles/Login.css";

export default function Login() {
  const navigate = useNavigate();

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [info, setInfo] = useState("");
  const [error, setError] = useState("");

  const handleLogin = async () => {
    setInfo("");
    setError("");

    if (!email || !password) {
      setInfo("Email and password are required");
      return;
    }

    try {
      await api.post("/auth/login", { email, password });
      navigate("/projects");
    } catch {
      setError("Invalid email or password");
    }
  };

  return (
    <div className="login-page">
      <div className="login-card">
        <h2>Login to TaskManager</h2>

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

        <button onClick={handleLogin}>Login</button>

        <p className="register-link">
          Not registered?{" "}
          <Link to="/register">Create an account</Link>
        </p>
      </div>
    </div>
  );
}
