package main;

public class Carro implements Veiculo {

    private String placa;
    private String modelo;
    private Categoria categoria;

    public Carro(String placa, String modelo, Categoria categoria) {
        this.placa = placa;
        this.modelo = modelo;
        this.categoria = categoria;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public String getNomeCategoria() {
        return this.categoria.getNome();
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirCarro(this);
    }
}