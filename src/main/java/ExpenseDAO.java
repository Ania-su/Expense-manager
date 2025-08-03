import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ExpenseDAO {

    private static List<Expense> expenses;

    public ExpenseDAO(List<Expense> expenses) {
        this.expenses = expenses;
    }

    public static List<RefundalbleExpense> showUnrefundedExpenses () {
        return expenses.stream()
                .filter(e -> e instanceof RefundalbleExpense)
                .map(e -> (RefundalbleExpense) e)
                .filter(e -> !e.isRefunded())
                .collect(Collectors.toList());
    }

    public static double totalRecurringExpenses () {
        return expenses.stream()
                .filter(e -> e instanceof RecurringExpense)
                .map(Expense::getAmount)
                .reduce(0.0, Double::sum);
    }

    public List<String> getLargeExpenseLabels() {
        return expenses.stream()
                .filter(Expense::isLargeExpense)
                .map(Expense::getLabel)
                .collect(Collectors.toList());
    }

    public double getTotalExpenses() {
        return expenses.stream()
                .map(Expense::getAmount)
                .reduce(0.0, Double::sum);
    }

    public static void main(String[] args) {
        RefundalbleExpense expense1 = new RefundalbleExpense("Food", 1200, LocalDate.now(), false);
        RefundalbleExpense expense2 = new RefundalbleExpense("taxi", 100, LocalDate.now(), false);
        RecurringExpense expense3 = new RecurringExpense("taxi", 50, LocalDate.now(), RecurringExpense.Recurrence.YEARLY);
        RecurringExpense expense4 = new RecurringExpense("iPad", 500, LocalDate.now(), RecurringExpense.Recurrence.YEARLY);
        expense1.refund();
        expense2.refund();
        List<Expense> expenseList = Arrays.asList(expense1, expense2, expense3, expense4);

        ExpenseDAO dao = new ExpenseDAO(expenseList);

        for (RefundalbleExpense e : showUnrefundedExpenses()) {
            System.out.println(e);
        }

        System.out.println("\nTotal recurring expenses : " + totalRecurringExpenses() + "$");

        System.out.println("\nLabel over 100$ :");
        for (String label : dao.getLargeExpenseLabels()) {
            System.out.println("    - " + label);
        }

        System.out.println("\nTotal expenses : " + dao.getTotalExpenses() + "$");
    }
}
