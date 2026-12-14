import java.util.Arrays;

public class QueueExpansion {

    static class Event {

        String eventName;

        Event(String eventName) {
            this.eventName = eventName;
        }

        @Override
        public String toString() {
            return eventName;
        }
    }

    public static Event[] growQueue(Event[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException(
                    "New capacity cannot be smaller than current capacity"
            );
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        Event[] current = {
                new Event("Login"),
                new Event("Logout"),
                new Event("Payment")
        };

        Event[] expanded = growQueue(current, 5);

        System.out.println(Arrays.toString(expanded));

        System.out.println("New capacity: " + expanded.length);
    }
}