# CrowdFunding Platform

## Prerequisites
- **Java 17** or higher
- **Maven** (Apache Maven 3.6+)
- **Node.js** and **npm**
- **MySQL Database**

## 1. Database Setup
1. Ensure your MySQL server is running.
2. Create a database named `crowdfunding_db` (or let the application create it if `createDatabaseIfNotExist=true` works for your setup).
3. Update the database credentials in `backend/src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=YOUR_USERNAME (default: root)
   spring.datasource.password=YOUR_PASSWORD (default: root)
   ```

## 2. Backend Setup (Spring Boot)
1. Open a terminal in the `crowdfunding-platform` directory.
2. Navigate to the backend folder:
   ```bash
   cd backend
   ```
3. Run the application using Maven:
   ```bash
   mvn spring-boot:run
   ```
   *Note: The backend will start on http://localhost:8080*

## 3. Frontend Setup (React)
1. Open a new terminal.
2. Navigate to the frontend folder:
   ```bash
   cd frontend
   ```
3. Install additional dependencies (if not already done):
   ```bash
   npm install axios react-router-dom
   ```
4. Start the React development server:
   ```bash
   npm start
   ```
   *Note: The frontend will start on http://localhost:3000*

## Application Functionality
- **View Projects**: See all crowdfunding projects.
- **Create Project**: Start a new funding campaign.
- **Project Details**: View details and investment progress.
- **Invest**: Back a project by making an investment.
