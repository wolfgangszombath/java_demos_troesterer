//TIP Zum <b>Ausführen</b> des Codes <shortcut actionId="Run"/> drücken oder
// Klicke auf das Symbol <icon src="AllIcons.Actions.Execute"/> in der Randleiste.
void main() {
    ArrayList <Object> myList = new ArrayList<>();
    ArrayList <Visitor> myVisitors = new ArrayList<>();
    Employee abc = new Employee("abc", "def", 40);
    myList.add(abc);
    Visitor def = new Visitor("def", "ghi", 30, "adult");
    myList.add(def);
    Views.output(myList);


}


