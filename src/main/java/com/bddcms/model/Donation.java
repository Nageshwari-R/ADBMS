package com.bddcms.model;

import java.time.LocalDate;

public record Donation(int donationId, int donorId, int campId, LocalDate donationDate, double unitsDonated, String screeningStatus) {

}
