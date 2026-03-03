public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Levi", "LeviRay@gmail.com");
        person1.display();
        BusinessPerson updatePerson = new BusinessPerson("Levi", "LeviRay@gmail",123456789);
        updatePerson.display();
    }
}
