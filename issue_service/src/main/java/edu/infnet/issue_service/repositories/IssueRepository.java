package edu.infnet.issue_service.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.infnet.issue_service.models.Issue;

@Repository
public interface IssueRepository extends JpaRepository<Issue, Long> {
}
