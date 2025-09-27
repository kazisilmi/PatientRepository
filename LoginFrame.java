import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class LoginFrame extends JFrame{
	JFrame jf;
	JPanel jp;
	JTextField tf;
	JLabel l1;
	JPasswordField pf;
	JButton LoginButton;
	public LoginFrame(){
		jf=new JFrame("Login Frame");
		jf.setSize(500,400);
		jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		jp =new JPanel();
		jp.setLayout(null);
		
		l1 =new JLabel("Login Id: ");
		l1.setBounds(30,50,100,30);
		jp.add(l1);
		
		tf =new JTextField();
		tf.setBounds(100,50,100,30);
		jp.add(tf);
		
		l1 =new JLabel("Password: ");
		l1.setBounds(30,100,100,30);
		jp.add(l1);
		
		pf =new JPasswordField();
		pf.setBounds(100,100,100,30);
		jp.add(pf);
		
		
		LoginButton =new JButton("Login");
		LoginButton.setBounds(100,150,100,50);
		LoginButton.addActionListener(new LoginButtonAction(jf,tf,pf));
		jp.add(LoginButton);
		
		jf.add(jp);
	}
		/*public void Login(){
	   
     	JTextArea ta;

		File f = new File("data.txt");

		FileReader fr = null;
		BufferedReader br = null;
		try {
			fr = new FileReader(f);
			br = new BufferedReader(fr);

			String line;
			String data = "";
			while((line = br.readLine()) != null) {
				data += line + "\n";
			}

			ta = new JTextArea(data);
			ta.setBounds(50, 50, 700, 400);
		
			jp.add(ta);
			
		} catch(IOException ex) {
			System.out.println("Error while reading the file");
		}
	
		jf.add(jp);
		}	*/
		
		public void Login() {
        JTextArea ta;

    try {
        File f = new File("data.txt");
        FileReader fr = new FileReader(f);
        BufferedReader br = new BufferedReader(fr);

        String line;
        StringBuilder data = new StringBuilder();
        while ((line = br.readLine()) != null) {
            data.append(line).append("\n");
        }

        ta = new JTextArea(data.toString());
        ta.setBounds(50, 50, 700, 400);

        jp.add(ta);  // now uses the initialized class field jp

        br.close();
        fr.close();

    } catch (IOException ex) {
        System.out.println("Error while reading the file");
    }

    jf.add(jp);  // now uses the initialized class field jf
    jf.revalidate();
    jf.repaint();
}

}