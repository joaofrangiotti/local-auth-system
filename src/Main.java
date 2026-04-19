import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserRepository repository = new UserRepository("data/users.txt");
        AuthService authService = new AuthService(repository);
        Scanner scanner = new Scanner(System.in);

        boolean running = true;
        while (running) {
            printMenu();
            String option = scanner.nextLine().trim();

            switch (option) {
                case "1":
                    register(scanner, authService);
                    break;
                case "2":
                    login(scanner, authService);
                    break;
                case "0":
                    running = false;
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== LOCAL AUTH SYSTEM ===");
        System.out.println("1 - Cadastrar usuario");
        System.out.println("2 - Fazer login");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opcao: ");
    }

    private static void register(Scanner scanner, AuthService authService) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        String message = authService.register(nome, email, senha);
        System.out.println(message);
    }

    private static void login(Scanner scanner, AuthService authService) {
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        String message = authService.login(email, senha);
        System.out.println(message);
    }
}
