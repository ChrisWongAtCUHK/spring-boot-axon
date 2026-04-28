package com.example.bank.command;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import com.example.bank.api.AccountCreatedEvent;
import com.example.bank.api.CreateAccountCommand;
import com.example.bank.api.MoneyWithdrawnEvent;
import com.example.bank.api.WithdrawMoneyCommand;

@Aggregate
public class AccountAggregate {

  @AggregateIdentifier
  private String accountId;
  private long balance;

  public AccountAggregate() {
    // Axon 需要一個空的建構子
  }

  // 處理「開戶」指令
  @CommandHandler
  public AccountAggregate(CreateAccountCommand command) {
    // 驗證邏輯：初始金額不能小於 0
    if (command.initialBalance() < 0)
      throw new IllegalArgumentException("金額錯誤");

    // 發布事件
    AggregateLifecycle.apply(new AccountCreatedEvent(command.accountId(), command.initialBalance()));
  }

  // 處理「提款」指令
  @CommandHandler
  public void handle(WithdrawMoneyCommand command) {
    if (this.balance < command.amount())
      throw new IllegalStateException("餘額不足");

    AggregateLifecycle.apply(new MoneyWithdrawnEvent(command.accountId(), command.amount()));
  }

  // 狀態更新：當 AccountCreatedEvent 發生時，修改聚合內部狀態
  @EventSourcingHandler
  public void on(AccountCreatedEvent event) {
    this.accountId = event.accountId();
    this.balance = event.initialBalance();
  }

  // 狀態更新：當 MoneyWithdrawnEvent 發生時
  @EventSourcingHandler
  public void on(MoneyWithdrawnEvent event) {
    this.balance -= event.amount();
  }
}
