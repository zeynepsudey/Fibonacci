import java.util.Scanner;
public class fibonacci {
    public static void main(String[] args) {

        int eleman;

        Scanner inp = new Scanner(System.in);

        System.out.print("Eleman sayısı giriniz : ");
        eleman = inp.nextInt();

        int a = 0, b = 1;

        System.out.print(a + " " + b + " ");

        for(int i=2; i<=eleman; i++){
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
    }
}
