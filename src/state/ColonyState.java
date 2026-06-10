package state;

import engine.Difficulty;

public class ColonyState {

    // VARIABLES
    private String colonyName;
    private int population, food, turn, materials;
    private int farms;
    private Difficulty difficulty;

    // CONSTRUCTOR
    public ColonyState(String colonyName, int population, int food, int turn, Difficulty difficulty) {
        this.colonyName = colonyName;
        this.population = population;
        this.food = food;
        this.turn = turn;
        this.farms = 0;
        this.materials = 0;
        this.difficulty = difficulty;
    }

    // METHODS
    public Difficulty getDifficulty() { return difficulty; }
    public String getColonyName() { return colonyName; }
    public int getPopulation() { return population; }
    public int getFood() { return food; }
    public int getTurn() { return turn; }
    public int getFarms() { return farms; }
    public int getMaterials() { return materials; }

    public void setTurn(int turn) { this.turn = turn; }
    public void setFood(int food) { this.food = food; }
    public void setPopulation(int population) { this.population = population; }
    public void setFarms(int farms) { this.farms = farms; }
    public void setMaterials(int materials) { this.materials = materials; }

}
