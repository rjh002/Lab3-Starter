package edu.ucsd.spendingtracker;

import edu.ucsd.spendingtracker.datasource.InMemoryDataSource;
import edu.ucsd.spendingtracker.model.Model;
import edu.ucsd.spendingtracker.presenter.PresenterManager; //Exercise 1
import edu.ucsd.spendingtracker.presenter.SpendingPresenter;
import edu.ucsd.spendingtracker.presenter.SummaryPresenter; //Exercise 1
import edu.ucsd.spendingtracker.repository.ExpenseRepository;
import edu.ucsd.spendingtracker.view.SpendingView;
import edu.ucsd.spendingtracker.view.SummaryView; //Exercise 1
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        InMemoryDataSource dataSource = InMemoryDataSource.getDefaultDataSource();
        ExpenseRepository repository = new ExpenseRepository(dataSource);

        Model sharedModel = new Model(repository);

        SpendingView spendingView = new SpendingView();
        SummaryView summaryView = new SummaryView(); //Exercise 1

        SpendingPresenter listPresenter = new SpendingPresenter(sharedModel, spendingView);
        SummaryPresenter summaryPresenter = new SummaryPresenter(sharedModel, summaryView); //Exercise 1

        PresenterManager manager = new PresenterManager(); //Exercise 1
        manager.defineInteractions(primaryStage, "Spending Tracker", listPresenter, summaryPresenter); //Exercise 1

        /* Exercise 1 Removal
        primaryStage.setTitle("Spending Tracker");
        primaryStage.setScene(new Scene(view, 500, 600));
        primaryStage.setResizable(false);
        primaryStage.show();
        */
    }

    public static void main(String[] args) {
        launch(args);
    }
}