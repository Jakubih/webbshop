package se.jensen.mathias.webshop;

public class Game extends Product {

    public Game(String articleNumber, String title, double price, String description) {
        super(articleNumber, title, price, description);
    }

    @Override
    public String category() {
        return "Spel";
    }

}
