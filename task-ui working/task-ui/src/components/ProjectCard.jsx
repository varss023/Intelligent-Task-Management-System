function ProjectCard({ project, onClick }) {
  return (
    <div
      className="project-card"
      onClick={onClick}
      style={{
        background: "rgba(255, 255, 255, 0.25)",
        backdropFilter: "blur(8px)",            
        WebkitBackdropFilter: "blur(8px)",

        padding: "15px",
        borderRadius: "6px",
        boxShadow: "0 4px 10px rgba(0,0,0,0.15)",
        cursor: "pointer",
        border: "1px solid rgba(255,255,255,0.3)"
      }}
    >
      <h4>{project.name}</h4>
      <p>{project.description}</p>
    </div>
  );
}

export default ProjectCard;