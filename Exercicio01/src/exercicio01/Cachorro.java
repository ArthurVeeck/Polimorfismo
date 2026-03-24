
package exercicio01;


public class Cachorro extends Animal {

    private String raca;
    private boolean late;
    private String tamanho;

    public Cachorro(String nome, int idade, double peso, String raca, boolean late, String tamanho) {
        super(nome, idade, peso);
        this.raca = raca;
        this.late = late;
        this.tamanho = tamanho;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public boolean getLate() {
        return late;
    }

    public void setLateMuito(boolean late) {
        this.late = late;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    @Override
    public void emitirSom() {
        System.out.println("O cachorro late");
    }
}
