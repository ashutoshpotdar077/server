package com.tfl.server.processor;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.tfl.server.domain.TransactionLog;
import com.tfl.server.dto.TransactionRequestXml;
import com.tfl.server.dto.TransactionResponse;
import com.tfl.server.repo.TransactionLogRepository;

@Component
public class TransactionProcessor {

    private final TransactionLogRepository repo;

    public TransactionProcessor(TransactionLogRepository repo) {
        this.repo = repo;
    }

    public TransactionResponse handle(TransactionRequestXml req) {

        if (req.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            return new TransactionResponse(
                    req.getTrxId(), "FAILED", "Invalid Amount", 0
            );
        }

        TransactionLog log = new TransactionLog(
                req.getTrxId(),
                req.getBankId(),
                "SUCCESS",
                "Completed"
        );

        repo.save(log);

        return new TransactionResponse(
                req.getTrxId(),
                "SUCCESS",
                "Completed",
                0
        );
    }
}
