import { BrowserRouter, Routes, Route } from "react-router-dom";

import Login from "./pages/Login";
import Register from "./pages/Register";
import Projects from "./pages/Projects";
import Kanban from "./pages/Kanban";
import Analytics from "./pages/Analytics";
import bgImage from "./assets/itms-background.png"


export default function App() {
  return (
    <BrowserRouter>
      <Routes>

       
        <Route path="/" element={<Login />} />
        <Route path="/login" element={<Login />} />

       
        <Route path="/register" element={<Register />} />

       
        <Route path="/projects" element={<Projects />} />
        <Route path="/kanban/:projectId" element={<Kanban />} />
        <Route path="/analytics/:projectId" element={<Analytics />} />

      </Routes>
    </BrowserRouter>
  );
}