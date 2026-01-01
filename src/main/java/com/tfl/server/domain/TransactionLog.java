package com.tfl.server.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transaction_log", uniqueConstraints = {
        @UniqueConstraint(columnNames = "trxId")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionLog {

    @Id
    @GeneratedValue
    private Long id;

    private String trxId;
    private String bankId;
    private String status;
    private String reason;

    public TransactionLog(String trxId, String bankId,
                          String status, String reason) {
        this.trxId = trxId;
        this.bankId = bankId;
        this.status = status;
        this.reason = reason;
    }
}

