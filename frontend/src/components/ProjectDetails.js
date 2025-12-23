import React, { useEffect, useState } from 'react';
import { getProject, makeInvestment } from '../services/api';
import { useParams } from 'react-router-dom';

const ProjectDetails = () => {
    const { id } = useParams();
    const [project, setProject] = useState(null);
    const [investment, setInvestment] = useState({
        amount: '',
        investorName: '',
        projectId: id
    });

    useEffect(() => {
        loadProject();
    }, [id]);

    const loadProject = async () => {
        try {
            const response = await getProject(id);
            setProject(response.data);
        } catch (error) {
            console.error("Error loading project", error);
        }
    };

    const handleInvestmentChange = (e) => {
        setInvestment({ ...investment, [e.target.name]: e.target.value });
    };

    const handleInvest = async (e) => {
        e.preventDefault();
        try {
            await makeInvestment({ ...investment, projectId: id });
            alert("Investment successful!");
            loadProject(); // Refresh details
            setInvestment({ ...investment, amount: '' }); // Reset amount
        } catch (error) {
            console.error("Investment failed", error);
        }
    };

    if (!project) return <div>Loading...</div>;

    const progress = (project.amountRaised / project.goalAmount) * 100;

    return (
        <div className="container">
            <h2>{project.name}</h2>
            <p>{project.description}</p>

            <div className="stats">
                <p><strong>Goal:</strong> ${project.goalAmount}</p>
                <p><strong>Raised:</strong> ${project.amountRaised}</p>
                <div className="progress-bar-container">
                    <div className="progress-bar" style={{ width: `${Math.min(progress, 100)}%` }}></div>
                </div>
            </div>

            <div className="investment-section">
                <h3>Back this Project</h3>
                <form onSubmit={handleInvest}>
                    <div className="form-group">
                        <label>Your Name:</label>
                        <input type="text" name="investorName" value={investment.investorName} onChange={handleInvestmentChange} required />
                    </div>
                    <div className="form-group">
                        <label>Amount:</label>
                        <input type="number" name="amount" value={investment.amount} onChange={handleInvestmentChange} required />
                    </div>
                    <button type="submit" className="btn btn-success">Invest</button>
                </form>
            </div>
        </div>
    );
};

export default ProjectDetails;
