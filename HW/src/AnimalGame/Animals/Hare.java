package AnimalGame.Animals;

import AnimalGame.Game;

import java.util.Random;

public class Hare extends Animal {

    public Hare(String name, int xPos, int yPos) {
        super(name, xPos, yPos);
    }

    @Override
    public void move() {
        Random random = new Random();
        // Выбираем случайное направление: 0 - down, 1 - left, 2 - up, 3 - right
        direction = random.nextInt(4);
        // Длина прыжка от 2, до 4 вкл
        int jumpLength = random.nextInt(2, 4);

        //possible steps
        switch (direction) {
            case 0: // Вниз (y увеличивается)
                yPos += jumpLength;
                if (yPos > Game.fieldHeight) {
                    yPos = Game.fieldHeight;
                }
                break;
            case 1: // Влево (x уменьшается)
                xPos -= jumpLength;
                if (xPos < 0) {
                    xPos = 0;
                }
                break;
            case 2: // Вверх (y уменьшается)
                yPos -= jumpLength;
                if (yPos < 0) {
                    yPos = 0;
                }
                break;
            case 3: // Вправо (x увеличивается)
                xPos += jumpLength;
                if (xPos > Game.fieldWidth) {
                    xPos = Game.fieldWidth;
                }
                break;
        }
    }

}
