package main;

public class VeiculoVisitor implements Visitor {

    public String exibir(Veiculo veiculo) {
        return veiculo.aceitar(this);
    }

    @Override
    public String exibirCarro(Carro carro) {
        return "Carro{" +
                "placa='" + carro.getPlaca() + '\'' +
                ", modelo='" + carro.getModelo() + '\'' +
                ", categoria=" + carro.getNomeCategoria() +
                '}';
    }

    @Override
    public String exibirMoto(Moto moto) {
        return "Moto{" +
                "placa='" + moto.getPlaca() + '\'' +
                ", modelo='" + moto.getModelo() + '\'' +
                ", cilindradas=" + moto.getCilindradas() +
                '}';
    }

    @Override
    public String exibirCaminhao(Caminhao caminhao) {
        return "Caminhao{" +
                "placa='" + caminhao.getPlaca() + '\'' +
                ", modelo='" + caminhao.getModelo() + '\'' +
                ", capacidadeCarga=" + caminhao.getCapacidadeCarga() +
                '}';
    }
}