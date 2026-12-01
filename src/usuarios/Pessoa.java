package usuarios;

public class Pessoa {

    private String matricula;
    private String nome;

    public Pessoa(String matricula, String nome) {
        this.matricula = matricula;
        this.nome = nome;
    }

    @Override
    public String toString(){

        return "Matrícula: " + matricula +
                "\nNome: " + nome;

    }

    public String getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }
}
