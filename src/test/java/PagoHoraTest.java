
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

class PagoHoraTest {

    @org.junit.jupiter.api.Test
    @DisplayName("calcular pago * hora")
    void calcular() {
        assertEquals(390,PagoHora.calcular(26,15));
    }
}