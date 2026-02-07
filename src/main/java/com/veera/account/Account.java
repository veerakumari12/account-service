
package com.veera.account;
import jakarta.persistence.*;
import lombok.Data;
@Entity @Data
public class Account {
 @Id @GeneratedValue
 Long id;
 Long customerId;
}
