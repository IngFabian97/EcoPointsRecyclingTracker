package src;

import java.io.Serializable;
import java.time.LocalDate;

public class RecyclingEvent implements Serializable{
    private String tipoMaterial;
    private double peso; //Peso en Kg
    private LocalDate fecha;
    private double ecoPuntos;
    
    public RecyclingEvent(String tipoMaterial, double peso) {
        if(peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser un valor positivo.");
        }
        this.tipoMaterial = tipoMaterial;
        this.peso = peso;
        this.fecha = LocalDate.now();
        this.ecoPuntos = peso * 10; //EcoPuntos en función del peso y el valor de ecoPuntos por Kg que es 10
    }

    public String getTipoMaterial() {
        return tipoMaterial;
    }

    public double getPeso() {
        return peso;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getEcoPuntos() {
        return ecoPuntos;
    }

    @Override
    public String toString() {
        return "\nRecyclingEvent\n tipoMaterial=" + tipoMaterial + "\n" + "peso=" + peso + "Kg\n" + "fecha=" + fecha + "\n" + "ecoPuntos=" + ecoPuntos;
    }

    
}
