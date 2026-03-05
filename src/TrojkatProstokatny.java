import java.util.Scanner;

/**
 * 4. Wzorując się na przykładzie1, napisz program TrojkatProstokatny, który poprosi
 * użytkownika o wpisanie kolejno
 * • dwóch przyprostokątnych trójkąta prostokątnego a, b
 * • przeciwprostokątnej trójkąta prostokątnego c
 * a następnie sprawdzi czy a2 + b2 == c2
 * • jeżeli warunek jest prawdziwy wypisze: "Parametry opisują trójkąt
 * prostokątny”
 * • W przeciwnym wypadku wypisze: "Parametry nie opisują trójkąta
 * prostokątnego”
 * Za pomocą komentarza wieloliniowego skomentuj działanie programu tuż przed nazwą
 * klasy określającą nazwę pliku. Za pomocą komentarza jednoliniowego opisz działanie
 * instrukcji warunkowej.
 */

public class TrojkatProstokatny {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Wpisz pierwszy bok przyprostokątny trójkąta:");
        int a = scanner.nextInt();
        System.out.print("Wpisz drugi bok przyprostokątny trójkąta:");
        int b = scanner.nextInt();
        System.out.print("Wpisz przeciwprostokątną trójkąta:");
        int c = scanner.nextInt();
        System.out.println("-----------------------------------------------------------");

        boolean czy = (a * a + b * b == c * c);
//        System.out.println("czy = " + czy);

        if (czy)
            System.out.println("Parametry opisują trójkąt prostokątny.");
        else
            System.out.println("Parametry nie opisują trójkąta prostokątnego.");

//        Operator warunkowy
        String info = czy ? "Parametry opisują trójkąt prostokątny." : "Parametry nie opisują trójkąta prostokątnego.";
        System.out.println(info);
    }
}
