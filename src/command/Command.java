package command;

import state.ColonyState;

public interface Command {
    void execute(ColonyState state);
}