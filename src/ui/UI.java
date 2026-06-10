package ui;

import state.ColonyState;

public class UI {
    public static final void displayTitle() {
        System.out.println();
        border();
        System.out.println("\tS P A C E    C O L O N Y   S I M");
        System.out.println("\t     Dev by Ricky, 2026");
        border();
    }

    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("\n\n");
        displayTitle();
    }

    public static final void border() { System.out.println("================================================="); }
    public static final void section() { System.out.println("\n-- - -- - -- - -- - -- - -- - -- - -- - -- - --"); }

    public static final void displayMenu() { System.out.print("\nPress ENTER to start the game... "); }
    public static final void displayPressEnterToContinue() { System.out.print("\nPress [ENTER] to continue... "); }

    public static void displayColonyStatus(ColonyState state) {
        System.out.println("\nColony Name:\t" + state.getColonyName());
        System.out.println("Population:\t" + state.getPopulation());
        System.out.println("Food:\t\t" + state.getFood());
        System.out.println("Materials:\t" + state.getMaterials());
        System.out.println("Farms:\t\t" + state.getFarms());
        System.out.println("Year:\t\t" + getYear(state) + " (" + state.getTurn() + " turns)");
    }

    public static int getYear(ColonyState state) {
        int convertedYear = state.getTurn() * 3;
        return 2026 + convertedYear;
    }

}
