package com.bddcms.model;
import java.time.LocalDate;
public record Allocation(int allocationId, int donationId, LocalDate allocationDate, double unitsAllocated, String allocationStatus, String recipientName) { }
