public class generics<T> {


    private T name;

    public generics() {

        this.name = null;
    }
    public generics(T name) {

        this.name = name;
    }

    public T getName() {
        return name;
    }


    public void how() {
        System.out.println("This is how generics work");
    }


    public String toString() {
        return "name: " + name;
    }

}
