package se.jensen.mathias.webshop;

public abstract class Product {

    //Falt for alla produkter
    private String articleNumber;
    private String title;
    private double price;
    private String description;

    //konstruktor
    public Product(String articleNumber, String title, double price, String description) {
        this.articleNumber = articleNumber;
        this.title = title;
        this.price = price;
        this.description = description;
    }

    //metod som ar abstract som maste implementeras av subklassser
    public abstract String category();

    //getters och setters
    public String getArticleNumber() {
        return articleNumber;
    }

    public void setArticleNumber(String articleNumber) {
        this.articleNumber = articleNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    //metoden for att skriva ut produktens info
    public String getInfo(){
        return "Artikelnummer:" + articleNumber +
                "\nTitel:" + title +
                "\nPris:" + price +
                "\nBeskrivning:" + description +
                "\nKategori:" + category();
    }

}
