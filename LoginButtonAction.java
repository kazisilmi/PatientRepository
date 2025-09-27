import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginButtonAction implements ActionListener{
	    JFrame jf;
		JTextField tf;
	    JPasswordField pf;		
		public LoginButtonAction(JFrame jf,JTextField tf,JPasswordField pf){
		    this.jf=jf;
			this.tf=tf;
		    this.pf=pf;
		}
		public void actionPerformed(ActionEvent e){
			//System.out.println(t1.getText());
			System.out.println(tf.getText());
			System.out.println(pf.getText());
			try{
			String patient=tf.getText();
			//System.out.println(new String(pf.getPassword()));  
			String password = new String(pf.getPassword());

			if(patient.equals("Silmi")&&password.equals("000")){
				jf.dispose();
				new Patient();
			}else{
				JOptionPane.showMessageDialog(null, "Invalid Login!");
				
			}
			}catch(Exception ex){
				JOptionPane.showMessageDialog(null,
				"Error: "+ex.getMessage(),
				"LoginError",JOptionPane.ERROR_MESSAGE);
			}
			

		}		
}		
