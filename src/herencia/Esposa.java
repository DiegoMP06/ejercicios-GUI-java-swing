package herencia;

public class Esposa extends Padre {
    public Esposa(String nombre, String diario, String direccionCasa, double ahorros, int libros) {
        super(nombre, diario, direccionCasa, ahorros, libros);
    }

    @Override
    public double calcularParteAhorros() {
        return this.getAhorros() * 1.0/5.0;
    }

    @Override
    public int calcularLibros() {
        return ((int) Math.floor(((double)this.getLibros())/4)) + this.getLibros()%4;
    }
}
