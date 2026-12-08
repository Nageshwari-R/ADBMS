package com.bddcms.ui;
import com.bddcms.dao.AllocationDAO; import com.bddcms.model.Allocation; import java.time.LocalDate;
public class AllocationPanel extends EntityPanel { public AllocationPanel(){super("Allocation records",new String[]{"Allocation ID","Donation ID","Date (YYYY-MM-DD)","Units allocated","Status","Recipient"},new String[]{"ID","Donation","Date","Units","Status","Recipient"},()->new AllocationDAO().findAll(),v->{new AllocationDAO().save(new Allocation(Integer.parseInt(v[0]),Integer.parseInt(v[1]),LocalDate.parse(v[2]),Double.parseDouble(v[3]),v[4],v[5]));});}}
