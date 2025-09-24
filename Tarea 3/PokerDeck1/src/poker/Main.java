package poker;

public class Main {
    public static void main(String[] args) {
        Deck deck = new Deck();

        deck.shuffle();  // Mezclamos el mazo
        deck.head();     // Mostramos la primera carta
        deck.pick();     // Sacamos una carta al azar
        deck.hand();     // Repartimos una mano de 5 cartas
    }
}