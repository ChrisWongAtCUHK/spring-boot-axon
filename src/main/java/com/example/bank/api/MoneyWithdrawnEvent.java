package com.example.bank.api;

// 事件：錢已提走
public record MoneyWithdrawnEvent(String accountId, long amount) {
}
