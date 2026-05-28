/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.sd1uvf9n;

import static java.lang.Math.sqrt;
import java.util.List;
import ptit.dblab.judge.network.server.soap.DataService;
import ptit.dblab.judge.network.server.soap.SoapDataService;

/**
 *
 * @author ADMIN
 */
public class SoapSD1uvf9N {

    public static int check(int a){
        if(a<2) return 0;
        else {
            for(int i=2;i<=sqrt(a);i++){
                if(a%i==0){
                    return 0;
                }
            }
            return 1;
        }
    }
    public static void main(String[] args) {
        String student = "B22DCCN451";
        String qCode = "SD1uvf9N";
        DataService service = new DataService();
        SoapDataService port = service.getSoapDataServicePort();
        List<Integer> lst = port.getData(student, qCode);
        int cnt = 0;
        int sum =0;
        int k=0;
        for(int item : lst){
            if(check(item)==1){
                cnt++;
            }
            sum += (k+1)*lst.get(k);
            k++;
        }
        String s = "primeCount=" + String.valueOf(cnt) + ";checksum="+ String.valueOf(sum);
        port.submitDataString(student, qCode, s);
    }
    
}
