package dev.friedcheung.govservice.serviceitem;
import dev.friedcheung.govservice.common.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/service-items")
public class ServiceItemController {
  private final ServiceItemMapper mapper;
  public ServiceItemController(ServiceItemMapper mapper) { this.mapper = mapper; }
  @GetMapping public ApiResponse<List<ServiceItem>> list() { return ApiResponse.ok(mapper.findEnabled()); }
  @GetMapping("/{id}") public ApiResponse<ServiceItem> detail(@PathVariable Long id) {
    return ApiResponse.ok(mapper.findById(id).orElseThrow(() -> new IllegalArgumentException("Service item not found: " + id)));
  }
}
