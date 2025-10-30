
package PBOP4;

import java.util.Scanner;

public class kabisat {
    int tahun;
    
    Scanner input = new Scanner(System.in);
    
    public void tampil(){
        System.out.println("\nMasukan Tahun : ");
        this.tahun = input.nextInt();
        if(tahun % 4 == 0){
            System.out.println(tahun + " Adalah Tahun Kabisat");
        }else{
            System.out.println(tahun + " Bukan Tahun Kabisat");
        }
    }
}
