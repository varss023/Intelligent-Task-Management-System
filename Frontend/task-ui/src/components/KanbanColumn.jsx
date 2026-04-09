import api from "../api/api";
import TaskCard from "./TaskCard";
 
export default function KanbanColumn({ title, status, tasks, refresh }) {
 
  const allowDrop = (e) => {
    e.preventDefault();
  };
 
  const onDrop = async (e) => {
    e.preventDefault();
    const taskId = e.dataTransfer.getData("taskId");
 
    await api.put(`/tasks/${taskId}/status`, null, {
      params: { status }
    });
 
    refresh();
  };
 
  return (
    <div
      className="kanban-column"
      onDragOver={allowDrop}
      onDrop={onDrop}
      style={{
        flex: 1,
        background: "rgba(255, 255, 255, 0.25)", 
        backdropFilter: "blur(8px)",             
        padding: "10px",
        borderRadius: "6px",
        minHeight: "300px"
      }}
    >
      <h3 style={{ textAlign: "center" }}>{title}</h3>
 
      {tasks.map(task => (
        <TaskCard key={task.id} task={task} />
      ))}
    </div>
  );
}