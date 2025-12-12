package model.rsm.transaction.iftdgnConsignment;

import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.*;

@XmlRootElement(name = "Consignment")
public class IFTDGNConsignmentXml {
	@XmlElement public String IGMNumber;
	@XmlElement public String VCN	;
	@XmlElement public String RecordNumber;
	@XmlElement public String CACode;
	@XmlElement public String ContainerNumber;
	@XmlElement public String ContainerClassification;
	@XmlElement public String ContainerISOCode;
	@XmlElement public String ShippersOwnContainerFlag;
	@XmlElement public String CargoETA;
	@XmlElement public String POLorDischargeCode;
	@XmlElement public String DOLorDischarge;
	@XmlElement public String FinalPortOfDischarge;
	@XmlElement public String CargoType ;
	@XmlElement public String EquipmentStatus;
	@XmlElement public String RSDCertNumber;
	@XmlElement public String RSDCertDate;
	@XmlElement public String RSDValidityDate;
	@XmlElement public String IGMLineNumber;
	@XmlElement public String IGMSubLineNumber;
	@XmlElement public String SBNumber;
	@XmlElement public String MLOClass;
	@XmlElement public String IMOClass;
	@XmlElement public String UNIMDGNumber;
	@XmlElement public String ContainerOrCargo;
	@XmlElement public String CargoDescription;
	@XmlElement public String MarksAndNumbers;
	@XmlElement public String NumberOfPackages;
	@XmlElement public String PackageType;
	@XmlElement public String UnitOfQuantity;
	@XmlElement public String WeightOfConsignment;
	@XmlElement public String WeightOfDangerousSubstance;
	@XmlElement public String HandlingInstructions;
	@XmlElement public String EMS;
	@XmlElement public String MFAG;
	@XmlElement public String DescriptionOfFilledCylinders;
	@XmlElement public String StorageInstruction;
	@XmlElement public String MaxFlashPoint;
	@XmlElement public String MinFlashPoint;
	@XmlElement public String StowagePositionOnBoard;
	@XmlElement public String ToalNoOfCylindersInVessel;
	@XmlElement public String ToalQtyOfCylindersInVessel;

	public IFTDGNConsignmentEBean toIFTDGNConsignmentEBean(IFTDGNConsignmentXml iftdgnConsignmentXml){
		IFTDGNConsignmentEBean iftdgnConsignmentEBean = new IFTDGNConsignmentEBean();
		iftdgnConsignmentEBean.setVcn(iftdgnConsignmentXml.VCN);
		iftdgnConsignmentEBean.setCa_code(iftdgnConsignmentXml.CACode);
		iftdgnConsignmentEBean.setRecord_number(iftdgnConsignmentXml.RecordNumber);		                             
	  	iftdgnConsignmentEBean.setContainer_number(iftdgnConsignmentXml.ContainerNumber);           
	  	iftdgnConsignmentEBean.setContainer_classification(iftdgnConsignmentXml.ContainerClassification);   
	  	iftdgnConsignmentEBean.setContainer_iso_code(iftdgnConsignmentXml.ContainerISOCode);           
	  	iftdgnConsignmentEBean.setShippers_own_container_flag (iftdgnConsignmentXml.ShippersOwnContainerFlag);  
	  	iftdgnConsignmentEBean.setCargo_eta(iftdgnConsignmentXml.CargoETA);                  
	  	iftdgnConsignmentEBean.setPolor_discharge_code(iftdgnConsignmentXml.POLorDischargeCode);        
	  	iftdgnConsignmentEBean.setDolor_discharge(iftdgnConsignmentXml.DOLorDischarge);            
	  	iftdgnConsignmentEBean.setFinal_port_of_discharge(iftdgnConsignmentXml.FinalPortOfDischarge);      
	  	iftdgnConsignmentEBean.setCargo_type(iftdgnConsignmentXml.CargoType );                
	  	iftdgnConsignmentEBean.setEquipment_status(iftdgnConsignmentXml.EquipmentStatus);           
	  	iftdgnConsignmentEBean.setRsd_cert_number(iftdgnConsignmentXml.RSDCertNumber);             
	  	iftdgnConsignmentEBean.setRsd_cert_date(iftdgnConsignmentXml.RSDCertDate);               
	  	iftdgnConsignmentEBean.setRsd_validity_date(iftdgnConsignmentXml.RSDValidityDate);           
	  	iftdgnConsignmentEBean.setIgm_line_number(iftdgnConsignmentXml.IGMLineNumber);             
	  	iftdgnConsignmentEBean.setIgm_subline_number(iftdgnConsignmentXml.IGMSubLineNumber);          
	  	iftdgnConsignmentEBean.setSb_number(iftdgnConsignmentXml.SBNumber);                  
	 	iftdgnConsignmentEBean.setMlo_class (iftdgnConsignmentXml.MLOClass);                  
	 	iftdgnConsignmentEBean.setImo_class(iftdgnConsignmentXml.IMOClass); //need discussion imdg code                
	 	iftdgnConsignmentEBean.setUn_imdg_number ( iftdgnConsignmentXml.UNIMDGNumber);  //UN            
	 	iftdgnConsignmentEBean.setContainer_or_cargo (iftdgnConsignmentXml.ContainerOrCargo);          
	 	iftdgnConsignmentEBean.setCargo_description(iftdgnConsignmentXml.CargoDescription);          
	 	iftdgnConsignmentEBean.setMarks_and_numbers (iftdgnConsignmentXml.MarksAndNumbers);           
	 	iftdgnConsignmentEBean.setNumber_of_packages(iftdgnConsignmentXml.NumberOfPackages);          
	 	iftdgnConsignmentEBean.setPackage_type(iftdgnConsignmentXml.PackageType);               
	 	iftdgnConsignmentEBean.setUnit_of_quantity(iftdgnConsignmentXml.UnitOfQuantity);            
	 	iftdgnConsignmentEBean.setWeight_of_consignment(iftdgnConsignmentXml.WeightOfConsignment);       
	 	iftdgnConsignmentEBean.setWeight_of_dangerous_substance(iftdgnConsignmentXml.WeightOfDangerousSubstance);
	 	iftdgnConsignmentEBean.setHandling_instructions(iftdgnConsignmentXml.HandlingInstructions);      
	 	iftdgnConsignmentEBean.setEms(iftdgnConsignmentXml.EMS);                       
	 	iftdgnConsignmentEBean.setMfag(iftdgnConsignmentXml.MFAG);                      
	 	iftdgnConsignmentEBean.setDescript_of_filled_cylinders(iftdgnConsignmentXml.DescriptionOfFilledCylinders);
	 	iftdgnConsignmentEBean.setStorage_instruction(iftdgnConsignmentXml.StorageInstruction);        
	 	iftdgnConsignmentEBean.setMax_flash_point(iftdgnConsignmentXml.MaxFlashPoint);             
	 	iftdgnConsignmentEBean.setMin_flash_point(iftdgnConsignmentXml.MinFlashPoint);             
	 	iftdgnConsignmentEBean.setStowage_position_on_board (iftdgnConsignmentXml.StowagePositionOnBoard);    
	 	iftdgnConsignmentEBean.setToal_no_of_cylinders_in_vessel(iftdgnConsignmentXml.ToalNoOfCylindersInVessel); 
	 	iftdgnConsignmentEBean.setToal_qty_of_cylinders_in_vesel(iftdgnConsignmentXml.ToalQtyOfCylindersInVessel);
		return iftdgnConsignmentEBean;
	}
}
