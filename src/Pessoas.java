public class Pessoas {
    String nome;
    int idade;
    String preferencia;

     public String getNome(){
        return nome;
    }

    public String getPreferencia(){
        return preferencia;
    }

    public int getIdade(){
        return idade;
    }

    public void apresentarSe(){
        System.out.println("Olá, meu nome é " + nome + " e eu tenho "+ idade);
    }

     public void apresentarSe2(){
        System.out.println("Minha preferência de lirvro é " + preferencia);
    }
}