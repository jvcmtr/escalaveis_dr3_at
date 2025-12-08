package edu.infnet.consumer_service.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IssueSummary {
    private String title;
    private String assignedTo;
}