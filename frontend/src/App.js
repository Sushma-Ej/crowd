import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import ProjectList from './components/ProjectList';
import ProjectForm from './components/ProjectForm';
import ProjectDetails from './components/ProjectDetails';
import './index.css';

function App() {
  return (
    <Router>
      <div className="nav">
        <div className="container">
          <a href="/">CrowdFunding Platform</a>
        </div>
      </div>
      <Routes>
        <Route path="/" element={<ProjectList />} />
        <Route path="/create" element={<ProjectForm />} />
        <Route path="/projects/:id" element={<ProjectDetails />} />
      </Routes>
    </Router>
  );
}

export default App;
