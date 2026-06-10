package engine;

import java.util.Scanner;

import command.BuildFarmCommand;
import command.EndTurnCommand;
import state.ColonyState;
import system.FoodSystem;
import ui.UI;

public class GameEngine {

    Scanner scanner;

    public GameEngine(Scanner scanner) { this.scanner = scanner; }

    public void start(ColonyState state) {
        int choice = 0;
        char confirmation = 'N';

        FoodSystem foodSystem = new FoodSystem();
        EndTurnCommand endTurn = new EndTurnCommand();
        BuildFarmCommand buildFarm = new BuildFarmCommand();
        RandomEventEngine randomEvent = new RandomEventEngine();

        while (state.getPopulation() > 0) {
            UI.clearScreen();
            UI.displayColonyStatus(state);

            System.out.println("\n(?) What would you like to do?");
            System.out.println("   (0 - End Turn)");
            System.out.println("   (1 - Gather Food)");
            System.out.println("   (2 - Build Farm)");
            System.out.println("   (3 - Explore)");
            System.out.print("(>) ");
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                continue;
            }

            if (choice == 0) {
                UI.clearScreen();
                UI.displayColonyStatus(state);
                System.out.print("\n(?) Are you sure? You want to end the turn? (Y/N)\n(>) ");
                try {
                    confirmation = scanner.nextLine().toUpperCase().charAt(0);
                } catch (StringIndexOutOfBoundsException e) {
                    confirmation = 'N';
                }
                if (confirmation == 'Y') {
                    UI.clearScreen();
                    UI.displayColonyStatus(state);

                    foodSystem.update(state);

                    UI.displayPressEnterToContinue();
                    scanner.nextLine();


                }
            }
            else if (choice == 1) {
                System.out.println("\nYou decide to gather food for your colony.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                UI.clearScreen();
                UI.displayColonyStatus(state);
                System.out.println("\nYou send out a team of colonists to forage for food in the surrounding area.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                UI.clearScreen();
                UI.displayColonyStatus(state);
                int gatheredFood = (state.getPopulation() * 3 / 2);
                System.out.println("\nAfter a long day of searching, they return with " + gatheredFood
                        + " units of food!");

                UI.displayPressEnterToContinue();
                scanner.nextLine();

                state.setFood(state.getFood() + gatheredFood);
                foodSystem.update(state);
                endTurn.execute(state);
            }
            else if (choice == 2) {
                System.out.println("\nYou decide to build a farm to increase your food production.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                if (state.getMaterials() < 100) {
                    System.out.println("\nBut you don't have enough materials to build a farm!"
                            + "\nYou need at least 100 units of materials to construct a farm.");
                    UI.displayPressEnterToContinue();
                    scanner.nextLine();
                    continue;
                }

                UI.clearScreen();
                UI.displayColonyStatus(state);
                System.out.println(
                        "\nYour colonists work together to construct a farm on the outskirts of the colony.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                UI.clearScreen();
                UI.displayColonyStatus(state);
                buildFarm.execute(state);
                foodSystem.update(state);
                endTurn.execute(state);
                System.out.println("\nThe farm is now operational!");
                System.out.println("They will now produce" + " " + state.getFarms() * 15
                        + " units of food at the end of each turn.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();
            }
            else if (choice == 3) {

                System.out.println("\nYou decide to send out an exploration team"
                        + "\nto scout the surrounding area and search for resources.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                UI.clearScreen();
                UI.displayColonyStatus(state);
                System.out.println("\nThe exploration team sets out, venturing into the uncharted territory"
                        + "\nto discover what lies beyond the colony.");
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                UI.clearScreen();
                UI.displayColonyStatus(state);
                randomEvent.explore(state);
                foodSystem.update(state);
                UI.displayPressEnterToContinue();
                scanner.nextLine();

                UI.clearScreen();
                UI.displayColonyStatus(state);
                endTurn.execute(state);
                UI.displayPressEnterToContinue();
                scanner.nextLine();
            }
        }



        // GAME OVER
        UI.clearScreen();
        System.out.println("\nYour colony has perished after " + state.getTurn() + " turns. :(");
        System.out.print("\nPress [ENTER] to end the game... ");
        scanner.nextLine();
        System.out.println("\nBetter luck next time! Thank you for playing!");
    }

    public ColonyState initialize() {
        // VARIABLES
        String colonyName = "Unamed Colony";
        int population = 0, food = 0, turn = 0;
        int difficultyChoice = 0;
        char confirmation = 'N';
        Difficulty difficulty = Difficulty.NORMAL;

        // INTERACTIONS
        System.out.print("\nYou've been tasked with building a new colony on a distant planet.");
        scanner.nextLine();
        System.out.print(
                "Your goal is to manage resources, expand your colony, and ensure the survival of your colonists.");
        scanner.nextLine();
        System.out
                .print("Make strategic decisions to grow your population, gather food, and explore the possiblities.");
        scanner.nextLine();
        System.out.println("\nGood luck, and may your colony thrive in the unknown conditions of space!");
        UI.displayPressEnterToContinue();
        scanner.nextLine();

        UI.clearScreen();
        System.out.println("\nLet's start by naming your colony.");
        while (confirmation != 'Y') {
            System.out.print("\n(?) Enter colony name:\n(>) ");
            colonyName = scanner.nextLine();
            System.out.print("\n(?) Are you sure you want to name your colony \"" + colonyName + "\"? (Y/N)\n(>) ");
            try {
                confirmation = scanner.nextLine().toUpperCase().charAt(0);
            } catch (StringIndexOutOfBoundsException e) {
                confirmation = 'N';
            }
        }
        System.out.println("\nGreat! Your colony will be named \"" + colonyName + "\"!");

        UI.displayPressEnterToContinue();
        scanner.nextLine();

        UI.clearScreen();

        System.out.println("\nColony Name:\t" + colonyName);
        System.out.println("Population:\t???");
        System.out.println("Food:\t\t???");

        System.out.println("\nNow, I need to get your data by asking you a few questions about your colony.");
        while (true) {
            System.out.print("\n(?) How many colonists do you have? (Enter a number)\n(>) ");
            try {
                population = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nSorry, but that's invalid. Please enter a valid number for the population.");
                continue;
            }

            if (population < 100) {
                System.out.print("\n" + population + "?! ");
                System.out.println("That's a small colony! Which would not manage to survive for long."
                        + "\nYou should consider starting with a larger population.");
            }
            else if (population < 10000) {
                System.out.println("\n" + population + " is a decent-sized colony! You have some room to grow, "
                        + "\nbut you'll need to manage your resources wisely.");
                break;
            }
            else System.out.println("\nWow, that's too large for a smaller ship! I believe you made a typo");
        }

        UI.displayPressEnterToContinue();
        scanner.nextLine();

        UI.clearScreen();

        System.out.println("\nColony Name:\t" + colonyName);
        System.out.println("Population:\t" + population);
        System.out.println("Food:\t\t???");

        System.out.println(
                "\nBefore we can identify your food supply, I need to know the difficulty you want to play on. "
                        + "\nThis will affect the challenges you face and the resources available to you.");

        while (true) {
            System.out.print(
                    "\n(?) Choose the game difficulty (number)\n    (1 - Normal)\n    (2 - Hard)\n(>) ");
            try {
                difficultyChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("\nSorry, but that's invalid. Defaulting to \"Normal\" difficulty.");
                difficulty = Difficulty.NORMAL;
            }
            if (difficultyChoice == 1) difficulty = Difficulty.NORMAL;
            else if (difficultyChoice == 2) difficulty = Difficulty.HARD;
            else System.out.println("\nSorry, but that's invalid. Defaulting to \"Normal\" difficulty.");

            switch (difficulty) {
            case NORMAL:
                food = population * 5;
                System.out.println("\nBy choosing \"Normal\" difficulty, you have " + food + " of food to start with. "
                        + "\nThis should give you a good chance to grow your colony and explore the possibilities.");
                break;
            case HARD:
                food = population * 3;
                System.out.println("\nBy choosing \"Hard\" difficulty, you have " + food + " of food to start with. "
                        + "\nThis will make it more challenging to grow your colony,"
                        + "\nbut it will also make your successes more rewarding.");
                break;
            }

            System.out.print("\n(?) Do you want to start the game with this difficulty? (Y/N)\n(>) ");
            try {
                confirmation = scanner.nextLine().toUpperCase().charAt(0);
            } catch (StringIndexOutOfBoundsException e) {
                confirmation = 'N';
            }
            if (confirmation == 'Y') break;
            else System.out.println("\nNo worries! Let's choose the difficulty again.");
        }

        UI.clearScreen();

        System.out.println("\nColony Name:\t" + colonyName);
        System.out.println("Population:\t" + population);
        System.out.println("Food:\t\t" + food);

        System.out.println("\nGreat! Your colony is all set up and ready to go.");

        UI.displayPressEnterToContinue();
        scanner.nextLine();
        System.out.print(
                "\nFrom here, you can start making decisions to grow your population, gather resources, "
                        + "\nand explore the possibilities of space colonization.");
        scanner.nextLine();
        System.out.println("\nRemember to manage your resources wisely and make strategic choices to"
                + "\nensure the survival and prosperity of your colony!");

        UI.displayPressEnterToContinue();
        scanner.nextLine();

        // INTERACTION -> DEFINES --> COLONY STATE
        return new ColonyState(colonyName, population, food, turn, difficulty);
    }
}