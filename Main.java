import java.util.Arrays;
import java.util.List;

class NameCatcher {
    public static void main(String[] args) {

        List<String> names = Arrays.asList(
                "Harry", "Ron", "Hermione", "Draco", "Luna"
        );

        String searchName = "Hermione";

        boolean found = names.stream()
                .anyMatch(name -> name.equalsIgnoreCase(searchName));

        if (found) {
            System.out.println(searchName + " found in the array.");
        } else {
            System.out.println(searchName + " not found in the array.");
        }
    }
}
