import java.io*;

public class PatientRepository{
	private static final String FILENAME = "patient.txt";
	
	private static File getDataSource(){
		final File file = new File(FILENAME);
		if(!file.exists()){
			try{
				file.createNewFile();
			}catch(IOException e){
				System.out.println("Error creating file: "+FILENAME+ ":"+e.getMessage());
			}
		}
		return file;
	}
	public static void insert(Patient patient){
		FileWriter writer = null;
		try{
			writer = new FileWriter(getDataSource(),true);
			writer.write(format(patient)+"\n");

		}catch(IOException e){
			System.out.println("Error writing file: "+FILENAME+ ":"+e.getMessage());
		}finally{
			if(writer != null){
				try{
					writer.close();
				}catch(IOException e){
			        System.out.println("Error closing file: "+FILENAME+ ":"+e.getMessage());
			    }
			}
		}
	}
	public static Patient[] getAll(){
		int len = getTotalNumberofPatient();
		int counter = 0;
		Patient[] patient = new Patient[len];
		FileReader reader = null;
		BufferedReader bufferedReader = null;
		try{
			reader = new FileReader(getDataSource());
			bufferedReader = new BufferedReader(reader);
			String line;
			while((line = bufferedReader.readline()) !=null){
				String[] words = line.split(",");
				if(words.length == 1){
					//String name = words[0];
					String t1 = words[1];
					patient[counter++] = new Patient(t1);
				}
			}
		}catch(IOException e){
			System.out.println("Error getting file: "+FILENAME+ ":"+e.getMessage());
		}finally{
			closeResources(reader, bufferedReader);
		}
		return patient;
	}
	
	public static int getTotalNumberofPatient(){
		int total = 0;
		FileReader reader = null;
		BufferedReader bufferedReader = null;
		try{
			reader = new FileReader(getDataSource());
			bufferedReader = new BufferedReader(reader);
			while(bufferedReader.readline() !=null){
				total++;
			}
		}catch(IOException e){
			System.out.println("Error getting file: "+FILENAME+ ":"+e.getMessage());
		}finally{
			closeResources(reader, bufferedReader);
		}
		return total;
	}
	public static void closeResources(FileReader reader, BufferedReader bufferedReader){
		if(bufferedReader != null){
			try{
				bufferedReader.close();
			}catch(IOException e){
                System.out.println("Error closing file: "+FILENAME+ ":"+e.getMessage());
			}
		}
		if( reader != null){
			try{
				reader.close();

			}catch(IOException e){
				 System.out.println("Error closing file: "+FILENAME+ ":"+e.getMessage());
			}
		}
	}
	private static String format(Patient patient){
		return patient.gett1();
		
	}
}