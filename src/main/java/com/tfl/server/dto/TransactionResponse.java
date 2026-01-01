package com.tfl.server.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {
    private String trxId;
    public TransactionResponse(String trxId2, String string, String string2, int i) {
		// TODO Auto-generated constructor stub
	}
	public String getTrxId() {
		return trxId;
	}
	public void setTrxId(String trxId) {
		this.trxId = trxId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public long getProcessingTimeMs() {
		return processingTimeMs;
	}
	public void setProcessingTimeMs(long processingTimeMs) {
		this.processingTimeMs = processingTimeMs;
	}
	private String status;
    private String reason;
    private long processingTimeMs;
}

