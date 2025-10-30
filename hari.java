
package PBOP4;

import java.util.Scanner;

public class hari {
    int h;
    
    Scanner input = new Scanner(System.in);
    
    String hari(int h){
        if(h == 1){
            return "Senin";
        }else if(h == 2){
            return "Selasa";
        }else if(h == 3){
            return "Selasa";
        }else if(h == 4){
            return "Selasa";
        }else if(h == 5){
            return "Selasa";
        }else if(h == 6){
            return "Selasa";
        }else if(h == 7){
            return "Selasa";
        }else{
            return "diluar dari 1-7";
        }
    }
    
    public void tampil(){
        System.out.println(h + "=" + hari(h));
    }
}
