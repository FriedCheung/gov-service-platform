package dev.friedcheung.govservice.casework;
import dev.friedcheung.govservice.serviceitem.ServiceItemMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;
@Service
public class ApplicationCaseService {
  private final ApplicationCaseMapper caseMapper;
  private final ServiceItemMapper serviceItemMapper;
  public ApplicationCaseService(ApplicationCaseMapper caseMapper, ServiceItemMapper serviceItemMapper) {
    this.caseMapper=caseMapper; this.serviceItemMapper=serviceItemMapper;
  }
  @Transactional
  public ApplicationCase create(CreateCaseRequest request) {
    serviceItemMapper.findById(request.serviceItemId()).filter(item -> Boolean.TRUE.equals(item.enabled()))
      .orElseThrow(() -> new IllegalArgumentException("Enabled service item not found"));
    ApplicationCaseEntity entity=new ApplicationCaseEntity();
    entity.setCaseNo("GS"+UUID.randomUUID().toString().replace("-","").substring(0,16).toUpperCase());
    entity.setServiceItemId(request.serviceItemId()); entity.setApplicantName(request.applicantName());
    entity.setApplicantPhone(request.applicantPhone()); entity.setApplicationNote(request.applicationNote());
    caseMapper.insert(entity);
    return caseMapper.findById(entity.getId()).orElseThrow(() -> new IllegalStateException("Created case could not be loaded"));
  }
  public List<ApplicationCase> listRecent(){return caseMapper.findRecent();}
  @Transactional
  public ApplicationCase submit(Long id) {
    if(caseMapper.submit(id)!=1) throw new IllegalStateException("Only an existing DRAFT case can be submitted");
    return caseMapper.findById(id).orElseThrow(() -> new IllegalStateException("Submitted case could not be loaded"));
  }
  @Transactional
  public ApplicationCase review(Long id, ReviewCaseRequest request) {
    String targetStatus = "APPROVE".equals(request.decision()) ? "APPROVED" : "REJECTED";
    if (caseMapper.review(id, targetStatus, request.comment()) != 1) {
      throw new IllegalStateException("Only a SUBMITTED case can be reviewed");
    }
    caseMapper.insertEvent(id, "SUBMITTED", targetStatus, request.reviewerName(), request.comment());
    return caseMapper.findById(id)
      .orElseThrow(() -> new IllegalStateException("Reviewed case could not be loaded"));
  }
}
