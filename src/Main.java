import java.util.List;

public class Main {
    public static void main(String[] args) {
        MetierProduitImpl metier = new MetierProduitImpl();
        System.out.println("-----------EXERCISE TP GENERIC---------");

        Produit P1 = new Produit(1,"MT23","LENOVO",200,4500.00,"portable laptop");
        Produit P2 = new Produit(2,"elite","HP",150,5500.00,"gamer");
        Produit P3 = new Produit(3,"airone","MAC",290,8900.00,"portable chip m1");
        Produit P4 = new Produit(4,"smi","DELL",100,3500.00,"screentouch");

        System.out.println("----------- ADD PRODUCTS: ---------");

        metier.add(P1);
        metier.add(P2);
        metier.add(P3);
        metier.add(P4);
        System.out.println("----------- GET PRODUCTS: ---------");

        List<Produit> produits = metier.getAll();

        for (Produit p:produits){
            System.out.println(p.toString());
        }

        System.out.println("----------- DELETE PRODUCTS: ---------");

        metier.delete(2);
        for (Produit p:produits){
            System.out.println(p.toString());
        }
        }
    }
