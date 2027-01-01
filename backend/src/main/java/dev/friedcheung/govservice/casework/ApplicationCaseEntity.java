package dev.friedcheung.govservice.casework;
public class ApplicationCaseEntity {
  private Long id; private String caseNo; private Long serviceItemId; private String applicantName; private String applicantPhone; private String applicationNote;
  public Long getId(){return id;} public void setId(Long v){id=v;}
  public String getCaseNo(){return caseNo;} public void setCaseNo(String v){caseNo=v;}
  public Long getServiceItemId(){return serviceItemId;} public void setServiceItemId(Long v){serviceItemId=v;}
  public String getApplicantName(){return applicantName;} public void setApplicantName(String v){applicantName=v;}
  public String getApplicantPhone(){return applicantPhone;} public void setApplicantPhone(String v){applicantPhone=v;}
  public String getApplicationNote(){return applicationNote;} public void setApplicationNote(String v){applicationNote=v;}
}
