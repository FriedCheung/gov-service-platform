package dev.friedcheung.govservice.serviceitem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import java.util.List;
import java.util.Optional;
@Mapper
public interface ServiceItemMapper {
  @Select("""
    SELECT id, code, name, department, description, required_materials, processing_days, enabled
    FROM service_item WHERE enabled = TRUE ORDER BY id
    """)
  List<ServiceItem> findEnabled();
  @Select("""
    SELECT id, code, name, department, description, required_materials, processing_days, enabled
    FROM service_item WHERE id = #{id}
    """)
  Optional<ServiceItem> findById(Long id);
}
