// Milan Chandra, Ulises Cantor, Quinn
// Menchukov
// Period 5
// 3/27/2026
// Server game project
// Mouse maze 1 vs 1 game where each player has to compete to 
// complete the maze first, utilizing onMouseDrag() 
// and nodes on screen that lead players to their final destination
import java.io.IOException;
import java.util.regex.Matcher;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;


public class GUI extends JFrame {
    
    public GUI(){
        UIManager.setLookAndFeel("com.sun.java.swing.plaf.windows.WindowsLookAndFeel");

        setTitle("Multitype");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         try {
            System.out.println(getClass().toString());
            Image blackImg = ImageIO.read(getResource("background1.jpg"));
            setContentPane(new ImagePanel(blackImg));
            

        } catch (IOException e) {
            e.printStackTrace();
            
        }
        JTextArea wordsToType= new JTextArea(10, 30);
        wordsToType.setEditable(false);

        this.add(wordsToType);
        JTextArea myTyped = new JTextArea(10,30);
        myTyped.setEditable(true);


          javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
        
    }
    //precondition: the typed variable contains how much the opponent has typed CORRECTLY
    public void highlightTheirWords(String typed){
        String a = wordsToType.getText().substring(0,typed.length()-1);
        String b = wordsToType.getText().substring(typed.length()-1);
        wordsToType.setText("<html><font color=red>"+a+"/font"+b+"/html");
    }
    public void setWords(String target){
        wordsToType.setText(target);
    }
}
