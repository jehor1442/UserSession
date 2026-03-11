import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    JMenuItem sprzedazItem;
    JMenuItem raportyItem;
    JMenuItem usersItem;

    JLabel statusBar;

    public MainFrame() {

        setTitle("System Obsługi Sklepu");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Menu");

        sprzedazItem = new JMenuItem("Sprzedaż");
        raportyItem = new JMenuItem("Raporty");
        usersItem = new JMenuItem("Zarządzanie użytkownikami");

        menu.add(sprzedazItem);
        menu.add(raportyItem);
        menu.add(usersItem);

        menuBar.add(menu);
        setJMenuBar(menuBar);

        statusBar = new JLabel();
        add(statusBar, BorderLayout.SOUTH);

        setupPermissions();
        setupStatusBar();

        setVisible(true);
    }

    private void setupPermissions() {

        if(Session.getRole().equals("ADMIN")) {
            sprzedazItem.setVisible(true);
            raportyItem.setEnabled(true);
            usersItem.setVisible(true);
        }
        else if(Session.getRole().equals("USER")) {
            sprzedazItem.setVisible(true);

            raportyItem.setEnabled(false); // wyszarzone
            usersItem.setVisible(false);   // niewidoczne
        }
    }

    private void setupStatusBar() {
        statusBar.setText(
                "Zalogowano jako: " +
                        Session.getUser() +
                        " | Rola: " +
                        Session.getRole()
        );
    }
}