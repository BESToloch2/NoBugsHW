package mock_live_coding_practice.gpt.order_lifecycle_system;

public class Main {
    /*\Requirements:
    The system must allow an order to be paid, shipped, delivered and canceled.
    Each order has an order number and a current state.
    Possible states: CREATED, PAID, SHIPPED,DELIVERED, CANCELLED.

    \Clarifications and constrains:
    number validation:
    "1001"	Valid
    "ORD-1001"	Valid
    null	Invalid
    ""	Invalid
    "   "	Invalid
    An invalid order number throws IllegalArgumentException.

    Each new order created with state "CREATED"
    State Transition Table:
    CREATED -> CANCELLED || PAID
    PAID -> CANCELLED || SHIPPED
    SHIPPED -> DELIVERED
    DELIVERED -> None
    CANCELLED -> None
    Any invalid state transition throws IllegalStateException
    The order state remains unchanged if a transition fails


    Entities, State and Behavior:
    "Since the current requirements involve only a single order, I would implement the state management logic directly in the Order class.
    If the system needs to manage multiple orders in the future, I can introduce an OrderManager class."

    Order: private final String number; State state; void pay(); void ship(); void deliver(); void cancel();
    State: CREATED, PAID, SHIPPED,DELIVERED, CANCELLED.

    \Relationships:
    Order has a State

    \Design:
    private final number; private State state = CREATED; Constructor public Order(String number); public State getState(); public String getNumber();
    pay(): CREATED -> PAID
    ship(): PAID -> SHIPPED
    deliver(): SHIPPED -> DELIVERED
    cancel(): CREATED or PAID -> CANCELED
    Invalid transition -> IllegalStateException

    \Examples:
    Order 1001 created
    Order 1001 paid
    Order 1001 shipped
    Order 1001 delivered
    * */
    public static void main(String[] args) {

        Order order1 = new Order("1001");
        Order order2 = new Order("ORD-1001");
        try{
            Order order3 = new Order(null);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try{
            Order order3 = new Order("");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        try{
            Order order3 = new Order("  ");
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        Order order4 = new Order("!@#");
        Order order5 = new Order("12_AD-1.2");
        //HappyPath
        System.out.println("Status order1 after creation: " + order1.getState());
        order1.pay();
        System.out.println("Status order1 after pay: " + order1.getState());
        order1.ship();
        System.out.println("Status order1 after ship: " + order1.getState());
        order1.deliver();
        System.out.println("Status order1 after delivery: " + order1.getState());
        try {
            order1.cancel();
        }catch (IllegalStateException e){
            System.out.println(e.getMessage());
        }
        //Positive case for cancellation
        System.out.println("Status order2 after creation: " + order2.getState());
        order2.cancel();
        System.out.println("Status order2 after cancellation: " + order2.getState());
        //State Integrity
        try {
            order2.ship();
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        }
        //Positive Case: PAID -> CANCELED
        System.out.println("Status order4 after creation: " + order4.getState());
        order4.pay();
        System.out.println("Status order4 after pay: " + order4.getState());
        order4.cancel();
        System.out.println("Status order4 after cancellation: " + order4.getState());
        //Negative Case: CREATED → SHIPPED
        try {
            System.out.println("Status order5 after creation: " + order5.getState());
            order5.ship();
        }catch (IllegalStateException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Status order5 after unsuccessful shipping after creation: " + order5.getState());
    }
}
