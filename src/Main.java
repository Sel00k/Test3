import java.util.Scanner;

public class Main {
    public static void main( String[] args ) {

// 1111

        Scanner scanner = new Scanner( System.in );
        System.out.printf( "Ваше имя : " );
        String name = scanner.nextLine();
        System.out.printf("Привет, %s!\n" , name );
    }
}