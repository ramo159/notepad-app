package org.notepad;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

// To run the application type the following into the terminal:
// javac *.java
// java Notepad

// Notepad class to create and manage application window
public class Notepad extends JFrame implements ActionListener 
{
    // The text area of the window
    private JTextArea textArea;
    // The currently open file
    private File currentFile = null;
    // The text document class
    // Composition relationship
    private TextDocument document;

    // The name of the application
    public static final String APPLICATION_NAME = "Notepad";
    // Launches the window
    public static void main(String[] args) 
    {
        // Launch the GUI on the Event Dispatch Thread.
        SwingUtilities.invokeLater(() -> {
            new Notepad();
        });
    }

    // Creates a new Notepad Application
    public Notepad() 
    {
        super(APPLICATION_NAME);

        // Initialize the document with default values
        document = new TextDocument("", "", 12);
        
        // Create a text area inside a scroll pane and add it to the window
        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);
        
        // Create and set the menu bar
        setJMenuBar(createMenuBar());
        
        // Set Jframe default settings.
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    
    // Creates a new menu bar with operations
    private JMenuBar createMenuBar() 
    {
        JMenuBar menuBar = new JMenuBar();
        
        // File Menu
        JMenu fileMenu = new JMenu("File");
        String[] fileItems = {"New", "Open", "Save", "Save As", "Show Details"};

        // Add file menu items
        for (String item : fileItems) 
        {
            JMenuItem menuItem = new JMenuItem(item);
            menuItem.setActionCommand(item);
            menuItem.addActionListener(this);
            fileMenu.add(menuItem);
        }

        menuBar.add(fileMenu);
        
        // style Menu
        JMenu styleMenu = new JMenu("Style");
        String[] styleItems = {"Change Background Color", "Change Font Color", "Change Font Size"};
        
        // Add style menu items
        for (String item : styleItems) 
        {
            JMenuItem menuItem = new JMenuItem(item);
            menuItem.setActionCommand(item);
            menuItem.addActionListener(this);
            styleMenu.add(menuItem);
        }
        
        menuBar.add(styleMenu);

        // Tool Menu (Only has Word Count)
        JMenu toolsMenu = new JMenu("Tools");

        JMenuItem wordCountMenuItem = new JMenuItem("Word Count");
        wordCountMenuItem.setActionCommand("Word Count");
        wordCountMenuItem.addActionListener(this);
        toolsMenu.add(wordCountMenuItem);
        menuBar.add(toolsMenu);

        return menuBar;
    }

    
    // Defines what happens when menu items are selected
    @Override
    public void actionPerformed(ActionEvent e) 
    {
        // Get the command clicked on the action
        String command = e.getActionCommand();
        
        switch (command) {
            case "New":
                newFile();
                break;
            case "Open":
                openFile();
                break;
            case "Save":
                saveFile();
                break;
            case "Save As":
                saveFileAs();
                break;
            case "Show Details":
                showFileDetails();
                break;
            case "Change Background Color":
                changeBackgroundColor();
                break;
            case "Change Font Color":
                changeFontColor();
                break;
            case "Change Font Size":
                changeFontSize();
                break;
            case "Word Count":
                showWordCount();
                break;
            default:
                break;
        }
    }
    
    // Clears the text area and resets the document for a new file
    private void newFile() 
    {
        textArea.setText("");
        currentFile = null;
        document.setContent("");
        document.setFileName("");
        // Set title to new file
        setTitle(APPLICATION_NAME + " - " + "New File");
    }
    
