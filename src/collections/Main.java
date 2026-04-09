package collections;

public class Main {

    public static void main(String[] args) {

        // =====================================================
        // GARAGEM GERAL: Garagem<Carro> aceita qualquer carro
        // =====================================================
        Garagem<Carro> garagemGeral = new Garagem<>();

        garagemGeral.adicionar(new Honda("Civic", 2023));
        garagemGeral.adicionar(new Honda("Fit", 2020));
        garagemGeral.adicionar(new Toyota("Corolla", 2024));
        garagemGeral.adicionar(new Fiat("Uno", 2018));
        garagemGeral.adicionar(new Fiat("Argo", 2022));

        System.out.println("=== Garagem Geral ===");
        garagemGeral.listarTodos();
        System.out.println("Total de carros: " + garagemGeral.total());

        System.out.println();

        // =====================================================
        // GARAGEM RESTRITA: Garagem<Honda> só aceita Honda
        // O compilador impede adicionar Toyota ou Fiat aqui!
        // =====================================================
        Garagem<Honda> garagemHonda = new Garagem<>();

        garagemHonda.adicionar(new Honda("Civic", 2023));
        garagemHonda.adicionar(new Honda("HR-V", 2024));

        // ERRO DE COMPILAÇÃO — descomente a linha abaixo para ver:
        // garagemHonda.adicionar(new Fiat("Uno", 2018)); // incompatible types: Fiat cannot be converted to Honda

        System.out.println("=== Garagem Honda ===");
        garagemHonda.listarTodos();
        System.out.println("Total de carros: " + garagemHonda.total());
    }
}
