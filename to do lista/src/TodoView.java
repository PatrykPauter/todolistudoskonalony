import javax.swing.*;
import javax.swing.table.AbstractTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

public class TodoView extends JFrame {

    private JTable tabela;
    private TodoTableModel tableModel;

    private JTextField poleDodaj = new JTextField(20);
    private JButton btnDodaj = new JButton("Dodaj");
    private JButton btnUsun = new JButton("Usuń");

    public TodoView() {
        super("Lista To-Do MVC");

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(500, 400);

        tableModel = new TodoTableModel();
        tabela = new JTable(tableModel);
        tabela.setFillsViewportHeight(true);

        JScrollPane scroll = new JScrollPane(tabela);

        JPanel dol = new JPanel();
        dol.setLayout(new BoxLayout(dol, BoxLayout.Y_AXIS));

        JPanel wiersz1 = new JPanel();
        wiersz1.add(new JLabel("Nowe zadanie:"));
        wiersz1.add(poleDodaj);

        JPanel wiersz2 = new JPanel();
        wiersz2.add(btnDodaj);
        wiersz2.add(btnUsun);

        dol.add(wiersz1);
        dol.add(wiersz2);

        this.add(scroll, BorderLayout.CENTER);
        this.add(dol, BorderLayout.SOUTH);
    }

    public void ustawZadania(List<Zadanie> zadania) {
        tableModel.setZadania(zadania);
    }

    public String getNoweZadanie() {
        return poleDodaj.getText();
    }

    public int getWybranyWiersz() {
        return tabela.getSelectedRow();
    }

    public void addDodajListener(ActionListener l) {
        btnDodaj.addActionListener(l);
    }

    public void addUsunListener(ActionListener l) {
        btnUsun.addActionListener(l);
    }

    public void addTableChangeListener(Runnable r) {
        tableModel.setOnChange(r);
    }

    class TodoTableModel extends AbstractTableModel {

        private String[] kolumny = {"ID", "Treść", "Wykonane"};
        private List<Zadanie> zadania;
        private Runnable onChange;

        public void setZadania(List<Zadanie> zadania) {
            this.zadania = zadania;
            fireTableDataChanged();
        }

        public void setOnChange(Runnable r) {
            this.onChange = r;
        }

        @Override
        public int getRowCount() {
            return zadania == null ? 0 : zadania.size();
        }

        @Override
        public int getColumnCount() {
            return kolumny.length;
        }

        @Override
        public String getColumnName(int column) {
            return kolumny[column];
        }

        @Override
        public Object getValueAt(int rowIndex, int columnIndex) {
            Zadanie z = zadania.get(rowIndex);
            switch (columnIndex) {
                case 0: return z.getId();
                case 1: return z.getTresc();
                case 2: return z.isWykonane();
            }
            return null;
        }

        @Override
        public boolean isCellEditable(int rowIndex, int columnIndex) {
            return columnIndex == 2;
        }

        @Override
        public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
            if (columnIndex == 2) {
                zadania.get(rowIndex).setWykonane((Boolean) aValue);
                if (onChange != null) onChange.run();
            }
        }

        @Override
        public Class<?> getColumnClass(int columnIndex) {
            if (columnIndex == 2) return Boolean.class;
            if (columnIndex == 0) return Integer.class;
            return String.class;
        }
    }
}
