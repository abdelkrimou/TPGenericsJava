public class Produit {
    private int id ;
    private String name;
    private String brand;
    private Double price ;
    private String description;
    private int stockNumber;

    public Produit(int id, String name, String brand, int stockNumber, Double price, String description) {
        this.id = id;
        this.name = name;
        this.brand = brand;
        this.stockNumber = stockNumber;
        this.price = price;
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public int getStockNumber() {
        return stockNumber;
    }

    public Double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStockNumber(int stockNumber) {
        this.stockNumber = stockNumber;
    }
    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", nom='" + name + '\'' +
                ", marque='" + brand + '\'' +
                ", quantite=" + stockNumber +
                ", prix=" + price +
                ", description='" + description + '\'' +
                '}';
    }

}
