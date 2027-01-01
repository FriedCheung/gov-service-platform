package dev.friedcheung.govservice.health;
import dev.friedcheung.govservice.common.ApiResponse;
import org.springframework.web.bind.annotation.*;
import java.time.OffsetDateTime;
import java.util.Map;
@RestController
@RequestMapping("/api/health")
public class HealthController {
  @GetMapping
  public ApiResponse<Map<String,Object>> health() {
    return ApiResponse.ok(Map.of("status","UP","service","gov-service-api","timestamp",OffsetDateTime.now().toString()));
  }
}
