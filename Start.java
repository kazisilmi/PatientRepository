public class Start{
	public static void main(String []args){
		/* javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame(); // Only LoginFrame shows first
            }
        }); 
		*/
		LoginFrame lf=new LoginFrame();
	    lf.jf.setVisible(true);
		Patient p1=new Patient();
	 	p1.jf.setVisible(true);
		
		
	}
}
