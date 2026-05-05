public class Parcial {

	public int potencia(int b, int e) {
	    if (e < 0) {
	        throw new IllegalArgumentException("Exponente negativo");
	    }
	    
	    if (b == 0 && e == 0) {
	        throw new IllegalArgumentException("Indefinido");
	    }
	    
	    long resultado = 1;
	    
	    for (int i = 0; i < e; i++) {
	        resultado *= b;
	        
	        
	        if (resultado > Integer.MAX_VALUE || resultado < Integer.MIN_VALUE) {
	            throw new ArithmeticException("overflow");
	        }
	    }
	    
	    return (int) resultado;
	}
}