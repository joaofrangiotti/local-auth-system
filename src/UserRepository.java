import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private final Path filePath;

    public UserRepository(String filePath) {
        this.filePath = Paths.get(filePath);
    }

    public List<User> load() {
        List<User> users = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return users;
        }

        try {
            List<String> lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
            for (String line : lines) {
                if (line.isBlank()) {
                    continue;
                }
                users.add(User.fromFileLine(line));
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar usuarios.", e);
        }

        return users;
    }

    public void save(List<User> users) {
        List<String> lines = new ArrayList<>();
        for (User user : users) {
            lines.add(user.toFileLine());
        }

        try {
            Path parent = filePath.getParent();
            if (parent != null && !Files.exists(parent)) {
                Files.createDirectories(parent);
            }
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar usuarios.", e);
        }
    }
}
