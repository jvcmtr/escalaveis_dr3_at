package edu.infnet.issue_service.services;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import edu.infnet.issue_service.models.Issue;
import edu.infnet.issue_service.repositories.IssueRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IssueService {

    @Autowired private IssueRepository repository;

    public Issue createIssue(Issue issue) {
        return repository.save(issue);
    }

    public List<Issue> getAllIssues() {
        return repository.findAll();
    }

    public Optional<Issue> getIssueById(Long id) {
        return repository.findById(id);
    }
}