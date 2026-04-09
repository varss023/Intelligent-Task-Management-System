import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import api from "../api/api";

import Navbar from "../components/Navbar";
import KanbanColumn from "../components/KanbanColumn";
import ProjectComments from "../components/ProjectComments";

import "../styles/Kanban.css";
import "../styles/Auth.css";

export default function Kanban() {
  const { projectId } = useParams();
  const navigate = useNavigate();

  const [tasks, setTasks] = useState([]);
  const [comments, setComments] = useState([]);
  const [loading, setLoading] = useState(true);

  
  const [title, setTitle] = useState("");
  const [dueDate, setDueDate] = useState("");

 
  const [info, setInfo] = useState("");      
  const [success, setSuccess] = useState(""); 
  const [error, setError] = useState("");     

  const loadData = async () => {
    try {
      const [taskRes, commentRes] = await Promise.all([
        api.get(`/tasks/${projectId}`),
        api.get(`/project-comments/${projectId}`)
      ]);

      setTasks(taskRes.data || []);
      setComments(commentRes.data || []);
      setLoading(false);
    } catch {
      navigate("/login");
    }
  };

  useEffect(() => {
    loadData();
  }, [projectId]);


  const createTask = async () => {
    setInfo("");
    setError("");
    setSuccess("");

    if (!title.trim()) {
      setInfo("Task title is required");
      return;
    }

    if (title.trim().length < 3) {
      setInfo("Task title must be at least 3 characters");
      return;
    }

    if (!dueDate) {
      setInfo("Due date is required");
      return;
    }

    const today = new Date().toISOString().split("T")[0];
    if (dueDate < today) {
      setInfo("Due date cannot be in the past");
      return;
    }

    try {
      await api.post(`/tasks/${projectId}`, {
        title: title.trim(),
        status: "TODO",
        dueDate
      });

      setTitle("");
      setDueDate("");
      setSuccess(" Task created successfully");

      loadData();
    } catch {
      setError("Failed to create task");
    }
  };

  if (loading) {
    return (
      <>
        <Navbar />
        <p style={{ padding: "20px" }}>Loading Kanban board...</p>
      </>
    );
  }

  return (
    <>
      <Navbar />

      <div style={{ padding: "20px" }}>
        <h2>Kanban Board</h2>

        <button
          style={{ marginBottom: "15px" }}
          onClick={() => navigate(`/analytics/${projectId}`)}
        >
          View Analytics
        </button>

      
        {info && <p className="auth-info">{info}</p>}
        {success && <p className="auth-success">{success}</p>}
        {error && <p className="auth-error">{error}</p>}

        <div style={{ marginBottom: "20px" }}>
          <input
            placeholder="Task title"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
          />

          <input
            type="date"
            value={dueDate}
            onChange={(e) => setDueDate(e.target.value)}
          />

          <button onClick={createTask}>Add Task</button>
        </div>

        <div className="kanban-container">
          <KanbanColumn
            title="TODO"
            status="TODO"
            tasks={tasks.filter(t => t.status === "TODO")}
            refresh={loadData}
          />

          <KanbanColumn
            title="IN PROGRESS"
            status="IN_PROGRESS"
            tasks={tasks.filter(t => t.status === "IN_PROGRESS")}
            refresh={loadData}
          />

          <KanbanColumn
            title="DONE"
            status="DONE"
            tasks={tasks.filter(t => t.status === "DONE")}
            refresh={loadData}
          />
        </div>

        <ProjectComments
          projectId={projectId}
          comments={comments}
          refresh={loadData}
        />
      </div>
    </>
  );
}