# Plan técnico · HU-02 Cancelar reserva

## Método principal

En `ServicioReservas` (las reglas de negocio viven ahí y la hora actual se recibe por parámetro):

- `cancelar(int idReserva, String estudiante, LocalDateTime ahora)`

## Excepciones por rechazo (por confirmar en Misión 2/3)

- `CA-06`: sin excepción; marca la reserva como cancelada y libera el horario.
- `CA-07`: `IllegalStateException` o `IllegalArgumentException` (confirmar con la docente y alinear con `HU-01`).
- `CA-08`: `SecurityException` o `IllegalArgumentException` (confirmar con la docente).
- `CA-09`: `IllegalArgumentException` o `NoSuchElementException` (confirmar con la docente).
