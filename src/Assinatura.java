public class Assinatura {
    private Tipo tipoPlano;
    private double valorMensal;

    public Assinatura(Tipo tipo) {
        this.valorMensal = valorMensal;
        this.tipoPlano = tipo;
    }

    public Tipo getTipo() {
        return tipoPlano;
    }

    public void setTipo(Tipo tipo) {
        this.tipoPlano = tipo;
    }

    public double getValorMensal() {
        return valorMensal;
    }

    public void setValorMensal(double valorMensal) {
        this.valorMensal = valorMensal;
    }
}
