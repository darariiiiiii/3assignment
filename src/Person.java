public abstract class Person {
    private int id;
    private String name;
    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public abstract void printInfo();

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "'}";
    }
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Person) {
            Person other = (Person) obj;
            return this.id == other.id;
        }
        return false;
    }
    @Override
    public int hashCode() {
        return id;
    }
}