    // Opens an existing text file, loads its content into the text area, and updates the document
    private void openFile() 
    {
        // Create new file chooser with filter to only text files
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt", "text"));

        // Open file chooser and handle selecting files
        int option = fileChooser.showOpenDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) 
        {
            currentFile = fileChooser.getSelectedFile();
            // If file opened succesfully
            try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) 
            {
                textArea.read(reader, null);
                String content = textArea.getText();
                document.setContent(content);
                document.setFileName(currentFile.getName());
                setTitle(APPLICATION_NAME + " - " + currentFile.getName());

            } 
            // Otherwise catch an exception
            catch (IOException ex) 
            {
                JOptionPane.showMessageDialog(this, "Error opening file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Saves the current file
    private void saveFile() 
    {
        if (currentFile != null) 
        {
            // Try to open new buffered writing object
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(currentFile))) 
            {
                textArea.write(writer);
                // Update content of the file
                document.setContent(textArea.getText());
                setTitle(APPLICATION_NAME + " - " + currentFile.getName());
            } 
            catch (IOException ex) 
            {
                JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        } 
        // When file doesn't exist save as new file
        else 
        {
            saveFileAs();
        }
    }
    
    // Saves the current file with a new name
    private void saveFileAs() 
    {
        // Create new file chooser with filter to only text files
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Text Files", "txt", "text"));

        // Open file chooser and handle selecting files
        int option = fileChooser.showSaveDialog(this);
        if (option == JFileChooser.APPROVE_OPTION) 
        {
            currentFile = fileChooser.getSelectedFile();

            // Add a .txt extension if not present
            if (!currentFile.getName().toLowerCase().endsWith(".txt")) 
            {
                currentFile = new File(currentFile.getAbsolutePath() + ".txt");
            }

            document.setFileName(currentFile.getName());
            saveFile();
        }
    }
    
    // Changes the background color of the window
    private void changeBackgroundColor() 
    {
        // Open color picker and update color
        Color newColor = JColorChooser.showDialog(this, "Choose Background Color", textArea.getBackground());
        if (newColor != null) 
        {
            textArea.setBackground(newColor);
        }
    }
    
    // Changes the font color of the window
    private void changeFontColor()
    {
        // Open color picker and update color
        Color newColor = JColorChooser.showDialog(this, "Choose Font Color", textArea.getForeground());
        if (newColor != null) 
        {
            textArea.setForeground(newColor);
        }
    }
    
    // Changes the font size of the text in window
    private void changeFontSize() 
    {
        String sizeStr = JOptionPane.showInputDialog(this, "Enter Font Size:", textArea.getFont().getSize());
        if (sizeStr != null) {
            try 
            {
                // Get input size
                int newSize = Integer.parseInt(sizeStr);

                // Assign font size using metator, note font size must be at least 8 or error will occur
                document.setFontSize(newSize);
                Font currentFont = textArea.getFont();
                textArea.setFont(new Font(currentFont.getFontName(), currentFont.getStyle(), newSize));
            } 
            // Catches when input font size was not a number (or contained non numberical values)
            catch (NumberFormatException ex) 
            {
                JOptionPane.showMessageDialog(this, "Invalid font size entered!", "Error", JOptionPane.ERROR_MESSAGE);
            } 
            // Catches when input font size was outside of required range (less than 8)
            catch (InvalidFontSizeException ex) 
            {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Counts the number of words
    private void showWordCount()
    {
        String text = textArea.getText();
        int count = 0;
        // Helps track if on a word
        boolean onWord = false;
    
        // Iterate through each character
        for(int i = 0; i < text.length(); i++) 
        {
            char ch = text.charAt(i);
    
            // If not whitespace and not on a word, count++
            if(!Character.isWhitespace(ch))
            {
                if(!onWord) 
                {
                    count++;
                    // Mark it as on a word
                    onWord = true;
                }
            }
            // If its a space change onWord back to false
            else
            {
                onWord = false;
            }
        }
    
        // Shows word count in a dialog box
        JOptionPane.showMessageDialog(this, "Total words: " + count,"Word Count", JOptionPane.INFORMATION_MESSAGE);
    }

    // Shows the details of the current file using toString method from TextDocument
    private void showFileDetails()
    {
        // Use the toString method of the document to output details of the file
        JOptionPane.showMessageDialog(this, document.toString(), "File Details", JOptionPane.DEFAULT_OPTION);
    }
}
