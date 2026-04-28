package com.example.bank.api;

// 事件：戶頭已開好
public record AccountCreatedEvent(String accountId, long initialBalance) {
}
