package imc;

import java.util.Random;

public class Persona {
    private String nombre;
    private String apellidoPaterno;
    private String fechaNacimiento;
    private int edad;
    private char sexo;
    private String consultorio;
    private char turno;
    private IMC imc;

    public Persona(String nombre, String apellidoPaterno, String fechaNacimiento, char sexo) {
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
    }
    
    public void calcularEdad() {
        int anioActual = 2025;
        int anio = Integer.parseInt(this.fechaNacimiento.split("/")[2]);
        this.edad = anioActual - anio;
    }
    
    public void generarConsultorio() {
        String letras = "abcdefghijklmnopqrstuvwz".toUpperCase();
        Random random = new Random();
        int numeroConsultorio = random.nextInt(1, 100);
        char letraConsultorio = letras.charAt(random.nextInt(0,letras.length()));
        
        this.consultorio = numeroConsultorio + String.valueOf(letraConsultorio);
        this.turno = random.nextInt(0, 2) == 0 ? 'm': 'v';
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    public char getTurno() {
        return turno;
    }

    public void setTurno(char turno) {
        this.turno = turno;
    }

    public IMC getImc() {
        return imc;
    }

    public void setImc(IMC imc) {
        this.imc = imc;
    }
}
