package AnimalGame.Animals;

import java.util.Random;

public class Somebody extends Animal {

    public Somebody(String name, int xPos, int yPos) {
        super(name, xPos, yPos);
    }

    @Override
    public void move() {
        Random random = new Random();
        xPos += random.nextInt(-600,600);
        yPos += random.nextInt(-600, 600);
    }



}
