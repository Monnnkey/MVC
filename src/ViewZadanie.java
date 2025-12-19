import javax.swing.*;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class ViewZadanie extends JFrame {
    private String[] columns = {"id","Treść","Status"};
    private DefaultTableModel model = new DefaultTableModel(columns,0);
    private static Button btn = new Button("Dodaj zadanie");
    private JTextField txtStatus = new JTextField();
    private JTextField txtTresc = new JTextField();
    private JTable table = new JTable(model);
    public ViewZadanie() {

        JPanel form = new JPanel();
        JPanel tablePanel = new JPanel();
        JTabbedPane tabbedPane = new JTabbedPane();
        JScrollPane jScrollpane = new JScrollPane(table);

        JLabel labelTresc = new JLabel("Podaj tresc");
        JLabel labelStatus = new JLabel("Podaj status:");

        form.setLayout(new GridLayout(6,3));
        form.add(labelTresc);
        form.add(txtTresc);
        form.add(labelStatus);
        form.add(txtStatus);
        form.add(new JPanel());
        form.add(btn);

        tablePanel.add(jScrollpane, BorderLayout.CENTER);
        tabbedPane.add("Zadania",tablePanel);
        tabbedPane.add("Dodaj nowe zadania",form);

        add(tabbedPane);
        setSize(600,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void addNewTaskToTable(Object[] object){
        model.addRow(object);
    }

    public JTable getTable(){
        return table;
    }

    public int getSelected(){
        return table.getSelectedRow();
    }

    public void clickedRow(ListSelectionListener listener){
        table.getSelectionModel().addListSelectionListener(listener);
    }

    public void clickedButton(ActionListener actionListener){
        btn.addActionListener(actionListener);
    }

    public void refreshModel(){
        model.setRowCount(0);
    }

    public String getTresc(){
        return txtTresc.getText();
    }

    public String getStatus(){
        return txtStatus.getText();
    }

}
