
package PBOP4;

import java.util.Scanner;

public class gg {
    int a;
    
    Scanner input = new Scanner(System.in);
    
    String gg(int a){
        if(a % 2 == 0){
            return "Genap";
        }else{
            return "Ganjil";
        }
    }
    public void tampil(){
        System.out.println("Input angka");
        this.a = input.nextInt();
        System.out.println("Angka : " + a + " adalah bilangan " + gg(a) );
    }
}
