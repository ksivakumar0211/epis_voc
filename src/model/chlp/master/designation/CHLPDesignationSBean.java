/*********************************************************************
*
* File Name:				CHLPDesignationSBean.java
* Date of Creation:		    24-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.chlp.master.designation;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.designation.Abap.Values;
import model.chlp.master.designation.Abap.Values.OUTPUT;
import model.chlp.master.designation.Abap.Values.OUTPUT.Item;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class CHLPDesignationSBean
 */
@Stateless
public class CHLPDesignationSBean implements CHLPDesignationSBeanRemote, CHLPDesignationSBeanLocal {
	
	@PersistenceContext
	EntityManager em;	

    /**
     * Default constructor. 
     */
    public CHLPDesignationSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		24-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/    
	@Override
	public Object showForAdd(Object obj) {
		// TODO Auto-generated method stub
		
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM CHLPDesignationEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		24-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPDesignationEBean eBean = (CHLPDesignationEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPDesignationEBean c "
					+ " WHERE c.designation_name=?1 and c.act_deact_flag =?2 ");
			query.setParameter(1, eBean.getDesignation_name());
			query.setParameter(2, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getDesignation_name() };
			}
			
			  String designationId = ModelUtil.getMaxValPK("chlp_m_designation","designation_id","",8);
			  eBean.setDesignation_id(designationId);
			  eBean.setAct_deact_flag("N");
			  
			  em.persist(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getDesignation_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		24-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		CHLPDesignationEBean eBean = (CHLPDesignationEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getDesignation_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		24-APR-2012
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
				.createQuery(" SELECT c FROM CHLPDesignationEBean c "
						//+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.designation_name ");
		
		//query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		24-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		CHLPDesignationEBean eBean = new CHLPDesignationEBean();
		eBean = em.find(CHLPDesignationEBean.class, (String) obj);
		
		return eBean;
	}

	@Override
	public Object upload(Object ob) {
		try {
			CHLPDesignationEBean header=(CHLPDesignationEBean)ob;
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
			String xsdFilePath=xsdPath+"zchlp_desg_mstr.xsd";
			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath, Abap.class);//xml.parse(xmlFilePath,xsdFilePath,VesselPro.class);
			Abap data=(Abap) obj;
			ArrayList<Values> valueList=(ArrayList<Values>) data.getValues();
			for(int i=0;i<valueList.size();i++)
			{
				Values v=(Values) valueList.get(i);
				OUTPUT outputVal=(OUTPUT) v.getOUTPUT();
				ArrayList<Item> itemList=(ArrayList<Item>) outputVal.getItem();
				for(int j=0;j<itemList.size();j++)
				{
					Item itm=(Item) itemList.get(j);
					String designationId=itm.getDESIGNATIONID();
					
					String designationName=itm.getDESIGNATIONNAME();
					String deactFlag=itm.getDEACTFLAG();
					
					CHLPDesignationEBean designation=new CHLPDesignationEBean();
					designation.setDesignation_id(designationId);
					designation.setDesignation_name(designationName);
					
					if(deactFlag.equalsIgnoreCase("Y"))
						designation.setAct_deact_flag("N");
					else
						designation.setAct_deact_flag("Y");
					designation.setCreated_by("SAP");
					designation.setCreated_on(new Date());
					if((designationName.equalsIgnoreCase("On BOARD SUPERVISOR")))
					{
						designation.setShort_desg("OBS");
					}else if((designationName.equalsIgnoreCase("TALLY CLERK")))
					{
						designation.setShort_desg("TC");
					}else if((designationName.equalsIgnoreCase("MAISTRY")))
					{
						designation.setShort_desg("MAIS");
					}else if((designationName.equalsIgnoreCase("SIGNALMAN CHLP")))
					{
						designation.setShort_desg("SM");
					}else if((designationName.equalsIgnoreCase("WINCHMAN")))
					{
						designation.setShort_desg("WM");
					}else if((designationName.equalsIgnoreCase("MAZDOOR (CHLP)")))
					{
						designation.setShort_desg("MAZD");
					}
					else if((designationName.equalsIgnoreCase("Time Administrator")))
					{
						designation.setShort_desg("TM");
					}
					else if((designationName.equalsIgnoreCase("Officer_test")))
					{
						designation.setShort_desg("Officer_test");
					}
					else {
						designation.setShort_desg("NA");
					}
					
					if(designationId.equals("00000001") || designationId.equals("00000002") || designationId.equals("00000003") || designationId.equals("00000004") || designationId.equals("00000005") || designationId.equals("00000006"))
					{
						System.out.println(designationId);
					}
					else{
					em.persist(designation);
					em.flush();
					}
				}
			}
			
			
			  return new String[] { "success",""};
				
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };			
			}
		
		
	}

}
