import javax.swing.*;
public class Blank extends JFrame{
   
        Blank(String b1){
            super(b1);
        }
        Blank(){

        }
        void setComponents(){
            JLabel l1 = new JLabel("Hello");
            setLayout(null);
            l1.setBounds(200,200,100,30);
            add(l1);
        }

    public static void main(String[] args){

    Blank b1 = new Blank("Welcome to my Profile:");
    b1.setVisible(true);
    b1.setBounds(700,700,700,700);
    b1.setComponents();
    b1.setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
