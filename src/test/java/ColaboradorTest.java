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
}
