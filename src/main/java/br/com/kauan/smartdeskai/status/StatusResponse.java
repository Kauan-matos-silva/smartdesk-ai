package br.com.kauan.smartdeskai.status;

import java.time.OffsetDateTime;

public record StatusResponse(String mensagem, OffsetDateTime dataHora) {
}