package com.crowdfunding.service.impl;

import com.crowdfunding.dto.InvestmentDTO;
import com.crowdfunding.entity.Investment;
import com.crowdfunding.entity.Project;
import com.crowdfunding.exception.ResourceNotFoundException;
import com.crowdfunding.repo.InvestmentRepository;
import com.crowdfunding.repo.ProjectRepository;
import com.crowdfunding.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InvestmentServiceImpl implements InvestmentService {

    @Autowired
    private InvestmentRepository investmentRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Override
    public InvestmentDTO makeInvestment(InvestmentDTO investmentDTO) {
        Investment investment = convertToEntity(investmentDTO);
        
        // Ensure project exists
        Project project = projectRepository.findById(investmentDTO.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with id: " + investmentDTO.getProjectId()));
        investment.setProject(project);

        // Update project amount raised
        if (project.getAmountRaised() == null) project.setAmountRaised(0.0);
        project.setAmountRaised(project.getAmountRaised() + investment.getAmount());
        projectRepository.save(project);

        Investment savedInvestment = investmentRepository.save(investment);
        return convertToDto(savedInvestment);
    }

    @Override
    public InvestmentDTO updateInvestment(Long investmentId, InvestmentDTO investmentDTO) {
        Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Investment not found with id: " + investmentId));
        
        // Adjust project amount if amount changes
        Project project = investment.getProject();
        double oldAmount = investment.getAmount();
        double newAmount = investmentDTO.getAmount();
        if (oldAmount != newAmount) {
             project.setAmountRaised(project.getAmountRaised() - oldAmount + newAmount);
             projectRepository.save(project);
        }

        investment.setAmount(newAmount);
        // We typically don't update investor name or project in this method per requirements, but we could.
        // investment.setInvestorName(investmentDTO.getInvestorName());
        
        Investment updatedInvestment = investmentRepository.save(investment);
        return convertToDto(updatedInvestment);
    }

    @Override
    public void deleteInvestment(Long investmentId) {
         Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Investment not found with id: " + investmentId));
         
         // Revert project amount
         Project project = investment.getProject();
         project.setAmountRaised(project.getAmountRaised() - investment.getAmount());
         projectRepository.save(project);

         investmentRepository.deleteById(investmentId);
    }

    @Override
    public InvestmentDTO getInvestmentById(Long investmentId) {
        Investment investment = investmentRepository.findById(investmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Investment not found with id: " + investmentId));
        return convertToDto(investment);
    }

    @Override
    public List<InvestmentDTO> getInvestmentsByProjectId(Long projectId) {
        return investmentRepository.findByProjectId(projectId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InvestmentDTO> getInvestmentsByInvestorName(String investorName) {
         return investmentRepository.findByInvestorName(investorName).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private Investment convertToEntity(InvestmentDTO dto) {
        Investment investment = new Investment();
        investment.setId(dto.getId());
        investment.setAmount(dto.getAmount());
        investment.setInvestorName(dto.getInvestorName());
        return investment;
    }

    private InvestmentDTO convertToDto(Investment entity) {
        InvestmentDTO dto = new InvestmentDTO();
        dto.setId(entity.getId());
        dto.setAmount(entity.getAmount());
        dto.setInvestorName(entity.getInvestorName());
        if (entity.getProject() != null) {
            dto.setProjectId(entity.getProject().getId());
        }
        return dto;
    }
}
