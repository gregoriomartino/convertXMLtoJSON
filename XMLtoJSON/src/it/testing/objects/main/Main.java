package it.testing.objects.main;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.xml.bind.JAXB;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import it.testing.objects.Variazione;

public class Main {

	private static String msgXml = "<variazione c_gal=\"01S114\">\r\n" + "	<TAG_LIST>\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_MT_LT03_Fuel_AcLevel\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_MT_TT02_Diesel\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_MT_PT01_Mandata\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_TA_PT03_Tunnel\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_VA_LT01_LVL\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_VA_TT01_T\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_EP_PT02_Mandata\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_TB_PT04_Tunnel\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_EP_AB_Assorbimento\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "		<TAG itemname=\"PLC_StPompaggio_Galleria_Sparvo_Misure_Continue_Test_FT01\" value=\"0\" timestamp=\"2/1/2024 12:56:18 PM\" />\r\n"
			+ "	</TAG_LIST>\r\n" + "</variazione>";

	public static void main(String[] args) throws IOException {
		String response = msgXml;

		File file = Files.write(Paths.get("test.xml"), response.getBytes()).toFile();

		Variazione variazione = JAXB.unmarshal(file, Variazione.class);
		
		System.out.println(convertToJSON(variazione));
		

	}

	private static String convertToJSON(Variazione variazione) throws JsonProcessingException {
		return new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(variazione);
	}

}
