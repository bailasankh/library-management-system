package library;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchBookGUI extends JFrame {
	
	private Manager m;
	private JLabel ID;
	private JTextField id;
	private JButton searchBtn;

    public SearchBookGUI(Manager m) {

        setTitle("Search Book");
        setSize(300, 150);
        setVisible(true);
        
        this.m=m;
        ID = new JLabel("Book ID: ");
        id = new JTextField(10);
        searchBtn = new JButton("search");
        setLayout(new FlowLayout());
        add(ID);
        add(id);
        add(searchBtn);
        searchBtn.addActionListener(new SearchAction());
        
    }
    //the inner class
    private class SearchAction implements ActionListener{
    	public void actionPerformed (ActionEvent e) {
    		String i = id.getText();
    		Book b = m.searchBook(i);
    		if (b !=null) {
    			JOptionPane.showMessageDialog(SearchBookGUI.this, "Book Found! \n ID: "+b.getIDnumber()+"\n Title: "+b.getTitle()+"\n Author : "+b.getAuthor());
    			
    		}
    		else {
    			JOptionPane.showMessageDialog(SearchBookGUI.this,"Book With ID "+i+" Not Found ","Not Found", JOptionPane.WARNING_MESSAGE);
    		}
    	}
    }
}
