import model.Lista;
import java.util.Stack;

public class Main {

    public static void main(String[] args) throws Exception {

        Lista<Integer> lista = new Lista<>();

        // Lista L
        int[] valores = {3, 5, 18, 12, 9, 7, 6, 2, 13, 4, 16};

        for (int v : valores) {
            lista.addLast(v);
        }

        System.out.println("Lista original:");
        exibir(lista);

        inverter(lista);

        System.out.println("\nLista invertida:");
        exibir(lista);
    }

    // inverter (com pilha - mais seguro)
    public static void inverter(Lista<Integer> lista) throws Exception {

        Stack<Integer> pilha = new Stack<>();

        // empilha
        for (int i = 0; i < lista.size(); i++) {
            pilha.push(lista.get(i));
        }

        // limpa lista
        int tamanho = lista.size();
        for (int i = 0; i < tamanho; i++) {
            lista.removeFirst();
        }

        // reinsere invertido
        while (!pilha.isEmpty()) {
            lista.addLast(pilha.pop());
        }
    }

    // exibir
    public static void exibir(Lista<Integer> lista) throws Exception {
        for (int i = 0; i < lista.size(); i++) {
            System.out.print(lista.get(i) + " ");
        }
    }
}