
import java.util.ArrayList;

public class Escalacao {
    private String data,local,horario;
    ArrayList <Jogador> jogadores =new ArrayList<>();
    ArrayList <Treinador> treinadores =new ArrayList<>();


    //metodo construtor
public Escalacao(String data,String local,String horario){
    this.data=data;
    this.local=local;
    this.horario=horario;
}

public void setdata(String d){
    this.data=d;
}
public String getdata(){
    return this.data;
}

public void setlocal(String l){
    this.local=l;
}
public String getlocal(){
    return this.local;
}
public void sethorario(String h){
    this.horario=h;
}
public String gethorario(){
    return this.horario;
}

//metodos para adicionar jogadores e treinadores nas listas
public void addJogador(Jogador j){
    jogadores.add(j);}
    
public void addTreinador(Treinador t){
    treinadores.add(t);}

//metodos para listar jogadores e treinadores dentro das listas
public void verJogadores(){
    for(Jogador j:jogadores){
        j.imprimirInfoJogador();  
    }
}
public void verTreinadores(){
    for(Treinador t : treinadores){
        t.imprimirInfoTreinador();
    }
} 

//metodos para buscar informaçoes da partida por time
public void buscarInformacoesPartidaTime1(String time1){
    System.out.println("Time: " +  time1);

    System.out.println("--------titulares-------");

 if(jogadores.isEmpty()){
    System.out.println("Nenhum jogador cadastrado para este time.");
 } else {
    for(Jogador j : jogadores){
        if(j.getTime().equalsIgnoreCase(time1) && j.getStatus().equalsIgnoreCase("titular")){
            j.imprimirInfoJogador();
        }
    }}
    System.out.println("--------reservas-------");
        for(Jogador j : jogadores){
            if(j.getTime().equalsIgnoreCase(time1) && j.getStatus().equalsIgnoreCase("reserva")){
                j.imprimirInfoJogador();
            }
        }

    System.out.println("----------Treiandor----------");
    for(Treinador t : treinadores){
        if(t.getTime().equalsIgnoreCase(time1)){
            t.imprimirInfoTreinador();
        }
    }
   
 }

public void buscarInformacoesPartidaTime2(String time2){
     System.out.println("Time: " +  time2);

    System.out.println("--------titulares-------");
 if(jogadores.isEmpty()){
    System.out.println("Nenhum jogador cadastrado para este time.");
 } else {
    for(Jogador j : jogadores){
        if(j.getTime().equalsIgnoreCase(time2) && j.getStatus().equalsIgnoreCase("titular")){
            j.imprimirInfoJogador();
        }
    }}
    System.out.println("--------reservas-------");
        for(Jogador j : jogadores){
            if(j.getTime().equalsIgnoreCase(time2) && j.getStatus().equalsIgnoreCase("reserva")){
                j.imprimirInfoJogador();
            }
        }
    System.out.println("----------Treiandor----------");
    for(Treinador t : treinadores){
        if(t.getTime().equalsIgnoreCase(time2)){
            t.imprimirInfoTreinador();
        }
    }

}

//metodo para mostrar as informaçoes da partida
public void mostrarInformacoesPartida(){
    System.out.println("------INFORMAÇÕES PARTIDA-------");
    System.out.println("Data: " + getdata());
    System.out.println("Local: " + getlocal());
    System.out.println("Horário: " + gethorario());;
}
}