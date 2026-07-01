import java.util.ArrayList;
import java.util.List;

public class Perfil {
    private String nomePerfil;
    private boolean ehCrianca;

    private List<Historico> listaDeHistorico = new ArrayList<>();
    private List<Historico> favoritoslist = new ArrayList<>();

    public Perfil(String nomePerfil, boolean ehCrianca) {
        this.nomePerfil = nomePerfil;
        this.ehCrianca = ehCrianca;

    }

    public void addHistorico(Historico historico) {
        if (!controleParental(historico)) {
            this.listaDeHistorico.add(historico);
        } else {
            System.out.println("Aviso: Conteúdo bloqueado pelo Controle Parental. Este título não foi adicionado ao histórico.");
        }
    }

    public List<Historico> getListaDeHistorico() {
        return listaDeHistorico;
    }

    public boolean isEhCrianca() {
        return ehCrianca;
    }

    public void setEhCrianca(boolean ehCrianca) {
        this.ehCrianca = ehCrianca;
    }

    public String getNomePerfil() {
        return nomePerfil;
    }

    public void setNomePerfil(String nomePerfil) {
        this.nomePerfil = nomePerfil;
    }

    public int tempoTotalAssistido() {
        int somaMinutos = 0;
        for (Historico historico : listaDeHistorico) {
            somaMinutos = somaMinutos + historico.getTempoAssistidos();
        }
        return somaMinutos;
    }

    public boolean controleParental(Historico historico) {
        if (ehCrianca && !historico.isEhInfantil()) {
            return true;
        }
        return false;

    }

    public int getQuantidadeAssistida() {
        int totalMidias = 0;
        for (Historico historico : listaDeHistorico) {
            totalMidias = totalMidias + 1;
        }
        return totalMidias;

    }

    public String getTituloUsuario() {

        if (tempoTotalAssistido() > 60) {
            return "Maratonista";
        } else {
            return "Espectador Casual";
        }

    }


    public List<Historico> favoritarMidia(Historico historicoFav) {
    if(this.ehCrianca && !historicoFav.isEhInfantil()) {
        System.out.println("Restrição de Idade.");
    } else {
        favoritoslist.add(historicoFav);
        System.out.println("Adicionado aos favoritos.");

    }
        return favoritoslist;
    }

    public void gerarRelatorioAssinante() {
        System.out.println("Perfil: " + nomePerfil);
        for (Historico historicoRelatorio : listaDeHistorico){
            System.out.println("Assistido: " + historicoRelatorio.getMidia().getTitulo() + " em: " + historicoRelatorio.getDataAssistida());
        }

    }


    @Override
    public String toString() {
        return "Perfil{" +
                "nomePerfil='" + nomePerfil + '\'' +
                ", ehCrianca=" + ehCrianca +
                ", listaDeHistorico=" + listaDeHistorico +
                ", favoritoslist=" + favoritoslist +
                '}';
    }

}


