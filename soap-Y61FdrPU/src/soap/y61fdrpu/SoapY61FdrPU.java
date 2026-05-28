package soap.y61fdrpu;

import java.util.List;
import ptit.dblab.judge.network.server.soap.DataService;
import ptit.dblab.judge.network.server.soap.SoapDataService;

public class SoapY61FdrPU {

    public static void main(String[] args) {

        String studentCode = "B22DCCN451";
        String qCode = "Y61FdrPU";

        DataService service = new DataService();

        SoapDataService port =
                service.getSoapDataServicePort();

        List<Integer> lst =
                port.getData(studentCode, qCode);

        int sum = 0;

        for (int x : lst) {
            sum += x;
        }

        System.out.println(lst);
        System.out.println(sum);

        port.submitDataInt(studentCode, qCode, sum);
    }
}