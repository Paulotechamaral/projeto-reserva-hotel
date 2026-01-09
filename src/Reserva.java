public class Reserva {

    private String nomeHospede;
    private String tipoQuarto;
    private int numeroDias;
    private double valorDiaria;

    public Reserva(String nomeHospede, String tipoQuarto, int numeroDias, double valorDiaria){

        this.nomeHospede = nomeHospede;
        this.tipoQuarto = tipoQuarto;
        setNumeroDias(numeroDias);
        setValorDiaria(valorDiaria);
    }

    public void setNumeroDias(int numeroDias){
        if(numeroDias < 1) {
            System.out.println("Numero de dias invalido.Deve ser no minimo 1 dia.");
        }else {
            this.numeroDias = numeroDias;
        }
        }

        public void setValorDiaria(double valorDiaria){
        if (valorDiaria <= 0){
            System.out.println("Valor da diaria invalido.O valor deve ser maior que 0.");
        }else {
            this.valorDiaria = valorDiaria;
        }
    }

    public String getNomeHospede(){
    return nomeHospede;
    }

    public String getTipoQuarto(){
        return tipoQuarto;
    }

    public int getNumeroDias() {
        return numeroDias;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public double calcularValorTotal(){
        return numeroDias * valorDiaria;
    }

    @Override
    public String toString(){
        return "Hóspede: " + nomeHospede +
                "\nTipo de quarto: " + tipoQuarto +
                "\nDias de Estadia: " + numeroDias +
                "\nValor da Diaria: R$" + valorDiaria +
                "\nValor Total: R$" + calcularValorTotal() +
                "\n----------------------------";
    }
}
