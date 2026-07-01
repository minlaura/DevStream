import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        Midia m1 = new Midia("Stranger Things", "Ficção", 60);
        Midia m2 = new Midia("23.5", "Romance", 45);
        Midia m3 = new Midia("Banana", "Comédia", 120);
        Midia m4 = new Midia("Café", "Documentário", 90);

        Perfil perfil = new Perfil("MinusLau", true);

        perfil.addHistorico(new Historico(m1, 50, false, null));
        perfil.addHistorico(new Historico(m2, 25, true, null));

        Usuario usuario = new Usuario("Laura", "laura@gmail.com", perfil, 3);

        Perfil perfil1 = new Perfil("Pkawi", false);
        perfil1.addHistorico(new Historico(m3, 100,false, null));
        perfil1.addHistorico(new Historico(m4, 200, true, null));

        System.out.println("O total de tempo assistido pelo " + perfil.getNomePerfil() + " foi de: " + perfil.tempoTotalAssistido());
        System.out.println(perfil.getQuantidadeAssistida());
        System.out.println(perfil.getTituloUsuario());

        System.out.println("O total de tempo assistido pelo " + perfil1.getNomePerfil() + " foi de: " + perfil1.tempoTotalAssistido());
        System.out.println(perfil1.getQuantidadeAssistida());
        System.out.println(perfil1.getTituloUsuario());
        perfil1.gerarRelatorioAssinante();
        perfil.gerarRelatorioAssinante();

        Usuario user = new Usuario("laura", "laura@gmail.com", perfil1, 2);
        Assinatura assinatura = new Assinatura(Tipo.BASIC);
        user.addAssinatura(assinatura);
        user.adicionarPerfis(perfil1);
        user.adicionarPerfis(perfil);


    }
}