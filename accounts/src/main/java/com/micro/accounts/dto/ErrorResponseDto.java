package com.micro.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data@AllArgsConstructor
@Schema(
        name = "ErrorResponse",
        description = "Schema to held Error response details"
)
public class ErrorResponseDto {

    @Schema(
            description = "API Path invoked by client"
    )
    private String apiPath;

    @Schema(
            description = "Error code representing the error happened"
    )
    private HttpStatus errorCode;

    @Schema(
            description = "Error message representing the error info"
    )
    private String errorMessage;

    @Schema(
            description = "Error Time representing the error time"
    )
    private LocalDateTime errorTime;

   /** public ErrorResponseDto(String description, HttpStatus httpStatus, String message, LocalDateTime now) {
    }*/
}
