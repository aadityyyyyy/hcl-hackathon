import { useState } from "react";
import { registerApi } from "./api";

function Register() {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [phone, setPhone] = useState("");

 const handleSubmit = async (e) => {
  e.preventDefault();

  const result = await registerApi({ name, email, password,phone });
  console.log(result);
  alert(JSON.stringify(result));
};


  return (
    <div className="container">

      <h2>Register</h2>

      <form onSubmit={handleSubmit}>
        <div>
          <input
            placeholder="Name"
            value={name}
            onChange={(e) => setName(e.target.value)}
          />
        </div>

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
        <div><input
  type="text"
  placeholder="Phone Number"
  value={phone}
  onChange={(e) => setPhone(e.target.value)}
/>
</div>
        <button type="submit">Register</button>
      </form>
    </div>
  );
}

export default Register;
