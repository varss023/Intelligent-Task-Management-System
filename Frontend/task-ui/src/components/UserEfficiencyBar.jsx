import "../styles/progress.css";

export default function UserEfficiencyBar({ percentage }) {
  let barClass = "progress-bar-low";

  if (percentage >= 70) barClass = "progress-bar-high";
  else if (percentage >= 40) barClass = "progress-bar-medium";

  return (
    <div className="efficiency-container">
      <div className="progress-track">
        <div
          className={`progress-fill ${barClass}`}
          style={{ width: `${percentage}%` }}
        >
          {percentage}%
        </div>
      </div>

      <p className="progress-note">
        User efficiency based on completed tasks
      </p>
    </div>
  );
}