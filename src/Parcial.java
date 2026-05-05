public class Parcial {
 
    public int potencia(int b, int e) {
        // Validar exponente negativo
        if (e < 0) {
            throw new IllegalArgumentException("Exponente negativo");
        }
        
        // Validamos caso indefinido 0^0
        if (b == 0 && e == 0) {
            throw new IllegalArgumentException("Indefinido");
        }
        
        // Usamos long para evitar overflow durante el cálculo
        long resultado = 1;
        
        // Calculamos acá la potencia
        for (int i = 0; i < e; i++) {
            resultado *= b;
            
            // Verificar overflow dentro del loop
            if (resultado > Integer.MAX_VALUE || resultado < Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow");
            }
        }
        
        return (int) resultado;
    }
}
 