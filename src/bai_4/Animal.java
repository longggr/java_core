package bai_4;

public class Animal {
    private String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public String makeSound() {
        return "...";
    }
    public void eat() {
        System.out.println(name + " đang ăn.");
    }
    public String info() {
        return name + ", " + age + " tuổi";
    }
}
