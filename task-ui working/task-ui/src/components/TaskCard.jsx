export default function TaskCard({ task }) {
 
  const onDragStart = (e) => {
    e.dataTransfer.setData("taskId", task.id);
  };
 
  return (
    <div
      draggable
      onDragStart={onDragStart}
      className="task-card"
      style={{
        background: "white",
        padding: "10px",
        marginBottom: "8px",
        borderRadius: "4px",
        boxShadow: "0 2px 6px rgba(46, 45, 45, 0.94)",
        cursor: "grab"
      }}
    >
      <strong>{task.title}</strong>
      <div>Status: {task.status}</div>
      {task.dueDate && <div>Due: {task.dueDate}</div>}
    </div>
  );
}