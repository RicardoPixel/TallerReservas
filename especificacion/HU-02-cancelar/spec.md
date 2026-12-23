# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva de laboratorio **para** liberar el espacio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa del estudiante, cuando solicita cancelarla con al menos 1 hora de anticipación respecto al inicio (inclusive exactamente 1 hora antes), entonces la reserva se cancela, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado una reserva activa, cuando un estudiante intenta cancelarla con menos de 1 hora de anticipación (o ya iniciada), entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación.».
- **CA-08 · Reserva de otro estudiante.** Dado una reserva registrada a nombre de otro estudiante, cuando alguien intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente o ya cancelada.** Dado un identificador de reserva que no existe (o que ya fue cancelada, si aplica la misma regla), cuando se intenta cancelar, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe.».

## Fuera de alcance

- Cancelaciones masivas o de todo un horario por administración.
- Reprogramación directa en un solo paso sin cancelar/reservar.
