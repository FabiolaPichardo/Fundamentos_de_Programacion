package u4.declaracion_array;

public class ArreglosCicloFor {
    public static void main(String[] args) {
        
        String[]nombres = {"Karla","Paola","Alex",
            "Fanny","Ismael", "Evelyn","Juan Pablo",
            "Jessi","Leonel","Jesus","Samuel","Jose A",
            "Jose L","Uriel"};
        
        for (int i = 0; i < nombres.length; i++) {
            System.out.println(nombres[i]);
        }
    }    
}
