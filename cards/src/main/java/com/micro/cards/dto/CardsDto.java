package com.micro.cards.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Schema(
        name = "Cards",
        description = "Schema to hold card information"
)
@Data
public class CardsDto {

    @NotEmpty(message = "Mobile number can not be a null or empty")
    @Pattern(regexp = "^[0-9]{10}$",message = "Mobile Number must be 10 digit")
    private  String mobileNumber;

    @NotEmpty(message = "Card Number can not be null or empty")
    @Pattern(regexp = "^[0-9]{12}$",message = "Card Number must be 12 digit")
    @Schema(
            description = "Card Number of Customer", example = "117654321000"
    )
    private String cardNumber;

    @NotEmpty(message = "CardType can not be null or empty")
    @Schema(
            description = "Type of the card", example = "Credit Card"
    )
    private String cardType;

    @Positive(message = "Total card limit should be greater than zero")
    @Schema(
            description = "Total card limit", example = "50000"
    )
    private Integer totalLimit;

    @PositiveOrZero(message = "Total amount used should be greater than or equal zero")
        @Schema(
                description = "Total amount used by customer", example = "1000"
        )
        private Integer amountUsed;

    @PositiveOrZero(message = "Total amount should be greater than or equal zero")
    @Schema(
            description = "Total available amount against a card", example = "90000"
    )
    private Integer availableAmount;
}