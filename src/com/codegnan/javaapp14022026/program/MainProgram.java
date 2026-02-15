package com.codegnan.javaapp14022026.program;
import com.codegnan.javaapp14022026.operation.FileHandling;
import com.codegnan.javaapp14022026.operation.FileHandling2;
class MainProgram{
	public static void main(String[] args) {
		FileHandling fileHandling = new FileHandling();
		FileHandling2 fileHandling2 = new FileHandling2();
		
		fileHandling2.readFileUsingBufferedByteStream("C:\\Codegnan\\classroom examples\\abc.txt");
		fileHandling.readFile("C:\\Codegnan\\classroom examples\\abc.txt");
		fileHandling2.readFileUsingBufferedCharacterStream("C:\\Codegnan\\classroom examples\\abc.txt");
		//fileHandling.writeToFile("C:\\Users\\91951\\Downloads\\20240426_mthree_Job Role Details-SRE & Prod-2024.pdf","C:\\codegnan pracrtise\\abc.pdf");
		
	}

}
