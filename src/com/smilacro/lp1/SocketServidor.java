package com.smilacro.lp1;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class SocketServidor {

	private static final int PUERTO = 13;

	public SocketServidor() {
		Socket cliente = null;
		try (ServerSocket servidor = new ServerSocket(PUERTO)) {
			System.out.println("Servidor iniciado en el puerto " + PUERTO);

			// Bucle infinito para atender a los clientes que se conecten
			while (true) {

				// Esperar a que un cliente se conecte(Se detiene el programa hasta que un
				// cliente se conecte)
				cliente = servidor.accept();
				System.out.println("Se inicia la atención al cliente...");

				// Imprime la IP del cliente que se ha conectado
				System.out.println("Cliente conectado: " + cliente.getInetAddress().getHostAddress());

				// flujos de la comunicación
				// Se obtiene el PDF de llegada
				File fileLlegada = new File("C:/servidor/deporte.xml");
				FileOutputStream fos = new FileOutputStream(fileLlegada);
				DataInputStream entrada = new DataInputStream(cliente.getInputStream());

				// comunicacion con el cliente
				byte[] buffer = new byte[4096];
				int bytesLeidos;
				while ((bytesLeidos = entrada.read(buffer)) != -1) {
					fos.write(buffer, 0, bytesLeidos);
				}

				fos.close();
				entrada.close();

				String[] archivos = { "C:/servidor/deporte.xml" };
				ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream("C:/servidor/deporte.zip"));
				for (String ruta : archivos) {
					System.out.println("Archivo: " + ruta);

					// Crear un archivo zip
					File archivoZip = new File(ruta);
					FileInputStream fis = new FileInputStream(archivoZip);

					// Crear un archivo zip
					ZipEntry zipEntry = new ZipEntry(archivoZip.getName());
					zipOutputStream.putNextEntry(zipEntry);

					// agregar los bytes al archivo zip
					int byteLeidos = 0;
					while ((byteLeidos = fis.read()) != -1) {
						zipOutputStream.write(byteLeidos);
					}

					fis.close();
					zipOutputStream.closeEntry();
				}
				zipOutputStream.close();

				cliente.close();
				System.out.println("Se ha cerrado la conexión con el cliente");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		new SocketServidor();
	}
}
