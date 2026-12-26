package bai_4;

public class Dog extends Animal{
    private String breed;
    public Dog(String name, int age,String breed) {
        super(name, age);
        this.breed = breed;
    }
    @Override
    public String makeSound() {
        return "Gâu gâu";
    }
    @Override
    public String info() {
        // super.info() tái sử dụng logic lớp cha rồi bổ sung thêm
        return super.info() + ", giống " + breed;
    }
}
