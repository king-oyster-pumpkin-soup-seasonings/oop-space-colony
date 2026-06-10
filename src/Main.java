import java.util.Scanner;
import engine.GameEngine;
import state.ColonyState;
import ui.UI;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        UI.displayTitle();
        UI.displayMenu();
        scanner.nextLine();

        GameEngine game = new GameEngine(scanner);

        ColonyState state = game.initialize();
        game.start(state);

    }

}
