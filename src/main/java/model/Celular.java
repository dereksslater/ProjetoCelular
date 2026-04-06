
package model;


public class Celular {
   private String nome;
   private int Gb;
   private String cor;
   
   public String getNome(){
        return nome;   
    }

public void setNome(String nome){
    this.nome = nome;
}

public int getGb(){
    return Gb;
}

public void setGb(int Gb){
    this.Gb = Gb;
}

public String getCor(){
    return cor;
}

public void setCor(String cor){
    this.cor = cor;
}

public void exibirDados(){
    System.out.printf("Marca: %s%nGigas: %d%nCor: %s%n",
            nome,Gb,cor);
}






}

