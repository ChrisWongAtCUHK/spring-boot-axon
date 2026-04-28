package com.example.bank.api;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

// 指令：我要提款
public record WithdrawMoneyCommand(@TargetAggregateIdentifier String accountId, long amount) {
}
