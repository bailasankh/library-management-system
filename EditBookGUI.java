package library;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EditBookGUI extends JFrame {
	private Manager m;
	private JLabel ID;
	private JTextField id;
	private JButton searchBtn;

    public EditBookGUI(Manager m) {

        setTitle("Edit Book");
        setSize(300, 150);
        setVisible(true);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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
    			new EditForm(b);
    		}
    		else {
    			JOptionPane.showMessageDialog(EditBookGUI.this,"Book With ID "+i+" Not Found ","Not Found", JOptionPane.WARNING_MESSAGE);
    		}
    	}
    }
    
    private class EditForm extends JFrame {
        private JTextField titleField;
        private JTextField authorField;
        private JTextField idField;
        private JButton saveBtn;
        private Book book;

        public EditForm(Book book) {
            this.book = book;

            setTitle("Edit Book");
            setSize(300, 250);
            setLayout(new FlowLayout());
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            JLabel titleLabel = new JLabel("Title:");
            JLabel authorLabel = new JLabel("Author:");
            JLabel idLabel = new JLabel("ID:");

            titleField = new JTextField(book.getTitle(), 10);
            authorField = new JTextField(book.getAuthor(), 10);
            idField = new JTextField(book.getIDnumber(), 10);
            idField.setEditable(false);

            JPanel p1 = new JPanel(new GridLayout(3, 2, 5, 5));
            p1.add(titleLabel);
            p1.add(titleField);
            p1.add(authorLabel);
            p1.add(authorField);
            p1.add(idLabel);
            p1.add(idField);
            add(p1);

            saveBtn = new JButton("Save Changes");
            JPanel p2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
            p2.add(saveBtn);
            add(p2);

            saveBtn.addActionListener(new SaveAction());

            setVisible(true);
        }
        private class SaveAction implements ActionListener{
        	public void actionPerformed (ActionEvent e) {
        		String newTitle = titleField.getText();
        		String newAuthor = authorField.getText();
        		
        		book.setTitle(newTitle);
        		book.setAuthor(newAuthor);
        		
        		JOptionPane.showMessageDialog(EditForm.this, "Book Updated! ");
        		dispose();
        	}
        }
    }
}
