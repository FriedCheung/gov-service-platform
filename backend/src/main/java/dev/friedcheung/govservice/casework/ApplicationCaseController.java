package dev.friedcheung.govservice.casework;
import dev.friedcheung.govservice.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/cases")
public class ApplicationCaseController {
  private final ApplicationCaseService service;
  public ApplicationCaseController(ApplicationCaseService service){this.service=service;}
  @PostMapping public ApiResponse<ApplicationCase> create(@Valid @RequestBody CreateCaseRequest request){return ApiResponse.ok(service.create(request),"Case created");}
  @GetMapping public ApiResponse<List<ApplicationCase>> list(){return ApiResponse.ok(service.listRecent());}
  @PostMapping("/{id}/submit") public ApiResponse<ApplicationCase> submit(@PathVariable Long id){return ApiResponse.ok(service.submit(id),"Case submitted");}
  @PostMapping("/{id}/review")
  public ApiResponse<ApplicationCase> review(@PathVariable Long id, @Valid @RequestBody ReviewCaseRequest request) {
    return ApiResponse.ok(service.review(id, request), "Case reviewed");
  }
}
