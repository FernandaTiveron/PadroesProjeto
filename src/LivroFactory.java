public class LivroFactory {

    public static Livro criarLivro(String tipo) {

        if (tipo.equalsIgnoreCase("tech")) {
            return new Livro("Java Moderno", "Autor Tech", 2023);

        } else if (tipo.equalsIgnoreCase("classico")) {
            return new Livro("Dom Casmurro", "Machado de Assis", 1899);

        } else {
            return new Livro("Livro Genérico", "Desconhecido", 2000);
        }
    }
}