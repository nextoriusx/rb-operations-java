package mx.academic.rb;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Analizador JSON restringido a pares nombre/valor simples: solo para prototipo académico. */
final class JsonLite {
    private static final Pattern PAIR = Pattern.compile("\\\"([^\\\"\\\\]{1,50})\\\"\\s*:\\s*(\\\"([^\\\"\\\\]*)\\\"|-?\\d+(?:\\.\\d+)?)");
    private JsonLite() { }
    static Map<String,String> parseFlatObject(String input) {
        String s=input.trim();
        if (!s.startsWith("{") || !s.endsWith("}")) throw new IllegalArgumentException("Se espera un objeto JSON simple");
        Map<String,String> values=new LinkedHashMap<>();
        Matcher m=PAIR.matcher(s);
        int pos=1;
        while(m.find()) {
            String between=s.substring(pos,m.start()).trim();
            if (!between.isEmpty() && !between.equals(",")) throw new IllegalArgumentException("JSON no soportado");
            if(values.putIfAbsent(m.group(1),m.group(3)!=null?m.group(3):m.group(2))!=null)
                throw new IllegalArgumentException("Campo duplicado");
            pos=m.end();
        }
        if (!s.substring(pos,s.length()-1).trim().isEmpty()) throw new IllegalArgumentException("JSON no soportado");
        if (values.isEmpty()) throw new IllegalArgumentException("Faltan campos");
        return values;
    }
    static String escape(String x) { return x.replace("\\","\\\\").replace("\"","\\\"").replace("\n","\\n"); }
}
