enum Laptop{
    Dell(5000), Hp(6000), Lenovo(7000), Asus(8000);
    private int price;
    Laptop(int price){
        this.price = price;
    }
    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }
    
}
public class Enum3 {
    public static void main(String[] args) {
        for(Laptop l : Laptop.values()){
            System.out.println(l + " : " + l.getPrice());
        }
    }
    
}
