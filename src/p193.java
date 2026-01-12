public class p193<T> {
    private T t;
    public void add(T t){
        this.t = t;
    }
    public T get(){
        return t;
    }

    public<U> void inspectMethod(U u){
        System.out.println("T: " + t.getClass().getName());
        System.out.println("U: " + u.getClass().getName());
    }

    public static void main(String[] args) {
        p193<Integer> intBox = new p193<>();
        intBox.add(12);
        intBox.inspectMethod("Hello Generics");
    }
}
