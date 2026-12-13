package mock_live_coding_practice.gpt.order_lifecycle_system;

public class Order {
    private final String number;
    private State state = State.CREATED;

    public Order(String number){
        if (number == null || number.isBlank()) throw new IllegalArgumentException("Number can not be null or empty");
        this.number = number;
        }

    public String getNumber(){
        return number;
    }

    public State getState(){
        return state;
    }

    public void pay(){
        if (state != State.CREATED){
            throw new IllegalStateException("Expected state: CREATED. Actual state: " + state);
        }
            state = State.PAID;
    }
    public void ship(){
        if (state != State.PAID) {
            throw new IllegalStateException("Expected state: PAID. Actual state: " + state);
        }
            state = State.SHIPPED;
    }
    public void deliver(){
        if (state != State.SHIPPED){
            throw new IllegalStateException("Expected state: SHIPPED. Actual state: " + state);
        }
            state = State.DELIVERED;
    }
    public void cancel(){
        if (state != State.CREATED && state != State.PAID) {
            throw new IllegalStateException("Expected state: CREATED or PAID. Actual state: " + state);
        }
            state = State.CANCELED;
    }
}

