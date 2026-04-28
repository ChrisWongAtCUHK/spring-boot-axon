package com.example.bank.controller;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.bank.api.CreateAccountCommand;

@RestController
public class AccountController {

  private final CommandGateway commandGateway;

  public AccountController(CommandGateway commandGateway) {
    this.commandGateway = commandGateway;
  }

  @PostMapping("/accounts")
  public CompletableFuture<String> createAccount(@RequestBody Map<String, Object> body) {
    String id = UUID.randomUUID().toString();
    return commandGateway.send(new CreateAccountCommand(id, Long.parseLong(body.get("balance").toString())));
  }
}
