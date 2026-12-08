package com.bddcms.model;
import java.time.LocalDate;
public record DonationCamp(int campId, String campName, LocalDate campDate, String location, String organizer) { }
