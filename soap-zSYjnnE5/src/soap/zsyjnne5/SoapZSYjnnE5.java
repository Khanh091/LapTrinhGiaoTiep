/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.zsyjnne5;

import java.util.ArrayList;
import java.util.List;
import ptit.dblab.judge.network.server.soap.CharacterService;
import ptit.dblab.judge.network.server.soap.SoapCharacterService;

/**
 *
 * @author ADMIN
 */
public class SoapZSYjnnE5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String student = "B22DCCN451";
        String qCode = "pJ8StLwL";
        CharacterService service = new CharacterService();
        SoapCharacterService port = service.getSoapCharacterServicePort();
        List<String> lst = port.requestStringArray(student, qCode);
        System.out.println(lst);
        List<String> lst2 = new ArrayList<>();
        String key[] = {"ERROR", "WARN", "INFO"};
        for(String item : lst){
            String split[] = item.split("\\s+");
            String s = "";
            s+= split[0];
            s += " " +split[1];
            s += " email=[EMAIL] phone=[PHONE] token=[TOKEN]";
            s+= " " + split[split.length-1];
            lst2.add(s);
        }
        List<String> lst3 = new ArrayList<>();
        for(String k:key ){
            for(String item: lst2){
                if(item.contains(k)) lst3.add(item);
            }
        }
        port.submitStringArray(student, qCode, lst3);
    }
    
}
