package uk.gov.hmcts.cp.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import uk.gov.hmcts.cp.openapi.api.OnboardingApi;
import uk.gov.hmcts.cp.openapi.model.OnboardingRequest;
import uk.gov.hmcts.cp.openapi.model.OnboardingRequestResponse;

import java.time.Instant;
import java.util.UUID;

@Slf4j
@RestController
public class OnboardingController implements OnboardingApi {

    @Override
    public ResponseEntity<OnboardingRequestResponse> createOnboardingRequest(OnboardingRequest onboardingRequest) {
        log.info("Onboarding request received from {} at {}", onboardingRequest.getOrganisation(), onboardingRequest.getEmail());

        OnboardingRequestResponse response = OnboardingRequestResponse.builder()
            .requestId("onb-" + UUID.randomUUID())
            .status("pending")
            .submittedAt(Instant.now())
            .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
