public class App {
    public static final String RESET = "\033[0m"; // Text Reset
    public static final String GRIS_TEXTO = "\u001B[38;5;245m"; // Text Reset
    public static final String ROJO_TEXTO = "\u001B[38;5;124m"; // Text Reset
    public static final String MARRON_TEXTO = "\u001B[38;5;94m"; // Text Reset
    public static final String NEGRO_TEXTO = "\u001B[30m"; // Text Reset
    public static final String AZUL_FONDO = "\u001B[48;5;69m"; // Text Reset

    public static void main(String[] args) throws Exception {
        System.out.printf("%40s%n", GRIS_TEXTO+"█"+RESET);
        System.out.printf("%5s%27s%n", NEGRO_TEXTO+"APRENDE JAVA", GRIS_TEXTO+"█"+RESET);
        System.out.printf("%5s%26s%n", NEGRO_TEXTO+"CON EJERCICIOS", GRIS_TEXTO+"█"+RESET);
        System.out.println("");
        System.out.println("");
        System.out.printf("%1s%21s%n", NEGRO_TEXTO+"Miguel Trujillo Rojas", ROJO_TEXTO+"█████████");
        System.out.printf("%28s%3s%n","██████", "█");
        System.out.printf("%31s%n", "█████████");
        System.out.printf("%28s%n", "██████");

        System.out.println(MARRON_TEXTO+"▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒"+ROJO_TEXTO+"██████"+MARRON_TEXTO+"▒▒▒▒▒▒▒▒▒▒");

        System.out.println("▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒");

        System.out.println("▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒");
    }
}
