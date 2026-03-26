package com.smilacro.lp1;

import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import util.MySqlDBConexion;

public class GenerarArchivo {

	public static void main(String[] args) {
		GenerarArchivo ga = new GenerarArchivo();
		ga.generar();
	}
	
	void generar() {
		// PASO 1 ==> Crear una lista con la tabla deporte en mysql
		List<Deporte> lista = new ArrayList<Deporte>();
		
		try {
			Connection con = MySqlDBConexion.getConexion();
			PreparedStatement st = con.prepareStatement("select * from deporte");
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				Deporte d = new Deporte();
				d.setIdDeporte(rs.getInt(1));
				d.setNombre(rs.getString(2));
				lista.add(d);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		// PASO 2 ==> Crear un archivo XML a partir de la lista creada en el paso 1
		try{
			
			File file = new File("C:/cliente/deporte.xml");
			FileWriter fileWriter = new FileWriter(file);
			
			//Generar el archivo XML con XmlMapper
			XmlMapper xmlMapper = new XmlMapper();
			String xml = xmlMapper.writerWithDefaultPrettyPrinter().writeValueAsString(lista);
			fileWriter.write(xml);
			fileWriter.close();
			System.out.println("Archivo XML creado exitosamente.");
			
		}catch(Exception ex) {
			ex.printStackTrace();
		}
	}
}
