package buoi_1;

public class Student {
    private int id;
    private String name;
    private String homeTown;
    private float score;

    public Student(String name, String homeTown, float score) {
        this.name = name;
        this.homeTown = homeTown;
        this.score = score;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHomeTown() {
        return homeTown;
    }

    public void setHomeTown(String homeTown) {
        this.homeTown = homeTown;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }
}
