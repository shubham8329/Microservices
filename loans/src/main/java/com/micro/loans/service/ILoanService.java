package com.micro.loans.service;

import com.micro.loans.dto.LoansDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

public interface ILoanService {
    void createLoan(String mobileNumber);

    LoansDto fetchLoan(String mobileNumber);

    boolean updateLoans(LoansDto loansDto);

    boolean deleteLoan(String mobileNumber);
}