import java.util.Scanner;
public class tut6_switchcase {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
    System.out.println("Choose your requirement and enter the number:" +
            "\n 1. Find name of Authors" +
            "\n 2. Find name of Title" +
            "\n 3. Find year publishing " +
            "\n 4. Find name of book");
    int a = sc.nextInt();
    switch (a)
    {
        case 1:
            System.out.println("Find name of Authors");
            break;
        case 2:
            System.out.println("Find name of Title");
            break;
        case 3:
            System.out.println("Find year publishing");
            break;
        case 4:
            System.out.println("Find name of book");
            break;
        default:
            System.out.println("No result");
        }

    }
}
