import { useState, useEffect } from "react";
import Login from "./Login";
import Register from "./Register";
import Dashboard from "./Dashboard";
import Navbar from "./Navbar";

function App() {
  const [page, setPage] = useState("login");
  const [isLoggedIn, setIsLoggedIn] = useState(false);

  // 🔥 CHECK TOKEN ON PAGE LOAD
  useEffect(() => {
    const token = localStorage.getItem("token");
    if (token) {
      setIsLoggedIn(true);
    }
  }, []);

  const handleLogout = () => {
    localStorage.removeItem("token");
    setIsLoggedIn(false);
    setPage("login");
  };

  if (isLoggedIn) {
    return (
      <div>
        <Navbar onLogout={handleLogout} />
        <Dashboard />
      </div>
    );
  }

  return (
    <div>
      <div style={{ textAlign: "center", marginTop: "20px" }}>
        <button onClick={() => setPage("login")}>Login</button>
        <button
          onClick={() => setPage("register")}
          style={{ marginLeft: "10px" }}
        >
          Register
        </button>
      </div>

      {page === "login" && (
        <Login onLoginSuccess={() => setIsLoggedIn(true)} />
      )}
      {page === "register" && <Register />}
    </div>
  );
}

export default App;
