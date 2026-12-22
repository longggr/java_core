package buoi_1;

public class Position {
    public enum PositionName {
        DEV, TEST, SCRUM_MASTER, PM
    }
    int id;
    PositionName name;

//    public Position(int id, PositionName name) {
//        this.id = id;
//        this.name = name;
//    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public PositionName getName() {
        return name;
    }

    public void setName(PositionName name) {
        this.name = name;
    }
}
