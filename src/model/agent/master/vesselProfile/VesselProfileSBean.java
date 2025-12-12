package model.agent.master.vesselProfile;

import java.io.File;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.agent.master.vesselProfile.VesselProfile.DocumentDetails;
import model.agent.master.vesselProfile.VesselProfile.DocumentDetails.VesselProfileDetails.InsuranceDetails;
import model.agent.master.vesselProfile.VesselProfile.DocumentDetails.VesselProfileDetails.InsuranceDetails.Insurance;
import model.agent.master.vesselProfile.VesselProfile.DocumentDetails.VesselProfileDetails.VesselGearsDetails;
import model.agent.master.vesselProfile.VesselProfile.DocumentDetails.VesselProfileDetails.VesselGearsDetails.VesselGear;
import model.agent.master.vesselProfile.VesselProfile.DocumentHeader;
import model.agent.master.vesselProfile.VesselProfile.DocumentHeader.DocumentExchangeDetails;
import model.agent.master.vesselProfile.VesselProfile.DocumentHeader.DocumentReference;
import model.agent.master.vesselProfile.VesselProfile.DocumentSummary;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class VesselProfileSBean
 */
@Stateless
public class VesselProfileSBean implements VesselProfileSBeanRemote, VesselProfileSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
	
	DateFormat  formatterYear = new SimpleDateFormat("yyyy");
    DateFormat  formatterMonth = new SimpleDateFormat("MM");
    DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
