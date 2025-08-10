package com.raj.accounts.service;

import com.raj.accounts.dto.CustomerDto;

public interface IAccountsService {
    /**
     *
     * @param customerDto - customerDto
     */

    void createAccount(CustomerDto customerDto);
}
