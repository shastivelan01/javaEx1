enum Laptop {
    Asus() , Vigtus(70000), Aser(60000) , Dell(45000);
    
    int price ;
    String emotion;
    
    private Laptop(){
        price = 40000;
    }

    private Laptop(int price){
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    

}


public class Enum {

    public static void main(String[] args) {

        Laptop lap = Laptop.Asus ;
        Laptop lap1 = Laptop.Dell;
        System.out.println(lap.getPrice());
        System.out.println(lap1.getPrice());
        
    }
    
}
