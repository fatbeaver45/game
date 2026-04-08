public class Game{

    ArrayList<JButton> allButtons = new ArrayList<JButton>();
    GUI gui;

    public Game(){
            gui = new GUI();
            for(int i = 0; i < (((Math.random())*30)+20); i++){
            allButtons.add(new JButton());
            }
            gui.first();
    }

}