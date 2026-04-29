import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Veiculo> lista = new ArrayList<>();
        lista.add(new Carro("XXXX", "audi",4));
        lista.add(new Moto("YYYY", "Honda",1200));
        lista.add(new Carro("SSSS", "BMW",4));
        lista.add(new Moto("VVVV", "Yamaha",1600));

        for (Veiculo veiculo : lista){
            System.out.println(veiculo);
        }
    }
}
