import java.util.Scanner;

void main() {
    Scanner scanner = new Scanner(System.in);

    int secretNumber = 7;
    System.out.print("Угадай число: ");
    int guess = scanner.nextInt();
    int attempts = 1;

    while (guess != secretNumber) {
        if (guess < secretNumber) {
            System.out.println("Загаданное число больше");
        } else {
            System.out.println("Загаданное число меньше");
        }
        System.out.print("Попробуй еще раз: ");
        guess = scanner.nextInt();
        attempts++;
    }
    System.out.print("Угадано! Попыток: " + attempts);
    scanner.close();
}