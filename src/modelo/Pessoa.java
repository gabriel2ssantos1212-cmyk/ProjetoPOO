package modelo;

public class Pessoa {

    private String matricula;
    private String nome;

    public Pessoa(String matricula, String nome) {
        this(matricula, nome, "");
    }

    public Pessoa(String matricula, String nome, String email) {
        setMatricula(matricula);
        setNome(nome);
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

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException(
                    "A Matricula não pode ser vázia"
            );
        }
        this.matricula = matricula;
    }

    public void setNome(String nome) {
        if (nome == null || matricula.isBlank()) {
            throw new IllegalArgumentException(
                    "O Nome não pode estar vázio."
            );
        }
        this.nome = nome;
    }
}
