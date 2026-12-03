package AnimalGame.Animals;

import AnimalGame.Game;

public class Crab extends Animal {

    public Crab(String name, int xPos, int yPos) {
        super(name, xPos, yPos);
        this.direction = 3; // Начинает идти вправо
    }

    @Override
    public void move() {
        int step = 100;
        if (direction == 3) { // Идём вправо
            xPos += step;
            if (xPos >= Game.fieldWidth) {
                xPos = Game.fieldWidth;
                direction = 1; // Разворачиваемся влево
            }
        } else { // Идём влево (direction == 1)
            xPos -= step;
            if (xPos <= 0) {
                xPos = 0;
                direction = 3; // Разворачиваемся вправо
            }
        }
    }
}

