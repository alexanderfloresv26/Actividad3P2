package Clinica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Consulta {

    private LocalDate fecha;
    private List<String> sintoma;
    private List<String> diagnostico;
    private List<String> receta;
    private Paciente paciente;

    public Consulta(LocalDate fecha, Paciente paciente) {
        this.fecha = fecha;
        this.paciente = paciente;
        this.sintoma = new ArrayList<>();
        this.diagnostico = new ArrayList<>();
        this.receta = new ArrayList<>();
        paciente.addConsulta(this);
    }

    public void addSintomas(String sintoma){this.sintoma.add(sintoma);}

    public void removeSintomas(String sintoma){this.sintoma.remove(sintoma);}

    public void addDiagnostico(String diagnostico){this.diagnostico.add(diagnostico);}

    public void removeDiagnostico(String diagnostico){this.diagnostico.remove(diagnostico);}

    public void addReceta(String receta){this.receta.add(receta);}

    public void removeReceta(String receta){this.receta.remove(receta);}

    public List<String> getSintoma() {
        return sintoma;
    }

    public List<String> getDiagnostico() {
        return diagnostico;
    }

    public List<String> getReceta() {
        return receta;
    }

    @Override
    public String toString() {
        return "Consulta{" +
                "Fecha=" + fecha +
                ", Paciente=" + paciente.getNombre() +
                '}';
    }
}
