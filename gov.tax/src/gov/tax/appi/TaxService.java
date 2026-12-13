package gov.tax.appi;
import gov.common.GovService;
import gov.nationalid.verification.NinVerifier;
import gov.tax.internal.TaxCalculator;
public class TaxService {
    public String getServicename(){
        return "Tax service";
    }
    public String computeTax(String nin,double income){
        if(!NinVerifier.isRegistered(nin)){
            return"Denied: NIN not registered";
        }
        return "Tax due:UGX"+TaxCalculator.calculate(income);
    }
}
