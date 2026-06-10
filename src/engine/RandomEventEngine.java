package engine;

import java.util.Random;

import state.ColonyState;

public class RandomEventEngine {

    private Random random = new Random();

    public void explore(ColonyState state) {
        int eventChance = random.nextInt(100) + 1;

        if (eventChance < 20) {
            System.out.println("\nWhile exploring, your colonists discovered a hidden cache of resources!");
            state.setMaterials(state.getMaterials() + random.nextInt(50) + 20);
        }
        else if (eventChance < 40) {
            System.out
                    .println("\nYour colonists encountered a dangerous storm while exploring and lost some supplies.");
            if (state.getMaterials() > 50)
                state.setMaterials(Math.max(0, state.getMaterials() - random.nextInt(40) + 10));
            else if (state.getFood() > 50) state.setFood(Math.max(100, state.getFood() - random.nextInt(40) + 10));
            else state.setFood(state.getFood() - Math.max(0, random.nextInt() + 10));
        }
        else if (eventChance < 60) {
            System.out.println("\nYour colonists found an abundance resources"
                    + "\nwhile exploring and returned with extra materials!");
            state.setMaterials(state.getMaterials() + random.nextInt(70) + 30);
        }
        else if (eventChance < 80) {
            System.out.println(
                    "\nYour colonists were attacked by space pirates while exploring and lost some lives and resources.");
            state.setPopulation(Math.max(0, state.getPopulation() - random.nextInt(20) + 5));
            state.setFood(Math.max(0, state.getFood() - (random.nextInt(30) + 10)));
        }
        else {
            System.out.println("\nYour colonists had a successful exploration and found nothing but beautiful views.");
        }
    }
}