import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner parol = new Scanner(System.in);
        System.out.print("Parolu daxil edin:");
        String a = parol.next();
        while(a == "java123") {
            System.out.println("Parol duzgundur");
        }
    }
}