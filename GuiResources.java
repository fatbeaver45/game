import java.util.ArrayList;

public class GuiResources{


ArrayList<String> words;
int curr1;
int curr2;
boolean win1;
boolean win2;
public GuiResources(ArrayList<String> w, int c1, int c2){
words = w;
curr1 = c1;
curr2 = c2;
}

public ArrayList<String> getWords(){
    return words;
}

public void setWords(ArrayList<String> w){
    words = w;
}

public int getCurr1(){
    return curr1;
}

public void setCurr1(int c1){
    curr1 = c1;
}

public int getCurr2(){
    return curr2;
}

public void setCurr2(int c2){
    curr2 = c2;
}

public void setWin(boolean winner){
    if (winner){
        win1 = true;
    }
    else{
        win2 = true;
    }
}

public void resetWin(){
    win1 = false;
    win2 = false;
}


}