package herencia;

public class Exesposa extends Padre {
    public Exesposa(String nombre, String diario, String direccionCasa, double ahorros, int libros) {
        super(nombre, diario, direccionCasa, ahorros, libros);
    }

    @Override
    public int calcularLibros() {
        return (int) Math.floor(((double)this.getLibros())/4);
    }
}
