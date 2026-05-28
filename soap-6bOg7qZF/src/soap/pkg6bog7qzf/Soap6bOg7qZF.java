/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package soap.pkg6bog7qzf;

import ptit.dblab.judge.network.server.soap.ObjectService;
import ptit.dblab.judge.network.server.soap.ProductY;
import ptit.dblab.judge.network.server.soap.SoapObjectService;

/**
 *
 * @author ADMIN
 */
public class Soap6bOg7qZF {
    public static void main(String[] args) {
        String student = "B22DCCN451";
        String qCode = "NbOMozq4";
        ObjectService service = new ObjectService();
        SoapObjectService port = service.getSoapObjectServicePort();
        ProductY pro = port.requestProductY(student, qCode);
        System.out.println(pro.getDiscount());
        float finalPrice =  pro.getPrice() * (1 + pro.getTaxRate()/ 100) - pro.getDiscount() ;
        pro.setFinalPrice(finalPrice);
        port.submitProductY(student, qCode, pro);
    }   
    
}
