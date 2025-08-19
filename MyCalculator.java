import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.text.Text;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.scene.shape.Rectangle;
import java.io.FileInputStream;
import java.io.FileNotFoundException; 
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
/*********************************************************************
 * This is a javaFx program which is a fully functioning calculator 
 * which has three diffrent grades namely- grade 4, grade 5 and grade 6 
 * @author - Hanna Susan Jossy 
 * @date - 10.02.25
 * @version - Assignment 3 
 ***********************************************************************/

public class MyCalculator extends Application 
{
    //instance data 
    String inLine = "";
    Text inputLine = new Text();
    Text outputLine = new Text();

    @Override
    public void start(Stage primaryStage) throws FileNotFoundException 
    {
        //creating the Vbox for display 
        VBox root = new VBox(5);
        root.setMaxWidth(500);
        
        
        root.setAlignment( Pos.TOP_RIGHT);//aligns everyhting to the right 
        
        //importing the logo 
        Image Logo = new Image(new FileInputStream("logo.png.png"));
        ImageView myImage = new ImageView(Logo);
        
        //setting the size 
        myImage.setFitWidth(500);
        myImage.setFitHeight(200);
        
        //font for the imput and output line 
        inputLine.setStyle("-fx-font-size: 30px;");
        outputLine.setStyle("-fx-font-size: 30px;");
        
        //creating a line in between input and output 
        Rectangle myRectangle = new Rectangle(500,10);
        

        // Grade selection radio buttons
        RadioButton grade4 = new RadioButton("Grade 4");
        RadioButton grade5 = new RadioButton("Grade 5");
        RadioButton grade6 = new RadioButton("Grade 6");
        
        //setting the font 
        grade4.setStyle("-fx-font-size:15");
        grade5.setStyle("-fx-font-size:15");
        grade6.setStyle("-fx-font-size:15");
        
        //organizing the radio buttons 
        HBox myHbox = new HBox(100);
        myHbox.setAlignment(Pos.CENTER);
        myHbox.getChildren().addAll(grade4, grade5, grade6);
        
        //creating the toggle group 
        ToggleGroup group = new ToggleGroup();
        grade4.setToggleGroup(group);
        grade5.setToggleGroup(group);
        grade6.setToggleGroup(group);
        grade4.setSelected(true);

        //  creating number buttons
        Button myButton0 = new Button("0");
        Button myButton1 = new Button("1");
        Button myButton2 = new Button("2");
        Button myButton3 = new Button("3");
        Button myButton4 = new Button("4");
        Button myButton5 = new Button("5");
        Button myButton6 = new Button("6");
        Button myButton7 = new Button("7");
        Button myButton8 = new Button("8");
        Button myButton9 = new Button("9");
        
        //changing the font of the numbers 
        myButton0.setStyle("-fx-font-size:35");
        myButton1.setStyle("-fx-font-size:35");
        myButton2.setStyle("-fx-font-size:35");
        myButton3.setStyle("-fx-font-size:35");
        myButton4.setStyle("-fx-font-size:35");
        myButton5.setStyle("-fx-font-size:35");
        myButton6.setStyle("-fx-font-size:35");
        myButton7.setStyle("-fx-font-size:35");
        myButton8.setStyle("-fx-font-size:35");
        myButton9.setStyle("-fx-font-size:35");
        
        // Manually adding number button actions
        myButton0.setOnAction(e -> {
            inLine += "0";
            inputLine.setText(inLine);
        });
        myButton1.setOnAction(e -> {
            inLine += "1";
            inputLine.setText(inLine);
        });
        myButton2.setOnAction(e -> {
            inLine += "2";
            inputLine.setText(inLine);
        });
        myButton3.setOnAction(e -> {
            inLine += "3";
            inputLine.setText(inLine);
        });
        myButton4.setOnAction(e -> {
            inLine += "4";
            inputLine.setText(inLine);
        });
        myButton5.setOnAction(e -> {
            inLine += "5";
            inputLine.setText(inLine);
        });
        myButton6.setOnAction(e -> {
            inLine += "6";
            inputLine.setText(inLine);
        });
        myButton7.setOnAction(e -> {
            inLine += "7";
            inputLine.setText(inLine);
        });
        myButton8.setOnAction(e -> {
            inLine += "8";
            inputLine.setText(inLine);
        });
        myButton9.setOnAction(e -> {
            inLine += "9";
            inputLine.setText(inLine);
        });

        // Decimal button
        Button myButtonDecimal = new Button(".");
        myButtonDecimal.setDisable(true);
        grade4.setOnAction(e -> myButtonDecimal.setDisable(true));
        grade5.setOnAction(e -> myButtonDecimal.setDisable(true));
        grade6.setOnAction(e -> myButtonDecimal.setDisable(false));
        
        //setting the font 
        myButtonDecimal.setStyle("-fx-font-size:35");
        
        //making the decimal button work 
        myButtonDecimal.setOnAction(e -> {
            inLine += ".";
            inputLine.setText(inLine);
        });

        // Operation buttons
        Button addition = new Button("+");
        Button subtraction = new Button("-");
        Button multiply = new Button("×");
        Button divide = new Button("÷");
        Button equal = new Button("=");
        
        //setting the font 
        addition.setStyle("-fx-font-size:35");
        subtraction.setStyle("-fx-font-size:35");
        multiply.setStyle("-fx-font-size:35");
        divide.setStyle("-fx-font-size:35");
        equal.setStyle("-fx-font-size:35");
        
        //actions for the operator buttons 
        addition.setOnAction(e -> {
            inLine += " + ";
            inputLine.setText(inLine);
        });
        subtraction.setOnAction(e -> {
            inLine += " - ";
            inputLine.setText(inLine);
        });
        multiply.setOnAction(e -> {
            inLine += " × ";
            inputLine.setText(inLine);
        });
        divide.setOnAction(e -> {
            inLine += " ÷ ";
            inputLine.setText(inLine);
        });
        
        // Clear button
        Button clearButton = new Button("AC");
        //setting the font
        clearButton.setStyle("-fx-font-size:40");
        //
        clearButton.setOnAction(e -> {
            inLine = "";
            inputLine.setText("");
            outputLine.setText("");
        });

        
        // perorfming calculations and setting the output 
        equal.setOnAction(e -> {
            String[] parts = inLine.split(" ");
            if (parts.length != 3) {
                outputLine.setText("Error: Invalid Input");
                return;
            }

            String operand1 = parts[0];
            String operand2 = parts[2];
            String operator = parts[1];

            double num1 = 0;
            double num2 = 0;
            

            if (grade6.isSelected()) 
            {
                num1 = Double.parseDouble(operand1);
                num2 = Double.parseDouble(operand2);
            } 
            
            else 
            
            {
                num1 = Integer.parseInt(operand1);
                num2 = Integer.parseInt(operand2);
            }

            double result = 0;
             
            //doing the calculations 
            if (operator.equals("+")) 
            
            {
                result = num1 + num2;
            } 
            
            else if (operator.equals("-")) 
            
            {
                result = num1 - num2;
                
            } 
            
            else if (operator.equals("×")) 
            
            {
                result = num1 * num2;
            } 
            
            else if (operator.equals("÷")) 
            
            {
                result = num1/num2;
            } 
            
            //showing the output 
            if(grade6.isSelected())
            {
                outputLine.setText(String.format("%.4f",result));
                
            }
            
            else if(grade5.isSelected()&& operator.equals("÷"))
            {
                outputLine.setText(String.format("%.0fR%.0f",num1/num2,num1%num2));
            }
            else if(grade4.isSelected()&& ( operator.equals("÷")||operator.equals("-"))&&(num1<num2 || num1%num2 !=0 ))
            {
                outputLine.setText("error");
            }
            else 
            {
                outputLine.setText(String.format("%.0f",result));
            }
            
            
            
        });



        // Grid layout
        GridPane mygrid = new GridPane();
        
        //setting gap between elements 
        mygrid.setPadding(new Insets(10, 10, 10, 10));
        mygrid.setHgap(10);
        mygrid.setVgap(10);
       
        //adding the elements to the positions 
        mygrid.add(myButton1, 0, 0);
        mygrid.add(myButton2, 1, 0);
        mygrid.add(myButton3, 2, 0);
        mygrid.add(addition, 3, 0);

        mygrid.add(myButton4, 0, 1);
        mygrid.add(myButton5, 1, 1);
        mygrid.add(myButton6, 2, 1);
        mygrid.add(subtraction, 3, 1);

        mygrid.add(myButton7, 0, 2);
        mygrid.add(myButton8, 1, 2);
        mygrid.add(myButton9, 2, 2);
        mygrid.add(multiply, 3, 2);

        mygrid.add(clearButton, 4, 0,4,4);
        mygrid.add(myButton0, 1, 3);
        mygrid.add(equal, 2, 3);
        mygrid.add(divide, 3, 3);

        mygrid.add(myButtonDecimal, 0, 3);
         
        // setting the size for the buttons 
        myButton0.setMinWidth(80);
        myButton0.setMinHeight(80);
        myButton1.setMinWidth(80);
        myButton1.setMinHeight(80);
        myButton2.setMinWidth(80);
        myButton2.setMinHeight(80);
        myButton3.setMinWidth(80);
        myButton3.setMinHeight(80);
        myButton4.setMinWidth(80);
        myButton4.setMinHeight(80);
        myButton5.setMinWidth(80);
        myButton5.setMinHeight(80);
        myButton6.setMinWidth(80);
        myButton6.setMinHeight(80);
        myButton7.setMinWidth(80);
        myButton7.setMinHeight(80);
        myButton8.setMinWidth(80);
        myButton8.setMinHeight(80);
        myButton9.setMinWidth(80);
        myButton9.setMinHeight(80);
        addition.setMinWidth(80);
        addition.setMinHeight(80);
        subtraction.setMinHeight(80);
        subtraction.setMinWidth(80);
        multiply.setMinWidth(80);
        multiply.setMinHeight(80);
        divide.setMinHeight(80);
        divide.setMinWidth(80);
        equal.setMinWidth(80);
        equal.setMinHeight(80);
        
        myButtonDecimal.setMinHeight(80);
        myButtonDecimal.setMinWidth(80);
        
        
        clearButton.setMinWidth(120);
        clearButton.setMinHeight(350);

        

        root.getChildren().addAll(myImage,inputLine,myRectangle, outputLine, myHbox, mygrid);

        Scene scene = new Scene(root, 500, 700);
        primaryStage.setTitle("Hanna's Calculator ");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) 
    
    {
        launch(args);
    }
}
