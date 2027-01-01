package dev.friedcheung.govservice.casework;
import jakarta.validation.constraints.*;
public record CreateCaseRequest(
  @NotNull Long serviceItemId,
  @NotBlank @Size(max=80) String applicantName,
  @NotBlank @Pattern(regexp="^[0-9+() -]{6,30}$") String applicantPhone,
  @Size(max=1000) String applicationNote
) {}
