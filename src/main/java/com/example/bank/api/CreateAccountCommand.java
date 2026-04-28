package com.example.bank.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

// 指令：我要開戶
public record CreateAccountCommand(@TargetAggregateIdentifier String accountId, long initialBalance) {
}