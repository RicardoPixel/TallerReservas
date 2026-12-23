# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el espacio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa del estudiante, cuando solicita cancelarla dentro del tiempo permitido, entonces la reserva se cancela y el laboratorio vuelve a estar libre en ese horario. [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar?]
- **CA-07 · Cancelación tardía.** Dado una reserva activa, cuando un estudiante intenta cancelarla fuera del tiempo permitido, entonces el sistema rechaza la cancelación con el mensaje exacto. [NECESITA ACLARACIÓN: ¿cuál es el mensaje exacto de rechazo por cancelación tardía?]
- **CA-08 · Reserva de otro estudiante.** Dado una reserva registrada a nombre de otro estudiante, cuando alguien intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje exacto. [NECESITA ACLARACIÓN: ¿qué excepción y qué mensaje exacto se muestra si la reserva no pertenece al estudiante?]
- **CA-09 · Reserva inexistente o ya cancelada.** Dado un identificador de reserva que no existe o ya fue cancelado, cuando se intenta cancelar, entonces el sistema rechaza la cancelación con el mensaje exacto. [NECESITA ACLARACIÓN: ¿qué excepción y qué mensaje exacto se muestra para reserva inexistente o ya cancelada?]

## Fuera de alcance

- Cancelaciones masivas o de todo un horario por administración.
- Reprogramación directa en un solo paso sin cancelar/reservar.
