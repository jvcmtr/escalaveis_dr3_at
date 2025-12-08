package edu.infnet.consumer_service.services;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import edu.infnet.consumer_service.models.IssueSummary;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class IssueClient {
    private final WebClient webClient = WebClient.builder()
            .baseUrl("http://issue-service:8080/issues")
            .build();

    public Mono<IssueSummary> getIssueSummary(Long id) {
        return webClient.get()
                .uri("/{id}", id)
                .retrieve()
                .bodyToMono(IssueSummary.class)
                .map(issue -> new IssueSummary(issue.getTitle(), issue.getAssignedTo()));
    }
}
