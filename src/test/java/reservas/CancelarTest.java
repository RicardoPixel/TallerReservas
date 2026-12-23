package reservas;

import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class CancelarTest {

    private ServicioReservas servicio;
    private LocalDateTime inicioJueves;

    @Before
    public void setUp() {
        servicio = new ServicioReservas();
        inicioJueves = LocalDateTime.of(2026, 12, 10, 10, 0);
    }

    @Test
    public void cancelarConUnaHoraDeAnticipacionLiberaLaboratorioYLimite() {
        // Verifica: CA-06
        Reserva r1 = servicio.reservar("ana", "LAB-1", inicioJueves, 2);
        LocalDateTime ahoraExacto = LocalDateTime.of(2026, 12, 10, 9, 0);

        servicio.cancelar(r1.getId(), "ana", ahoraExacto);

        assertTrue(servicio.estaLibre("LAB-1", inicioJueves, inicioJueves.plusHours(2)));
        assertEquals(0, servicio.reservasDe("ana").size());
        assertNull(servicio.buscar(r1.getId()));
    }

    @Test
    public void cancelarConMenosDeUnaHoraDeAnticipacionSeRechaza() {
        // Verifica: CA-07
        Reserva r1 = servicio.reservar("ana", "LAB-1", inicioJueves, 2);
        LocalDateTime ahoraTarde = LocalDateTime.of(2026, 12, 10, 9, 30);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(r1.getId(), "ana", ahoraTarde)
        );

        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación.", ex.getMessage());
        assertFalse(servicio.estaLibre("LAB-1", inicioJueves, inicioJueves.plusHours(2)));
        assertEquals(1, servicio.reservasDe("ana").size());
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        Reserva r1 = servicio.reservar("ana", "LAB-1", inicioJueves, 1);
        LocalDateTime ahoraTemprano = LocalDateTime.of(2026, 12, 10, 8, 0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(r1.getId(), "luis", ahoraTemprano)
        );

        assertEquals("Solo quien hizo la reserva puede cancelarla", ex.getMessage());
        assertFalse(servicio.estaLibre("LAB-1", inicioJueves, inicioJueves.plusHours(1)));
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        LocalDateTime ahoraTemprano = LocalDateTime.of(2026, 12, 10, 8, 0);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> servicio.cancelar(999, "ana", ahoraTemprano)
        );

        assertEquals("La reserva no existe.", ex.getMessage());
    }
}
