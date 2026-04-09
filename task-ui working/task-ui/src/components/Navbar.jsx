import { useNavigate } from "react-router-dom";
import api from "../api/api";
import "../styles/App.css";

export default function Navbar() {
  const navigate = useNavigate();

  const logout = async () => {
    try {
      await api.post("/auth/logout");
      navigate("/login");
    } catch {
      
    }
  };

  return (
    <div className="navbar">
     
      <div className="nav-left">
        <span
          className="logo"
          onClick={() => navigate("/projects")}
        >
          TaskManager
        </span>
      </div>

      <div className="nav-right">
        <button onClick={() => navigate("/projects")}>
          Projects
        </button>

        

        <button
          className="logout-btn"
          onClick={logout}
        >
          Logout
        </button>
      </div>
    </div>
  );
}