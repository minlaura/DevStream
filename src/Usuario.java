import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String email;
    private Perfil perfil;
    private int quantidadePerfisCriados = 0;
    List<Assinatura> assinaturas = new ArrayList<>();



    public Usuario(String nome, String email, Perfil perfil, int quantidadePerfisCriados) {
        this.nome = nome;
        this.email = email;
        this.perfil = perfil;

    }
    public void addAssinatura(Assinatura assinatura) {
        this.assinaturas.add(assinatura);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }

    public List<Assinatura> getAssinaturas() {
        return assinaturas;
    }

    public int getQuantidadePerfisCriados() {
        return quantidadePerfisCriados;
    }

    public void setQuantidadePerfisCriados(int quantidadePerfisCriados) {
        this.quantidadePerfisCriados = quantidadePerfisCriados;
    }

    public void adicionarPerfis(Perfil novoPerfil) {
        Tipo tipoPlano = this.assinaturas.get(0).getTipo();
        int limite = 0;

        if (tipoPlano == Tipo.BASIC){
            limite = 1;
        } else if (tipoPlano == Tipo.STANDARD) {
            limite = 2;

        } else if (tipoPlano == Tipo.PREMIUM) {
            limite = 4;

        }
        if(this.quantidadePerfisCriados < limite) {
            this.perfil = novoPerfil;
            this.quantidadePerfisCriados++;
            System.out.println("Perfil " + novoPerfil.getNomePerfil() + " aceito!");

        }else System.out.println("Perfil " + novoPerfil.getNomePerfil() + " barrado, limite atingido!");

    }
}



