package mx.academic.rb;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/** Servidor HTTP de laboratorio. No apto para despliegue corporativo/Internet pública. */
public final class ApiServer {
    private static final DailyService DAILY = new DailyService();
    private ApiServer() { }
    public static void main(String[] args) throws IOException {
        String token = System.getenv("RB_DEMO_API_KEY");
        if(token==null || token.length()<16) throw new IllegalStateException("Defina RB_DEMO_API_KEY con 16+ caracteres");
        int port=Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",port),0);
        server.createContext("/api/v1/health", ex -> send(ex,200,"{\"status\":\"UP\",\"mode\":\"BETA-LAB\"}"));
        server.createContext("/api/v1/daily", ex -> handle(ex, token, "daily"));
        server.createContext("/api/v1/plant-recont", ex -> handle(ex, token, "plant"));
        server.setExecutor(null);
        server.start();
        System.out.println("API académica en http://127.0.0.1:"+port+" (solo localhost)");
    }
    private static void handle(HttpExchange ex, String token, String kind) throws IOException {
        if(!"POST".equals(ex.getRequestMethod())) {send(ex,405,"{\"error\":\"Method not allowed\"}");return;}
        if(!token.equals(ex.getRequestHeaders().getFirst("X-API-Key"))) {send(ex,401,"{\"error\":\"Unauthorized\"}");return;}
        try {
            if (!"application/json".equalsIgnoreCase(ex.getRequestHeaders().getFirst("Content-Type")))
                throw new IllegalArgumentException("Content-Type debe ser application/json");
            byte[] data=ex.getRequestBody().readNBytes(8193);
            if(data.length>8192) {send(ex,413,"{\"error\":\"Payload demasiado grande\"}");return;}
            Map<String,String> x=JsonLite.parseFlatObject(new String(data,StandardCharsets.UTF_8));
            if (kind.equals("daily")) {
                DailyReport r=new DailyReport(required(x,"projectId"),required(x,"shiftId"),required(x,"idempotencyKey"),
                    integer(x,"productiveMinutes"),integer(x,"clientDelayMinutes"),integer(x,"contractorDelayMinutes"),
                    integer(x,"neutralMinutes"),Double.parseDouble(required(x,"meters")));
                DAILY.submit(r);
                String performance=Double.isNaN(r.performanceMetersPerHour())?"null":Double.toString(r.performanceMetersPerHour());
                send(ex,200,"{\"status\":\"accepted\",\"totalMinutes\":720,\"performanceMetersPerHour\":"+performance+",\"stored\":"+DAILY.count()+"}");
            } else {
                PlantRecont r=new PlantRecont(required(x,"itemCode"),required(x,"location"),integer(x,"physical"),integer(x,"accounting"),integer(x,"incoming"));
                send(ex,200,"{\"difference\":"+r.difference()+",\"note\":\"incoming excluded from physical\"}");
            }
        } catch(IllegalStateException exc) {send(ex,409,"{\"error\":\""+JsonLite.escape(exc.getMessage())+"\"}");}
        catch(Exception exc) {send(ex,400,"{\"error\":\""+JsonLite.escape(String.valueOf(exc.getMessage()))+"\"}");}
    }
    private static String required(Map<String,String> m, String key) {
        String value=m.get(key); if(value==null)throw new IllegalArgumentException("Falta campo "+key);return value;
    }
    private static int integer(Map<String,String> m, String key) {return Integer.parseInt(required(m,key));}
    private static void send(HttpExchange ex,int code,String body)throws IOException {
        byte[] bytes=body.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type","application/json; charset=utf-8");
        ex.getResponseHeaders().set("Cache-Control","no-store");
        ex.sendResponseHeaders(code,bytes.length);
        try(var out=ex.getResponseBody()){out.write(bytes);}
    }
}
