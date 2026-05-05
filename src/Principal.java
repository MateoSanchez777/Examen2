public class Principal {

    public static void main(String[] args) {

        Parcial parcial = new Parcial();

        try {
            int resultado = parcial.potencia(2, 10);
            System.out.println("Resultado: " + resultado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

    }
}