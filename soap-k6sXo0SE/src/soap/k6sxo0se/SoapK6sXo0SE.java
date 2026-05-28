/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.k6sxo0se;

import java.util.ArrayList;
import java.util.List;
import ptit.dblab.judge.network.server.soap.DataService;
import ptit.dblab.judge.network.server.soap.SoapDataService;

/**
 *
 * @author ADMIN
 */
public class SoapK6sXo0SE {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String student = "B22DCCN451";
        String qCode = "k6sXo0SE";
        DataService service = new DataService();
        SoapDataService port = service.getSoapDataServicePort();
        List<Integer> lst = port.getData(student, qCode);
        int sum =0;
        for(int x : lst){
            if(x%2==0) sum += x;
        }
        port.submitDataInt(student, qCode, sum);
        
    }
    
}
