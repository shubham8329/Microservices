package com.micro.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


@Data
@Schema(
        name = "Account",
        description = "Schema to held accounts information"
)
public class AccountDto {

    @NotEmpty(message = "Account number can not be null or empty")
    @Pattern(regexp = "^[0-9]{10}$", message = "Account number must be 10 digit")
    @Schema(
            description = "Account number of FunBank", example = "3874653721"
    )

    private Long accountNumber;

    @NotEmpty(message = "Account type can not be null or empty")
    @Schema(
            description = "Account type of FunBank", example = "Savings"
    )

    private String accountType;

    @NotEmpty(message = "Branch Address can not be null or empty")
    @Schema(
            description = "Address of FunBank", example = "abc road Pune"
    )

    private String branchAddress;


}