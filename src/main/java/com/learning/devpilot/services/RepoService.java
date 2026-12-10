package com.learning.devpilot.services;

import com.learning.devpilot.dto.IndexStatusResponse;
import com.learning.devpilot.dto.RepositoryResponse;
import com.learning.devpilot.entity.Repository;

import java.util.List;
import java.util.UUID;

public interface RepoService {

    List<RepositoryResponse> syncAndListRepos(UUID userid);
    List<RepositoryResponse> listStored(UUID userId);
    Repository requireOwned(UUID repoId, UUID userId);
    IndexStatusResponse status(UUID repoId, UUID userId);
    RepositoryResponse toResponse(Repository repo);
}
