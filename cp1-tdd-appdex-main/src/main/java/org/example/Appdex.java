// Diogo Paquete Weyne - RM558380
package org.example;

public class Appdex {

    public float calcularIndiceApp(float qtdSatisfatoria, float qtdToleravel, int qtdTotal) {
        return (qtdSatisfatoria + (qtdToleravel / 2)) / qtdTotal;
    }
}
