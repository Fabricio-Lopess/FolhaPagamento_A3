import org.example.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ColaboradorTest {

    @Test
    void deveCalcularSalarioFinalDeColaboradorPadrao() {

        // Cria um colaborador padrão
        ColaboradorPadrao ana = new ColaboradorPadrao(1001, "Ana Souza", 3000.00);

        // Calcula o salário final
        double salarioFinal = ana.calcularSalarioFinal();

        // Verifica se o salário final corresponde ao salário-base
        assertEquals(3000.00, salarioFinal, 0.001);
    }
    @Test
    void deveCalcularSalarioFinalDeColaboradorComissionado() {

        // Cria um colaborador comissionado
        ColaboradorComissionado bruno = new ColaboradorComissionado(
                1002,
                "Bruno Lima",
                2000.00,
                10000.00,
                5.00
        );

        // Calcula o salário final
        double salarioFinal = bruno.calcularSalarioFinal();

        // Verifica se o salário final está correto
        assertEquals(2500.00, salarioFinal, 0.001);
    }
    @Test
    void deveCalcularSalarioFinalDeColaboradorProducao() {

        // Cria uma colaboradora de produção
        ColaboradorProducao carla = new ColaboradorProducao(
                1003,
                "Carla Dias",
                1800.00,
                200,
                2.50
        );

        // Calcula o salário final
        double salarioFinal = carla.calcularSalarioFinal();

        // Verifica se o salário final está correto
        assertEquals(2300.00, salarioFinal, 0.001);
    }
}
