package Clinica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Consulta {

    private LocalDate fecha;
    private List<String> sintomas;
    private List<String> diagnosticos;
    private List<String> recetas;
    private Paciente paciente;

    public Consulta(LocalDate fecha, Paciente paciente) {
        this.fecha = fecha;
        this.paciente = paciente;
        this.sintomas = new ArrayList<>();
        this.diagnosticos = new ArrayList<>();
        this.recetas = new ArrayList<>();
        paciente.addConsulta(this);
    }

    public void addSintomas(String sintoma){this.sintomas.add(sintoma);}

    public void removeSintomas(String sintoma){this.sintomas.remove(sintoma);}

    public void addDiagnosticos(String diagnostico){this.diagnosticos.add(diagnostico);}

    public void removeDiagnosticos(String diagnostico){this.diagnosticos.remove(diagnostico);}

    public void addRecetas(String receta){this.recetas.add(receta);}

    public void removeRecetas(String receta){this.recetas.remove(receta);}

    public List<String> getSintomas() {
        return sintomas;
    }

    public List<String> getDiagnosticos() {
        return diagnosticos;
    }

    public List<String> getRecetas() {
        return recetas;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "Fecha=" + fecha +
                ", Paciente=" + paciente.getNombre() +
                '}';
    }
}
