package model.util.parse;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

/**
 * @author Siddhartha Simple Jaxb parser
 */
public class XmlParser {
	public Object parse(String xmlPath, Class cls) {

		try {

			File file = new File(xmlPath);
			JAXBContext jaxbContext = JAXBContext.newInstance(cls);

			Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
			return jaxbUnmarshaller.unmarshal(file);

		} catch (JAXBException e) {
			e.printStackTrace();
			return null;
		}

	}

	public static void main(String[] args) {
		String path = "D:\\ePIS-VOC\\src\\model\\util\\parse\\CHPOE09.xml";
		Class cls = CHPOE09Payload.class;
		XmlParser parser = new XmlParser();
		CHPOE09Payload unmarshalledClass = (CHPOE09Payload) parser.parse(path,
				cls);
		System.out.println(unmarshalledClass);

	}

}
