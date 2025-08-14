package imc;

public class IMC {
    private double altura;
    private double peso;
    private double imc;
    private String categoria;

    public IMC(double altura, double peso) {
        this.altura = altura;
        this.peso = peso;
    }
    
    public void calcularIMC() {
        this.imc = this.peso / (this.altura * this.altura);
    }
    
    public void generarCategoria() {
        if(this.imc < 18.5) {
            this.categoria = "Bajo Peso";
        } else if(this.imc < 25) {
            this.categoria = "Normal";
        } else if(this.imc < 30) {
            this.categoria = "Sobrepeso";
        } else if(this.imc < 35) {
            this.categoria = "Obesidad I";
        } else if(this.imc < 40) {
            this.categoria = "Obesidad II";
        } else {
            this.categoria = "Obesidad III";
        }
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getImc() {
        return imc;
    }

    public void setImc(double imc) {
        this.imc = imc;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
