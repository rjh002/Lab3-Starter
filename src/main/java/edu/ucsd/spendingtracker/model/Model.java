package edu.ucsd.spendingtracker.model;

import java.util.List;
import edu.ucsd.spendingtracker.repository.ExpenseRepository;

public class Model {
    private final ExpenseRepository repository;

    public Model(ExpenseRepository repository){
        this.repository = repository;
    }

    public void addExpense(Expense e){
        repository.addExpense(e);
    }

    public List<Expense> getExpenses(){
        return repository.getExpenses();
    }

    //Exercise 1
    public double getTotalSpending(){
        //Track the total spending
        double spending = 0.0;
        //For all expenses
        for(Expense e : repository.getExpenses()){
            //Total up each expense
            spending = spending + e.getAmount();
        }
        //Returnt the total expenses
        return spending;
    }


}
