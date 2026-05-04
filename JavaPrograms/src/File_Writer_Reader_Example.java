import java.io.*;
class MyFile{
	public void fileCreation() {
		File create = new File("C:\\Users\\614611258\\OneDrive - BT Plc\\Desktop\\MyFile.txt");
		try {
			create.createNewFile();
			System.out.println("File Created Successfully");
			if(create.exists()) {
				System.out.println("File Exists");
				System.out.println("File can be read?--"+ create.canRead());
				System.out.println("File can be write?--"+ create.canWrite());
				System.out.println("Is a File?--"+create.isFile());
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void fileWrite() {
		try {
			FileWriter writer = new FileWriter("C:\\Users\\614611258\\OneDrive - BT Plc\\Desktop\\MyFile.txt");
			String str = "Hello from java world. I am Java Developer using Eclipse IDE for practicing Java";
			writer.write(str);
			writer.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void fileRead() {
		try {
			FileReader reader = new FileReader("C:\\Users\\614611258\\OneDrive - BT Plc\\Desktop\\MyFile.txt");
			try {
				reader.read();
				reader.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void fileDeletion() {
		File myFile = new File("C:\\Users\\614611258\\OneDrive - BT Plc\\Desktop\\MyFile.txt");
		if(myFile.delete()) {
			System.out.println("File Deleted");
		}else {
			System.out.println("Some Error occured");
		}
	}
}
public class File_Writer_Reader_Example {
	public static void main(String [] args) {
		MyFile file = new MyFile();
		//file.fileCreation();
		//file.fileWrite();
		//file.fileRead();
		file.fileDeletion();
	}
}
