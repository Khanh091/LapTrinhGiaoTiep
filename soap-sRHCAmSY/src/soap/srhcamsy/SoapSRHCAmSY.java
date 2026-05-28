/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.srhcamsy;

import ptit.dblab.judge.network.server.soap.CharacterService;
import ptit.dblab.judge.network.server.soap.SoapCharacterService;

/**
 *
 * @author ADMIN
 */
public class SoapSRHCAmSY {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String student = "B22DCCN451";
        String qCode= "sRHCAmSY";
        CharacterService service = new CharacterService();
        SoapCharacterService port = service.getSoapCharacterServicePort();
        String s = port.requestString(student, qCode);
        System.out.println(s);
        s = s.replaceAll("[^a-zA-Z0-9 ]","");
        s = s.toLowerCase();
        s = s.replaceAll("\\s+", "-");
        port.submitString(student, qCode, s);
    }
    
}
