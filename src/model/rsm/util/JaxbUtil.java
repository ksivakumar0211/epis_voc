package model.rsm.util;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.ParserConfigurationException;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.w3c.dom.Element;

import model.rsm.transaction.iftdgnBasic.IFTDGNBasicEBean;
import model.rsm.transaction.iftdgnBasic.IFTDGNBasicXml;
import model.rsm.transaction.iftdgnConsignment.IFTDGNConsignmentXml;

public class JaxbUtil {

	public static ArrayList<Object> xmlToObjects(String fileName, String nodeName, Class clazz) {
		
		ArrayList<Object> arrayList = new ArrayList<Object>();
		
		try {
		
				File file = new File(fileName);
				DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
				DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
				Document doc = dBuilder.parse(file);
				doc.getDocumentElement();
		 
				//System.out.println("Root element :" + doc.getDocumentElement().getNodeName());
				NodeList nList = doc.getElementsByTagName(nodeName);
				
				JAXBContext jaxbContext = JAXBContext.newInstance(clazz);
				Unmarshaller jaxbUnmarshaller = jaxbContext.createUnmarshaller();
				
				for (int temp = 0; temp < nList.getLength(); temp++) {
					   Node node = nList.item(temp);
					   Object obj = jaxbUnmarshaller.unmarshal(node);
					   arrayList.add(obj);
				}

			} 
			catch (JAXBException e) {e.printStackTrace();} 
		    catch (ParserConfigurationException ex){ex.printStackTrace();}
			catch (IOException ex){ex.printStackTrace();}
			catch (Exception ex){ex.printStackTrace();}
			return arrayList;
	}
	
	 
	public static void main(String[] args){
		String fileName = "src\\model\\rsm\\transaction\\iftdgnBasic\\IFTDGN.xml";
		IFTDGNBasicXml iftdgnBasicEBean = (IFTDGNBasicXml)JaxbUtil.xmlToObjects(fileName, "IFTDGNHeader", IFTDGNBasicXml.class ).get(0);
		System.out.println("IGMDate: " + iftdgnBasicEBean.IGMDate);

		IFTDGNConsignmentXml consignments = (IFTDGNConsignmentXml)JaxbUtil.xmlToObjects(fileName, "Consignment", IFTDGNConsignmentXml.class ).get(0);
		System.out.println("CACode: "+ consignments.CACode);
		
		IFTDGNConsignmentXml consignments2 = (IFTDGNConsignmentXml)JaxbUtil.xmlToObjects(fileName, "Consignment", IFTDGNConsignmentXml.class ).get(1);
		System.out.println("CACode: "+ consignments2.CACode);
		
	}

}
