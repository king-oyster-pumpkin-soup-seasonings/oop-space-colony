package command;

public class BuildFarmCommand implements Command {

    @Override
    public void execute(state.ColonyState state) {
        if (state.getMaterials() >= 100) {
            state.setMaterials(state.getMaterials() - 100);
            state.setFarms(state.getFarms() + 1);
        }
    }


}