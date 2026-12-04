package mx.academic.rb;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DailyServiceTest {
    private DailyReport r(int total,String key) { return new DailyReport("DEMO","DS",key,300,total-300,0,0,20); }
    @Test void aceptaTurnoDe720Minutos() { assertEquals(720,new DailyService().submit(r(720,"k1")).totalMinutes()); }
    @Test void rechazaTurnoIncompleto() { assertThrows(IllegalArgumentException.class,()->new DailyService().submit(r(690,"k2"))); }
    @Test void reenvioIdempotenteNoDuplica() { DailyService s=new DailyService(); for(int i=0;i<10;i++)s.submit(r(720,"k3"));assertEquals(1,s.count()); }
    @Test void mismaClaveConDiferenteContenidoGeneraConflicto() { DailyService s=new DailyService();s.submit(r(720,"k4"));assertThrows(IllegalStateException.class,()->s.submit(new DailyReport("DEMO","NS","k4",300,420,0,0,20))); }
    @Test void calculoRendimiento() {assertEquals(4.0,r(720,"k5").performanceMetersPerHour(),1e-9);}
    @Test void noDivideEntreCero() {assertTrue(Double.isNaN(new DailyReport("D","DS","k6",0,720,0,0,20).performanceMetersPerHour()));}
    @Test void inventarioExcluyePorLlegar() {assertEquals(-3,new PlantRecont("X","DEMO",12,15,10).difference());}
    @Test void minutosNegativosRechazados() {assertThrows(IllegalArgumentException.class,()->new DailyService().submit(new DailyReport("D","DS","k7",721,-1,0,0,20)));}

    @Test
    void rechazaTurnoConExcesoDeMinutos() {
        DailyService service = new DailyService();

        DailyReport report = new DailyReport(
            "DEMO", "DS", "k8",
            300, 421, 0, 0, 20
        );

        assertThrows(
            IllegalArgumentException.class,
            () -> service.submit(report)
        );
    }

}
