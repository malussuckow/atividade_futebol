import java.util.Scanner;
public class Principal {
    public static void main(String[] args) throws Exception {
        Scanner teclado=new Scanner(System.in);
        boolean rodando=true;

        Escalacao escalacao=new Escalacao("","","");

    while(rodando){
        System.out.println("Insira uma das opções abaixo: ");
        System.out.println("1-Cadastrar jogador ou treinador");
        System.out.println("2-Ver informações completas sobre os jogadores e treinadores cadastrados");
        System.out.println("3-Ver informações sobre a partida");
        System.out.println("0-Sair do programa");
        int opcao=teclado.nextInt();

        switch (opcao){

        case 1:
            System.out.println("Insira 1 para cadastrar jogador ou 2 para cadastrar treinador: ");
            int escolha=teclado.nextInt();
            teclado.nextLine();

        if(escolha==1){
            System.out.println("-----Cadastro de Jogador-----");

            System.out.println("Insira o nome do jogador: ");
            String nomeJogador=teclado.nextLine();

            System.out.println("Insira a data de nascimento do jogador: ");
            String dataNascJogador=teclado.nextLine();

            System.out.println("Insira a idade do jogador: ");
            int idadeJogador=teclado.nextInt();
            teclado.nextLine();
            
            System.out.println("Insira a posição do jogador: ");
            String posicaoJogador=teclado.nextLine();

            System.out.println("Insira o status do jogador: ");
            String statusJogador=teclado.nextLine();
            statusJogador.toLowerCase();

            System.out.println("Insira o número da camisa do jogador: ");
            int numCamisaJogador=teclado.nextInt();
            teclado.nextLine();
            System.out.println("Insira o time atual do jogador: ");
            String timeAtualJogador=teclado.nextLine();

            Jogador jogador=new Jogador (
                nomeJogador,
                dataNascJogador, 
                idadeJogador,
                posicaoJogador,
                statusJogador,
                numCamisaJogador,
                timeAtualJogador);

            jogador.verificarIdadeJogador();
            jogador.verificarstatusJogador();
            jogador.imprimirInfoJogador();

            escalacao.addJogador(jogador);

            System.out.println("Jogador cadastrado com sucesso!");

        }else if(escolha==2){
            System.out.println("-----Cadastro de Treinador-------");

            System.out.println("Insira o nome do treinador: ");
            String nomeTreinador=teclado.nextLine();

            System.out.println("Insira a data de nascimento do treinador: ");
            String dataNascTreinador=teclado.nextLine();

            System.out.println("Insira a idade do treinador: ");
            int idadeTreinador=teclado.nextInt();
            teclado.nextLine();

            System.out.println("Insira o time atual do treinador: ");
            String timeAtualTreinador=teclado.nextLine();
        
            System.out.println("Insira o ano de experiência do treinador: ");
            int anoExperienciaTreinador=teclado.nextInt();
            teclado.nextLine();

            Treinador treinador=new Treinador(
                nomeTreinador, 
                dataNascTreinador, 
                idadeTreinador,
                timeAtualTreinador,
                anoExperienciaTreinador);

            escalacao.addTreinador(treinador);

            treinador.imprimirInfoTreinador();
            System.out.println("Treinador cadastrado com sucesso!");

        }else{

            System.out.println("Opção inválida!,Tente novamente :(");
            }  
                 
        break;

        case 2:

            
            System.out.println("Exibindo informações dos jogadores e treinadores cadastrados:");
            System.out.println("---Jogadores---");

            escalacao.verJogadores();

            System.out.println("---Treinadores---");

            escalacao.verTreinadores();

        break;

        case 3:

            System.out.println("---------Informações sobre a partida--------------");
            teclado.nextLine();
            System.out.println("Insira a data da partida: ");
            String dataPartida=teclado.nextLine();
            System.out.println("Insira o local da partida: ");
            String localPartida=teclado.nextLine();
            System.out.println("Insira o horário da partida: ");    
            String horarioPartida=teclado.nextLine();

            Escalacao partida=new Escalacao(dataPartida, localPartida, horarioPartida);

            System.out.println("Insira o time 1: ");
            String time1=teclado.nextLine();
            time1.toLowerCase();

            System.out.println("Insira o time 2: ");
            String time2=teclado.nextLine();
            time2.toLowerCase();

            partida.mostrarInformacoesPartida();
            System.out.println(time1 + "-----VS-------" + time2);
            escalacao.buscarInformacoesPartidaTime1(time1);
            
            escalacao.buscarInformacoesPartidaTime2(time2);
            

        break;
            
        case 0:
            System.out.println("Encerrando...");
            rodando=!true;
            teclado.close();
            break;
        
        default:
            System.out.println("Opção inválida!,Tente novamente :(");
        break;

        }
      }
    }
}
