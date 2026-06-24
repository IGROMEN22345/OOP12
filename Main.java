import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введіть звідки зчитати:");
        String read_file = sc.nextLine();

        System.out.println("Введіть куди записувати:");
        String write_file = sc.nextLine();

        System.out.println("Введіть рівень логування (наприклад, ERROR, INFO):");
        String target = sc.nextLine();

        SevereLogFilter severeLogFilter = new SevereLogFilter();
        severeLogFilter.logFilter.filter(read_file, write_file, LogLevel.valueOf(target.toUpperCase()));

        System.out.println("Фільтрацію завершено.");
    }
}