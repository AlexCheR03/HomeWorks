package AnimalGame.Animals;

import java.util.Random;

public class Snake extends Animal {
    public Snake(String name, int xPos, int yPos) {
        super(name, xPos, yPos);
    }

    @Override
    public void move() {
        Random random = new Random();
        // 0 - направо, 1 - направо по диагонали, ...
        int step = random.nextInt(5);
        int newX = xPos, newY = yPos;
        int newDirection = direction;
        switch (step) {
            case 0: {
                switch (newDirection) {
                    case 0: newX = xPos + 1;
                            newDirection = 3;
                            break;
                    case 1: newY = yPos + 1;
                        newDirection = 0;
                        break;
                    case 2: newX = xPos - 1;
                        newDirection = 1;
                        break;
                    case 3: newY = yPos - 1;
                        newDirection = 2;
                        break;
                }
                break;
            }
            case 1: {
                switch (newDirection) {
                    case 0: newX = xPos + 1;
                        newY = yPos + 1;
                        break;
                    case 1: newY = yPos + 1;
                        newX = xPos - 1;
                        break;
                    case 2: newX = xPos - 1;
                        newY = yPos - 1;
                        break;
                    case 3: newY = yPos - 1;
                        newX = xPos + 1;
                        break;
                }
                break;
            }
            case 2: {
                switch (newDirection) {
                    case 0: newY = yPos + 1;
                        break;
                    case 1: newX = xPos - 1;
                        break;
                    case 2: newY = yPos - 1;
                        break;
                    case 3: newX = xPos + 1;
                        break;
                }
                break;
            }
            case 3: {
                switch (newDirection) {
                    case 0: newX = xPos - 1;
                        newY = yPos + 1;
                        break;
                    case 1: newY = yPos - 1;
                        newX = xPos - 1;
                        break;
                    case 2: newX = xPos + 1;
                        newY = yPos - 1;
                        break;
                    case 3: newY = yPos + 1;
                        newX = xPos + 1;
                        break;
                }
                break;
            }
            case 4: {
                switch (newDirection) {
                    case 0: newX = xPos - 1;
                        newDirection = 1;
                        break;
                    case 1: newY = yPos - 1;
                        newDirection = 2;
                        break;
                    case 2: newX = xPos + 1;
                        newDirection = 3;
                        break;
                    case 3: newY = yPos + 1;
                        newDirection = 0;
                        break;
                }
                break;
            }
        }

        if (newX >= 0 && newX <= 999 && newY >= 0 && newY <= 999) {
            xPos = newX;
            yPos = newY;
            direction = newDirection;
        }
    }
}
