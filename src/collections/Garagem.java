package collections;

import java.util.ArrayList;
import java.util.List;

// CLASSE GENÉRICA: o <T extends Carro> é o coração dos Generics aqui.
// T é um "tipo parametrizado" — definido na hora de criar a garagem.
// "extends Carro" é o BOUND (limite): só aceita Carro ou subclasses dele.
//
// Exemplos:
//   Garagem<Carro>   → aceita qualquer carro
//   Garagem<Honda>   → aceita apenas Honda
//   Garagem<String>  → ERRO de compilação (String não extends Carro)
public class Garagem<T extends Carro> {

    // COLLECTION: List é uma interface; ArrayList é a implementação usada aqui.
    // List<T> garante que só o tipo T correto pode ser adicionado.
    private List<T> carros = new ArrayList<>();

    // Adiciona um carro do tipo T na lista
    public void adicionar(T carro) {
        carros.add(carro);
    }

    // Percorre a lista e imprime cada carro (usa o toString() de Carro)
    public void listarTodos() {
        for (T carro : carros) {
            System.out.println(carro);
        }
    }

    // Retorna o número total de carros na garagem
    public int total() {
        return carros.size();
    }
}
