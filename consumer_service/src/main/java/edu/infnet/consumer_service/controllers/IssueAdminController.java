package edu.infnet.consumer_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import edu.infnet.consumer_service.models.IssueSummary;
import edu.infnet.consumer_service.services.IssueClient;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/consumer/issues")
@RequiredArgsConstructor
public class IssueAdminController {
    
    @Autowired private IssueClient issueClient;

    @GetMapping("/{id}")
    public Mono<IssueSummary> getIssueSummary(@PathVariable Long id) {
        return issueClient.getIssueSummary(id);
    }
}