public class Jogador extends Pessoa {
    private String posicao, status; // volante, meio, zagueiro, lateral, goleiro etc... && titular, reserva
    private int numCamisa;
    
    public Jogador (String nome, String dataNasc, int idade, String posicao, String status, int numCamisa,String time){
        super(nome, dataNasc, idade,time);
        this.posicao = posicao;
        this.status = status;
        this.numCamisa = numCamisa;
    }

    // metodos

    public void setPosicao(String p) {
        this.posicao = p;
    }
    public String getPosicao(){
        return this.posicao;
    }
    public void setStatus(String s) {
        this.status = s;
    }
    public String getStatus(){
        return this.status;
    }
    public void setNumCamisa(int nm) {
        this.numCamisa = nm;
    }
    public int getNumCamisa(){
        return this.numCamisa;
    }


    public void verificarIdadeJogador() {
        if (getIdade() < 18) {
            System.out.println("Apenas jogadores maiores de idade podem participar de partidas oficiais.");
            return;
        } else {
            System.out.println("Jogador maior de idade.");
        }
    }

    public void verificarPosicaoJogador(){
        String posicaoLower=getPosicao().toLowerCase();
        if(!posicaoLower.equals("volante") && !posicaoLower.equals("meio") && !posicaoLower.equals("zagueiro") && !posicaoLower.equals("lateral") && !posicaoLower.equals("goleiro")){
            System.out.println("Posição inválida! As posições válidas são: volante, meio, zagueiro, lateral, goleiro.");}
    }
    public void verificarstatusJogador(){
       // String statusLower=getStatus().toLowerCase();
        if(!getStatus().equalsIgnoreCase("titular") && !getStatus().equalsIgnoreCase("reserva")){
            System.out.println("Status inválido! O status deve ser 'titular' ou 'reserva'.");}
    }


    public void imprimirInfoJogador() {
        System.out.println("-----Informações do Jogador-----");
        System.out.println("Nome: " + getNome());
        System.out.println("Data de Nascimento: " + getDataNasc());
        System.out.println("Idade: " + getIdade());
        System.out.println("Posição: " + getPosicao());
        System.out.println("Status: " + getStatus());
        System.out.println("Número da Camisa: " + getNumCamisa());
        System.out.println("Time Atual: " + getTime());
        System.out.println("-------------------------------");
    }


   
}   