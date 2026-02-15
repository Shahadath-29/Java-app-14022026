package com.codegnan.javaapp14022026.operation;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandling2 {
	public void readFileUsingByteStream(String fileName) {
		File fileToRead = new File(fileName);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			
			int data = 0;
			
			long startTime = System.currentTimeMillis();
			System.out.println("File reading started...");
			
			do {
				data = inputStream.read();
			} while (data != -1);
			
			long endTime = System.currentTimeMillis();
			System.out.println("File reading ended...");
			System.out.println("Time took: " + (endTime - startTime) + "ms");
			
			inputStream.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	/*public void readFileUsingByteStream(String fileName) {
		File fileToRead = new File(fileName);
		
		try(FileInputStream inputStream = new FileInputStream(fileToRead)) {			
			int data = 0;
			
			long startTime = System.currentTimeMillis();
			System.out.println("File reading started...");
			
			do {
				data = inputStream.read();
			} while (data != -1);
			
			long endTime = System.currentTimeMillis();
			System.out.println("File reading ended...");
			System.out.println("Time took: " + (endTime - startTime) + "ms");
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	public void readFileUsingCharacterStream(String fileName) {
		File fileToRead = new File(fileName);
		
		try {
			FileReader reader = new FileReader(fileToRead);
			
			int data = 0;
			
			long startTime = System.currentTimeMillis();
			System.out.println("File reading started...");
			
			do {
				data = reader.read();
			} while (data != -1);
			
			long endTime = System.currentTimeMillis();
			System.out.println("File reading ended...");
			System.out.println("Time took: " + (endTime - startTime) + "ms");
			
			reader.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}*/
	
	/*public void readFileUsingBufferedByteStream(String fileName) {
		File fileToRead = new File(fileName);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
			
			int data = 0;
			
			long startTime = System.currentTimeMillis();
			System.out.println("File reading started...");
			do {
				data = bufferedInputStream.read();
			} while (data != -1);
			
			long endTime = System.currentTimeMillis();
			System.out.println("File reading ended...");
			System.out.println("Time took: " + (endTime - startTime) + "ms");
			
			inputStream.close();
			bufferedInputStream.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}*/
	
	public void readFileUsingBufferedByteStream(String fileName) {
		File fileToRead = new File(fileName);
		
		try (FileInputStream inputStream = new FileInputStream(fileToRead);
			BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);) {
			
			
			int data = 0;
			
			long startTime = System.currentTimeMillis();
			System.out.println("File reading started...");
			do {
				data = bufferedInputStream.read();
			} while (data != -1);
			
			long endTime = System.currentTimeMillis();
			System.out.println("File reading ended...");
			System.out.println("Time took: " + (endTime - startTime) + "ms");
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	public void readFileUsingBufferedCharacterStream(String fileName) {
		File fileToRead = new File(fileName);
		
		try {
			FileReader reader = new FileReader(fileToRead);
			BufferedReader bufferedReader = new BufferedReader(reader);
			
			int data = 0;
			
			long startTime = System.currentTimeMillis();
			System.out.println("File reading started...");
			do {
				data = bufferedReader.read();
			} while (data != -1);
			
			long endTime = System.currentTimeMillis();
			System.out.println("File reading ended...");
			System.out.println("Time took: " + (endTime - startTime) + "ms");
			
			reader.close();
			bufferedReader.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	public void writeToFileUsingByteStream(String fileNameToRead, String fileNameToWrite) {
		File fileToRead = new File(fileNameToRead);
		File fileToWrite = new File(fileNameToWrite);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			FileOutputStream outputStream = new FileOutputStream(fileToWrite);
			
			int data = 0;
			do {
				data = inputStream.read();
				
				if (data != -1) {
					outputStream.write(data);
				}
			} while (data != -1);
			
			System.out.println("DONE");
			
			outputStream.close();
			inputStream.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	public void writeToFileUsingCharacterStream(String fileNameToRead, String fileNameToWrite) {
		File fileToRead = new File(fileNameToRead);
		File fileToWrite = new File(fileNameToWrite);
		
		try {
			FileReader reader = new FileReader(fileToRead);
			FileWriter writer = new FileWriter(fileToWrite);
			
			int data = 0;
			do {
				data = reader.read();
				
				if (data != -1) {
					writer.write(data);
				}
			} while (data != -1);
			
			System.out.println("DONE");
			
			reader.close();
			writer.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	public void writeToFileUsingBufferedByteStream(String fileNameToRead, String fileNameToWrite) {
		File fileToRead = new File(fileNameToRead);
		File fileToWrite = new File(fileNameToWrite);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
			
			FileOutputStream outputStream = new FileOutputStream(fileToWrite);
			BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
			
			int data = 0;
			do {
				data = bufferedInputStream.read();
				
				if (data != -1) {
					bufferedOutputStream.write(data);
				}
			} while (data != -1);
			
			System.out.println("DONE");
			
			outputStream.close();
			inputStream.close();
			bufferedOutputStream.close();
			bufferedInputStream.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
	
	public void writeToFileUsingBufferedCharacterStream(String fileNameToRead, String fileNameToWrite) {
		File fileToRead = new File(fileNameToRead);
		File fileToWrite = new File(fileNameToWrite);
		
		try {
			FileReader reader = new FileReader(fileToRead);
			BufferedReader bufferedReader = new BufferedReader(reader);
			
			FileWriter writer = new FileWriter(fileToWrite);
			BufferedWriter bufferedWriter = new BufferedWriter(writer);
			
			int data = 0;
			do {
				data = bufferedReader.read();
				
				if (data != -1) {
					bufferedWriter.write(data);
				}
			} while (data != -1);
			
			System.out.println("DONE");
			
			reader.close();
			writer.close();			
			bufferedReader.close();
			bufferedWriter.close();
		} catch (FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		} catch (IOException ioEx) {
			ioEx.printStackTrace();
		}
	}
}