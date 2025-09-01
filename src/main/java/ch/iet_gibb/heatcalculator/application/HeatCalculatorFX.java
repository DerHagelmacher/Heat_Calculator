/** @author Nicolas Ammeter
 * @version 1.0.0
 * @since  30.08.2024
 */

package ch.iet_gibb.heatcalculator.application;

import ch.iet_gibb.heatcalculator.controller.HeatCalculatorController;
import ch.iet_gibb.heatcalculator.model.RoundTank;
import ch.iet_gibb.heatcalculator.model.SquareTank;
import ch.iet_gibb.heatcalculator.model.Tank;
import ch.iet_gibb.heatcalculator.view.AlternativeHeatCalculatorView;
import ch.iet_gibb.heatcalculator.view.HeatCalculatorView;
import javafx.application.Application;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

/**
 * Die Hauptklasse für den HeatCalculator
 * Diese Klasse enthält den Einstiegspunkt (main-Methode) des Programms und erstellt zwei unterschiedliche Tanks:
 * einen rechteckigen (SquareTank) und einen runden (RoundTank), um deren Volumen, gespeicherte Energie und Heiztage zu berechnen.
 */
public class HeatCalculatorFX extends Application{

    /**
     * Die Hauptmethode des Programms. Diese Methode wird beim Start des Programms aufgerufen.
     * Sie erstellt ein SquareTank- und ein RoundTank-Objekt und gibt deren Informationen auf der Konsole aus.
     *
     */

    @Override
    public void start(Stage stage) throws Exception {
        List<Tank> models = createModels();
        HeatCalculatorController controller = new HeatCalculatorController(models);
        HeatCalculatorView view = new HeatCalculatorView(stage, controller);
        controller.setView(view);
        controller.startView();
    }
    /*
    @Override
    public void start(Stage stage) throws Exception {
        List<Tank> models = createModels();
        HeatCalculatorController controller = new HeatCalculatorController(models);
        AlternativeHeatCalculatorView view = new AlternativeHeatCalculatorView(stage, controller);
        controller.setView(view);
        controller.startView();
    }
*/
    protected List<Tank> createModels(){
        ArrayList<Tank> tanks = new ArrayList<>();
        tanks.add(new RoundTank("Tank 1", 100.0, 100.0, 10.0, 10.0));
        tanks.add(new SquareTank("Tank 2", 45.5, 200.0, 15.0, 10.0));

        return tanks;
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

}
