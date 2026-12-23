import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class GraphicsCalculator extends Application {
    Tokenizer tok;
    Label lab;
    
    @Override
    public void start (Stage stage) {
        stage.show();
        stage.setTitle("Calculatrice");
        stage.setMaxHeight(500);
        stage.setMinHeight(500);
        stage.setMaxWidth(500);
        stage.setMinWidth(500);
        lab = new Label("");
        tok = new Tokenizer();
        Button b0 = b('0');
        Button b1 = b('1');
        Button b2 = b('2');
        Button b3 = b('3');
        Button b4 = b('4');
        Button b5 = b('5');
        Button b6 = b('6');
        Button b7 = b('7');
        Button b8 = b('8');
        Button b9 = b('9');
        Button bp = b('+');
        Button bm = b('-');
        Button bf = b('*');
        Button bd = b('/');
        Button bpoi = b('.');
        Button bC = b('C');
        Button bpg = b('(');
        Button bpd = b(')');
        Button bdol = b('$');
        Button beq = b('=');
        HBox Hbox1 = new HBox(lab);
        HBox Hbox2 = new HBox(b7,b8,b9,bp);
        HBox Hbox3 = new HBox(b4,b5,b6,bm);
        HBox Hbox4 = new HBox(b1,b2,b3,bf);
        HBox Hbox5 = new HBox(b0,bpoi,bC,bd);
        HBox Hbox6 = new HBox(bpg,bpd,bdol,beq);
        Scene scene = new Scene(new VBox(Hbox1,Hbox2,Hbox3,Hbox4,Hbox5,Hbox6));
        b0.setOnAction(value  -> {update('0');});
        b1.setOnAction(value  -> update('1'));
        b2.setOnAction(value  -> update('2'));
        b3.setOnAction(value  -> update('3'));
        b4.setOnAction(value  -> update('4'));
        b5.setOnAction(value  -> update('5'));
        b6.setOnAction(value  -> update('6'));
        b7.setOnAction(value  -> update('7'));
        b8.setOnAction(value  -> update('8'));
        b9.setOnAction(value  -> update('9'));
        bp.setOnAction(value  -> update('+'));
        bm.setOnAction(value  -> update('-'));
        bf.setOnAction(value  -> update('*'));
        bd.setOnAction(value  -> update('/'));
        bpoi.setOnAction(value  -> update('.'));
        bC.setOnAction(value -> {tok.calc.commandInit(); lab.setText("");});
        bpg.setOnAction(value  -> update('('));
        bpd.setOnAction(value  -> update(')'));
        bdol.setOnAction(value  -> update('$'));
        beq.setOnAction(value  -> {update('=');System.out.print(lab.getText());tok.readString(lab.getText()); lab.setText(tok.calc.numbers.pop().toString());});
        scene.setOnKeyTyped(e -> handlekey(e));
        stage.setScene(scene);
    }
    
    public Button b (char c) {
    	Button b = new Button(Character.toString(c));
    	b.setMinSize(50,50);
    	b.setMaxSize(50,50);
    	return(b);
    }
    
    public void update (char c) {
    	lab.setText(lab.getText()+Character.toString(c));
    }
    
    void handlekey(KeyEvent e) {
    	if (e.getCharacter().charAt(0) == '=') {
    		update('=');
    		System.out.print(lab.getText());
    		tok.readString(lab.getText()); 
    		lab.setText(tok.calc.numbers.pop().toString());
    	}
    	else{
    		if (e.getCharacter().charAt(0) == 'C') {
    			tok.calc.commandInit(); 
    			lab.setText("");
    		}
    		else {
    			update(e.getCharacter().charAt(0));
    	}
    		
    	}
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}