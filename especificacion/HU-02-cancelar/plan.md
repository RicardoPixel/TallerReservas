# Plan técnico · HU-02 Cancelar reserva

## Método principal

En `ServicioReservas` (reglas de negocio en el servicio y hora actual recibida por parámetro):

- `cancelar(int idReserva, String estudiante, LocalDateTime ahora)`

## Excepciones por rechazo

- `CA-06`: sin excepción; marca la reserva como cancelada, libera el horario y la excluye del conteo del límite del estudiante.
- `CA-07`: lanza `IllegalArgumentException` con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación.».
- `CA-08`: lanza `IllegalArgumentException` con el mensaje «Solo quien hizo la reserva puede cancelarla».
- `CA-09`: lanza `IllegalArgumentException` con el mensaje «La reserva no existe.».
