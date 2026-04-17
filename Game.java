import java.util.ArrayList;

import javax.swing.*;

public class Game{

    ArrayList<JButton> allButtons = new ArrayList<JButton>();
    GUI gui;
    WordGettter wordGettter;
    ArrayList<String> textOneRos = new ArrayList<>();

// transient -> i don't want to send this information 
// related to serialized things

    public Game(){
            gui = new GUI();
            wordGettter = new WordGettter();
            textOneRos = wordGettter.get50Words();
            for(int i = 0; i < (((Math.random())*30)+20); i++){
            allButtons.add(new JButton());
            }
    }

}