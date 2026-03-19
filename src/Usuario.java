public class Usuario {
    private int id;
    private String nome;
    private int idade;
    private String email;

    public Usuario(int id, String nome, int idade, String email) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.email = email;
    }

    public static Usuario fromLinha(String linha) {
        String[] partes = linha.split(";");

        if (partes.length != 4) {
            throw new IllegalArgumentException("Linha inválida: " + linha);
        }

        int id = Integer.parseInt(partes[0].trim());
        String nome = partes[1].trim();
        int idade = Integer.parseInt(partes[2].trim());
        String email = partes[3].trim();

        return new Usuario(id, nome, idade, email);
    }

    public String toXml() {
        return "<usuario>\n" +
                "  <id>" + id + "</id>\n" +
                "  <nome>" + escapeXml(nome) + "</nome>\n" +
                "  <idade>" + idade + "</idade>\n" +
                "  <email>" + escapeXml(email) + "</email>\n" +
                "</usuario>";
    }

    private String escapeXml(String valor) {
        return valor
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                ", email='" + email + '\'' +
                '}';
    }
}