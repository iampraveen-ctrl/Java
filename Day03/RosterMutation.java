import java.util.Arrays;
import java.util.List;

public class RosterMutation {

    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {

        Arrays.fill(roster, defaultRole);

        return Arrays.asList(roster);
    }

    public static void main(String[] args) {

        String[] roster = {
                "Manager",
                "Developer",
                "Tester"
        };

        List<String> list = resetShiftRoster(roster, "OPEN");

        System.out.println("Initial roster: " + list);

        list.set(1, "Developer");

        System.out.println("After modification: " +
                Arrays.toString(roster));

        try {
            list.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add elements to fixed-size list");
        }
    }
}