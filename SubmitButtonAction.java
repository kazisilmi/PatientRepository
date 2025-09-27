import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SubmitButtonAction implements ActionListener{
	    JFrame jf;
		JTextField t1;		
		public SubmitButtonAction(JFrame jf,JTextField t1){
		    this.jf=jf;
			this.t1=t1;
		
		}
		public void actionPerformed(ActionEvent e){
			//System.out.println(t1.getText());
			String patient = t1.getText();
            JOptionPane.showMessageDialog(jf, " Submitted  "+t1.getText());

		}		
		
}		
