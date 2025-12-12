/**
 * 
 */
package model.util.parse;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import model.util.EjbProperties;

import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

import com.wutka.jox.JOXBeanInputStream;

/**
 * @author Siddhartha
 * 
 */
public class XMLParsingUtility {
	/**
	 * @param xmlPath
	 * @param dtdOrXsdPath
	 * @param cls
	 * @param xsdFlag
	 * @return
	 */
	public Object  parse(String xmlPath, String xsdPath, Class cls
			) {
		byte[] bytes = insertXML(xmlPath, xsdPath);

		if (bytes == null)
			return null;

		boolean bool = parseXMLBytes(bytes);

		if (bool == false)
			return null;
		Object ob = getBeanFromXMLByte(cls, bytes);
		// return getBeanFromXMLByte(cls,bytes);
		return ob;
	}

	/**
	 * @param xmlFile
	 * @param dtdPath
	 * @param xsdFlag
	 * @return
	 */
	private byte[] insertXML(String xmlFile, String xsdPath) {
		try {
			ByteArrayOutputStream bs = new ByteArrayOutputStream();
			File file = new File(xmlFile);
			if (file.exists()) {
				DocumentBuilderFactory factory = DocumentBuilderFactory
						.newInstance();
				DocumentBuilder builder = factory.newDocumentBuilder();
				Document doc = builder.parse(file);
				Transformer tFormer = TransformerFactory.newInstance()
						.newTransformer();				
					tFormer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
				Source source = new DOMSource(doc);
				Result result = new StreamResult(bs);
				tFormer.transform(source, result);
				return bs.toByteArray();
			} else {
				return null;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * @param xmlb
	 * @param xsdFlag
	 * @return
	 */
	private boolean parseXMLBytes(byte[] xmlb) {
		try {
			ByteArrayInputStream bi = new ByteArrayInputStream(xmlb);
			SAXParserFactory spf = SAXParserFactory.newInstance();

			//spf.setValidating(!(xsdFlag));

			SAXParser parser = spf.newSAXParser();
			XMLReader reader = parser.getXMLReader();
			reader.setErrorHandler(new SimpleErrorHandler());
			InputSource is = new InputSource(bi);
			reader.parse(is);// parsed
			bi.close();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	/* Returning Objects with XML TAG'S value */
	/**
	 * @param cls
	 * @param xmlb
	 * @return
	 */
	private Object getBeanFromXMLByte(Class cls, byte[] xmlb) {
		try {
			ByteArrayInputStream bi = new ByteArrayInputStream(xmlb);
			JOXBeanInputStream joxIn = new JOXBeanInputStream(bi);
			bi.close();
			return joxIn.readObject(cls);
		} catch (Exception e) {
			return null;
		}
	}
	
	public static void main(String[] args){
		XMLParsingUtility xml = new XMLParsingUtility();
		String xsdPath=EjbProperties.getProperty("proj.server.xsdPath");
		String xmlPath=EjbProperties.getProperty("proj.server.xmlPath");
		String xsdFile=xsdPath+"\\CHPOE09.xsd";
		String xmlFile=xmlPath+"\\CHPOE09.xml";
		Object obj = xml.parse(xmlFile,xsdFile,CHPOE09Payload.class);
		System.out.print(obj);
	}

}
