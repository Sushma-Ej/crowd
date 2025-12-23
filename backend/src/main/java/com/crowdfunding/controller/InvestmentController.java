package com.crowdfunding.controller;

import com.crowdfunding.dto.InvestmentDTO;
import com.crowdfunding.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/investments")
@CrossOrigin(origins = "http://localhost:3000")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @PostMapping
    public ResponseEntity<InvestmentDTO> makeInvestment(@RequestBody InvestmentDTO investmentDTO) {
        return new ResponseEntity<>(investmentService.makeInvestment(investmentDTO), HttpStatus.CREATED);
    }

    @PutMapping("/{investmentId}")
    public ResponseEntity<InvestmentDTO> updateInvestment(@PathVariable Long investmentId, @RequestBody InvestmentDTO investmentDTO) {
        return new ResponseEntity<>(investmentService.updateInvestment(investmentId, investmentDTO), HttpStatus.OK);
    }

    @DeleteMapping("/{investmentId}")
    public ResponseEntity<Void> deleteInvestment(@PathVariable Long investmentId) {
        investmentService.deleteInvestment(investmentId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/{investmentId}")
    public ResponseEntity<InvestmentDTO> getInvestmentById(@PathVariable Long investmentId) {
        return new ResponseEntity<>(investmentService.getInvestmentById(investmentId), HttpStatus.OK);
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<InvestmentDTO>> getInvestmentsByProjectId(@PathVariable Long projectId) {
        return new ResponseEntity<>(investmentService.getInvestmentsByProjectId(projectId), HttpStatus.OK);
    }
    
    @GetMapping("/investor/{investorName}")
    public ResponseEntity<List<InvestmentDTO>> getInvestmentsByInvestorName(@PathVariable String investorName) {
        return new ResponseEntity<>(investmentService.getInvestmentsByInvestorName(investorName), HttpStatus.OK);
    }
}
