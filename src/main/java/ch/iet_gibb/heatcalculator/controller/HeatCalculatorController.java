package ch.iet_gibb.heatcalculator.controller;

import ch.iet_gibb.heatcalculator.model.ControllerViewInterface;
import ch.iet_gibb.heatcalculator.model.Tank;
import ch.iet_gibb.heatcalculator.view.HeatCalculatorView;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

import java.util.List;

public class HeatCalculatorController implements EventHandler<ActionEvent> {
    protected List<Tank> models;
    protected ControllerViewInterface view;
    protected int currentTank =0;

    public HeatCalculatorController(List<Tank> models) {
        this.models = models;
    }

    public void setView(ControllerViewInterface view){
        this.view=view;
    }

    public void startView(){
        view.startView(models.get(currentTank));
    }

    public void showNextLabel(){
        if(currentTank < models.size()-1) {
            currentTank++;
        }else{
            currentTank = 0;
        }
        view.startView(models.get(currentTank));
    }

    public String getTank(){
        return models.get(currentTank).toString();
    }

    @Override
    public void handle(ActionEvent actionEvent) {

    }
}
