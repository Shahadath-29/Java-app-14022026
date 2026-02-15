package com.codegnan.javaapp14022026.operation;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
public class FileHandling {
	public void readFile(String fileName) {
		File fileToRead = new File(fileName);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			
			int data = 0;
			long startTime = System.currentTimeMillis();
			System.out.println("File reading Started :");
			do {
				data = inputStream.read();
				if(data!=-1) {
					char ch = (char) data;
					
					System.out.print(ch);
					
				}
			}while (data!=-1);
			long endTime = System.currentTimeMillis();
			System.out.println();
			System.out.println("File reading Stopped :");
			System.out.println("Iime Took :" + (endTime-startTime)+ "ms");
			
			inputStream.close();
		}catch(FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		}catch(IOException ioEx) {
			ioEx.printStackTrace();
		}
		
	}
	
	public void writeToFile(String fileNameToRead, String fileNameToWrite) {
		File fileToRead = new File(fileNameToRead);
		File fileToWrite = new File(fileNameToWrite);
		
		try {
			FileInputStream inputStream = new FileInputStream(fileToRead);
			BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
			FileOutputStream outputStream = new FileOutputStream(fileToWrite);
			BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);

			
			int data = 0;
			long startTime = System.currentTimeMillis();
			System.out.println("File reading Started :");
			do {
				data = bufferedInputStream.read();
				if(data!=-1) {
					 bufferedOutputStream.write(data);
				}
		
			}while (data!=-1);
			long endTime = System.currentTimeMillis();
			System.out.println("File reading Stopped :");
			System.out.println("Iime Took :" + (endTime-startTime)+ "ms");
			
			inputStream.close();
			outputStream.close();
		}catch(FileNotFoundException fnfEx) {
			fnfEx.printStackTrace();
		}catch(IOException ioEx) {
			ioEx.printStackTrace();
		}
		
	}


}
