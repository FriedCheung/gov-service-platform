package dev.friedcheung.govservice.casework;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
public record ReviewCaseRequest(
  @NotBlank @Pattern(regexp="APPROVE|REJECT") String decision,
  @NotBlank @Size(max=80) String reviewerName,
  @Size(max=1000) String comment
) {}
