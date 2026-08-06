import { Link } from "react-router-dom";

function Home() {
  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h1>Welcome to Amazon Clone</h1>

      <p>Built with React + Spring Boot</p>

      <br />

      <Link to="/products">
        <button>View Products</button>
      </Link>
    </div>
  );
}

export default Home;