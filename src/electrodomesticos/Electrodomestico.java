/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package electrodomesticos;

import java.util.UUID;


/**
 *
 * @author perez
 */
public class Electrodomestico {
    public static double descuento = 0.9;
    public static int mesDescuento = 8;
    
    private String id;
    private String nombre;
    private String color;
    private char consumoEnergetico;
    private double precioBase;
    private double peso;
    private double precioFinal;
    private String fechaCreacion;

    public Electrodomestico(String nombre, String color, char consumoEnergetico, double precioBase, double peso, String fechaCreacion) {
        this.id = UUID.randomUUID().toString();
        this.nombre = nombre;
        this.color = color;
        this.consumoEnergetico = consumoEnergetico;
        this.precioBase = precioBase;
        this.peso = peso;
        this.fechaCreacion = fechaCreacion;
    }
    
    public void calcularPrecioFinal() {
        double precioConsumoEnergetico, precioPeso;
        
        switch(this.consumoEnergetico) {
            case 'A':
                precioConsumoEnergetico = 350;
                break;
            case 'B':
                precioConsumoEnergetico = 550;
                break;
            case 'C':
                precioConsumoEnergetico = 896.99;
                break;
            case 'D':
                precioConsumoEnergetico = 1350.69;
                break;
            case 'E':
                precioConsumoEnergetico = 2550.1;
                break;
            default:
                precioConsumoEnergetico = 3000.99;
                
        }

        if(this.peso < 20) {
            precioPeso = 30;
        } else if(this.peso < 50) {
            precioPeso = 50;
        } else if(this.peso < 80) {
            precioPeso = 80.99;
        } else {
            precioPeso = 150.25;
        }

        this.precioFinal = this.precioBase + precioConsumoEnergetico + precioPeso;
    }
    
    public void calcularDescuento() {
        int mes = Integer.parseInt(this.fechaCreacion.split("/")[1]);
        
        if(mes == Electrodomestico.mesDescuento) {
            this.precioFinal *= Electrodomestico.descuento;
        }
    }
    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public char getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public void setConsumoEnergetico(char consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
}
