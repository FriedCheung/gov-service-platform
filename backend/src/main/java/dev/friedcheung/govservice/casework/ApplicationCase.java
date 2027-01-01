package dev.friedcheung.govservice.casework;
import java.time.LocalDateTime;
public record ApplicationCase(
  Long id, String caseNo, Long serviceItemId, String applicantName,
  String applicantPhone, String applicationNote, String status,
  String reviewComment, LocalDateTime submittedAt, LocalDateTime reviewedAt,
  LocalDateTime createdAt
) {}
