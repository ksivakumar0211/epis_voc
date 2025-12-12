/*********************************************************************
*
* File Name:				CHLPHolidaySBean.java
* Date of Creation:		    11-MAY-2012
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


package model.chlp.master.holiday;

import java.io.File;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.holiday.generatedClass.Abap;
import model.chlp.master.holiday.generatedClass.Abap.Values;
import model.chlp.master.holiday.generatedClass.Abap.Values.OUTPUT;
import model.chlp.master.holiday.generatedClass.Abap.Values.OUTPUT.Item;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class CHLPHolidaySBean
 */
@Stateless

public class CHLPHolidaySBean implements CHLPHolidaySBeanLocal,
                       CHLPHolidaySBeanRemote {
	
	
	@PersistenceContext
	EntityManager em;	
    DateFormat yearFormat = new SimpleDateFormat("yyyy-MM-dd");
    
    
    /**
     * Default constructor. 
     */
    public CHLPHolidaySBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-MAY-2012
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
				.createQuery(" SELECT c FROM CHLPHolidayEBean c "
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
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPHolidayEBean eBean = (CHLPHolidayEBean) obj;
		Query query = null;
		try {
			Date holidayDate = ModelUtil.stringToDateYYYY(eBean.getHoliday_date_s());
			query = em.createQuery(" SELECT c FROM CHLPHolidayEBean c "
					+ " WHERE c.holiday_name=?1 and c.holiday_date =?2 and c.holiday_type =?3 and c.act_deact_flag =?4 ");
			query.setParameter(1, eBean.getHoliday_name());
			query.setParameter(2, holidayDate);
			query.setParameter(3, eBean.getHoliday_type());
			query.setParameter(4, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", eBean.getHoliday_name() };
			}
			
			  String holidayId = ModelUtil.getMaxValPK("chlp_m_yearly_holiday_list","holiday_id","",1);
			  eBean.setHoliday_id(holidayId);
			  eBean.setAct_deact_flag("N");
			  
			  em.persist(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getHoliday_id()};
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/		
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPHolidayEBean eBean = (CHLPHolidayEBean) obj;
		try {
			  em.merge(eBean);
			  em.flush();
			  return new String[] { "success",eBean.getHoliday_id()}; 
			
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
	* Date of Creation:		11-MAY-2012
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
				.createQuery(" SELECT c FROM CHLPHolidayEBean c "
					//	+ " WHERE c.act_deact_flag =?1 " 
						+ " ORDER BY c.holiday_name ");
		
	//	query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/			
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPHolidayEBean eBean = new CHLPHolidayEBean();
		eBean = em.find(CHLPHolidayEBean.class, (String) obj);
		return eBean;
	}

	@SuppressWarnings("unused")
	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		CHLPHolidayEBean header=(CHLPHolidayEBean)ob;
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
		try {
			File f= ModelUtil.getUploadFile(header.getXmlPathFileName(),key,"proj.server.xmlPath","_");
			Long lastTime=f.lastModified();
			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"zchlp_holiday.xsd";
			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath, Abap.class);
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
					
					String holidayId=itm.getHOLIDAYID();
					String holidayName=itm.getHOLIDAYNAME();
					String holidayDate=itm.getHOLIDAYDATE();
					String active=itm.getISDEACTFLAG();
					
					Date hoidayDate= yearFormat.parse(holidayDate);
					
					CHLPHolidayEBean holi=new CHLPHolidayEBean();
					holi.setHoliday_date(hoidayDate);
					holi.setHoliday_id(holidayId);
					holi.setHoliday_name(holidayName);
					
					if(active.equals("N"))
						holi.setAct_deact_flag("Y");
					else
						holi.setAct_deact_flag("N");
					
					holi.setCreated_by("SAP");
					holi.setCreated_on(new Date());
					
					em.persist(holi);
					em.flush();
					
				}
			}
			 return new String[] { "success",""};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };			
		}
	}
}
