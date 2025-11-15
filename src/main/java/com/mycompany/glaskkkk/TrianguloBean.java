package com.mycompany.glaskkkk;








import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named
@ViewScoped
public class TrianguloBean implements Serializable {

    private double base;
    private double altura;
    private double area;

    public double getBase() { return base; }
    public void setBase(double base) { this.base = base; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }

    public void calcularArea() {
        this.area = 0.5 * base * altura;
    }
}