public class Visitor extends Person{
    private String type;

    public Visitor(String name, String givenname, int age, String type) {
        super(name, givenname, age);
        this.type = type;
    }


    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return super.toString() + ',' + type;
    }
}
