package library;
import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    public Manager m;

    public MainGUI(Manager m) {
        this.m = m;

        setTitle("Library System");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
        
        ImageIcon icon= new ImageIcon("brown.jpg");
        JLabel background = new JLabel(icon);
        background.setLayout(new BorderLayout());
        setContentPane(background);
        
        JPanel leftPanel = new JPanel();
        leftPanel.setOpaque(false);
        leftPanel.setLayout(new BoxLayout(leftPanel,BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(50,50,50,50));
        
        JLabel welcomeLabel = new JLabel("Welcome to the Library");
        welcomeLabel.setFont(new Font("Serif", Font.BOLD, 30));
        welcomeLabel.setForeground(Color.WHITE);
        welcomeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel subLabel = new JLabel("Search, Delete, Edit, Display any book you want");
        subLabel.setFont(new Font("Serif", Font.PLAIN, 16));
        subLabel.setForeground(Color.WHITE);
        subLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        subLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 30, 0));

        leftPanel.add(welcomeLabel);
        leftPanel.add(subLabel);
        
        Color softBeige = new Color(245, 240, 220);
        JButton addBtn = createButton("Add Book", softBeige);
        JButton searchBtn = createButton("Search Book", softBeige);
        JButton editBtn = createButton("Edit Book", softBeige);
        JButton deleteBtn = createButton("Delete Book", softBeige);
        JButton displayBtn = createButton("Display Books", softBeige);
        
        addVerticalButton(leftPanel, addBtn);
        addVerticalButton(leftPanel, searchBtn);
        addVerticalButton(leftPanel, editBtn);
        addVerticalButton(leftPanel, deleteBtn);
        addVerticalButton(leftPanel, displayBtn);

        background.add(leftPanel, BorderLayout.WEST);
        
        addBtn.addActionListener(e -> new AddBookGUI(m));
        searchBtn.addActionListener(e -> new SearchBookGUI(m));
        editBtn.addActionListener(e -> new EditBookGUI(m));
        deleteBtn.addActionListener(e -> new DeleteBookGUI(m));
        displayBtn.addActionListener(e -> new DisplayBooksGUI(m));

        setVisible(true);
        
    }
    
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.setFocusPainted(false);
        btn.setMaximumSize(new Dimension(200, 40)); // make buttons same size
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        return btn;
    }

    private void addVerticalButton(JPanel panel, JButton button) {
        panel.add(button);
        panel.add(Box.createRigidArea(new Dimension(0, 10))); // space between buttons
    }
    
    
    public static void main (String []args) {
    	Manager m= new Manager();
    	new MainGUI(m);
    }
}
