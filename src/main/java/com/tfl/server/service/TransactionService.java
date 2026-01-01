package com.tfl.server.service;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.springframework.stereotype.Service;

import com.tfl.server.dto.TransactionRequestXml;
import com.tfl.server.dto.TransactionResponse;
import com.tfl.server.processor.TransactionProcessor;

@Service
public class TransactionService {

    private final ExecutorService executor =
            Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 4);

    private final TransactionProcessor processor;

    public TransactionService(TransactionProcessor processor) {
        this.processor = processor;
    }

    public TransactionResponse process(TransactionRequestXml req) {
        long start = System.currentTimeMillis();
        Future<?> future =
                executor.submit(() -> processor.handle(req));

        try {
            TransactionResponse res = (TransactionResponse) future.get();
            res.setProcessingTimeMs(System.currentTimeMillis() - start);
            return res;
        } catch (Exception e) {
            return new TransactionResponse(
                    req.getTrxId(), "FAILED", "Processing Error", 0
            );
        }
    }
}
