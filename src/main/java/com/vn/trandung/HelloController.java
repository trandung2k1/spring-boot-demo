package com.vn.trandung;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "Hello Controller", description = "API demo đầu tiên")
public class HelloController {

    @GetMapping("/hello")
    @Operation(summary = "API chào hỏi Trandung", description = "Trả về Hello Trandung!")
    public String hello() {
        return "Hello Trandung!";
    }
}
