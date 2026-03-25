import java.util.ArrayList;

public class Views {
    public static void output(ArrayList<Object> testliste){
        for (var myObject : testliste){
            if (myObject instanceof Visitor) {
                IO.println("Besucher," + myObject);
            } else if (myObject instanceof Employee) {
                IO.println("Mitarbeiter," + myObject);
            }
            else IO.println("Falscher Typ");

        }
    }
}
