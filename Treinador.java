public class Treinador extends Pessoa{
    private int anoExperiencia;

public Treinador(String nome,String dataNasc,int idade,String time,int anoExperiencia){
    super(nome, dataNasc,idade,time);
    this.anoExperiencia=anoExperiencia;
}
public void setanoExperiencia(int e){
    this.anoExperiencia=e;
}
public int getanoExperiencia(){
    return this.anoExperiencia;
} 

public void imprimirInfoTreinador() {
    System.out.println("-----Informações do Treinador-----");
    System.out.println("Nome: " + getNome());
    System.out.println("Data de Nascimento: " + getDataNasc());
    System.out.println("Idade: " + getIdade());
    System.out.println("Time Atual: " + getTime());
    System.out.println("Ano de Experiência: " + getanoExperiencia());
    System.out.println("-------------------------------");
}
}   

