package src;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Household implements Serializable{
    private int id;
    private String nombre;
    private String direccion;
    private LocalDate fechaRegistro;
    private List<RecyclingEvent> eventosReciclaje;
    private double totalEcoPuntos;
    
    public Household() {
    }

    public Household(int id, String nombre, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.fechaRegistro = LocalDate.now();
        this.eventosReciclaje =  new ArrayList<>();
        this.totalEcoPuntos = 0.0;
    }


    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public List<RecyclingEvent> getEventosReciclaje() {
        return eventosReciclaje;
    }

    public double getTotalEcoPuntos() {
        return totalEcoPuntos;
    }

    public void addEvent(RecyclingEvent event) {
        this.eventosReciclaje.add(event);
        this.totalEcoPuntos += event.getEcoPuntos();
    }

    public double getTotalPeso() {
        double totalWeight = 0.0;
        for (RecyclingEvent event : eventosReciclaje) {
            totalWeight += event.getPeso();
        }
        return totalWeight;
    }

    @Override
    public String toString() {
        return "Hogar\nid=" + id + "\n" + "nombre=" + nombre + "\n" + "direccion=" + direccion + "\n" + "fechaRegistro="
                + fechaRegistro + "\n" + "eventosReciclaje=" + eventosReciclaje + "\n" + "totalEcoPuntos=" + totalEcoPuntos + "\n";
    }

}
