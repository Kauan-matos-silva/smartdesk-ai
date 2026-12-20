package br.com.kauan.smartdeskai.status;

import java.time.OffsetDateTime;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/status")
public class StatusController {

    @GetMapping
    public StatusResponse verificarStatus() {
        return new StatusResponse("SmartDesk AI no ar!", OffsetDateTime.now());
    }
}
