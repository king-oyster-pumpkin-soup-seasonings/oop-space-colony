package system;

import state.ColonyState;

public class FoodSystem {

    public void update(ColonyState state) {

        int population = state.getPopulation();
        int food = state.getFood();
        int farms = state.getFarms();

        food += farms * Math.max(15, population / 20);

        int requiredFood = population;

        if (food >= requiredFood)
            state.setFood(food - requiredFood);
        else {
            int shortage = requiredFood - food;
            state.setFood(0);

            int newPopulation = population - shortage;

            if (newPopulation < 0)
                newPopulation = 0;

            state.setPopulation(newPopulation);
        }

    }
}