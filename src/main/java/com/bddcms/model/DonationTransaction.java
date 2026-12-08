package com.bddcms.model;
import java.time.LocalDate;
public record DonationTransaction(int transactionId, int allocationId, LocalDate transactionDate, String transactionType, double units, String remarks) { }
