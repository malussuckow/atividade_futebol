public abstract class Pessoa {
    private String nome, dataNasc,time;
    private int idade;

    
    public Pessoa (String nome, String dataNasc, int idade,String time) {
        this.nome = nome;
        this.dataNasc = dataNasc;
        this.idade = idade;
        this.time=time;
    }

    //  metodos
    
    public void setNome(String nome) {
    	this.nome = nome;
    }
    public String getNome() {
    	return this.nome;
    }
    
    public void setDataNasc(String dataNasc){
        this.dataNasc = dataNasc;
    }
    public String getDataNasc() {
    	return this.dataNasc;
    }

    public void setIdade(int idade){
        this.idade = idade;
    }
    public int getIdade(){
        return this.idade;
    }

     public void setTime(String t){
        this.time=t;
    }
    public String getTime(){
        return this.time;
    }
}
