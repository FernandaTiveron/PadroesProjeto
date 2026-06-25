import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private List<Observer> observers = new ArrayList<>();

    public void adicionarUsuario(Observer obs) {
        observers.add(obs);
    }

    public void removerUsuario(Observer obs) {
        observers.remove(obs);
    }

    public void emprestarLivro(String livro) {
        notificarTodos("Livro emprestado: " + livro);
    }

    private void notificarTodos(String msg) {
        for (Observer obs : observers) {
            obs.notificar(msg);
        }
    }
}