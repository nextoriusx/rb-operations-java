package mx.academic.rb;

/** Conciliación de cantidades de demostración; no incluye bienes reales de la compañía. */
public record PlantRecont(String itemCode, String location, int physical, int accounting, int incoming) {
    public PlantRecont {
        if (itemCode == null || itemCode.isBlank() || location == null || location.isBlank())
            throw new IllegalArgumentException("Código y ubicación son obligatorios");
        if (physical < 0 || accounting < 0 || incoming < 0)
            throw new IllegalArgumentException("Las cantidades deben ser no negativas");
    }
    public int difference() { return physical - accounting; }
}
