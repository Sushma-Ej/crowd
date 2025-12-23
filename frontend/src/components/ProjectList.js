import React, { useEffect, useState } from 'react';
import { getProjects, deleteProject, updateProject } from '../services/api';
import { Link } from 'react-router-dom';

const ProjectList = () => {
    const [projects, setProjects] = useState([]);

    useEffect(() => {
        loadProjects();
    }, []);

    const loadProjects = async () => {
        try {
            const response = await getProjects();
            setProjects(response.data);
        } catch (error) {
            console.error("Error loading projects", error);
        }
    };

    const handleDelete = async (id) => {
        if (window.confirm("Are you sure you want to delete this project?")) {
            try {
                await deleteProject(id);
                loadProjects(); // Refresh list
            } catch (error) {
                console.error("Error deleting project", error);
            }
        }
    };

    const handleEdit = async (project) => {
        const newDescription = window.prompt("Enter new description:", project.description);
        if (newDescription && newDescription !== project.description) {
            try {
                await updateProject(project.id, { ...project, description: newDescription });
                loadProjects();
            } catch (error) {
                console.error("Error updating project", error);
            }
        }
    };

    return (
        <div className="container">
            <h2>Active Projects</h2>
            <Link to="/create" className="btn btn-primary mb-3">Create New Project</Link>
            <div className="project-grid">
                {projects.map(project => (
                    <div key={project.id} className="card">
                        <h3>{project.name}</h3>
                        <p>{project.description}</p>
                        <p><strong>Goal:</strong> ${project.goalAmount}</p>
                        <p><strong>Raised:</strong> ${project.amountRaised}</p>
                        <div className="actions">
                            <Link to={`/projects/${project.id}`} className="btn btn-secondary">View Details</Link>
                            <button onClick={() => handleEdit(project)} className="btn btn-warning" style={{ marginLeft: '10px' }}>Edit Info</button>
                            <button onClick={() => handleDelete(project.id)} className="btn btn-danger" style={{ marginLeft: '10px' }}>Delete</button>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
};

export default ProjectList;
