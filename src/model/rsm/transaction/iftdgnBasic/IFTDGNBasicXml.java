package model.rsm.transaction.iftdgnBasic;


import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlElement;

@XmlRootElement(name = "IFTDGNHeader")
public class IFTDGNBasicXml {
   public String DocumentType;      
   public String DocumentName;      
   public String DocumentNumber;    
   public String CommonRefNumber;   
   public String MessageType;       
   public String SenderID;          
   @XmlElement public String RecordType;        
   @XmlElement public String VCN;               
   @XmlElement public String CallSign;          
   @XmlElement public String IMONumber;         
   @XmlElement public String VoyageNumber;      
   @XmlElement public String VesselCountryCode; 
   @XmlElement public String ShippingAgent;     
   @XmlElement public String ShippingLine;      
   @XmlElement public String IGMNumber;         
   @XmlElement public String IGMDate;           
   @XmlElement public String RotationNumber;    
   @XmlElement public String RotationNumberDate;
   
   public static IFTDGNBasicEBean toIFTDGNBasicEBean(IFTDGNBasicXml iftdgnBasicXml){
	   IFTDGNBasicEBean iftdgnBasicEBean = new IFTDGNBasicEBean();
	   iftdgnBasicEBean.setDocument_type(iftdgnBasicXml.DocumentType);     
	   iftdgnBasicEBean.setDocument_name(iftdgnBasicXml.DocumentName);     
	   iftdgnBasicEBean.setDocument_number(iftdgnBasicXml.DocumentNumber);   
	   iftdgnBasicEBean.setCommon_ref_number(iftdgnBasicXml.CommonRefNumber);  
	   iftdgnBasicEBean.setMessage_type(iftdgnBasicXml.MessageType);      
	   iftdgnBasicEBean.setSender_id(iftdgnBasicXml.SenderID);         
	   iftdgnBasicEBean.setRecord_type(iftdgnBasicXml.RecordType);       
	   iftdgnBasicEBean.setVcn(iftdgnBasicXml.VCN);              
	   iftdgnBasicEBean.setCallSign(iftdgnBasicXml.CallSign);         
	   iftdgnBasicEBean.setImo_number(iftdgnBasicXml.IMONumber);        
	   iftdgnBasicEBean.setVoyage_number(iftdgnBasicXml.VoyageNumber);     
	   iftdgnBasicEBean.setVessel_country_code(iftdgnBasicXml.VesselCountryCode);
	   iftdgnBasicEBean.setShipping_agent(iftdgnBasicXml.ShippingAgent);    
	   iftdgnBasicEBean.setShipping_line(iftdgnBasicXml.ShippingLine);     
	   iftdgnBasicEBean.setIgm_number(iftdgnBasicXml.IGMNumber);        
	   iftdgnBasicEBean.setIgm_date(iftdgnBasicXml.IGMDate);          
	   iftdgnBasicEBean.setRotation_number(iftdgnBasicXml.RotationNumber);   
	   iftdgnBasicEBean.setRotation_number_date(iftdgnBasicXml.RotationNumberDate);
	   return iftdgnBasicEBean;
   }
}
