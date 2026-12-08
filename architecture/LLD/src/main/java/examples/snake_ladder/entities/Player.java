package examples. snake_ladder.entities;

public class Player {
    String name;
    int position;

    public void setPosition(int position) {
        this.position = position;
    }

    public Player(String name, int position) {
        this.name = name;
        this.position = position;
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }
}
