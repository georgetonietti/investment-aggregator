package com.dev.investment_aggregator.service;

import com.dev.investment_aggregator.DTO.*;
import com.dev.investment_aggregator.entity.Account;
import com.dev.investment_aggregator.entity.BillingAddress;
import com.dev.investment_aggregator.entity.User;
import com.dev.investment_aggregator.repository.AccountRepository;
import com.dev.investment_aggregator.repository.BillingAddressRepository;
import com.dev.investment_aggregator.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final BillingAddressRepository billingAddressRepository;

    public ResponseUserDTO createUser(CreateUserDTO createUserDTO) {
        User user = User
                .builder()
                .userName(createUserDTO.userName())
                .email(createUserDTO.email())
                .password(createUserDTO.password())
                .build();

        userRepository.save(user);

        return mapToResponseUserDTO(user);
    }

    public ResponseUserDTO getUserById(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with id " + userId + " does not exist."));
        return mapToResponseUserDTO(user);
    }

    public List<ResponseUserDTO> getUsers() {
        List<User> users = userRepository.findAll();
        return users
                .stream()
                .map(this::mapToResponseUserDTO)
                .toList();
    }

    public void updateUserById(UUID userId, UpdateUserDTO updateUserDTO) {
        User user = userRepository.findById(userId).orElseThrow();

        user.setUserName(updateUserDTO.userName());
        userRepository.save(user);
    }

    public void deleteUserById(UUID userId) {
        var userExists = userRepository.existsById(userId);
        if (!userExists) {
            throw new RuntimeException("User with id " + userId + " does not exist.");
        }

        userRepository.deleteById(userId);
    }

    public void createAccount(UUID userId, CreateAccountDTO createAccountDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        Account account = Account
                .builder()
                .description(createAccountDTO.description())
                .user(user)
                .build();

        Account accountCreated =  accountRepository.save(account);

        BillingAddress billingAddress = BillingAddress
                .builder()
                .account(accountCreated)
                .street(createAccountDTO.street())
                .number(createAccountDTO.number())
                .build();

        billingAddressRepository.save(billingAddress);
    }

    public List<ResponseAccountDTO> listAccounts(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return user
                .getAccounts()
                .stream()
                .map(this::mapToResponseAccountDTO)
                .toList();
    }

    private ResponseUserDTO mapToResponseUserDTO(User user) {
        return new ResponseUserDTO(
                user.getUserId(),
                user.getUserName(),
                user.getEmail()
        );
    }

    private ResponseAccountDTO mapToResponseAccountDTO(Account account) {
        return new ResponseAccountDTO(
                account.getAccountId(),
                account.getDescription()
        );
    }
}
