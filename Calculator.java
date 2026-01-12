import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator{
    int boardheight = 540;
    int boardwidth = 360;

    //custom colors to mimic the iphone calculators background
    Color Clightgray = new Color(212,212,210);
    Color Cdarkgray = new Color(80,80,80);
    Color Cblack = new Color(28,28,28);
    Color Corange = new Color(255,149,0);

    // calculator's logic variables
    String A = "0"; // first operand
    String operator = null; // current operator
    String B = null; // second operand

    // all calculator buttons implemented. 
    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    // Swing components
    JFrame frame = new JFrame("Calculator");
    JLabel displaylabel = new JLabel();
    JPanel displaypanel = new JPanel();
    JPanel buttonspanel = new JPanel();
    
    Calculator(){
        // Setup mainframe
        frame.setSize(boardwidth, boardheight);
        
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());


        // display label setup
        displaylabel.setBackground(Cblack);
        displaylabel.setForeground(Color.white);
        displaylabel.setFont(new Font("Arial",Font.PLAIN,80));
        displaylabel.setHorizontalAlignment(JLabel.RIGHT);
        displaylabel.setText("0");
       
        displaylabel.setLayout(new BorderLayout());
        displaypanel.setLayout(new BorderLayout());

        displaypanel.add(displaylabel, BorderLayout.CENTER);
        frame.add(displaypanel,BorderLayout.NORTH);
        

        // button panel setup
        buttonspanel.setLayout(new GridLayout(5,4));
        buttonspanel.setBackground(Cblack);
        frame.add(buttonspanel);

        // creating buttons dynamically by iterating through the array list.

        for(int i = 0; i<buttonValues.length; i++){
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            buttonspanel.add(button);
            button.setFocusable(false);

            //styling the buttons while iterating
            if(Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(Clightgray);
                button.setForeground(Cblack);
                button.setOpaque(true);
                button.setBorder(new LineBorder(Color.DARK_GRAY, 2));


            }
            else if(Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(Corange);
                button.setForeground(Color.white);
                button.setOpaque(true);
                button.setBorder(new LineBorder(Cblack, 2));


            }
            else{
                button.setOpaque(true);
                button.setBorder(new LineBorder(Cblack, 2));


                button.setBackground(Cdarkgray);
                button.setForeground(Clightgray);
                button.setBorder(new LineBorder(Cblack, 2));
            }
            // Adds functionailty to the buttons/makes them usable
            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e){
                    JButton button = (JButton)e.getSource();
                    String buttonvalue = button.getText();

                    // Operator buttons(+,-,x,/,=)
                    if(Arrays.asList(rightSymbols).contains(buttonValue)){
                        if(buttonValue == "="){
                            if(A!=null){
                                B= displaylabel.getText();
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if(operator == "+"){
                                    displaylabel.setText(removeZeroDecimal(numA+numB));
                                }
                                else if(operator == "-"){
                                    displaylabel.setText(removeZeroDecimal(numA-numB));
                                }
                                else if(operator == "×"){
                                    displaylabel.setText(removeZeroDecimal(numA*numB));
                                }
                                else {
                                    displaylabel.setText(removeZeroDecimal(numA/numB));
                                }
                                // reset the caclulator
                                operator = null;
                                A = null;
                                B = null;
                            }

                        }
                        else if("+-×÷".contains(buttonValue)){
                            if(operator == null){
                                A = displaylabel.getText();
                                displaylabel.setText("0");
                                B = "0";
                            }
                            operator = buttonValue;
                        }

                    }

                    else if(Arrays.asList(topSymbols).contains(buttonValue)){
                        if(buttonvalue.equals("AC")){
                            clearAll();
                            displaylabel.setText("0");
                        }
                        else if(buttonvalue.equals("+/-")){
                           double numDisplay = Double.parseDouble(displaylabel.getText());
                            numDisplay *= -1;
                            displaylabel.setText(removeZeroDecimal(numDisplay));
                        }
                        else if(buttonValue == "%"){
                             double numDisplay = Double.parseDouble(displaylabel.getText());
                            numDisplay /= 100;
                            displaylabel.setText(removeZeroDecimal(numDisplay));
                        }
                        
                    }

                    else{
                        if(buttonvalue == "."){
                            if(!displaylabel.getText().contains(buttonvalue)){
                                displaylabel.setText(displaylabel.getText() + buttonvalue);
                            }

                        }

                        else if(buttonvalue.equals("√")){
        try {
            double numDisplay = Double.parseDouble(displaylabel.getText());
            if(numDisplay < 0){
                displaylabel.setText("Error");
            } else {
                double result = Math.sqrt(numDisplay);
                displaylabel.setText(removeZeroDecimal(result));
            }
        } catch(NumberFormatException ex){
            displaylabel.setText("Error");
        }
    }
                        else if("0123456789".contains(buttonvalue)){
                            // Appends numbers to display
                            if(displaylabel.getText() == "0"){
                                displaylabel.setText(buttonvalue);
                            }
                            else{
                                displaylabel.setText(displaylabel.getText() + buttonvalue);
                            }

                        }

                    }
                }
                
            });
           
        }
      
         displaylabel.setOpaque(true);
            frame.setVisible(true);
            
            
    }
    // this method resets all calculator logic
    void clearAll(){
           A = "0";
    operator = null;
     B = null;

        }
        // this method removes .0 for integer results
        String removeZeroDecimal(double numDisplay){
            if(numDisplay %1 == 0){
                return Integer.toString((int)numDisplay);
            }
            return Double.toString(numDisplay);
        }
}