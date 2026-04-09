package collections;

// CLASSE ABSTRATA: não pode ser instanciada diretamente.
// Serve como "molde" para todos os tipos de carro.
// Qualquer classe que herdar de Carro DEVE implementar getMarca().
public abstract class Carro {

    // Atributos protegidos: visíveis nas subclasses (Honda, Toyota, Fiat)
    protected String modelo;
    protected int ano;

    // Construtor: toda subclasse chama este via super(modelo, ano)
    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    // Getters padrão
    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    // MÉTODO ABSTRATO: obriga cada subclasse a dizer qual é sua marca
    public abstract String getMarca();

    // toString(): representação textual do objeto, usada no System.out.println()
    @Override
    public String toString() {
        return getMarca() + " " + modelo + " (" + ano + ")";
    }
}
