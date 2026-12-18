package com.ferave.userservice.adapter.in.rest.exception;

import java.net.URI;
import java.time.Instant;
import java.util.Locale;

import org.slf4j.MDC;
import org.springframework.http.ProblemDetail;
import org.springframework.stereotype.Component;

@Component
public class ProblemDetailFactory {

    public ProblemDetail create(
        ErrorCode errorCode,
        String instance
    ) {

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            errorCode.getStatus(),
            errorCode.getDetail()
        );

        problem.setTitle(errorCode.getTitle());

        problem.setType(
            URI.create(
                "urn:error:" +
                errorCode.getValue().toLowerCase(Locale.ROOT)
            )
        );

        if (instance != null) {
            problem.setInstance(URI.create(instance));
        }

        problem.setProperty(
            "errorCode",
            errorCode.getValue()
        );

        problem.setProperty(
            "timestamp",
            Instant.now()
        );

        String traceId = MDC.get("traceId");

        if (traceId != null && !traceId.isBlank()) {
            problem.setProperty("traceId", traceId);
        }

        return problem;
    }
}

