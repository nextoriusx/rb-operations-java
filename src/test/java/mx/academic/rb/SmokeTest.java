package mx.academic.rb;

/** Pruebas locales sin Maven, independientes de las pruebas JUnit del pipeline. */
public final class SmokeTest {
    public static void main(String[] args) {
        DailyService s=new DailyService();
        DailyReport d=new DailyReport("DEMO","DS","demo-key",300,420,0,0,20);
        for(int i=0;i<10;i++)s.submit(d);
        if(s.count()!=1 || d.totalMinutes()!=720 || Math.abs(d.performanceMetersPerHour()-4)>1e-8)
            throw new AssertionError("Invariante DAILY falló");
        try {s.submit(new DailyReport("DEMO","DS","wrong",300,390,0,0,20));throw new AssertionError("No rechazó 690");}
        catch(IllegalArgumentException ok) { }
        if(new PlantRecont("EQUIPO-TEST","UBICACION-TEST",12,15,10).difference()!=-3)
            throw new AssertionError("PLANT RECONT falló");
        System.out.println("OK: validación 720, rechazo 690, idempotencia x10, rendimiento e inventario");
    }
}
