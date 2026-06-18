package Advanced;
import java.awt.*;
class AWTex extends Frame{
    
    AWTex(){
        

        Label Email = new Label("Email");
        TextField EmailInput = new TextField("Enter Email");
        Label  Password = new Label("Password");
        TextField PasswordInput = new TextField("Enter password");
        Label Number = new Label("Number");
        TextField NumberInput = new TextField("Enter Number");
        
        Button btn1 = new Button("Click");
        Button btn2 = new Button("Click");
        Button btn3 = new Button("Click");
        add(btn1);
        add(btn2);
        add(btn3);
        add(Email);
        add(EmailInput);
        add(Password);
        add(PasswordInput);
        add(Number);
        add(NumberInput);
        
        setLayout(new FlowLayout());
        setVisible(true);
    }
    
}
public class AWT {
    public static void main(String args[]){
        new AWTex();
        
    }
}
