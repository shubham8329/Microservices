package com.micro.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(
        name = "Customer",
        description = "Schema to hold Customer and Account information"
)
public class CustomerDto {

    @NotEmpty(message = "Name can not be null or empty")
    @Size(min = 3, max = 30, message = "The length of Customer name should be between 3 to 30")
    @Schema(description = "Customer Name", example = "Amit Roy")
    private String name;

    @NotEmpty(message = "Email can not be null or empty")
    @Email(message = "Email address should be a valid value")
    @Schema(description = "Customer email id", example = "amit@gmail.com")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be 10 digit")
    @Schema(description = "Mobile Number of Customer", example = "9875461332")
    private String mobileNumber;

    @Schema(description = "Account details of customer")
    private AccountDto accountDto;
}
