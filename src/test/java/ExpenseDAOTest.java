import org.junit.Test;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ExpenseDAOTest {

    @Test
    public void unrefundedExpensesTest() {
        RefundalbleExpense taxi = new RefundalbleExpense("Taxi", 80.0, LocalDate.now(), false);
        RefundalbleExpense plane = new RefundalbleExpense("Plane", 350.0, LocalDate.now(), false);
        plane.refund();

        List<Expense> list = Arrays.asList(taxi, plane);
        ExpenseDAO dao = new ExpenseDAO(list);

        List<RefundalbleExpense> result = ExpenseDAO.showUnrefundedExpenses();
        assertEquals(1, result.size());
        assertEquals("Taxi", result.getFirst().getLabel());
    }

    @Test
    public void totalRecurringExpensesTest() {
        RecurringExpense netflix = new RecurringExpense("Car : Nissan GTR", 2000.0, LocalDate.now(), RecurringExpense.Recurrence.YEARLY);
        RecurringExpense gym = new RecurringExpense("Gym", 25.0, LocalDate.now(), RecurringExpense.Recurrence.MONTHLY);

        List<Expense> list = Arrays.asList(netflix, gym);
        ExpenseDAO dao = new ExpenseDAO(list);

        assertEquals(40.0, ExpenseDAO.totalRecurringExpenses(), 0.001);
    }

    @Test
    public void largeExpenseLabelsTest() {
        Expense achatPc = new Expense("", 1100.0, LocalDate.now());
        Expense coffee = new Expense("Coffee", 2.5, LocalDate.now());

        List<Expense> list = Arrays.asList(achatPc, coffee);
        ExpenseDAO dao = new ExpenseDAO(list);

        List<String> labels = dao.getLargeExpenseLabels();
        assertEquals(1, labels.size());
        assertTrue(labels.contains(""));
    }

    @Test
    public void totalExpensesTest() {
        Expense handCream = new Expense("Hand cream Nivea", 45.0, LocalDate.now());
        Expense car = new Expense("Car : Audi", 1375.0, LocalDate.now());
        Expense hoodie = new Expense("Hoodie : off shoulder", 25.0, LocalDate.now());

        ExpenseDAO dao = new ExpenseDAO(Arrays.asList(handCream, car, hoodie));
        assertEquals(1445.0, dao.getTotalExpenses(), 0.001);
    }
}