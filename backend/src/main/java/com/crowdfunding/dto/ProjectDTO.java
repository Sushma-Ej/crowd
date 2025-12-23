package com.crowdfunding.dto;

import lombok.Data;

@Data
public class ProjectDTO {
    private Long id;
    private String name;
    private String description;
    private Double goalAmount;
    private Double amountRaised;
}
