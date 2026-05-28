/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication29;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author ADMIN
 */
public class JavaApplication29 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String s = "payment ticket payment ticket refund";
        Map<String,Integer> map = new HashMap<>();
        s = s.replaceAll("[^a-zA-Z0-9 ]", "");
        s=s.toLowerCase();
        String split[] = s.split("\\s+");
        List<String> lst = new ArrayList<>();
        for(int i =0;i<split.length-1;i++){
            String str = split[i]+"_"+split[i+1];
            lst.add(str);
        }
        for(String item : lst){
            if(!map.containsKey(item)){
                map.put(item, 1);
            } else {
                map.put(item, map.get(item)+1);
            }
        }
        List<Map.Entry<String,Integer>> lst2 = new ArrayList<>(map.entrySet());
        lst2.sort((a,b)->{
            if(a.getValue()!=b.getValue()){
                return b.getValue()-a.getValue();
                
            }
            return a.getKey().compareTo(b.getKey());
        });
        List<String> res = new ArrayList<>();
        String mes ="";
        for(int i=0;i<Math.min(3, lst2.size());i++){
             mes += lst2.get(i).getKey() + "="+ lst2.get(i).getValue();
            if(i!=Math.min(3, lst2.size())-1){
                mes+="|";
            }
        }
           System.out.println(mes);
     
        
        
    }
    
}
