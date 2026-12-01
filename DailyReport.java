package mx.academic.rb;

import java.util.Objects;

/** Modelo mínimo de la fase Beta: datos ficticios, sin información corporativa. */
public record DailyReport(String projectId, String shiftId, String idempotencyKey,
                          int productiveMinutes, int clientDelayMinutes,
                          int contractorDelayMinutes, int neutralMinutes, double meters) {
    public DailyReport {
        Objects.requireNonNull(projectId, "projectId");
        Objects.requireNonNull(shiftId, "shiftId");
        Objects.requireNonNull(idempotencyKey, "idempotencyKey");
    }
    public int totalMinutes() {
        return Math.addExact(Math.addExact(productiveMinutes, clientDelayMinutes),
                Math.addExact(contractorDelayMinutes, neutralMinutes));
    }
    public double performanceMetersPerHour() {
        return productiveMinutes == 0 ? Double.NaN : meters / (productiveMinutes / 60.0);
    }
}
