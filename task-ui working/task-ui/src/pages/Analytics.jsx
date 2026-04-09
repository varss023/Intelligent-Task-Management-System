import { useEffect, useState } from "react";
import { useParams, useNavigate } from "react-router-dom";
import api from "../api/api";

import Navbar from "../components/Navbar";
import UserEfficiencyBar from "../components/UserEfficiencyBar";
import "../styles/Analytics.css";
import "../styles/progress.css"; 

export default function Analytics() {
  const { projectId } = useParams();
  const navigate = useNavigate();

  const [analytics, setAnalytics] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const loadAnalytics = async () => {
      try {
        const res = await api.get(`/analytics/${projectId}`);
        setAnalytics(res.data);
      } catch (err) {
        setError("Unable to load analytics");
      } finally {
        setLoading(false);
      }
    };

    loadAnalytics();
  }, [projectId]);

  if (loading) {
    return (
      <>
        <Navbar />
        <p style={{ padding: "20px" }}>Loading analytics...</p>
      </>
    );
  }

  if (error) {
    return (
      <>
        <Navbar />
        <p style={{ padding: "20px", color: "red" }}>{error}</p>
        <button onClick={() => navigate(-1)} style={{ marginLeft: 20 }}>
          Go Back
        </button>
      </>
    );
  }

  return (
    <>
      <Navbar />

      <div className="analytics-page">
        <h2>Project Analytics</h2>

       
        <div className="analytics-box">
          <p><strong>Total Tasks:</strong> {analytics.totalTasks}</p>
          <p><strong>Completed Tasks:</strong> {analytics.completedTasks}</p>
          <p><strong>Overdue Tasks:</strong> {analytics.overdueTasks}</p>
          <p><strong>Progress:</strong> {analytics.progressPercentage}%</p>
        </div>

        
        <div className="analytics-box">
          <h3>User Efficiency</h3>

          <UserEfficiencyBar percentage={analytics.progressPercentage} />
        </div>

        <button onClick={() => navigate(`/kanban/${projectId}`)}>
          Back to Kanban
        </button>
      </div>
    </>
  );
}