//    DateFormat ddMMyyyyHHmiss = new SimpleDateFormat("ddMMyyyyHHmiss");
    String year = formatterYear.format(new Date());
    String month = formatterMonth.format(new Date());
   
	
    public VesselProfileSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		VesselProfileEBean vesselProfile=(VesselProfileEBean)obj;
		try {
			//PK Generation
			//commented for using xmlKeyGeneration method by Prosenjit on 04.12.2012 as instructed by Subhabrata da.
			/*String docNumber=ModelUtil.getMaxValPK("VS_TH_VESPRO_VESSEL_DETAILS", "VESPRO_DOCUMENT_NUMBER", "VPR", 10);*/
			String docNumber = ModelUtil.getKeyGenXML("VESPRO","10","0");			
			
			String amendNumber="0";
			String documentName="VESSEL PROFILE";
			String documentType="VESPRO";
			
			vesselProfile.setVespro_document_number(docNumber);
			vesselProfile.setVespro_amendment_number(amendNumber);
			vesselProfile.setVespro_document_name(documentName);
			vesselProfile.setVespro_document_type(documentType);
			vesselProfile.setRecord_type("F");
			vesselProfile.setMessgae_type("F");
			vesselProfile.setSender_id(vesselProfile.getCreated_by());
			
			// File Upload Codeing Start
			
			try
			{
				String key=vesselProfile.getVespro_document_number()+vesselProfile.getVespro_amendment_number();
				
				//Registry Tonnage
				if(vesselProfile.getRegistry_tonnageFileName()!=null){
					try {
						//serverPath = 
						ModelUtil.storeUploadedFile(vesselProfile.getRegistry_tonnageFileName(),vesselProfile.getRegistry_tonnage(),key,"proj.server.fileupload.dir","#");
						
					} catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setCert_of_registry_tonnage(vesselProfile.getRegistry_tonnageFileName());
				}
				//Doc Compliance
				if(vesselProfile.getDocComplianceFileName()!= null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getDocComplianceFileName(),vesselProfile.getDocCompliance(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setDocument_of_compliance(vesselProfile.getDocComplianceFileName());
				}
				//IOPP
				if(vesselProfile.getIoppDocFileName()!= null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getIoppDocFileName(),vesselProfile.getIoppDoc(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setIopp(vesselProfile.getIoppDocFileName());
				}
				//Load line certificate
				if(vesselProfile.getLoadLineFileName()!= null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getLoadLineFileName(),vesselProfile.getLoadLine(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setLoad_line_certificate(vesselProfile.getLoadLineFileName());
				}
				
				//Pi Certificate of entry
				if(vesselProfile.getPiCertFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getPiCertFileName(),vesselProfile.getPiCert(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setPi_certificate_of_entry(vesselProfile.getPiCertFileName());
				}
				
				//PSC FSI
				if(vesselProfile.getPscFsiFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getPscFsiFileName(),vesselProfile.getPscFsi(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setPsc_fsi(vesselProfile.getPscFsiFileName());
				}
				
				//Ship Sanit
				if(vesselProfile.getShipSanitFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getShipSanitFileName(),vesselProfile.getShipSanit(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setShip_sanit_ctrl_exemptn_cert(vesselProfile.getShipSanitFileName());
				}
				
				//Safety Construction
				if(vesselProfile.getSafetyConstructionFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getSafetyConstructionFileName(),vesselProfile.getSafetyConstruction(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setSafety_construction_cert(vesselProfile.getSafetyConstructionFileName());
				}
				
				//Safety Equipment Certificate
				if(vesselProfile.getSafetyEquipmentFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getSafetyEquipmentFileName(),vesselProfile.getSafetyEquipment(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setSafety_equipment_certificate(vesselProfile.getSafetyEquipmentFileName());
				}
				
				//Safety Management Certificate
				if(vesselProfile.getSafetyManagementFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getSafetyManagementFileName(),vesselProfile.getSafetyManagement(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setSafety_management_certificate(vesselProfile.getSafetyManagementFileName());
				}
				
				//Safety Radio Certificate
				if(vesselProfile.getSafetyRadioFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getSafetyRadioFileName(),vesselProfile.getSafetyRadio(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setSafety_radio_certificate(vesselProfile.getSafetyRadioFileName());
				}
				
				//Tonnage Certificate
				if(vesselProfile.getTonnageCertFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getTonnageCertFileName(),vesselProfile.getTonnageCert(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setTonnage_certificate(vesselProfile.getTonnageCertFileName());
				}
				
				//Vessel Image
				if(vesselProfile.getVslImageFileName() != null)
				{
					try
					{
						ModelUtil.storeUploadedFile
						(vesselProfile.getVslImageFileName(),vesselProfile.getVslImage(),key,"proj.server.fileupload.dir","#");
					}
					catch (Exception e) {
						e.printStackTrace();
						throw e;
					}
					vesselProfile.setVessel_image(vesselProfile.getVslImageFileName());
				}
				
				
			
			}catch (Exception e) {
				e.printStackTrace();
				
			}
			
			
			// File Upload Codeing End
			
			// Insurance Detail
			if(vesselProfile.getInsurance() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList insuranceList=(ArrayList) vesselProfile.getInsurance();
				for(int i=0;i<insuranceList.size();i++)
				{
					InsurenceEBean insuranceBean=(InsurenceEBean) insuranceList.get(i);
					insuranceBean.setVespro_document_number(vesselProfile.getVespro_document_number());
					insuranceBean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
					String insuranceNo=Integer.toString(i+1);
					insuranceBean.setInsurance_number(insuranceNo);
					insuranceBean.setCreated_by(vesselProfile.getCreated_by());
					insuranceBean.setCreated_on(vesselProfile.getCreated_on());
					insuranceBean.setRecord_type("F");
				}
			}
			
			// Gear Detail
			
			if(vesselProfile.getGear() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList gearList=(ArrayList) vesselProfile.getGear();
				for(int i=0;i<gearList.size();i++)
				{
					GearEBean gearBean=(GearEBean) gearList.get(i);
					gearBean.setVespro_document_number(vesselProfile.getVespro_document_number());
					gearBean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
					String gearNo=Integer.toString(i+1);
					gearBean.setGear_number(gearNo);
					gearBean.setCreated_by(vesselProfile.getCreated_by());
					gearBean.setCreated_on(vesselProfile.getCreated_on());
					gearBean.setRecord_type("F");
				}
			}
			
			em.persist(vesselProfile);
			em.flush();
			return new String[] {"success", vesselProfile.getVespro_document_number()};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object edit(Object obj) {
		VesselProfileEBean vesselProfile=(VesselProfileEBean)obj;
		try {
			String documentName="VESSEL PROFILE";
			String documentType="VESPRO";
			vesselProfile.setVespro_document_name(documentName);
			vesselProfile.setVespro_document_type(documentType);
			vesselProfile.setRecord_type("F");
			vesselProfile.setMessgae_type("F");
			vesselProfile.setSender_id("11");
			
			// File Handeling Start

			String key=vesselProfile.getVespro_document_number()+vesselProfile.getVespro_amendment_number();
			if(vesselProfile.getRegistry_tonnage() != null)
			{
				try
				{
					if(vesselProfile.getCert_of_registry_tonnage() != null)
						 ModelUtil.removeUploadedFile(vesselProfile.getCert_of_registry_tonnage(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile(vesselProfile.getRegistry_tonnageFileName(),vesselProfile.getRegistry_tonnage(),key,"proj.server.fileupload.dir","#");
					
					
					
					
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setCert_of_registry_tonnage(vesselProfile.getRegistry_tonnageFileName());
				
			
			}
			
			if(vesselProfile.getDocCompliance() != null)
			{
				try
				{
					if(vesselProfile.getDocument_of_compliance() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getDocument_of_compliance(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getDocComplianceFileName(),vesselProfile.getDocCompliance(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setDocument_of_compliance(vesselProfile.getDocComplianceFileName());
			}
			
			if(vesselProfile.getIoppDoc() != null)
			{
				try
				{
					if(vesselProfile.getIopp() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getDocument_of_compliance(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getIoppDocFileName(),vesselProfile.getIoppDoc(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setIopp(vesselProfile.getIoppDocFileName());
			}
			
			if(vesselProfile.getLoadLine() != null)
			{
				try
				{
					if(vesselProfile.getLoad_line_certificate() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getLoad_line_certificate(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getLoadLineFileName(),vesselProfile.getLoadLine(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setLoad_line_certificate(vesselProfile.getLoadLineFileName());
			}
			
			if(vesselProfile.getPiCert() != null)
			{
				try
				{
					if(vesselProfile.getPi_certificate_of_entry() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getPi_certificate_of_entry(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getPiCertFileName(),vesselProfile.getPiCert(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setPi_certificate_of_entry(vesselProfile.getPiCertFileName());
			}
			
			if(vesselProfile.getPscFsi() != null)
			{
				try
				{
					if(vesselProfile.getPsc_fsi() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getPsc_fsi(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getPscFsiFileName(),vesselProfile.getPscFsi(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setPsc_fsi(vesselProfile.getPscFsiFileName());
			}
			
			if(vesselProfile.getShipSanit() != null)
			{
				try
				{
					if(vesselProfile.getShip_sanit_ctrl_exemptn_cert() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getShip_sanit_ctrl_exemptn_cert(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getShipSanitFileName(),vesselProfile.getShipSanit(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setShip_sanit_ctrl_exemptn_cert(vesselProfile.getShipSanitFileName());
			}
			
			if(vesselProfile.getSafetyConstruction() != null)
			{
				try
				{
					if(vesselProfile.getSafety_construction_cert() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getSafety_construction_cert(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getSafetyConstructionFileName(),vesselProfile.getSafetyConstruction(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setSafety_construction_cert(vesselProfile.getSafetyConstructionFileName());
			}
			
			if(vesselProfile.getSafetyEquipment() != null)
			{
				try
				{
					if(vesselProfile.getSafety_equipment_certificate() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getSafety_equipment_certificate(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getSafetyEquipmentFileName(),vesselProfile.getSafetyEquipment(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setSafety_equipment_certificate(vesselProfile.getSafetyEquipmentFileName());
			}
			
			if(vesselProfile.getSafetyManagement() != null)
			{
				try
				{
					if(vesselProfile.getSafety_management_certificate() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getSafety_management_certificate(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getSafetyManagementFileName(),vesselProfile.getSafetyManagement(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setSafety_management_certificate(vesselProfile.getSafetyManagementFileName());
			}
			
			if(vesselProfile.getSafetyRadio() != null)
			{
				try
				{
					if(vesselProfile.getSafety_radio_certificate() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getSafety_radio_certificate(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getSafetyRadioFileName(),vesselProfile.getSafetyRadio(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setSafety_radio_certificate(vesselProfile.getSafetyRadioFileName());
			}
			
			if(vesselProfile.getTonnageCert() != null)
			{
				try
				{
					if(vesselProfile.getTonnage_certificate() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getTonnage_certificate(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getTonnageCertFileName(),vesselProfile.getTonnageCert(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setTonnage_certificate(vesselProfile.getTonnageCertFileName());
			}
			
			if(vesselProfile.getVslImage() != null)
			{
				try
				{
					if(vesselProfile.getVessel_image() != null)
						ModelUtil.removeUploadedFile(vesselProfile.getVessel_image(), key,"proj.server.fileupload.dir","#");
					ModelUtil.storeUploadedFile
					(vesselProfile.getVslImageFileName(),vesselProfile.getVslImage(),key,"proj.server.fileupload.dir","#");
				}
				catch (Exception e) {
					e.printStackTrace();
					throw e;
				  }
				vesselProfile.setVessel_image(vesselProfile.getVslImageFileName());
			}
			
			// File Handeling End
			
			// Insurance Detail
			if(vesselProfile.getInsurance() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList insuranceList=(ArrayList) vesselProfile.getInsurance();
				int maxInsuranceNumber=this.getMaxInsuranceNumber(vesselProfile.getVespro_document_number(), vesselProfile.getVespro_amendment_number());
				for(int i=0;i<insuranceList.size();i++)
				{
					
					InsurenceEBean insuranceBean=(InsurenceEBean) insuranceList.get(i);
					
					if(insuranceBean.getInsurance_number()==null || insuranceBean.getInsurance_number().length() < 1)
					{	
						insuranceBean.setVespro_document_number(vesselProfile.getVespro_document_number());
						insuranceBean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
						maxInsuranceNumber=maxInsuranceNumber+1;
						insuranceBean.setInsurance_number(Integer.toString(maxInsuranceNumber));
						insuranceBean.setCreated_by(vesselProfile.getCreated_by());
						insuranceBean.setCreated_on(vesselProfile.getCreated_on());
						insuranceBean.setModified_by(vesselProfile.getModified_by());
						insuranceBean.setModified_on(vesselProfile.getModified_on());
						insuranceBean.setRecord_type("F");
					}
					insuranceBean.setModified_by(vesselProfile.getModified_by());
					insuranceBean.setModified_on(vesselProfile.getModified_on());
					insuranceBean.setRecord_type("F");
				}
			}
			
			// Gear Detail
			
			if(vesselProfile.getGear() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList gearList=(ArrayList) vesselProfile.getGear();
				int maxGearNumber=this.getMaxGearNumber(vesselProfile.getVespro_document_number(), vesselProfile.getVespro_amendment_number());
				for(int i=0;i<gearList.size();i++)
				{
					GearEBean gearBean=(GearEBean) gearList.get(i);
					
					if(gearBean.getGear_number()==null || gearBean.getGear_number().length()<1)
					{
						gearBean.setVespro_document_number(vesselProfile.getVespro_document_number());
						gearBean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
						maxGearNumber=maxGearNumber+1;
						gearBean.setGear_number(Integer.toString(maxGearNumber));
						gearBean.setCreated_by(vesselProfile.getCreated_by());
						gearBean.setCreated_on(vesselProfile.getCreated_on());
						gearBean.setModified_by(vesselProfile.getModified_by());
						gearBean.setModified_on(vesselProfile.getModified_on());
						gearBean.setRecord_type("F");
					}
					gearBean.setModified_by(vesselProfile.getModified_by());
					gearBean.setModified_on(vesselProfile.getModified_on());
					gearBean.setRecord_type("F");
				}
			}
			
			
			
			em.merge(vesselProfile);
			em.flush();
			return new String[] {"success", vesselProfile.getVespro_document_number()};
			
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	private int getMaxInsuranceNumber(String docNumber,String amendNo) 
	{
		String s="SELECT MAX(ins.insurance_number) " +
				"FROM InsurenceEBean ins " +
				"WHERE ins.vespro_document_number=?1 " +
				"AND ins.vespro_amendment_number=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNumber);
		query.setParameter(2, amendNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxInsuranceNumber=0;
	
		if(max.get(0)!=null)
		{
			maxInsuranceNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxInsuranceNumber;
		
	}
	
	private int getMaxGearNumber(String docNumber,String amendNo) 
	{
		String s="SELECT MAX(gr.gear_number) " +
				"FROM GearEBean gr " +
				"WHERE gr.vespro_document_number=?1 " +
				"AND gr.vespro_amendment_number=?2 ";
		Query query = em.createQuery(s);
		
		query.setParameter(1, docNumber);
		query.setParameter(2, amendNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxGearNumber=0;
	
		if(max.get(0)!=null)
		{
			maxGearNumber = Integer.parseInt(max.get(0).toString());
		} 
	
		
		return maxGearNumber;
		
	}
	
	@Override
	public Object delete(Object obj) {
		try{
			String[] pk=(String[]) obj;
			VesselProfileEBean vesselProfile=
					(VesselProfileEBean) em.find(VesselProfileEBean.class, new VesselProfilePK(pk[0],pk[1]));
			em.remove(vesselProfile);
			return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object show(Object obj) {
//		String s="SELECT v FROM VesselProfileEBean v ORDER BY v.created_on DESC";
//		Query query = em.createQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		String[] pk=(String[]) obj;
		VesselProfileEBean vesselProfile=
				(VesselProfileEBean) em.find(VesselProfileEBean.class, new VesselProfilePK(pk[0],pk[1]));
		ModelUtil.loadData(vesselProfile.getInsurance());
		ModelUtil.loadData(vesselProfile.getGear());
		// File Reading Code : Start
		
		String key=pk[0]+pk[1];
		
		String uploadedFileName=vesselProfile.getCert_of_registry_tonnage();
		String docComplianceUpload=vesselProfile.getDocument_of_compliance();
		String ioppUpload=vesselProfile.getIopp();
		String loadLineUpload=vesselProfile.getLoad_line_certificate();
		String piCertUpload=vesselProfile.getPi_certificate_of_entry();
		String pscFsiUpload=vesselProfile.getPsc_fsi();
		String shipSanitUpload=vesselProfile.getShip_sanit_ctrl_exemptn_cert();
		String safetyConstUpload=vesselProfile.getSafety_construction_cert();
		String safetyEquipmentUpload=vesselProfile.getSafety_equipment_certificate();
		String safetyManagementUpload=vesselProfile.getSafety_management_certificate();
		String safetyRadioUpload=vesselProfile.getSafety_radio_certificate();
		String tonnageCertUpload=vesselProfile.getTonnage_certificate();
		String vslImageUpload=vesselProfile.getVessel_image();
		
		
		
		if(uploadedFileName!=null){
			try {
				vesselProfile.setRegistry_tonnage(ModelUtil.getUploadFile(uploadedFileName,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(docComplianceUpload!=null){
			try {
				vesselProfile.setDocCompliance(ModelUtil.getUploadFile(docComplianceUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(ioppUpload!=null){
			try {
				vesselProfile.setIoppDoc(ModelUtil.getUploadFile(ioppUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(loadLineUpload!=null){
			try {
				vesselProfile.setLoadLine(ModelUtil.getUploadFile(loadLineUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(piCertUpload!=null){
			try {
				vesselProfile.setPiCert(ModelUtil.getUploadFile(piCertUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(pscFsiUpload!=null){
			try {
				vesselProfile.setPscFsi(ModelUtil.getUploadFile(pscFsiUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(shipSanitUpload!=null){
			try {
				vesselProfile.setShipSanit(ModelUtil.getUploadFile(shipSanitUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		if(safetyConstUpload!=null){
			try {
				vesselProfile.setSafetyConstruction(ModelUtil.getUploadFile(safetyConstUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		//Safety Equipment Certificate
		if(safetyEquipmentUpload!=null){
			try {
				vesselProfile.setSafetyEquipment(ModelUtil.getUploadFile(safetyEquipmentUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		//Safety Management Certificate
		if(safetyManagementUpload !=null){
			try {
				vesselProfile.setSafetyManagement(ModelUtil.getUploadFile(safetyManagementUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		//Safety Radio Certificate
		if(safetyRadioUpload !=null){
			try {
				vesselProfile.setSafetyRadio(ModelUtil.getUploadFile(safetyRadioUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		//Tonnage Certificate
		if(tonnageCertUpload !=null){
			try {
				vesselProfile.setTonnageCert(ModelUtil.getUploadFile(tonnageCertUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		//Vessel Image
		if(vslImageUpload !=null){
			try {
				vesselProfile.setVslImage(ModelUtil.getUploadFile(vslImageUpload,key,"proj.server.fileupload.dir","#"));
			} catch (Exception e) {
					e.printStackTrace();
			}
		}
		
		// File Reading Code : End
		return vesselProfile;
	}

	@Override
	public Object deleteInsurance(Object ob) {
		try{
			String[] pk=(String[]) ob;
			InsurenceEBean insurance=
					(InsurenceEBean) em.find(InsurenceEBean.class, new InsurancePK(pk[0],pk[1],pk[2]));
			em.remove(insurance);
			return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteGear(Object ob) {
		try{
			String[] pk=(String[]) ob;
			GearEBean gear=
					(GearEBean) em.find(GearEBean.class, new GearPK(pk[0],pk[1],pk[2]));
			em.remove(gear);
			return new String[] {"success", pk[0]};
		}
		catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object lookUpVesselType(Object ob) {
		Query query = em.createQuery("SELECT v FROM VesselTypeEBean v WHERE v.del_flag='N' ORDER BY v.vsl_type_name");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	
	@Override
	public Object lookUpPort(Object ob) {
		
		Query query = em.createQuery("SELECT p FROM PortEBean p WHERE p.del_flag='N' ORDER BY p.port_cd ");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	@SuppressWarnings("unchecked")
	public String lookupPort(String[] param){
		String sql = 
		"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
		Query q = em.createNativeQuery(sql);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		String ret = "Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0####"+sb.substring(2);
		return ret;
	}
	
	@Override
	public String lookupPorts(Map<?,?> param){
		String sql = 
		"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C " +
		//"WHERE ( UPPER(T.MAN_PORT_CD||T.PORT_NM||C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
		"WHERE ( UPPER(T.MAN_PORT_CD) LIKE UPPER(:sl_txt) OR UPPER(T.PORT_NM) LIKE UPPER(:sl_txt) OR UPPER(C.COUNTRY_NAME) LIKE UPPER(:sl_txt) ) " +
		"AND  T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
		return ModelUtil.getLookupDataFromNativeSql(em,sql,param,"Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0");
	}
	
	
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//	 
	public String lookupAutoPort(String[] params){
		
		String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  )ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//	 
	@Override
	public Object lookUpCountry(Object ob) {
		Query query = em.createQuery("SELECT c FROM CountryEBean c WHERE c.del_flag='N' ORDER BY c.country_name");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	@Override
	public Object lookUpParty(Object ob) {
		//Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY a.cmb_srl_no ");// Priyanka Commented as per instruction f suvashis da @ 10.04.2013
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY a.agent_nm ");// Priyanka Modified as per instruction f suvashis da @ 10.04.2013
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}

	@Override
	public Object checkUniqueImoNumber(Object ob) {
		
		String s="SELECT v.imo_number FROM VesselProfileEBean v WHERE v.imo_number=?1";
		Query query = em.createQuery(s);
		query.setParameter(1, ob.toString());
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size() > 0)
			return false;
		else
			return true;

	}

	@Override
	public Object upload(Object ob) {
		try{
		
			String delInsQuery="DELETE FROM InsurenceSTEBean v";
			Query insQuery = em.createQuery(delInsQuery);
			insQuery.executeUpdate();
			
			String delGearQuery="DELETE FROM GearSTEBean v";
			Query gearQuery = em.createQuery(delGearQuery);
			gearQuery.executeUpdate();
			
			String delQuery="DELETE FROM VesselProfileSTEBean v";
			Query query = em.createQuery(delQuery);
			query.executeUpdate();
			
//			@SuppressWarnings("unchecked")
//			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//			for(int i=0;i<resultList.size();i++)
//			{
//				VesselProfileSTEBean header=(VesselProfileSTEBean)resultList.get(i);
//				String docNumber=header.getVespro_document_number();
//				String amendNumber=header.getVespro_amendment_number();
//				
//				VesselProfileSTEBean ves=(VesselProfileSTEBean) 
//						em.find(VesselProfileSTEBean.class,new VesselProfileSTPK(docNumber,amendNumber));
//				
//				ModelUtil.loadData(ves.getInsurance());
//				ModelUtil.loadData(ves.getGear());
//				em.remove(ves);
//				em.flush();
//			}	
			
		VesselProfileEBean header=(VesselProfileEBean)ob;
		Date d=new Date();
		String key=Long.toString(d.getTime());
		
		
		if(header.getXmlPathFileName()!=null){
			try {
				ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
				
			} catch (Exception e) {
				e.printStackTrace();
				return "error";
			}
			header.setXmlPath_file(header.getXmlPathFileName());
		}
		File f= ModelUtil.getUploadFile(header.getXmlPathFileName(),key,"proj.server.xmlPath","_");
		Long lastTime=f.lastModified();
		String fileName=key+"_"+header.getXmlPathFileName();
		String path = EjbProperties.getProperty("proj.server.xmlPath");
		String xmlFilePath=path+fileName;
		
		String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
		String xsdFilePath=xsdPath+"VESPRO-VesselProfile.xsd";
		XmlParser xml = new XmlParser();
		Object obj = xml.parse(xmlFilePath, VesselProfile.class);//xml.parse(xmlFilePath,xsdFilePath,VesselPro.class);
		
		VesselProfile vesslpro=(VesselProfile) obj;
		
		
		DocumentHeader dochd = vesslpro.getDocumentHeader();
        DocumentDetails docdtl = vesslpro.getDocumentDetails();
        DocumentReference docref = dochd.getDocumentReference();
        DocumentSummary docsum =vesslpro.getDocumentSummary();
        DocumentExchangeDetails Docextdet = vesslpro.getDocumentHeader().getDocumentExchangeDetails();
        
        VesselProfileSTEBean vespro=new VesselProfileSTEBean();
        

        //vespro.setVespro_document_number(docref.getDocumentNumber());
  	  	vespro.setVespro_document_type(docref.getDocumentType());
  	  	vespro.setVespro_common_ref_number(docref.getCommonRefNumber());
        
        vespro.setPort_code(docdtl.getVesselProfileDetails().getPortOfApproval());
        vespro.setVessel_name(docdtl.getVesselProfileDetails().getVesselName());
 //       vespro.setVessel_type_code(Integer.toString(docdtl.getVesselProfileDetails().getVesselType()));
        vespro.setVessel_type_code(docdtl.getVesselProfileDetails().getVesselType());
        vespro.setImo_number(docdtl.getVesselProfileDetails().getIMONumber());
        vespro.setCall_sign(docdtl.getVesselProfileDetails().getCallSign());
        vespro.setBulbous_bow(docdtl.getVesselProfileDetails().getBulbousBow());
        vespro.setPort_of_registration(docdtl.getVesselProfileDetails().getRegPort());
        vespro.setAgency_function_code(docdtl.getVesselProfileDetails().getCarrierAgencyFunctionCode());
        vespro.setAgency_code(docdtl.getVesselProfileDetails().getAgencyCode());
       //vespro.setAgency_code(agentCd);
       
        vespro.setNationality_of_the_vessel(docdtl.getVesselProfileDetails().getVesselFlag());
        
       
        try {
			String v=Integer.toString(docdtl.getVesselProfileDetails().getVesselDeliveryDate());
			if(v.length()==7)
				v="0"+v;
			Date vesselDeliveryDate=ddMMyyyy.parse(v);
			vespro.setDate_of_delivery(vesselDeliveryDate);
		} catch (Exception e8) {
			// TODO Auto-generated catch block
			e8.printStackTrace();
		}
        
        vespro.setPermanent_validity(docdtl.getVesselProfileDetails().getPermanentValidity());
        vespro.setShip_registry_cert_number(docdtl.getVesselProfileDetails().getShipRegCertNumber());
        vespro.setSafety_mgmt_certificate(docdtl.getVesselProfileDetails().getSafetyMgmtCertNumber());
        
        try {
			String safetymgmtcert = Integer.toString(docdtl.getVesselProfileDetails().getSafetyMgmtCertValidityDate());
			if(safetymgmtcert.length()==7)
				safetymgmtcert="0"+safetymgmtcert;
			Date safetymgmtcertDate=ddMMyyyy.parse(safetymgmtcert);
			vespro.setSafety_mgmt_cert_validity_date(safetymgmtcertDate);
		} catch (Exception e8) {
			// TODO Auto-generated catch block
			e8.printStackTrace();
		}
        
        //vespro.setSafety_mgmt_cert_validity_date_s(docdtl.getVesselProfileDetails().getSafetyMgmtCertValidityDate());   
        vespro.setIsps_compliance(docdtl.getVesselProfileDetails().getISPSCompliance());
        vespro.setCap_ii_certificate(docdtl.getVesselProfileDetails().getCAPCertificate());
        try {
			vespro.setBeam_meter(docdtl.getVesselProfileDetails().getBeam().toString());
		} catch (Exception e7) {
			// TODO Auto-generated catch block
			e7.printStackTrace();
		}
        try {
			vespro.setLoa_meter(docdtl.getVesselProfileDetails().getLOA().toString());
		} catch (Exception e6) {
			// TODO Auto-generated catch block
			e6.printStackTrace();
		}
        try {
			vespro.setLbp_meter(docdtl.getVesselProfileDetails().getLBP().toString());
		} catch (Exception e5) {
			// TODO Auto-generated catch block
			e5.printStackTrace();
		}
        try {
			vespro.setMaximum_draft_meter(docdtl.getVesselProfileDetails().getMaxDraft().toString());
		} catch (Exception e4) {
			// TODO Auto-generated catch block
			e4.printStackTrace();
		}
        try {
			vespro.setParallel_body_length_meter(docdtl.getVesselProfileDetails().getBodyLength().toString());
		} catch (Exception e3) {
			// TODO Auto-generated catch block
			e3.printStackTrace();
		}
        try {
			vespro.setGrt_mt(docdtl.getVesselProfileDetails().getGRT().toString());
		} catch (Exception e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
        try {
			vespro.setNrt_mt(docdtl.getVesselProfileDetails().getNRT().toString());
		} catch (Exception e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
        try {
			vespro.setDwt_mt(docdtl.getVesselProfileDetails().getDWT().toString());
		} catch (Exception e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
        vespro.setName_of_owner(docdtl.getVesselProfileDetails().getVesselOwner());
        vespro.setEngine_type(docdtl.getVesselProfileDetails().getEngineType());
        try {
			vespro.setNumber_of_engines(Integer.toString(docdtl.getVesselProfileDetails().getNoOfEngines()));
		} catch (Exception e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
        vespro.setPropulsion_type(docdtl.getVesselProfileDetails().getPropulsionType());
        vespro.setNumber_of_propellers(Integer.toString(docdtl.getVesselProfileDetails().getPropellers()));
        try {
			vespro.setMax_maneuvering_speed_knots(docdtl.getVesselProfileDetails().getMaxManeuveringSpeed().toString());
		} catch (Exception e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		} 
        vespro.setBow_thruster(docdtl.getVesselProfileDetails().getBowThruster());
        vespro.setRecord_type(docdtl.getVesselProfileDetails().getRecordType());
       // vespro.setPort_code(docdtl.getVesselProfileDetails().getPortOfApproval());
   //vespro.setPort_code(portCd);
        try {
			vespro.setMessgae_type(Integer.toString(docref.getMessageType()));
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        vespro.setSender_id(docref.getSenderID());
        vespro.setMt_mv(docdtl.getVesselProfileDetails().getMTMV());
   //  vespro.setAgent_cd(agentCd);
        vespro.setEx_vessel_name(docdtl.getVesselProfileDetails().getExVesselName());
        vespro.setEx_call_sign(docdtl.getVesselProfileDetails().getExCallSign());
        vespro.setSatellite_id(docdtl.getVesselProfileDetails().getSatelliteID());
        vespro.setSatcom_id(docdtl.getVesselProfileDetails().getSatcomID());
        try {
			vespro.setFree_board(docdtl.getVesselProfileDetails().getFreeBoard().toString());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        vespro.setVessel_building_place(docdtl.getVesselProfileDetails().getVesselBuildingPlace());
        
        try {
			String shipRegVal = Integer.toString(docdtl.getVesselProfileDetails().getShipRegValidityDate());
			if(shipRegVal.length()==7)
				shipRegVal="0"+shipRegVal;
			Date shipRegValDate=ddMMyyyy.parse(shipRegVal);
			vespro.setShip_registry_validity_date(shipRegValDate);
			
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        
        try {
			vespro.setVessel_height_meter(docdtl.getVesselProfileDetails().getVesselHeight().toString());
		} catch (Exception e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
        try {
			vespro.setDist_bow_to_manifold_meter(docdtl.getVesselProfileDetails().getBowtoMainfold().toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setSummer_dead_weight_mt(docdtl.getVesselProfileDetails().getSummerDeadWeight().toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setTeu_capacity(Integer.toString(docdtl.getVesselProfileDetails().getTEU()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setSbt(docdtl.getVesselProfileDetails().getSBT());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setReduced_grt_mt(docdtl.getVesselProfileDetails().getReducedGRT().toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        vespro.setOwner_vessel_email_address(docdtl.getVesselProfileDetails().getVesselEmailID());
        vespro.setClassification_society(docdtl.getVesselProfileDetails().getClassificationSociety());
        vespro.setName_of_hull_insurance_company(docdtl.getVesselProfileDetails().getHullInsurCompanyName());
        
	    try {
			String hullInsValidity = Integer.toString(docdtl.getVesselProfileDetails().getHullInsurCompanyValidity());
			if(hullInsValidity.length()==7)
				hullInsValidity="0"+hullInsValidity;
			Date hullInsValidityDate=ddMMyyyy.parse(hullInsValidity);
			vespro.setHull_ins_company_validity(hullInsValidityDate);
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        try {
			vespro.setEngine_power_bhp(docdtl.getVesselProfileDetails().getEnginePower());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setNumber_of_bays(Integer.toString(docdtl.getVesselProfileDetails().getNoOfBays()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setNumber_of_rows_on_deck(Integer.toString(docdtl.getVesselProfileDetails().getNoOfRowsOnDeck()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        vespro.setHatch_cover_type(docdtl.getVesselProfileDetails().getHatchCoverType());
        try {
			vespro.setNo_of_hatches(Integer.toString(docdtl.getVesselProfileDetails().getNoOfHatchesorTanks()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setBow_thruster_number(Integer.toString(docdtl.getVesselProfileDetails().getTotalNoOfBowThrusters()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setBow_thruster_power_kw(docdtl.getVesselProfileDetails().getBowThrusterPower().toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setStern_thruster_number(Integer.toString(docdtl.getVesselProfileDetails().getTotalNoOfSternThrusters()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        try {
			vespro.setStern_thruster_power_kw(docdtl.getVesselProfileDetails().getSternThrusterPower().toString());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        vespro.setMmsi_number(docdtl.getVesselProfileDetails().getMMSINumber());
        
        String datetime = new StringBuffer(docsum.getIssuedDateTime().toString()).insert(2,"-").toString();
        datetime = new StringBuffer(datetime).insert(5,"-").toString();
        datetime = new StringBuffer(datetime).insert(10," ").toString();
        datetime = new StringBuffer(datetime).insert(13,":").toString();
        datetime = new StringBuffer(datetime).insert(16,":").toString();
        datetime=  datetime.replaceFirst(":"," ");   
        
//        vespro.setMsg_trailer_date(ddMMyyyyHHmiss.parse(docsum.getIssuedDateTime().toString()));
//        vespro.setPcs_document_no(docref.getDocumentNumber());
        
      try {
		String date = new StringBuffer(docdtl.getVesselProfileDetails().getDateOfKeelLaying()).insert(2,"-").toString();
		  date = new StringBuffer(date).insert(5,"-").toString();
		  vespro.setDate_of_keel_laying_s(date);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
       
      try {
		String keel = Integer.toString(docdtl.getVesselProfileDetails().getDateOfKeelLaying());
		if(keel.length()==7)
			keel="0"+keel;
		  Date keelDate=ddMMyyyy.parse(keel);
		  vespro.setDate_of_keel_laying(keelDate);
		  
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
      
      vespro.setApproved_by(docdtl.getVesselProfileDetails().getApprovedBy());
      
      try {
		String approvDt = Integer.toString(docdtl.getVesselProfileDetails().getDateOfApproval());
		if(approvDt.length()==7)
			approvDt="0"+approvDt;
		  Date approvalDate=ddMMyyyy.parse(approvDt);
		  vespro.setApproval_date(approvalDate);
		 
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
      
      vespro.setStatus_flag("S");
  	  String docNumber=ModelUtil.getMaxValPK("VS_TH_VESPRO_VESSEL_DETAILS_ST", "VESPRO_DOCUMENT_NUMBER", "PCS", 10);
	  String amendNumber="0";
	  String documentName="VESSEL PROFILE";
	  String documentType="VESPRO";  
	  vespro.setVespro_document_number(docNumber);
	  vespro.setVespro_amendment_number(amendNumber);
	  vespro.setVespro_document_name(documentName);
	 vespro.setCreated_by(header.getCreated_by());
	 vespro.setCreated_on(header.getCreated_on());
	  // Gear
	  VesselGearsDetails vesGearDet = docdtl.getVesselProfileDetails().getVesselGearsDetails();
      ArrayList<GearSTEBean> vesselGearList = new ArrayList<GearSTEBean>();
      ArrayList<Object> obj1 = new ArrayList<Object>();
      ArrayList<VesselGear> vesselGearPojo = (ArrayList<VesselGear>)vesGearDet.getVesselGear();
      for(int i=0; i<vesselGearPojo.size(); i++) 
      {
    	  VesselGear vsslgear = vesselGearPojo.get(i);
	      GearSTEBean geardtl = new GearSTEBean();
	      geardtl.setGear_number(Integer.toString(i+1));
	      geardtl.setNo_of_vessel_gears(vsslgear.getVesselGear());
	      geardtl.setRecord_number(Integer.toString(vsslgear.getRecordNumber()));
	      geardtl.setRecord_type(vsslgear.getRecordType());
	      geardtl.setVespro_document_number(vespro.getVespro_document_number());
	      geardtl.setVespro_amendment_number(vespro.getVespro_amendment_number());
	      geardtl.setCreated_by(vespro.getCreated_by());
	      geardtl.setCreated_on(new Date());
	      geardtl.setGear_number(Integer.toString(i+1));
	      vesselGearList.add(geardtl);
      }
      vespro.setGear(vesselGearList);
	  
      //Insurance
      InsuranceDetails InsDet = docdtl.getVesselProfileDetails().getInsuranceDetails();
      ArrayList<InsurenceSTEBean> insuranceDetailList = new ArrayList<InsurenceSTEBean>();
      //ArrayList<Object> obj = new ArrayList<Object>();
      ArrayList<Insurance> insurancePojo =(ArrayList<Insurance>)InsDet.getInsurance();
      for(int i=0; i<insurancePojo.size(); i++) 
      {
    	  Insurance insure = insurancePojo.get(i);
	      InsurenceSTEBean insuredtl = new InsurenceSTEBean();
	      insuredtl.setInsurance_number(Integer.toString(i+1));
	      insuredtl.setLocal_correspondent_pi_club(insure.getPIClubLocalName());
	      insuredtl.setName_of_pi_club(insure.getPIClubName());
	      
	      try {
			String piValidity = Integer.toString(insure.getPIInsuranceValidity());
			if(piValidity.length()==7)
				piValidity="0"+piValidity;
			  Date piValidityDate=ddMMyyyy.parse(piValidity);
			  //vespro.setApproval_date(piValidityDate);//Commented by Soumita
			  insuredtl.setPi_insurance_valid_upto(piValidityDate);//Added by Soumita
			 
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	      
	   //   insuredtl.setPi_insurance_valid_upto_s(insure.getPIInsuranceValidity());
	      insuredtl.setRecord_number(Integer.toString(insure.getRecordNumber()));
	      insuredtl.setRecord_type(insure.getRecordType());
	      insuredtl.setCreated_by(vespro.getCreated_by());
	      insuredtl.setCreated_on(new Date());
	      insuredtl.setVespro_document_number(vespro.getVespro_document_number());
	      insuredtl.setVespro_amendment_number("0");
	      
	      insuranceDetailList.add(insuredtl);
      }
      vespro.setInsurance(insuranceDetailList);
	  
	  
	  
      	em.persist(vespro);
		em.flush();
		callProcedureForVespro("VESPRO");
		return new String[] {"success", vespro.getVespro_document_number()};
		
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	private Object callProcedureForVespro(String messageName)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;

		try {
			cs = conn.prepareCall("{call XML_PROCESS_DATA.FIND_XML_WISE_TAB_PROC(?)}");
			cs.setString(1, messageName);
			cs.execute();
			return null;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
			try {
				cs.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}

			try {
				conn.close();
			} catch (Exception ignore) {
				ignore.printStackTrace();
			}
		}
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public Object filteredShow(Object ob) {
		
		String[] param = (String[])ob;
		
		String docNumber=(String) param[0];
		if(docNumber.equals(""))
			docNumber+="%";
		else
			docNumber="%"+docNumber+"%";
		
		String imo=(String) param[1];
		if(imo.equals(""))
			imo+="%";
		else
			imo="%"+imo+"%";
		
		String vesselType=(String) param[2]+"%";
		if(vesselType.equals(""))
			vesselType+="%";
		else
			vesselType="%"+vesselType+"%";
		
		String vesselName=(String) param[3]+"%";
		if(vesselName.equals(""))
			vesselName+="%";
		else
			vesselName="%"+vesselName+"%";
		
		String status=(String) param[4]+"%";
		if(status.equals(""))
			status+="%";
		else
			status="%"+status+"%";
		
		String modeOfCreation=(String) param[5]+"%";
				
		Query query = null;
		String s="SELECT v " +
				"FROM VesselProfileEBean v,VesselTypeEBean t " +
				"WHERE v.vessel_type_code=t.vsl_type_cd " +
				"AND NVL(UPPER(v.vespro_document_number),' ') LIKE ?1 " +
				"AND NVL(UPPER(v.imo_number),' ') LIKE ?2 " +
				"AND NVL(UPPER(t.vsl_type_name),' ') LIKE ?3 " +
				"AND NVL(UPPER(v.vessel_name),' ') LIKE ?4 " +
				"AND NVL(UPPER(DECODE(v.status_flag,'D','Draft','S','Submit','A','Approved','B','Return','N','Rejected')),' ') LIKE ?5 " +
				"AND UPPER(DECODE(v.vespro_common_ref_number,NULL,'Form Entry','PCS Upload')) LIKE ?6 " +
				"ORDER BY v.created_on DESC";
		
		
		
		query = em.createQuery(s);
		
		query.setParameter("1", docNumber.toUpperCase());
		query.setParameter("2", imo.toUpperCase());
		query.setParameter("3", vesselType.toUpperCase());
		query.setParameter("4", vesselName.toUpperCase());
		query.setParameter("5", status.toUpperCase());
		query.setParameter("6", modeOfCreation.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
		
	}

}
