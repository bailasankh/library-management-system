package library;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DeleteBookGUI extends JFrame {

	private Manager m;
	private JLabel ID;
	private JTextField id;
	private JButton deleteBtn;

    public DeleteBookGUI(Manager m) {

        setTitle("Delete Book");
        setSize(300, 150);
        setVisible(true);
        
        this.m=m;
        ID = new JLabel("Book ID: ");
        id = new JTextField(10);
        deleteBtn = new JButton("delete");
        setLayout(new FlowLayout());
        add(ID);
        add(id);
        add(deleteBtn);
        deleteBtn.addActionListener(new DeleteAction());
        
    }
    //the inner class
    private class DeleteAction implements ActionListener{
    	public void actionPerformed (ActionEvent e) {
    		String i = id.getText();
    		Book b = m.searchBook(i);
    		if (b !=null) {
    			 m.deleteBook(b);
                 JOptionPane.showMessageDialog(DeleteBookGUI.this, "Book Deleted!");
    		}
    		else {
    			JOptionPane.showMessageDialog(DeleteBookGUI.this,"Book With ID "+i+" Not Found ","Not Found", JOptionPane.WARNING_MESSAGE);
    		}
    	}
    }
}
