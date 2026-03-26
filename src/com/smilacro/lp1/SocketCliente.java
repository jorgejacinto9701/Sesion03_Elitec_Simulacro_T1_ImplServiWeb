package com.smilacro.lp1;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.net.Socket;

public class SocketCliente {

	private static final String HOST = "localhost";
	private static final int PUERTO = 13;
	
	public SocketCliente() {
		try {
			Socket cliente = new Socket(HOST, PUERTO);
			
			//flujos de la comunicación para enviar un archivo PDF
			File archivoPDF = new File("C:/cliente/deporte.xml");
			FileInputStream fis = new FileInputStream(archivoPDF);
			DataOutputStream salida = new DataOutputStream(cliente.getOutputStream());
			 
			
			//Enviar el achivo PDF al servidor
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = fis.read(buffer)) != -1) {
				salida.write(buffer, 0, bytesRead);
			}
		
			salida.flush();
					
			fis.close();
			salida.close();
			cliente.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) {
		new GenerarArchivo().generar();
		new SocketCliente();
	}
	
	
}
