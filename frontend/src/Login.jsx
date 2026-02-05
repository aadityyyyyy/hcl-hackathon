import { useState } from "react";
import { loginApi } from "./api";

function Login({ onLoginSuccess }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();

    const token = await loginApi({ email, password });

    // 🔥 BACKEND RETURNS TOKEN NOW
    if (token && token.startsWith("ey")) {
      // store token
      localStorage.setItem("token", token);

      // notify App that login succeeded
      onLoginSuccess();
    } else {
      alert(token); // error message
    }
  };

  return (
    <div className="container">
      <h2>My First React Login Page</h2>

      <form onSubmit={handleSubmit}>
        <div>
          <input
            placeholder="Email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
        </div>

        <div>
          <input
            type="password"
            placeholder="Password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
        </div>

        <button type="submit">Login</button>
      </form>
    </div>
  );
}

export default Login;
