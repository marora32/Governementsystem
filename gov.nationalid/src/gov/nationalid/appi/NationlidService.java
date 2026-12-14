package gov.nationalid.appi;

import gov.common.GovService;
import gov.nationalid.internal.CitizenDatabase;
import gov.nationalid.internal.CitizenDatabase;

public class NationlidService implements GovService {
    public String getServicename(){
        return "National ID Service";
    }
    public void register (String nin,String name){
        CitizenDatabase.records.put(nin,name);
    }

}
