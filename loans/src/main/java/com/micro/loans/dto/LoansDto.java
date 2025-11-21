package com.micro.loans.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Schema(
        name="Loans",
        description = "Schema to hold Loans information"
)
@Data
public class LoansDto {

    @NotEmpty(message = "Mobile number can not be a null or empty")
    @Pattern(regexp = "^[0-9]{10}$",message = "Mobile Number must be 10 digit")
    @Schema(
            description = "Mobile  Number of Customer", example = "9876543210"
    )
    private String mobileNumber;

    @NotEmpty(message = "Loan Number can not be null or empty")
    @Pattern(regexp = "^[0-9]{12}$",message = "Loan Number must be 12 digit")
    @Schema(
            description = "Loan  Number of Customer", example = "117654321000"
    )
    private String loanNumber;

    @NotEmpty(message = "LoanType can not be null or empty")
    @Schema(
            description = "Type of the loan", example = "Home Loan"
    )
    private String loanType;

    @Positive(message = "Total loan amount should be greater than zero ")
    @Schema(
            description = "Total Loan amount", example = "100000"
    )
    private Integer totalLoan;

    @PositiveOrZero(message = "Total loan amount paid should be greater than or equal zero")
    @Schema(
            description = "Total loan amount paid", example = "1000"
    )
    private Integer amountPaid;

    @PositiveOrZero(message = "Total outstanding amount should be greater than or equal zero")
    @Schema(
            description = "Total outstanding amount against a loan", example = "99000"
    )
    private Integer outstandingAmount;
}
