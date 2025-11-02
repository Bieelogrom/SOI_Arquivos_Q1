package view;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class Principal {
	public static void main(String[] args) throws Exception {

		if(tempExiste()) {
			lerGenericFoods();
		}
		
	}
	
	public static void lerGenericFoods() throws Exception {
		File arq = new File("c:\\TEMP", "generic_food.csv");
		if(arq.exists() && arq.isFile()) {
			FileInputStream fis = new FileInputStream(arq);
			InputStreamReader fsr = new InputStreamReader(fis);
			BufferedReader buffer = new BufferedReader(fsr);
			String linha = buffer.readLine();
			while(linha != null) {
				String[] linhaFormatada = linha.split(",");
				if(linhaFormatada[2].contains("Fruits")) {
					for (String l : linhaFormatada) {
						System.out.print(l+"        \t");
					}
					System.out.println();
				}
		
				linha = buffer.readLine();
			}
			buffer.close();
			fsr.close();
			fis.close();
		}else {
			throw new IOException("Arquivo inválido!");
		}
	}
	
	public static boolean tempExiste() throws Exception {
		File dir = new File("C:\\TEMP");
		if (dir.exists() && dir.isDirectory()) {
			File[] fileArr = dir.listFiles();
			for (File f : fileArr) {
				if(f.isFile() && f.getName().equals("generic_food.csv")) {
					return true;
				}else {
					return false;
				}
			}
		} else {
			throw new IOException("Diretório inválido!");
		}
		return false;
	}
}
