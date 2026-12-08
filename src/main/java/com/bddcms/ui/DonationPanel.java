package com.bddcms.ui;

import java.time.LocalDate;

import com.bddcms.dao.DonationDAO;
import com.bddcms.model.Donation;

public class DonationPanel extends EntityPanel {

    public DonationPanel() {
        super("Donation records (donor and camp IDs are validated by foreign keys)", new String[]{"Donation ID", "Donor ID", "Camp ID", "Date (YYYY-MM-DD)", "Units", "Screening (Passed/Pending/Rejected)"}, new String[]{"ID", "Donor", "Camp", "Date", "Units", "Screening"}, () -> new DonationDAO().findAll(), v -> {
            new DonationDAO().save(new Donation(Integer.parseInt(v[0]), Integer.parseInt(v[1]), Integer.parseInt(v[2]), LocalDate.parse(v[3]), Double.parseDouble(v[4]), v[5]));
        });
    }
}
