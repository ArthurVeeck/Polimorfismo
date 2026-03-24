
package exercicio02;


public class Exercicio02 {

    
    public static void main(String[] args) {
        Veiculo objcarro = new Carro("Fiat", "Tempra", 1996, 4, "Gasolina", false);
        Veiculo objmoto = new Moto("Kawasaki", "Ninja 300", 2023, 300, "Esportiva", true);
        Veiculo objbici = new Bicicleta("Caloi", "Elite", 2023, 21, "Disco", false);
        Veiculo objaviao = new Aviao("Boeing", "737", 2018, 2, 180, "LATAM");
        Veiculo objbarco = new Barco("Yamaha", "WaveRunner", 2020, "Lancha", 6, true);

        objcarro.mover();
        objmoto.mover();
        objbici.mover();
        objaviao.mover();
        objbarco.mover();
    }
}
