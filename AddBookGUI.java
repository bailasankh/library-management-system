package library;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddBookGUI extends JFrame {
	
	private Manager m;
	private JTextField t;
	private JTextField a;
	private JTextField i;
	
    public AddBookGUI(Manager m) {
    	
    	this.m=m;

        setTitle("Add Book");
        setSize(300, 250);
        setVisible(true);
        setLayout(new FlowLayout());
        JLabel Title = new JLabel("Title");
        JLabel Author = new JLabel ("Author");
        JLabel ID = new JLabel ("ID");
        t = new JTextField(10);
        a = new JTextField(10);
        i = new JTextField(10);
        JPanel p1 = new JPanel(new GridLayout(3,2,5,5));
        p1.add(Title);
        p1.add(t);
        p1.add(Author);
        p1.add(a);
        p1.add(ID);
        p1.add(i);
        add(p1);
        
        JButton addBtn = new JButton("add");
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        p2.add(addBtn);
        add(p2);
        
        addBtn.addActionListener(new AddListener());
        
    }
    //the inner class 
    private class AddListener implements ActionListener{
    	public void actionPerformed(ActionEvent e) {
    		String title = t.getText();
    		String author = a.getText();
    		String ID = i.getText();
    		
    		Book b = new Book(title,author,ID);
    		m.addBook(b);
    		JOptionPane.showMessageDialog(AddBookGUI.this, "Book Added !");
    		dispose();
    		
    	}
    }
}
