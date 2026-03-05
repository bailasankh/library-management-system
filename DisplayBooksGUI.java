package library;
import java.awt.FlowLayout;
import java.util.ArrayList;

import javax.swing.*;

public class DisplayBooksGUI extends JFrame {
	
	private Manager m;
	private JLabel l;
	private JPanel p;
	
    public DisplayBooksGUI(Manager m) {

        setTitle("All Books");
        setSize(400, 300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.m=m;
        
        p= new JPanel();
        p.setLayout(new FlowLayout(FlowLayout.LEFT));
        add(new JScrollPane(p));
        
        p.removeAll();
        ArrayList<Book> books = m.displayBooks();
        if (books.isEmpty()) {
        	p.add(new JLabel ("No books in the library "));
        }
        else {
        	for (Book b:books) {
        	l= new JLabel("ID:  "+b.getIDnumber()+"  ||  Title:  "+b.getTitle()+"  ||   Author:  "+b.getAuthor());
        	p.add(l);
        	}
        }
        p.revalidate();
        p.repaint();
    }
}
