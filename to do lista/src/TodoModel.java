import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TodoModel {
    private final String PLIK = "zadania.txt";
    private List<Zadanie> zadania = new ArrayList<>();

    public TodoModel() {
        wczytajZPliku();
    }

    public List<Zadanie> pobierzWszystkie() {
        return new ArrayList<>(zadania);
    }

    public void dodajZadanie(String tresc) {
        int nextId = zadania.isEmpty() ? 1 : zadania.get(zadania.size() - 1).getId() + 1;
        zadania.add(new Zadanie(nextId, tresc, false));
        zapiszDoPliku();
    }

    public void usunZadanie(int id) {
        zadania.removeIf(z -> z.getId() == id);
        zapiszDoPliku();
    }

    public void zmienStatus(int id, boolean status) {
        for (Zadanie z : zadania) {
            if (z.getId() == id) {
                z.setWykonane(status);
                break;
            }
        }
        zapiszDoPliku();
    }

    private void wczytajZPliku() {
        zadania.clear();
        File file = new File(PLIK);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                int id = Integer.parseInt(parts[0]);
                String tresc = parts[1];
                boolean wykonane = Boolean.parseBoolean(parts[2]);
                zadania.add(new Zadanie(id, tresc, wykonane));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void zapiszDoPliku() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(PLIK))) {
            for (Zadanie z : zadania) {
                pw.println(z.getId() + ";" + z.getTresc() + ";" + z.isWykonane());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
