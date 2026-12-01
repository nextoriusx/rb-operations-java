package mx.academic.rb;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Validación del turno e idempotencia para demostración de API. Almacenamiento temporal. */
public final class DailyService {
    private final Map<String, DailyReport> reportsByKey = new ConcurrentHashMap<>();
    public DailyReport submit(DailyReport report) {
        if (report.projectId().isBlank() || report.shiftId().isBlank() || report.idempotencyKey().isBlank())
            throw new IllegalArgumentException("Proyecto, turno y clave idempotente son obligatorios");
        if (report.productiveMinutes() < 0 || report.clientDelayMinutes() < 0 || report.contractorDelayMinutes() < 0 || report.neutralMinutes() < 0)
            throw new IllegalArgumentException("No se permiten minutos negativos");
        if (!Double.isFinite(report.meters()) || report.meters() < 0)
            throw new IllegalArgumentException("El metraje debe ser finito y no negativo");
        if (report.totalMinutes() != 720)
            throw new IllegalArgumentException("El turno enviado debe sumar exactamente 720 minutos");
        DailyReport previous = reportsByKey.putIfAbsent(report.idempotencyKey(), report);
        if (previous != null && !previous.equals(report))
            throw new IllegalStateException("Conflicto: la clave idempotente ya corresponde a otro turno");
        return previous == null ? report : previous;
    }
    public int count() { return reportsByKey.size(); }
}
