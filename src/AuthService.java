import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AuthService {
    private final UserRepository repository;
    private final List<User> users;

    public AuthService(UserRepository repository) {
        this.repository = repository;
        this.users = new ArrayList<>(repository.load());
    }

    public String register(String nome, String email, String senha) {
        if (nome.isBlank() || email.isBlank() || senha.isBlank()) {
            return "Todos os campos sao obrigatorios.";
        }

        if (!email.contains("@") || !email.contains(".")) {
            return "Email invalido.";
        }

        if (senha.length() < 6) {
            return "Senha deve ter pelo menos 6 caracteres.";
        }

        if (findByEmail(email).isPresent()) {
            return "Email ja cadastrado.";
        }

        String passwordHash = PasswordUtils.hash(senha);
        users.add(new User(nome, email, passwordHash));
        repository.save(users);
        return "Usuario cadastrado com sucesso.";
    }

    public String login(String email, String senha) {
        Optional<User> user = findByEmail(email);
        if (user.isEmpty()) {
            return "Login invalido: usuario nao encontrado.";
        }

        String passwordHash = PasswordUtils.hash(senha);
        if (!user.get().getSenhaHash().equals(passwordHash)) {
            return "Login invalido: senha incorreta.";
        }

        return "Login realizado com sucesso. Bem-vindo, " + user.get().getNome() + "!";
    }

    private Optional<User> findByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }
}
