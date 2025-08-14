package herencia;

public class Hijo extends Padre {
    public Hijo(String nombre, String diario, String direccionCasa, double ahorros, int libros) {
        super(nombre, diario, direccionCasa, ahorros, libros);
    }

    @Override
    public double calcularParteAhorros() {
        return this.getAhorros() * ((1-(1.0/5.0))/2.0);
    }

    @Override
    public int calcularLibros() {
        return (int) Math.floor(((double)this.getLibros())/4);
    }
}
