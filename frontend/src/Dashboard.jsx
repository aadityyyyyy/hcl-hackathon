import { useEffect } from "react";

function Dashboard() {
  useEffect(() => {
    const token = localStorage.getItem("token");
    if (!token) {
      alert("Not authorized. Please login again.");
      window.location.reload();
    }
  }, []);

  return (
    <div className="dashboard">
      <div className="sidebar">
        <p>Dashboard</p>
        <p>Users</p>
        <p>Reports</p>
        <p>Settings</p>
      </div>

      <div className="content">
        <h1>Welcome to Dashboard</h1>
        <p>This is your main control panel.</p>
      </div>
    </div>
  );
}

export default Dashboard;
