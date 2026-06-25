public class Main {

    public static void main(String[] args) {

        // ===== SINGLETON =====
        Config config = Config.getInstance();
        System.out.println("Sistema: " + config.getNomeSistema());

        // ===== FACTORY =====
        Livro l1 = LivroFactory.criarLivro("tech");
        Livro l2 = LivroFactory.criarLivro("classico");

        System.out.println("\nLivros criados:");
        System.out.println(l1);
        System.out.println(l2);

        // ===== OBSERVER =====
        Biblioteca biblioteca = new Biblioteca();

        Usuario u1 = new Usuario("Fernanda");
        Usuario u2 = new Usuario("João");

        biblioteca.adicionarUsuario(u1);
        biblioteca.adicionarUsuario(u2);

        System.out.println("\nEmpréstimo:");
        biblioteca.emprestarLivro("Java Moderno");
    }
}
