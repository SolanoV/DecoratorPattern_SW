
public class TestCoffee{
    public static void main(String[] args){
        BlackCoffee bc=new BlackCoffee();
        Milk withMilk=new Milk(bc);
        CaramelSyrup withCaramelSyrup=new CaramelSyrup(bc);

        System.out.println("Black Coffee Ingredients: "+bc.getDescription());
        System.out.println("Cost: ₱"+bc.getCost());

        System.out.println("Black Coffee Ingredients with Milk: "+m.getDescription());
        System.out.println("Cost: ₱"+withMilk.getCost());

        System.out.println("Black Coffee Ingredients with Caramel Syrup: "+cs.getDescription());
        System.out.println("Cost: ₱"+withCaramelSyrup.getCost());
    }
}