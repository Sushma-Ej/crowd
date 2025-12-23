package com.crowdfunding.dto;

import lombok.Data;

@Data
public class InvestmentDTO {
    private Long id;
    private Double amount;
    private String investorName;
    private Long projectId;
}
