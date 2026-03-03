public class BusinessPerson extends Person{
    private int phoneNumber;

    public BusinessPerson(String name, String email, int phoneNumber) {
        super(name, email);
        this.phoneNumber = phoneNumber;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Phone Number: " + this.phoneNumber);
    }
}
