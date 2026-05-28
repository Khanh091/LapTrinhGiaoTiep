/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.wnzqyiin;

import java.util.Collections;
import ptit.dblab.judge.network.server.soap.CharacterService;
import ptit.dblab.judge.network.server.soap.SoapCharacterService;

/**
 *
 * @author ADMIN
 */
public class SoapWNzqYiIN {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String studentCode = "B22DCCN451";
        String qCode = "WNzqYiIN";
        CharacterService service = new CharacterService();
        SoapCharacterService port = service.getSoapCharacterServicePort();
        String str = port.requestString(studentCode, qCode);
        str = new StringBuilder(str).reverse().toString();
        port.submitString(studentCode, qCode, str);
    }
    
}
