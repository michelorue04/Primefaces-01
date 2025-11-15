/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package Datos;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("sumaBean")
@RequestScoped

public class SumaBean {

private Double num1;
private Double num2;

    private double resultado;

    public void sumar() {
        if (num1 != null && num2 != null) {
            resultado = num1 + num2;
        } else {
            resultado = 0; // opcional: mostrar 0 si algún campo está vacío
        }
    }

    public Double getNum1() { return num1; }
    public void setNum1(Double num1) { this.num1 = num1; }

    public Double getNum2() { return num2; }
    public void setNum2(Double num2) { this.num2 = num2; }

    public double getResultado() { return resultado; }
}

