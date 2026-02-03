import java.util.ArrayList;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        HashMap <String, String> diccionario = new HashMap<>();

        diccionario.put("gato", "cat");
        diccionario.put("perro", "dog");
        diccionario.put("casa", "house");
        diccionario.put("coche", "car");
        diccionario.put("rojo", "red");
        diccionario.put("verde", "green");
        diccionario.put("azul", "blue");
        diccionario.put("libro", "book");
        diccionario.put("mesa", "table");
        diccionario.put("silla", "chair");
        diccionario.put("agua", "water");
        diccionario.put("fuego", "fire");
        diccionario.put("tierra", "earth");
        diccionario.put("aire", "air");
        diccionario.put("sol", "sun");
        diccionario.put("luna", "moon");
        diccionario.put("estrella", "star");
        diccionario.put("hombre", "man");
        diccionario.put("mujer", "woman");
        diccionario.put("niño", "boy");

        ArrayList<String> palabras = new ArrayList<>(diccionario.keySet());

        int aciertos = 0;
        int errores = 0;

        for(int i = 0; i < 5; i++){
            String palabra = palabras.get((int)(Math.random() * palabras.size()));

            System.out.print("Traduce '" + palabra + "': ");
            String respuesta = System.console().readLine();

            if (respuesta.equals(diccionario.get(palabra))) {
                System.out.println("Correcto");
                aciertos++;
            }else{
                System.out.println("Incorrecto. Era: " + diccionario.get(palabra));
                errores++;
            }
        }

        System.out.println("Aciertos: " + aciertos);
        System.out.println("Errores: " + errores);
    }
}
