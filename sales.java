
package PBOP4;

import java.util.Scanner;


public class sales {
    int pendapatan;
    
    Scanner input = new Scanner(System.in);
    
    int penghasilan(int jasa, double komisi){
        return (int) (jasa + pendapatan * komisi / 100);
    }
    public void tampil(){
        System.out.println("\nMasukan pendapatn : ");
        this.pendapatan = input.nextInt();
        if(pendapatan == 2000000){
            System.out.println("Pendapatan & Jasa Sales : " + penghasilan(100000, 10));
        }else if(pendapatan > 5000000){
            System.out.println("Pendapatan & Jasa Sales : " + penghasilan(200000, 10));
        }else if(pendapatan > 5000000){
            System.out.println("Pendapatan & Jasa Sales : " + penghasilan(200000, 10));
        }else{
            System.out.println("Salesman Honorer wkwk");
        }
    }
}