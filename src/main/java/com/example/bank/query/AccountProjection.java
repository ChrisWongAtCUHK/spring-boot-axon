package com.example.bank.query;

import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import com.example.bank.api.AccountCreatedEvent;
import com.example.bank.api.GetAccountQuery;
import com.example.bank.api.MoneyWithdrawnEvent;

@Component
public class AccountProjection {

  private final AccountViewRepository repository;

  public AccountProjection(AccountViewRepository repository) {
    this.repository = repository;
  }

  // 當「開戶事件」發生時，在資料庫新增一筆記錄
  @EventHandler
  public void on(AccountCreatedEvent event) {
    AccountView view = new AccountView(event.accountId(), event.initialBalance());
    repository.save(view);
  }

  // 當「提款事件」發生時，更新資料庫的餘額
  @EventHandler
  public void on(MoneyWithdrawnEvent event) {
    repository.findById(event.accountId()).ifPresent(view -> {
      view.setBalance(view.getBalance() - event.amount());
      repository.save(view);
    });
  }

  // 提供查詢方法 (處理 Axon 的 Query 指令)
  @QueryHandler
  public AccountView handle(GetAccountQuery query) {
    return repository.findById(query.accountId()).orElse(null);
  }
}
