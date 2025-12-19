import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class ControllerZadanie {
    private static ViewZadanie viewZadanie = new ViewZadanie();
    private static ModelZadanie modelZadanie = new ModelZadanie();
    public ControllerZadanie(){
        showAllTask();
        viewZadanie.clickedButton(new addNewTask());
        viewZadanie.clickedRow(new deleteRow());
    }

    public static void main() {
        new ControllerZadanie();
    }
    private static void showAllTask(){
        addTasksToTable();
    }

    public static void addTasksToTable(){
        ArrayList<Object[]> tasks = modelZadanie.selectAllTasks();
        tasks.forEach(task -> viewZadanie.addNewTaskToTable(task));
    }

    class addNewTask implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            if(viewZadanie.getTresc().isEmpty() || viewZadanie.getStatus().isEmpty()){
                JOptionPane.showMessageDialog(
                        viewZadanie,
                        "Musisz coś wpisać w te pola",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
            } else if(!viewZadanie.getTresc().matches("[^0-9]*") || !viewZadanie.getStatus().matches("[^0-9]*")){
                JOptionPane.showMessageDialog(
                        viewZadanie,
                        "Nie mogą być liczby",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
            }
            else {
                modelZadanie.addNewTask(viewZadanie.getTresc(),viewZadanie.getStatus());
                viewZadanie.refreshModel();
                addTasksToTable();
            }
        }
    }

    class deleteRow implements ListSelectionListener {
        @Override
        public void valueChanged(ListSelectionEvent e) {

            if (e.getValueIsAdjusting()) {
                return;
            }

            int row = viewZadanie.getSelected();
            if (row < 0) {
                return;
            }

            int id = (int) viewZadanie.getTable().getValueAt(row, 0);
            modelZadanie.deleteTask(id);

            viewZadanie.refreshModel();
            addTasksToTable();
        }
    }

}
