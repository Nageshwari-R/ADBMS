package com.bddcms.model;

public record Donor(int donorId, String donorName, String phone, String email, String bloodGroup,
        String eligibilityStatus) {
}
