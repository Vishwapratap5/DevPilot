package com.learning.devpilot.services.ai;


import com.learning.devpilot.dto.CitationDto;

import java.util.List;

public record RetrievedContext(
        List<CitationDto> citations,
        String contextText) {
}