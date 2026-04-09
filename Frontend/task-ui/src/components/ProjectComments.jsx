import { useState } from "react";
import api from "../api/api";
 
function ProjectComments({ projectId, comments, refresh }) {
  const [message, setMessage] = useState("");
 
  const addComment = async () => {
    if (!message.trim()) {
      alert("Comment cannot be empty");
      return;
    }
 
    try {
      await api.post(`/project-comments/${projectId}`, {
        message
      });
      setMessage("");
      refresh();
    } catch (err) {
      alert("Failed to add comment");
    }
  };
 
  return (
    <div
      className="comments-section"
      style={{
         background: "rgba(255, 255, 255, 0.25)", 
        backdropFilter: "blur(8px)",             
        WebkitBackdropFilter: "blur(8px)",
        padding: "15px",
        borderRadius: "6px",
        marginTop: "20px"
      }}
    >
      <h3>Comments</h3>
 
      {comments.length === 0 && (
        <p>No comments yet.</p>
      )}
 
      {comments.map(comment => (
        <div
          key={comment.id}
          className="comment"
          style={{
            padding: "6px 0",
            borderBottom: "1px solid #2f5871ff"
          }}
        >
          {comment.message}
        </div>
      ))}
 
      <input
        placeholder="Add comment"
        value={message}
        onChange={e => setMessage(e.target.value)}
        style={{
          width: "100%",
          padding: "8px",
          marginTop: "10px"
        }}
      />
 
      <button onClick={addComment} style={{ marginTop: "8px" }}>
        Add Comment
      </button>
    </div>
  );
}
 
export default ProjectComments;