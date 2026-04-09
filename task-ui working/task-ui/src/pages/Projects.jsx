import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/api";

import Navbar from "../components/Navbar";
import ProjectCard from "../components/ProjectCard";

import "../styles/Projects.css";
import "../styles/Auth.css";

export default function Projects() {
  const navigate = useNavigate();

  const [projects, setProjects] = useState([]);
  const [projectName, setProjectName] = useState("");
  const [loading, setLoading] = useState(true);

 
  const [info, setInfo] = useState("");      
  const [success, setSuccess] = useState(""); 
  const [error, setError] = useState("");     

  const loadProjects = async () => {
    try {
      const res = await api.get("/projects");
      setProjects(res.data || []);
      setLoading(false);
    } catch (err) {
      if (err.response?.status === 401) {
        navigate("/login");
      } else {
        setLoading(false);
      }
    }
  };

  useEffect(() => {
    loadProjects();
  }, []);

  
  const createProject = async () => {
    setInfo("");
    setError("");
    setSuccess("");

    if (!projectName.trim()) {
      setInfo("Project name is required");
      return;
    }

    if (projectName.trim().length < 3) {
      setInfo("Project name must be at least 3 characters");
      return;
    }

    try {
      await api.post("/projects", {
        name: projectName.trim(),
        description: "User project"
      });

      setProjectName("");
      setSuccess(" Project created successfully");
      loadProjects();
    } catch {
      setError("Failed to create project");
    }
  };

  if (loading) {
    return (
      <>
        <Navbar />
        <p style={{ padding: "20px" }}>Loading projects...</p>
      </>
    );
  }

  return (
    <>
      <Navbar />

      <div className="projects-page">
        <div className="projects-header">
          <h2>Your Projects</h2>

          <div>
            <input
              placeholder="Project name"
              value={projectName}
              onChange={(e) => setProjectName(e.target.value)}
            />
            <button onClick={createProject}>Create Project</button>
          </div>
        </div>

      
        {info && <p className="auth-info">{info}</p>}
        {success && <p className="auth-success">{success}</p>}
        {error && <p className="auth-error">{error}</p>}

        <div className="project-list">
          {projects.length === 0 && (
            <p>No projects yet. Create one above </p>
          )}

          {projects.map(project => (
            <ProjectCard
              key={project.id}
              project={project}
              onClick={() => navigate(`/kanban/${project.id}`)}
            />
          ))}
        </div>
      </div>
    </>
  );
}