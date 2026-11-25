public class bill {
    public static void main(String[] args) {
        int itemPrice=500,quantity=5;
        float subtotal;
        subtotal=itemPrice*quantity;
        double taxrate=0.16;
        double taxamount=taxrate*subtotal;
        double final_bill;
        final_bill= subtotal+taxamount;
        System.out.println("Subtotal is "+subtotal);
        System.out.println("Final Bill is "+final_bill);
    }
    
}
