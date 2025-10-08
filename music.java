import java.util.Scanner;

public class MusicApp {
    public static void main(String[] args) {
        String selectedGenre = chooseGenre();
        System.out.println("Вы выбрали: " + selectedGenre);
    }

    public static String chooseGenre() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите жанр музыки:");
        System.out.println("1. Рэп");
        System.out.println("2. Рок");
        System.out.println("3. Классика");
        System.out.print("Ваш выбор (1-3): ");

        int choice = scanner.nextInt();
        String genre;

        switch(choice) {
            case 1:
                genre = "Рэп";
                break;
            case 2:
                genre = "Рок";
                break;
            case 3:
                genre = "Классика";
                break;
            default:
                System.out.println("Неверный выбор, установлен жанр по умолчанию: Рок");
                genre = "Рок";
        }

        return genre;
    }
}