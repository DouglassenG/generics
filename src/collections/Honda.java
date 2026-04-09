package collections;

// CLASSE CONCRETA: herda de Carro e implementa getMarca()
// "extends Carro" significa que Honda É UM Carro (herança)
public class Honda extends Carro {

    public Honda(String modelo, int ano) {
        // super() chama o construtor da classe pai (Carro)
        super(modelo, ano);
    }

    // Implementação obrigatória do método abstrato
    @Override
    public String getMarca() {
        return "Honda";
    }
}
