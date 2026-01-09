import java.util.Scanner;


public class Main {

     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Reserva[] reservas = new Reserva[10];
        int totalReservas = 0;




    int opcao;

    do{
        System.out.println("Sistema de Reserva de Hotel");
        System.out.println("1-Nova Reserva");
        System.out.println("2-Listar Reservas");
        System.out.println("3-Buscar reserva por hóspede");
        System.out.println("4-Ordenar reservas por dias(decrescente)");
        System.out.println("5-Sair");
        System.out.println("Escolha uma opção: ");

        opcao = sc.nextInt();
        sc.nextLine();

        switch (opcao){

            case 1:
                //Cadastrar nova reserva
                cadastrarReserva(sc, reservas, totalReservas);
                totalReservas++;
                break;


            case 2:
                //Listar Reservas
                listarReservas(reservas, totalReservas);
                break;


            case 3:
                //buscar reserva por nome
                buscarReservaPorNome(sc, reservas, totalReservas);
                break;


            case 4:
                //ordenar reserva por dias
                ordenarReservasPorDias(reservas, totalReservas);
                break;


            case 5:
                System.out.println("Encerrando sistema.");
                break;


            default:
                System.out.println("Opção Inválida.");

        }
    }while (opcao != 5);
    sc.close();
}

    //casdro das reservas
    static void cadastrarReserva(Scanner sc, Reserva[] reservas, int totalReservas) {
        System.out.println("Nova Reserva");

        System.out.println("Nome do hóspede: ");
        String nomeHospede = sc.nextLine();

        System.out.println("Tipo de quarto (Standard/ Luxo/ Presidencial): ");
        String tipoQuarto = sc.nextLine();

        System.out.println("Numero de dias de estadia: ");
        int numeroDias = sc.nextInt();

        System.out.println("Valor da diária: ");
        double valorDiaria = sc.nextDouble();
        sc.nextLine();

        Reserva novaReserva = new Reserva(
                nomeHospede,
                tipoQuarto,
                numeroDias,
                valorDiaria
        );

        reservas[totalReservas] = novaReserva;
        System.out.println("Reserva Cadastrada com sucesso!");


    }
    //listagem
    static void listarReservas(Reserva[] reservas, int totalReservas){
         if (totalReservas == 0){
             System.out.println("Nenhuma reserva cadastrada.");
             return;
         }
        System.out.println("Lista de reservas");

         for (int i = 0; i < totalReservas; i++){
             System.out.println(reservas[i]);
         }
    }
    //buscar pelo nome
    static void buscarReservaPorNome(Scanner sc, Reserva[] reservas, int totalReservas){
         if (totalReservas == 0){
             System.out.println("Nenhuma reserva cadastrada");
             return;
         }

        System.out.println("Digite o nome do hóspede para busca: ");
         String busca = sc.nextLine().toLowerCase();

         boolean encontrou = false;

         for (int i = 0; i < totalReservas; i++){
             String nomeHospede = reservas[i].getNomeHospede().toLowerCase();

             if (nomeHospede.contains(busca)){
                 System.out.println(reservas[i]);
                 encontrou = true;
             }
         }

         if (!encontrou){
             System.out.println("Nenhuma reserva encontrada para esse nome.");
         }
    }
    //ordenação decrescente
    static void ordenarReservasPorDias(Reserva[] reservas, int totalReservas) {

        if (totalReservas < 2) {
            System.out.println("\nNão há reservas suficientes para ordenar.");
            return;
        }

        for (int i = 0; i < totalReservas - 1; i++) {
            for (int j = 0; j < totalReservas - 1 - i; j++) {

                if (reservas[j].getNumeroDias() < reservas[j + 1].getNumeroDias()) {

                    Reserva temp = reservas[j];
                    reservas[j] = reservas[j + 1];
                    reservas[j + 1] = temp;
                }
            }
        }

        System.out.println("\nReservas ordenadas por número de dias (decrescente).");
    }


}
