import React, { useState } from 'react';
import { createProject } from '../services/api';
import { useNavigate } from 'react-router-dom';

const ProjectForm = () => {
    const [project, setProject] = useState({
        name: '',
        description: '',
        goalAmount: '',
        amountRaised: 0.0
    });
    const navigate = useNavigate();

    const handleChange = (e) => {
        setProject({ ...project, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            await createProject(project);
            navigate('/');
        } catch (error) {
            console.error("Error creating project", error);
        }
    };

    return (
        <div className="container">
            <h2>Create New Project</h2>
            <form onSubmit={handleSubmit} className="form">
                <div className="form-group">
                    <label>Project Name:</label>
                    <input type="text" name="name" value={project.name} onChange={handleChange} required />
                </div>
                <div className="form-group">
                    <label>Description:</label>
                    <textarea name="description" value={project.description} onChange={handleChange} required />
                </div>
                <div className="form-group">
                    <label>Goal Amount:</label>
                    <input type="number" name="goalAmount" value={project.goalAmount} onChange={handleChange} required />
                </div>
                <button type="submit" className="btn btn-primary">Create</button>
            </form>
        </div>
    );
};

export default ProjectForm;
