import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

public class TodoController {
    private TodoModel model;
    private TodoView view;

    public TodoController(TodoModel model, TodoView view) {
        this.model = model;
        this.view = view;

        view.addDodajListener(new DodajListener());
        view.addUsunListener(new UsunListener());
        view.addTableChangeListener(this::aktualizujStatus);

        odswiezWidok();
    }

    private void odswiezWidok() {
        List<Zadanie> lista = model.pobierzWszystkie();
        view.ustawZadania(lista);
    }

    private void aktualizujStatus() {
        List<Zadanie> lista = model.pobierzWszystkie();
        for (Zadanie z : lista) {
            model.zmienStatus(z.getId(), z.isWykonane());
        }
        odswiezWidok();
    }

    class DodajListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String tresc = view.getNoweZadanie().trim();
            if (tresc.isEmpty()) {
                // walidacja: pole nie może być puste
                JOptionPane.showMessageDialog(
                        view,
                        "Pole 'Nowe zadanie' nie może być puste!",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            // dodatkowa walidacja np. maksymalna długość
            if (tresc.length() > 100) {
                JOptionPane.showMessageDialog(
                        view,
                        "Zadanie nie może mieć więcej niż 100 znaków!",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            model.dodajZadanie(tresc);
            odswiezWidok();
        }
    }

    class UsunListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int wiersz = view.getWybranyWiersz();
            if (wiersz == -1) {
                // walidacja: wybrano wiersz
                JOptionPane.showMessageDialog(
                        view,
                        "Najpierw wybierz zadanie do usunięcia!",
                        "Błąd",
                        JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            List<Zadanie> lista = model.pobierzWszystkie();
            int id = lista.get(wiersz).getId();
            model.usunZadanie(id);
            odswiezWidok();
        }
    }
}
