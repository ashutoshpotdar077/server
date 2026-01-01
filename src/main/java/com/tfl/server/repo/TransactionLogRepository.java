package com.tfl.server.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tfl.server.domain.TransactionLog;

public interface TransactionLogRepository extends JpaRepository<TransactionLog, Long> {


}
