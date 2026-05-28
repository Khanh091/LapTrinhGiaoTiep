/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.zlgwudc9;

import java.util.ArrayList;
import java.util.List;
import ptit.dblab.judge.network.server.soap.Customer;
import ptit.dblab.judge.network.server.soap.ObjectService;
import ptit.dblab.judge.network.server.soap.SoapObjectService;

/**
 *
 * @author ADMIN
 */
public class SoapZLGwudc9 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String student = "B22DCCN451";
        String qCode = "zLGwudc9";
        ObjectService service = new ObjectService();
        SoapObjectService port = service.getSoapObjectServicePort();
        List<Customer> lst = port.requestListCustomer(student, qCode);
        List<Customer> lst2 = new ArrayList<>();
        for(int i=0;i<lst.size();i++){
            if(lst.get(i).getPurchaseCount()<5 || lst.get(i).getTotalSpent()<=5000){
                
            } else {
                lst2.add(lst.get(i));
            }
        }
       
        port.submitListCustomer(student, qCode, lst2);
                
    }
    
}
