
package exercicio01;


public class Exercicio01 {

    
    public static void main(String[] args) {
        Animal a1 = new Cachorro("Choco", 2, 5, "Shitzu", true, "Pequeno");
        Animal a2 = new Gato("Suci", 3, 6, "Laranja", true, 7);
        Animal a3 = new Vaca("Vaca", 8, 500, "Girolando", 20, false);
        Animal a4 = new Cavalo("Gil", 7, 400, "Frisio", 60, true);
        Animal a5 = new Leao("rei leão", 8, 190, "Savana", true, 90);

        a1.emitirSom();
        a2.emitirSom();
        a3.emitirSom();
        a4.emitirSom();
        a5.emitirSom();
    }
}
