
package test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while(true){
            char volba = nactiVolbu(scanner);
            if (volba == 'n'){
                System.out.println("ne");
                break;
            }
            System.out.println("ano");
            List<Integer> prvni = nactiPosloupnost(scanner);
            System.out.println(prvni);
            List<Integer> druhy = nactiPosloupnost(scanner);
            System.out.println(druhy);
            System.out.println("Nejdelsi společny usek ma delku " + nejdelsiSpolecnyUsek(prvni, druhy));
            System.out.println();
        }
        scanner.close();
    }
    public static char nactiVolbu(Scanner scanner){
        while(true){
            System.out.println("Pokračovat v zadávání? (a/n)");
            String vstup = scanner.next().toLowerCase();
            if (vstup.equals("a") || vstup.equals("n")){
                return vstup.charAt(0);
            }
        }
    }
    public static List<Integer> nactiPosloupnost(Scanner scanner){
        List<Integer> posloupnost  = new ArrayList<>();
        while(true){
            int cislo = scanner.nextInt();
            if (cislo < 0){
                break;
            }
            posloupnost.add(cislo);
        }
        return posloupnost;
    }
    public static int nejdelsiSpolecnyUsek(List<Integer> a, List<Integer> b){
        int n = a.size();
        int m = b.size();
        int[][] dp = new int[n+1][m+1];
        int maxDelka = 0;
        
        for (int i = 1; i<=n;i++){
            for (int j = 1; j<=m;j++){
                if (a.get(i-1).equals(b.get(j-1))){
                    dp[i][j] = dp[i-1][j-1] + 1;
                    if (dp[i][j] > maxDelka){
                        maxDelka = dp[i][j];
                    }
                }
            }
        }
        return maxDelka;
    }
}
