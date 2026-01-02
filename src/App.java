public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce un número: ");
        int numero = Integer.parseInt(System.console().readLine());

        String resultado = Funciones.conviertePalabra(numero);

        System.out.println("<---- NÚMERO EN PALABRAS ---->");
        System.out.print(resultado);
    }
}
