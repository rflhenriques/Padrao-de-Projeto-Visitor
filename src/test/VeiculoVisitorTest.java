package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoVisitorTest {

    @Test
    void deveExibirCarro() {
        Carro carro = new Carro("ABC-1234", "Civic", new Categoria("Sedan"));

        VeiculoVisitor visitor = new VeiculoVisitor();
        assertEquals("Carro{placa='ABC-1234', modelo='Civic', categoria=Sedan}", visitor.exibir(carro));
    }

    @Test
    void deveExibirMoto() {
        Moto moto = new Moto("XYZ-9876", "CB 500F", 500);

        VeiculoVisitor visitor = new VeiculoVisitor();
        assertEquals("Moto{placa='XYZ-9876', modelo='CB 500F', cilindradas=500}", visitor.exibir(moto));
    }

    @Test
    void deveExibirCaminhao() {
        Caminhao caminhao = new Caminhao("DEF-5678", "FH 540", 30000.0f);

        VeiculoVisitor visitor = new VeiculoVisitor();
        assertEquals("Caminhao{placa='DEF-5678', modelo='FH 540', capacidadeCarga=30000.0}", visitor.exibir(caminhao));
    }
}