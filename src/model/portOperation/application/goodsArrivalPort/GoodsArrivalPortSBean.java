package model.portOperation.application.goodsArrivalPort;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;



import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.CHPOE09Payload;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class GoodsArrivalPortSBean
 */
@Stateless
public class GoodsArrivalPortSBean implements GoodsArrivalPortSBeanRemote, GoodsArrivalPortSBeanLocal {
	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public GoodsArrivalPortSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		GoodsArrivalPortEBean goodsArrivalPortEBean = (GoodsArrivalPortEBean) obj;
				
		try {
			String poche06_document_number = ModelUtil.getMaxValPK("PO_TH_POCHE06_GD_ARIV_PCS","POCHE06_DOCUMENT_NUMBER","GAP/",10);
			goodsArrivalPortEBean.setPoche06_document_number(poche06_document_number);
			
			goodsArrivalPortEBean.setPoche06_amendment_number(String.valueOf(0));
			goodsArrivalPortEBean.setPoche06_closure("N");
			goodsArrivalPortEBean.setPoche06_activity("N");
			goodsArrivalPortEBean.setMessage_type("F");
			
			
			
			if(goodsArrivalPortEBean.getGoodsArrivalPortCargoDtlEBean() != null)
			{
				ArrayList goodsArrivalPortCargoDtlList = (ArrayList)goodsArrivalPortEBean.getGoodsArrivalPortCargoDtlEBean();
				String agent_bank_code = "";
				
				for(int ctr = 0;goodsArrivalPortCargoDtlList != null && ctr < goodsArrivalPortCargoDtlList.size();ctr++)
				{
					GoodsArrivalPortCargoDtlEBean goodsArrivalPortCargoDtlEBean = (GoodsArrivalPortCargoDtlEBean)goodsArrivalPortCargoDtlList.get(ctr);
	
					goodsArrivalPortCargoDtlEBean.setPoche06_document_number(goodsArrivalPortEBean.getPoche06_document_number());
					
					goodsArrivalPortCargoDtlEBean.setPoche06_amendment_number(goodsArrivalPortEBean.getPoche06_amendment_number());
					
					
					goodsArrivalPortCargoDtlEBean.setMessage_type(goodsArrivalPortEBean.getMessage_type());
					
				}
				
			}
			
			if(goodsArrivalPortEBean.getGoodsArrivalPortContainerDtlEBean() != null)
			{
				ArrayList goodsArrivalPortContainerDtlList = (ArrayList)goodsArrivalPortEBean.getGoodsArrivalPortContainerDtlEBean();
				
				for(int ctr = 0;goodsArrivalPortContainerDtlList != null && ctr < goodsArrivalPortContainerDtlList.size();ctr++)
				{
					GoodsArrivalPortContainerDtlEBean goodsArrivalPortContainerDtlEBean = (GoodsArrivalPortContainerDtlEBean)goodsArrivalPortContainerDtlList.get(ctr);
	
					goodsArrivalPortContainerDtlEBean.setPoche06_document_number(goodsArrivalPortEBean.getPoche06_document_number());
					
					goodsArrivalPortContainerDtlEBean.setPoche06_amendment_number(goodsArrivalPortEBean.getPoche06_amendment_number());

					goodsArrivalPortContainerDtlEBean.setPoche06_good_cont_no(Integer.toString(ctr + 1));
					
					goodsArrivalPortContainerDtlEBean.setMessage_type(goodsArrivalPortEBean.getMessage_type());
				}
			}
						
			em.persist(goodsArrivalPortEBean);
			em.flush();
			return new String[] { "success",goodsArrivalPortEBean.getPoche06_document_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		GoodsArrivalPortEBean goodsArrivalPortEBean = (GoodsArrivalPortEBean) obj;
		
		try {
			
			goodsArrivalPortEBean.setPoche06_document_number(goodsArrivalPortEBean.getPoche06_document_number().split(",")[0]);
			goodsArrivalPortEBean.setPoche06_amendment_number(goodsArrivalPortEBean.getPoche06_amendment_number().split(",")[0]);
			
			/*if(goodsArrivalPortEBean.getGoodsArrivalPortCargoDtlEBean() != null)
			{
				ArrayList goodsArrivalPortCargoDtlList = (ArrayList)goodsArrivalPortEBean.getGoodsArrivalPortCargoDtlEBean();
				
				for(int ctr = 0;goodsArrivalPortCargoDtlList != null && ctr < goodsArrivalPortCargoDtlList.size();ctr++)
				{
					GoodsArrivalPortCargoDtlEBean goodsArrivalPortCargoDtlEBean = (GoodsArrivalPortCargoDtlEBean)goodsArrivalPortCargoDtlList.get(ctr);
	
					goodsArrivalPortCargoDtlEBean.setMessage_type(goodsArrivalPortEBean.getMessage_type());
					
				}
			}
			
			if(goodsArrivalPortEBean.getGoodsArrivalPortContainerDtlEBean() != null)
			{
				ArrayList goodsArrivalPortContainerDtlList = (ArrayList)goodsArrivalPortEBean.getGoodsArrivalPortContainerDtlEBean();
				
				for(int ctr = 0;goodsArrivalPortContainerDtlList != null && ctr < goodsArrivalPortContainerDtlList.size();ctr++)
				{
					GoodsArrivalPortContainerDtlEBean goodsArrivalPortContainerDtlEBean = (GoodsArrivalPortContainerDtlEBean)goodsArrivalPortContainerDtlList.get(ctr);
					
					goodsArrivalPortContainerDtlEBean.setMessage_type(goodsArrivalPortEBean.getMessage_type());
					
					
				}
			}
			*/
			
			
			em.merge(goodsArrivalPortEBean);
			em.flush();
			
			 
			return new String[] { "success",goodsArrivalPortEBean.getPoche06_document_number()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		
	
		return null;
	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		Query query = em
				.createQuery(" SELECT a "
						+ " FROM GoodsArrivalPortEBean a "
						+ " ORDER BY a.poche06_document_number, a.poche06_amendment_number ");		

		

		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		03-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
				
			String[] pkValArry=(String[])obj;
			
			GoodsArrivalPortEBean goodsArrivalPortEBean = new GoodsArrivalPortEBean();
			
			goodsArrivalPortEBean = em.find(GoodsArrivalPortEBean.class,new GoodsArrivalPortPK(pkValArry[0],pkValArry[1]));
			
			
			

			ModelUtil.loadData(goodsArrivalPortEBean.getGoodsArrivalPortCargoDtlEBean());
			
			ModelUtil.loadData(goodsArrivalPortEBean.getGoodsArrivalPortContainerDtlEBean());
			
		
					
		return goodsArrivalPortEBean;
	}
 	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			
			String delQuery="SELECT d FROM GoodsArrivalPortSTEBean d";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				GoodsArrivalPortSTEBean header=(GoodsArrivalPortSTEBean)resultList.get(i);
				String docNumber=header.getPoche06_document_number();
				String amendNumber=header.getPoche06_amendment_number();
				
						GoodsArrivalPortSTEBean gEntryOut=(GoodsArrivalPortSTEBean) 
						em.find(GoodsArrivalPortSTEBean.class,new GoodsArrivalPortPK(docNumber,amendNumber));
				
				em.remove(header);
				
				
			}
			
			
			GoodsArrivalPortEBean header=(GoodsArrivalPortEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null){
				try {
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
			}
			String fileName=key+"#"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+"POCHE06.xml";
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"POCHE06.xsd";
			
			XmlParser parser = new XmlParser();
			POCHE06Payload poche06Load = (POCHE06Payload) parser.parse(xmlFilePath,
					POCHE06Payload.class);
			
			
			
			POCHE06Payload.Documentheader docHr= (POCHE06Payload.Documentheader)poche06Load.getDocumentheader();
			
			List<POCHE06Payload.Cargoentry> cargoEntryList = (ArrayList<POCHE06Payload.Cargoentry>)poche06Load.getCargoentry();
			
			
			GoodsArrivalPortSTEBean headerSt=new GoodsArrivalPortSTEBean();
			List<GoodsArrivalPortCargoDtlSTEBean> cargoDtlList = new ArrayList<GoodsArrivalPortCargoDtlSTEBean>();
			List<GoodsArrivalPortContainerDtlSTEBean> contDtlList = new ArrayList<GoodsArrivalPortContainerDtlSTEBean>();
			
			//String pk = ModelUtil.getMaxValPK("PO_TH_POCHE06_GD_ARIV_PCS_ST","CHPOE11_DOCUMENT_NUMBER", "PCS", 10);
			headerSt.setPoche06_document_number("PCS");
			headerSt.setPoche06_amendment_number("0");
			
			headerSt.setSender_qualifier(docHr.getSenderIdQualifier());
			headerSt.setSender_id(docHr.getSenderId());
			headerSt.setReceiver_id_qualifier(docHr.getReceiverIdQualifier());
			headerSt.setReceiver_id(docHr.getReceiverId());
			headerSt.setVersion_number(docHr.getVersionNumber());
			headerSt.setTest_production_flag(docHr.getTestProductionFlag());
			headerSt.setMessage_id(docHr.getMessageId());
			headerSt.setControl_number(docHr.getControlNumber());
			//headerSt.setSent_date(docHr.getSentDate());
			headerSt.setSent_time(String.valueOf(docHr.getSentTime()));
			headerSt.setPoche06_common_ref_number(docHr.getPCSCommonRefNumber());
			
			//String poche06_document_number = ModelUtil.getMaxValPK("PO_TH_POCHE06_GD_ARIV_PCS","POCHE06_DOCUMENT_NUMBER","GAP/",10);
			header.setPoche06_document_number("PCS");
			
			header.setPoche06_amendment_number(String.valueOf(0));
		
			int i = 1;
			int j =1;
			for(POCHE06Payload.Cargoentry cargoentry : cargoEntryList  ){
				
				for(POCHE06Payload.Cargoentry.Goodsreg goodsReg: cargoentry.getGoodsreg()){
					GoodsArrivalPortCargoDtlSTEBean cargoDtlSt=new GoodsArrivalPortCargoDtlSTEBean();
					cargoDtlSt.setPoche06_document_number(header.getPoche06_document_number());
					cargoDtlSt.setPoche06_amendment_number(header.getPoche06_amendment_number());
					cargoDtlSt.setPoche06_good_reg_no(Integer.toString(i ));
					cargoDtlSt.setMessage_type(goodsReg.getMessageType());
					//cargoDtlSt.setCustomsHouseCode(goodsReg.getCustomsHouseCode());
					cargoDtlSt.setSb_no(String.valueOf(goodsReg.getSBNO()));
					cargoDtlSt.setSb_date_s(String.valueOf(goodsReg.getSBDT()));
					cargoDtlSt.setDate_of_recpt_good_s(String.valueOf(goodsReg.getDateOfReceiptOfGoods()));
					cargoDtlSt.setNature_of_cargo(goodsReg.getNatureOfCargo());
					cargoDtlSt.setNo_of_pack(String.valueOf(goodsReg.getTotalNumberOfPackages()));
					cargoDtlSt.setGross_wt(String.valueOf(goodsReg.getGrossWeight()));
					cargoDtlSt.setUnit_of_wt(goodsReg.getUnitOfWeight());
					
					cargoDtlList.add(cargoDtlSt);
					i++;
				}
				
				for(POCHE06Payload.Cargoentry.Container Cont : cargoentry.getContainer() ){
					
					GoodsArrivalPortContainerDtlSTEBean containerDtlSt=new GoodsArrivalPortContainerDtlSTEBean();
					containerDtlSt.setPoche06_document_number(header.getPoche06_document_number());
					containerDtlSt.setPoche06_amendment_number(header.getPoche06_amendment_number());
					containerDtlSt.setPoche06_good_cont_no(Integer.toString(j));
					containerDtlSt.setMessage_type(Cont.getMessageType());
					//containerDtlSt.setCustomsHouseCode(Cont.getCustomsHouseCode());
					containerDtlSt.setSb_no(String.valueOf(Cont.getSBNO()));
					containerDtlSt.setSb_date_s(String.valueOf(Cont.getSBDT()));
					containerDtlSt.setContainer_no(Cont.getContainerNo());
					containerDtlSt.setContainer_seal_no(Cont.getContainerSealNo());
					
					contDtlList.add(containerDtlSt);
					j++;
					
				}
				
			}
			
			
			
			headerSt.setGoodsArrivalPortContainerDtlEBean(contDtlList);
			
			headerSt.setGoodsArrivalPortCargoDtlEBean(cargoDtlList);
			
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());
			
			
			
			
			em.persist(headerSt);
			em.flush();
			return new String[] {"success", "PCS"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
		
	}
	



}
