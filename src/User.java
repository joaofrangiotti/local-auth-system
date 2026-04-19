public class User {
    private final String nome;
    private final String email;
    private final String senhaHash;

    public User(String nome, String email, String senhaHash) {
        this.nome = nome;
        this.email = email;
        this.senhaHash = senhaHash;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenhaHash() {
        return senhaHash;
    }

    public String toFileLine() {
        return sanitize(nome) + "|" + sanitize(email) + "|" + senhaHash;
    }

    public static User fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 3) {
            throw new IllegalArgumentException("Linha invalida: " + line);
        }

        return new User(desanitize(parts[0]), desanitize(parts[1]), parts[2]);
    }

    private static String sanitize(String value) {
        return value.replace("\\", "\\\\").replace("|", "\\p");
    }

    private static String desanitize(String value) {
        StringBuilder result = new StringBuilder();
        boolean escape = false;

        for (char c : value.toCharArray()) {
            if (escape) {
                if (c == 'p') {
                    result.append('|');
                } else {
                    result.append(c);
                }
                escape = false;
            } else if (c == '\\') {
                escape = true;
            } else {
                result.append(c);
            }
        }

        if (escape) {
            result.append('\\');
        }

        return result.toString();
    }
}
