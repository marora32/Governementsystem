package gov.app;
import gov.nationalid.appi.NationlidService;
import gov.tax.appi.TaxService;
public class Main {
    public static void main(String[] args){
        NationlidService id =new NationlidService();
        TaxService tax=new TaxService();
        id.register("CM12345","Akelo grace");

        System.out.println(tax.computeTax("12345",2000));
        System.out.println(tax.computeTax("CM99999",1000));
    }

}
