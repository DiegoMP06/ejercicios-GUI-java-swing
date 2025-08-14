package herencia;

public class Padre {
    private String nombre;
    private String diario;
    private String direccionCasa;
    private double ahorros;
    private int libros;
    public static final String adn = "una Palabra";

    public Padre(String nombre, String diario, String direccionCasa, double ahorros, int libros) {
        this.nombre = nombre;
        this.diario = diario;
        this.direccionCasa = direccionCasa;
        this.ahorros = ahorros;
        this.libros = libros;
    }

    public double calcularParteAhorros() {
        return 0;
    };

    public int calcularLibros()  {
        return 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDiario() {
        return diario;
    }

    public void setDiario(String diario) {
        this.diario = diario;
    }

    public String getDireccionCasa() {
        return direccionCasa;
    }

    public void setDireccionCasa(String direccionCasa) {
        this.direccionCasa = direccionCasa;
    }

    public double getAhorros() {
        return ahorros;
    }

    public void setAhorros(double ahorros) {
        this.ahorros = ahorros;
    }

    public int getLibros() {
        return libros;
    }

    public void setLibros(int libros) {
        this.libros = libros;
    }
    
    
}
