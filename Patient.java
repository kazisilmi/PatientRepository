import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;


public class Patient extends JFrame{
	JFrame jf;
	JPanel jp;
	JTextField t1;
	//JTextArea ta;
	JLabel l1,l2;
	JRadioButton r1,r2,r3,r4,r5,r6,r7,r8;
	JButton SubmitButton;
	ButtonGroup bg1;
	Color c1,c2,c3;
	Font f1,f2;
	JComboBox jcb1,jcb2;
	
	public Patient(){
		jf =new JFrame("Patient Appointment Request Form");
		jf.setExtendedState(Frame.MAXIMIZED_BOTH);
		//jf.setDafaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		jp =new JPanel();
		f1 =new Font("Patient Appointment Request Form",Font.BOLD,20);
		f2 =new Font("Date",Font.BOLD,12);
		jp.setLayout(null);
		
		c1 =new Color(223, 249, 251);
		jp.setBackground(c1);
		c2 =new Color(255, 255, 255);
		
		l1 =new JLabel("Patient Appointment Request Form");
		l1.setBounds(570,10,450,30);
		l1.setFont(f1);
		l1.setBackground(c1);
		l1.setOpaque(true);
		jp.add(l1);
		
		l2 =new JLabel("Requestor Name:");
		l2.setBounds(20,30,100,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(150,30,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Requestor Email: ");
		l2.setBounds(20,60,100,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(150,60,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Requestor Contact: ");
		l2.setBounds(400,60,150,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(530,60,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Requestor Alternative Contact: ");
		l2.setBounds(20,90,210,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(240,90,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Patient Gender: ");
		l2.setBounds(20,120,100,20);
		jp.add(l2);
		
		r1 =new JRadioButton("Male");
		r1.setBounds(150,120,80,20);
		r1.setBackground(c2);
		jp.add(r1);
		
		r2 =new JRadioButton("Female");
		r2.setBounds(240,120,80,20);
		r2.setBackground(c2);
		jp.add(r2);
		
		bg1 =new ButtonGroup();
		bg1.add(r1);
		bg1.add(r2);
		
		l2 =new JLabel("Patient Date of Birth: ");
		l2.setBounds(20,150,210,20);
		jp.add(l2);
		
		String [] month =new String [12];
		month[0]="January";
		month[1]="February";
		month[2]="March";
		month[3]="April";
		month[4]="May";
		month[5]="June";
		month[6]="July";
		month[7]="August";
		month[8]="September";
		month[9]="October";
		month[10]="November";
		month[11]="December";		
		jcb1 =new JComboBox(month);
		jcb1.setBounds(180,150,120,20);
		jcb1.setBackground(c2);
		jp.add(jcb1);
		
		/*Scanner sc = new Scanner(System.in);
		LocalDate[] dates = new LocalDate[30];
        for (int i = 0; i < 30; i++) {
            dates[i] = LocalDate.now().plusDays(i); // today + i days
        }
		for (int i = 0; i < 30; i++) {
            System.out.println((i+1) + ". " + dates[i]);
        }

        int choice = sc.nextInt();

        if (choice >= 1 && choice <= 30) {
            System.out.println("You picked: " + dates[choice-1]);
        } else {
            System.out.println("Invalid choice!");
        }

        //sc.close();*/
		
	    Integer [] date =new Integer [30];
		date[0]=1;
		date[1]=2;
		date[2]=3;
		date[3]=4;
		date[4]=5;
		date[5]=6;
		date[6]=7;
		date[7]=8;
		date[8]=9;
		date[9]=10;
		date[10]=11;
		date[11]=12;
		date[12]=13;
		date[13]=14;
		date[14]=15;
		date[15]=16;
		date[16]=17;
		date[17]=18;
		date[18]=19;
		date[19]=20;
		date[20]=21;
		date[21]=22;
		date[22]=23;
		date[23]=24;
		date[24]=25;
		date[25]=26;
		date[26]=27;
		date[27]=28;
		date[28]=29;
		date[29]=30;
		jcb2 =new JComboBox(date);
		jcb2.setBounds(330,150,50,20);
		jcb2.setBackground(c2);
		jp.add(jcb2);
		
		l2 =new JLabel("Patient Email: ");
		l2.setBounds(400,150,90,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(500,150,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Patient Contact no: ");
		l2.setBounds(20,180,150,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(150,180,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Patient Residence: ");
		l2.setBounds(20,210,120,20);
		jp.add(l2);
		
		t1 =new JTextField();
		t1.setBounds(20,240,300,30);
		jp.add(t1);
		
		l2 =new JLabel("Division: ");
		l2.setBounds(20,280,80,20);
		jp.add(l2);
		
		String [] division =new String [8];
		division[0]="Barishal";
		division[1]="Chittagong";
		division[2]="Dhaka";
		division[3]="Khulna";
		division[4]="Mymensingh";
		division[5]="Rajshahi";
		division[6]="Rangpur";
		division[7]="Sylhet";
				
		jcb1 =new JComboBox(division);
		jcb1.setBounds(120,280,120,20);
		jcb1.setBackground(c2);
		jp.add(jcb1);
		
		l2 =new JLabel("Postal Code: ");
		l2.setBounds(400,280,110,20);
		jp.add(l2);
		t1 =new JTextField();
		t1.setBounds(500,280,150,20);
		jp.add(t1);
		
		l2 =new JLabel("Marital Status: ");
		l2.setBounds(20,310,110,20);
		jp.add(l2);
		
		r3 =new JRadioButton("Single");
		r3.setBounds(150,310,80,20);
		r3.setBackground(c2);
		jp.add(r3);
		
		r4 =new JRadioButton("Married");
		r4.setBounds(240,310,80,20);
		r4.setBackground(c2);
		jp.add(r4);
		
		r5 =new JRadioButton("Divorced");
		r5.setBounds(150,340,80,20);
		r5.setBackground(c2);
		jp.add(r5);
		
		r6 =new JRadioButton("Widowed");
		r6.setBounds(240,340,80,20);
		r6.setBackground(c2);
		jp.add(r6);
		
		bg1 =new ButtonGroup();
		bg1.add(r3);
		bg1.add(r4);
		bg1.add(r5);
		bg1.add(r6);
		
		l2 =new JLabel("Previous Surgical History: ");
		l2.setBounds(20,370,200,20);
		jp.add(l2);

        r7 =new JRadioButton("Yes");
		r7.setBounds(190,370,50,20);
		r7.setBackground(c2);
		jp.add(r7);
		
		r8 =new JRadioButton("No");
		r8.setBounds(280,370,50,20);
		r8.setBackground(c2);
		jp.add(r8);
		
		bg1 =new ButtonGroup();
		bg1.add(r7);
		bg1.add(r8);
		
		l2 =new JLabel("Does the patient face the following problems? ");
		l2.setBounds(20,400,300,20);
		jp.add(l2);
		
		r1 =new JRadioButton("Diabetes");
		r1.setBounds(20,430,100,20);
		r1.setBackground(c2);
		jp.add(r1);
		
		r2 =new JRadioButton("High/Low Blood Pressure");
		r2.setBounds(20,460,200,20);
		r2.setBackground(c2);
		jp.add(r2);
		
		r3 =new JRadioButton("Thyroid");
		r3.setBounds(20,490,100,20);
		r3.setBackground(c2);
		jp.add(r3);
		
		r4 =new JRadioButton("Cholesterol");
		r4.setBounds(20,520,100,20);
		r4.setBackground(c2);
		jp.add(r4);
		
		SubmitButton =new JButton("Submit");
		SubmitButton.setBounds(450,560,100,50);
		SubmitButton.addActionListener(new SubmitButtonAction(jf,t1));
		jp.add(SubmitButton);
		
		jf.add(jp);
		//setVisible(true);
	}
	
	
}
