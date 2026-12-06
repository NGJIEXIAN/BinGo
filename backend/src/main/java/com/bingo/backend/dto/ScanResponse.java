package com.bingo.backend.dto;

import lombok.Data;

@Data
public class ScanResponse {
    private String itemName;
    private boolean isRecyclable;
    private String category;
    private String instruction;
    private int estimatedPointsEarned;
    private double estimatedCo2Saved;



}
