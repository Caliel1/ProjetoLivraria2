public class App {
    public static void main(String[] args) throws Exception {
    Pessoas pessoaA = new Pessoas();
    pessoaA.nome = "Marcos";
    pessoaA.idade = 38;
    pessoaA.preferencia = "Aventura";

    Pessoas pessoaB = new Pessoas();
    pessoaB.nome = "Livia";
    pessoaB.idade = 39;
    pessoaB.preferencia = "Terror";

    pessoaA.apresentarSe();
    pessoaA.apresentarSe2();

    pessoaB.apresentarSe();
    pessoaB.apresentarSe2();

    }
}