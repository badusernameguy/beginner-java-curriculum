public class LocalVariable {
    public static void adoptDog() {
        String pet = "dog";
        System.out.println("The pet is " + pet);
    }

    public static void main(String[] args) {
        adoptDog();

        // Error: trying to use pet outside its method
        // System.out.println(pet);
    }
}
