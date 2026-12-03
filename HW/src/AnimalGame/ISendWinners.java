package AnimalGame;

import AnimalGame.Animals.Animal;

/**
 * Интерфейс описывает отправку списка победителей
 */
public interface ISendWinners {
    /** обязательный для реализации метод **/
    void send(Animal[] winners);
}
