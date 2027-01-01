package dev.friedcheung.govservice.casework;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;
@Mapper
public interface ApplicationCaseMapper {
  @Insert("""
    INSERT INTO application_case (case_no, service_item_id, applicant_name, applicant_phone, application_note, status)
    VALUES (#{caseNo}, #{serviceItemId}, #{applicantName}, #{applicantPhone}, #{applicationNote}, 'DRAFT')
    """)
  @Options(useGeneratedKeys=true, keyProperty="id")
  int insert(ApplicationCaseEntity entity);
  @Select("""
    SELECT id, case_no, service_item_id, applicant_name, applicant_phone, application_note, status, submitted_at, created_at
    FROM application_case WHERE id = #{id}
    """)
  Optional<ApplicationCase> findById(Long id);
  @Select("""
    SELECT id, case_no, service_item_id, applicant_name, applicant_phone, application_note, status, submitted_at, created_at
    FROM application_case ORDER BY created_at DESC LIMIT 100
    """)
  List<ApplicationCase> findRecent();
  @Update("UPDATE application_case SET status='SUBMITTED', submitted_at=CURRENT_TIMESTAMP WHERE id=#{id} AND status='DRAFT'")
  int submit(Long id);
}
