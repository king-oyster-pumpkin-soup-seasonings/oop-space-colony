package command;

import state.ColonyState;
import ui.UI;

public class EndTurnCommand implements Command {

    @Override
    public void execute(ColonyState state) {
        state.setTurn(state.getTurn() + 1);
        System.out.println("\nEnding turn... fast forwarding to " + UI.getYear(state) + "...");
    }

}