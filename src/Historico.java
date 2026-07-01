import java.time.LocalDate;

public class Historico {
    private Midia midia;
    private int tempoAssistidos;
    private boolean ehInfantil;
    private LocalDate dataAssistida;

    public Historico(Midia midia, int tempoAssistidos, boolean ehInfantil, LocalDate dataAssistida) {
        this.midia = midia;
        this.tempoAssistidos = tempoAssistidos;
        this.ehInfantil = ehInfantil;
        this.dataAssistida = LocalDate.now();
    }

    public Midia getMidia() {
        return midia;
    }

    public int getTempoAssistidos() {
        return tempoAssistidos;
    }

    public void setTempoAssistidos(int tempoAssistidos) {
        this.tempoAssistidos = tempoAssistidos;
    }

    public boolean isEhInfantil() {
        return ehInfantil;
    }

    public void setEhInfantil(boolean ehInfantil) {
        this.ehInfantil = ehInfantil;
    }

    public LocalDate getDataAssistida() {
        return dataAssistida;
    }

    @Override
    public String toString() {
        return "Historico{" +
                "midia=" + midia.getTitulo() +
                ", tempo=" + tempoAssistidos +
                ", infantil=" + ehInfantil +
                '}';
    }
}