package dev.friedcheung.govservice.casework;

import dev.friedcheung.govservice.serviceitem.ServiceItemMapper;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ApplicationCaseServiceTest {
  private final ApplicationCaseMapper caseMapper = mock(ApplicationCaseMapper.class);
  private final ServiceItemMapper serviceItemMapper = mock(ServiceItemMapper.class);
  private final ApplicationCaseService service = new ApplicationCaseService(caseMapper, serviceItemMapper);

  @Test
  void reviewApprovesSubmittedCaseAndWritesAuditEvent() {
    ReviewCaseRequest request = new ReviewCaseRequest("APPROVE", "Reviewer", "Looks good");
    ApplicationCase reviewed = new ApplicationCase(7L, "GS123", 1L, "Applicant", "13800000000",
      null, "APPROVED", "Looks good", null, null, null);
    when(caseMapper.review(7L, "APPROVED", "Looks good")).thenReturn(1);
    when(caseMapper.findById(7L)).thenReturn(Optional.of(reviewed));

    ApplicationCase result = service.review(7L, request);

    assertEquals("APPROVED", result.status());
    verify(caseMapper).insertEvent(7L, "SUBMITTED", "APPROVED", "Reviewer", "Looks good");
  }

  @Test
  void reviewRejectsCaseThatIsNotSubmitted() {
    ReviewCaseRequest request = new ReviewCaseRequest("REJECT", "Reviewer", "Missing document");
    when(caseMapper.review(8L, "REJECTED", "Missing document")).thenReturn(0);

    assertThrows(IllegalStateException.class, () -> service.review(8L, request));
    verify(caseMapper, never()).insertEvent(anyLong(), anyString(), anyString(), anyString(), any());
  }
}
