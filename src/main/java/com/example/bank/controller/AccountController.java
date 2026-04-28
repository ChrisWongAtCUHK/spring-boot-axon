package com.example.bank.controller;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.messaging.responsetypes.ResponseType;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.api.CreateAccountCommand;
import com.example.bank.api.GetAccountQuery;
import com.example.bank.query.AccountView;

@RestController
public class AccountController {
  private final CommandGateway commandGateway; // 負責寫
  private final QueryGateway queryGateway; // 負責讀

  public AccountController(CommandGateway commandGateway, QueryGateway queryGateway) {
    this.commandGateway = commandGateway;
    this.queryGateway = queryGateway;
  }

  @PostMapping("/accounts")
  public CompletableFuture<String> createAccount(@RequestBody Map<String, Object> body) {
    String id = UUID.randomUUID().toString();
    return commandGateway.send(new CreateAccountCommand(id, Long.parseLong(body.get("balance").toString())));
  }

  @GetMapping("/accounts/{id}")
  public CompletableFuture<AccountView> getAccount(@PathVariable String id) {
    // 使用 QueryGateway 發送查詢請求
    ResponseType<AccountView> responseType = ResponseTypes.instanceOf(AccountView.class);
    if (responseType != null) {
      return queryGateway.query(new GetAccountQuery(id), responseType);
    }
    return null;
  }
}
