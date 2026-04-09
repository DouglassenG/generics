package collections;

// CLASSE CONCRETA: herda de Carro e implementa getMarca()
public class Toyota extends Carro {

    public Toyota(String modelo, int ano) {
        super(modelo, ano);
    }

    @Override
    public String getMarca() {
        return "Toyota";
    }
}
