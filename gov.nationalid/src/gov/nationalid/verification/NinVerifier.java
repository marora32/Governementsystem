package gov.nationalid.verification;

import gov.nationalid.internal.CitizenDatabase;
public class NinVerifier {
    public static boolean isRegistered(String nin){
        return CitizenDatabase.records.containsKey(nin);
    }
}
