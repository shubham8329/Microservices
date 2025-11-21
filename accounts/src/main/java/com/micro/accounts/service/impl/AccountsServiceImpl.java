package com.micro.accounts.service.impl;

import com.micro.accounts.Mapper.AccountsMapper;
import com.micro.accounts.Mapper.CustomerMapper;
import com.micro.accounts.Repository.AccountRepository;
import com.micro.accounts.Repository.CustomerRepository;
import com.micro.accounts.service.IAccountService;
import com.micro.accounts.constance.AccountsConstance;
import com.micro.accounts.dto.AccountDto;
import com.micro.accounts.dto.CustomerDto;
import com.micro.accounts.entity.Accounts;
import com.micro.accounts.entity.Customer;
import com.micro.accounts.exception.CustomerAlreadyExistException;
import com.micro.accounts.exception.ResourceNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountService {

    private AccountRepository accountsRepository;
    private CustomerRepository customerRepository;

    /**
     * this method created for create new account
     * @paramcustomerDto
     */
    @Override
    public void createAccount(CustomerDto customerDto){
        Customer customer = CustomerMapper.mapToCustomer(customerDto,new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if (optionalCustomer.isPresent()){
            throw new CustomerAlreadyExistException("Customer already Registered with given mobile number"
            + customerDto.getMobileNumber());
        }
        Customer newCustomer = customerRepository.save(customer);
        accountsRepository.save(createNewAccount(newCustomer));
    }
    private Accounts createNewAccount(Customer customer){
        Accounts newAccount = new Accounts();
        newAccount.setCustomerId(customer.getCustomerId());
        long randomAccountNumber = 1000000000L + new Random().nextInt(90000000);
        newAccount.setAccountNumber(randomAccountNumber);
        newAccount.setAccountType(AccountsConstance.SAVINGS);
        newAccount.setBranchAddress(AccountsConstance.ADDRESS);
        return newAccount;
    }
    @Override
    public CustomerDto fetchAccount(String mobileNumber){
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber)
        );
        Accounts accounts = (Accounts) accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(
                ()-> new ResourceNotFoundException("Account","customerId",customer.getCustomerId().toString())
        );

        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer,new CustomerDto());
        customerDto.setAccountDto(AccountsMapper.mapToAccountDto(accounts,new AccountDto()));

        return customerDto;
    }
    @Override
    public boolean updateAccount(CustomerDto customerDto){
        boolean isUpdated = false;

        AccountDto accountDto = customerDto.getAccountDto();

        if (accountDto!=null){
            Accounts accounts = accountsRepository.findById((Long) accountDto.getAccountNumber()).orElseThrow(
                    ()-> new ResourceNotFoundException("Account","AccountNumber",accountDto.getAccountNumber().toString())
            );
            AccountsMapper.mapToAccounts(accountDto,accounts);
            accounts = accountsRepository.save(accounts);

            Long customerId = accounts.getCustomerId();

            Customer customer =  customerRepository.findById(customerId).orElseThrow(
                    ()-> new ResourceNotFoundException("Customer","customerId",customerId.toString())
            );

                CustomerMapper.mapToCustomer(customerDto,customer);
                customerRepository.save(customer);

                isUpdated = true;
        }
        return isUpdated;
    }
    @Override
    public boolean deleteAccount(String mobileNumber){
        Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()-> new ResourceNotFoundException("Customer","mobileNumber",mobileNumber)
        );
        accountsRepository.deleteById((Long) customer.getCustomerId());
        customerRepository.deleteById(customer.getCustomerId());

        return true;
    }
}
