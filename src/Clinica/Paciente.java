package Clinica;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Paciente {

    private String nombre;
    private String rfc;
    private LocalDate fechaNacimiento;
    private List<Consulta> consultas;

    public Paciente(String nombre, String rfc, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.fechaNacimiento = fechaNacimiento;
        this.consultas = new ArrayList<>();
    }

    public void addConsulta(Consulta consulta) {this.consultas.add(consulta);}

    public void removeConsulta(Consulta consulta) {this.consultas.remove(consulta);}

    public List<Consulta> getConsultas() {return consultas;}

    public int getEdad(){return Period.between(fechaNacimiento, LocalDate.now()).getYears();}

    public String getNombre() {return nombre;}

    public String getRfc() {return rfc;}

    public LocalDate getFechaNacimiento() {return fechaNacimiento;}

    @Override
    public String toString() {
        return "Paciente{" +
                "Nombre='" + nombre + '\'' +
                ", rfc='" + rfc + '\'' +
                ", Fecha de Nacimiento=" + fechaNacimiento +
                ", Edad=" + getEdad() +
                '}';
    }
}
