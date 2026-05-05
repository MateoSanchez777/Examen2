public class Principal {

    public static void main(String[] args) {
        Parcial parcial = new Parcial();

        mostrarResultado(parcial, 2, 10);  // normal
        mostrarResultado(parcial, 5, 0);   // exponente 0
        mostrarResultado(parcial, 2, -1);  // error por el exponente negativo
        mostrarResultado(parcial, 2, 31);  // overflow ya que excedría el rango 
        mostrarResultado(parcial, 0, 0);   // indefinido
    }

    public static void mostrarResultado(Parcial parcial, int base, int exp) {
        try {
            int resultado = parcial.potencia(base, exp);
            System.out.println(base + "^" + exp + " = " + resultado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}