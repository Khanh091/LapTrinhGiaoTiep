/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.pkg8mhe5dki;

import java.util.ArrayList;
import java.util.List;
import ptit.dblab.judge.network.server.soap.DataService;
import ptit.dblab.judge.network.server.soap.SoapDataService;

/**
 *
 * @author ADMIN
 */
public class Soap8MhE5DkI {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       String student = "B22DCCN451";
       String qCode = "8MhE5DkI";
       DataService service = new DataService();
       SoapDataService port = service.getSoapDataServicePort();
       List<Integer> lst = port.getData(student, qCode);
       int c = 0;
       int le = 0;
       for(int x : lst){
           if(x %2 ==0){
               c ++;
           } else le ++;
       }
       List<String> lst2 = new ArrayList<>();
       lst2.add("EVEN=" + String.valueOf(c));
       lst2.add("ODD="+String.valueOf(le));
       port.submitDataStringArray(student, qCode, lst2);
       
       
    }
    
}
