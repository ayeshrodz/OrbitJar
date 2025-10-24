package com.example.app;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {

  @Operation(
    summary = "Say hello",
    description = "Greets the given name and returns a structured response."
  )
  @ApiResponse(
    responseCode = "200",
    description = "Successful greeting",
    content = @Content(schema = @Schema(implementation = HelloResponse.class))
  )
  @GetMapping("/hello")
  public HelloResponse hello(
      @Parameter(description = "Name to greet", example = "Ayesh")
      @RequestParam(name = "name", defaultValue = "world") String name) {
    return new HelloResponse("Hello", name, System.currentTimeMillis());
  }
}
