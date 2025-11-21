package com.micro.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Schema(
        name = "Responses",
        description = "Schema should  heldthe response details "
)
public class ResponseDto {

    private String statusCode;

    private String statusMsg;

   /** public ResponseDto(String status201, String message201) {
    }*/
}
