package org.SOLID_PRINCIPLE;
interface Waiter{
    void takeOrder();
    void serveFood();
}
interface DishWasher{
    void washesDish();
}
interface Chef {
    void cookFood();
}
class WaiterWork implements Waiter{
    @Override
    public void takeOrder() {
        // takes order from customer.
    }

    @Override
    public void serveFood() {
        // serve the food to customer.
    }
}
class DishWashing implements DishWasher{
    @Override
    public void washesDish() {
        // washing the dishes.
    }
}
class CookingFood implements Chef{
    @Override
    public void cookFood() {
        // cooking the food for customer.
    }
}
public class Interface_Segmented_Principle {
    public static void main(String[] args) {
        WaiterWork work = new WaiterWork();
        work.takeOrder();
        work.serveFood();
    }
}
