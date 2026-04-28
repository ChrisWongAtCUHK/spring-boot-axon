package com.example.bank.query;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class AccountView {
  @Id
  private String accountId;
  private long balance;

  public AccountView() {
  }

  public AccountView(String accountId, long balance) {
    this.accountId = accountId;
    this.balance = balance;
  }

  public String getAccountId() {
    return accountId;
  }

  public void setAccountId(String accountId) {
    this.accountId = accountId;
  }

  public long getBalance() {
    return balance;
  }

  public void setBalance(long balance) {
    this.balance = balance;
  }
}
