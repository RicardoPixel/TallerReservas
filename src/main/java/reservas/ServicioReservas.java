package reservas;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ServicioReservas {

    public static final int HORA_APERTURA = 7;
    public static final int HORA_CIERRE = 21;
    public static final int MAX_RESERVAS_POR_ESTUDIANTE = 2;

    private final List<Reserva> reservas = new ArrayList<>();
    private int siguienteId = 1;

    public Reserva reservar(String estudiante, String laboratorio, LocalDateTime inicio, int horas) {
        if (horas < 1 || horas > 2) {
            throw new IllegalArgumentException("La reserva debe durar 1 o 2 horas");
        }
        LocalDateTime fin = inicio.plusHours(horas);

        boolean empiezaATiempo = inicio.getHour() >= HORA_APERTURA && inicio.getMinute() == 0;
        boolean terminaATiempo = !fin.isAfter(inicio.toLocalDate().atTime(HORA_CIERRE, 0));
        if (!empiezaATiempo || !terminaATiempo) {
            throw new IllegalArgumentException("Las reservas son en horas exactas entre las 07:00 y las 21:00");
        }

        for (Reserva r : reservas) {
            if (r.getLaboratorio().equals(laboratorio) && r.seCruzaCon(inicio, fin)) {
                throw new IllegalStateException("El laboratorio ya está reservado en ese horario");
            }
        }

        if (reservasDe(estudiante).size() >= MAX_RESERVAS_POR_ESTUDIANTE) {
            throw new IllegalStateException("Ya tienes el máximo de " + MAX_RESERVAS_POR_ESTUDIANTE + " reservas");
        }

        Reserva nueva = new Reserva(siguienteId++, estudiante, laboratorio, inicio, fin);
        reservas.add(nueva);
        return nueva;
    }

    public List<Reserva> reservasDe(String estudiante) {
        List<Reserva> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getEstudiante().equals(estudiante)) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    public Reserva buscar(int idReserva) {
        for (Reserva r : reservas) {
            if (r.getId() == idReserva) {
                return r;
            }
        }
        return null;
    }

    public boolean estaLibre(String laboratorio, LocalDateTime inicio, LocalDateTime fin) {
        for (Reserva r : reservas) {
            if (r.getLaboratorio().equals(laboratorio) && r.seCruzaCon(inicio, fin)) {
                return false;
            }
        }
        return true;
    }

    // Decisión adivinada por la IA ante una frase vaga:
    public void cancelar(int idReserva, String estudiante, LocalDateTime ahora) {
        Iterator<Reserva> it = reservas.iterator();
        while (it.hasNext()) {
            Reserva r = it.next();
            if (r.getId() == idReserva) {
                if (!r.getEstudiante().equals(estudiante)) {
                    throw new IllegalArgumentException("No puedes cancelar una reserva ajena");
                }
                if (ahora.isAfter(r.getInicio().minusHours(2))) {
                    throw new IllegalStateException("Cancelación fuera de plazo");
                }
                it.remove();
                return;
            }
        }
        throw new IllegalArgumentException("Reserva no encontrada");
    }
}
