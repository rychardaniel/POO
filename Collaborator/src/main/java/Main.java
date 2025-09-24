import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        var scanner = new Scanner(System.in);
//
//        System.out.println("Enter your name: ");
//        var name = scanner.nextLine();

        var provider1 = new Provider("Rychard", 44, 12.5);
        var effective1 = new Effective("Uini", PositionLevel.Pleno);

        provider1.folderPrint();
        effective1.folderPrint();

        }
    }
