
package com.veera.account;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
@RestController
@RequiredArgsConstructor
public class AccountController {
 private final AccountRepo repo;
 @PostMapping("/accounts/{id}")
 public Long create(@PathVariable Long id){
  Account a=new Account();
  a.setCustomerId(id);
  return repo.save(a).getId();
 }
 @DeleteMapping("/accounts/{id}")
 public void delete(@PathVariable Long id){
  repo.deleteById(id);
 }
}
