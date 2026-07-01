public class Assinatura {
    private Tipo tipoPlano;
    private double valorMensal;

    public Assinatura(Tipo tipo) {
        this.tipoPlano = tipo;
        this.valorMensal = definirValorPorTipo(tipo);
    }


    private double definirValorPorTipo(Tipo tipo) {
        switch (tipo) {
            case BASIC:
                return 18.90;
            case STANDARD:
                return 32.90;
            case PREMIUM:
                return 45.90;
            default:
                return 0.0;
        }
    }

    public Tipo getTipo() {
        return tipoPlano;
    }

    public void setTipo(Tipo tipo) {
        this.tipoPlano = tipo;
        this.valorMensal = definirValorPorTipo(tipo);
    }

    public double getValorMensal() {
        return valorMensal;
    }

    public void setValorMensal(double valorMensal) {
        this.valorMensal = valorMensal;
    }
}
