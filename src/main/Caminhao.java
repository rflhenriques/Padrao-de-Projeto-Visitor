package main;

public class Caminhao implements Veiculo {

    private String placa;
    private String modelo;
    private float capacidadeCarga;

    public Caminhao(String placa, String modelo, float capacidadeCarga) {
        this.placa = placa;
        this.modelo = modelo;
        this.capacidadeCarga = capacidadeCarga;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public float getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public String aceitar(Visitor visitor) {
        return visitor.exibirCaminhao(this);
    }
}