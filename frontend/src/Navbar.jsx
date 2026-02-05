function Navbar({ onLogout }) {
  return (
    <div className="navbar">
      <h2>HCL Hackathon System</h2>
      <button onClick={onLogout}>Logout</button>
    </div>
  );
}

export default Navbar;
