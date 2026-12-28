
package br.com.kauan.smartdeskai.status;

import java.time.OffsetDateTime;
import org.springframework.stereotype.Service;

@Service
public class StatusService {

    public StatusResponse verificarStatus() {
        return new StatusResponse(
            "SmartDesk AI no ar!",
            OffsetDateTime.now()
        );
    }
}
