public abstract class Veiculo {
    protected String placa;
    protected String marca;

    public Veiculo(String placa, String marca) {
        this.placa = placa;
        this.marca = marca;
    }


    public String toString(){
        return placa + " " + marca;
    }

}
