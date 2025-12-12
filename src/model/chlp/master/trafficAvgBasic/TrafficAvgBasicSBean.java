package model.chlp.master.trafficAvgBasic;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.trafficAvgBasic.Abap;
import model.chlp.master.trafficAvgBasic.Abap.Values;
import model.chlp.master.trafficAvgBasic.Abap.Values.OUTPUT;
import model.chlp.master.trafficAvgBasic.Abap.Values.OUTPUT.Item;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XMLParsingUtility;
import model.util.parse.XmlParser;
import model.view.CHLPNonAllocatedEmployeeViewEBean;

/**
 * Session Bean implementation class TrafficAvgBasicSBean
 */
@Stateless
public class TrafficAvgBasicSBean implements TrafficAvgBasicSBeanRemote, TrafficAvgBasicSBeanLocal {

	/**
	 * Default constructor. 
	 */

	@PersistenceContext
	EntityManager em;

	public TrafficAvgBasicSBean() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			TrafficAvgBasicEBean header=(TrafficAvgBasicEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());

			if(header == null){
				return new String[] { "err","Please browse an appropriate XML file to upload"};
			}else{
			if(header.getXmlPathFileName()!=null){
				try {
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
				if(!header.getXmlPath_file().equals("zchlp_basic_amt.xml")){
					return new String[] { "err","Please browse an appropriate XML file to upload"};
				}
			}

			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;

			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"zchlp_basic_amt.xsd";

			XmlParser xml = new XmlParser();
			Object obj = xml.parse(xmlFilePath,Abap.class);//xml.parse(xmlFilePath,xsdFilePath,VesselPro.class);

			Abap data=(Abap) obj;
			ArrayList<Values> valueList=(ArrayList<Values>) data.getValues();
			for(int i=0;i<valueList.size();i++)
			{
				Values v=(Values) valueList.get(i);
				OUTPUT outputVal=(OUTPUT) v.getOUTPUT();
				ArrayList<Item> itemList=(ArrayList<Item>) outputVal.getItem();
				for(int j=0;j<itemList.size();j++)
				{
					Item item=(Item) itemList.get(j);
					
					//Checking Duplicate pk(starts)
					Query query = em.createNativeQuery("SELECT CHANGEDATE,DEL_FLAG FROM CHLP_M_TRAFFIC_AVG_BASIC");
				
					@SuppressWarnings("unchecked")
					ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
					//Checking Duplicate pk and Del Flag (starts)
					if(holder.size() != 0){
						for(int a=0;a<holder.size();a++)
						{
							Object[] res=(Object[]) holder.get(a);
							String changeDate = res[0].toString();
							String delFlag = res[1].toString();
							
							if(changeDate.equals(String.valueOf(item.getCHANGEDATE()))){
								return new String[] { "err","The XML File already exists.Please Upload a new XML"};
							}
						}	
					}
					//Checking Duplicate pk(ends)
					
					//Update the existing Traffic Avg Basic , set the Del Flag to Y (starts)
					Query queryUpdate = em.createNativeQuery("UPDATE CHLP_M_TRAFFIC_AVG_BASIC SET DEL_FLAG = 'Y' WHERE DEL_FLAG = 'N'");
					queryUpdate.executeUpdate();
					//Update the existing Traffic Avg Basic , set the Del Flag to Y (ends)
					
					//Correcting the Date Format (starts)
					String dateStr = item.getCHANGEDATE().toString();
					String[] strSp = dateStr.split("-");
					String year = strSp[0] ;
					String month = strSp[1] ;
					String day = strSp[2] ;
					
					String dateStrNew = day + "-"+ month + "-" + year;
					
					DateFormat formatter ; 
					Date date ; 
					formatter = new SimpleDateFormat("dd-MM-yyyy");
					date = (Date)formatter.parse(dateStrNew);  
					//Correcting the Date Format (starts)
					
					//Adding a new record(starts)
					TrafficAvgBasicEBean objToPersist=new TrafficAvgBasicEBean();
					objToPersist.setChangedate_s(String.valueOf(item.getBASIC1()));
					objToPersist.setChangedate(date);
					objToPersist.setBasic1(String.valueOf(item.getBASIC1()));
					objToPersist.setBasic2(String.valueOf(item.getBASIC2()));
					objToPersist.setBasic3(String.valueOf(item.getBASIC3()));
					objToPersist.setBasic4(String.valueOf(item.getBASIC4()));
					objToPersist.setBasic5(String.valueOf(item.getBASIC5()));
					objToPersist.setBasic6(String.valueOf(item.getBASIC6()));
					objToPersist.setBasic7(String.valueOf(item.getBASIC7()));
					objToPersist.setBasic8(String.valueOf(item.getBASIC8()));
					objToPersist.setBasic9(String.valueOf(item.getBASIC9()));
					objToPersist.setBasic10(String.valueOf(item.getBASIC10()));
					objToPersist.setDel_flag("N");

					objToPersist.setCreated_by("SAP");
					objToPersist.setCreated_on(header.getCreated_on());

					em.persist(objToPersist);
					em.flush();
					//Adding a new record(ends)
					}
			}
			return new String[] {"success", null};
		}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		String changedate_s = "%" + (String)ob[0].toUpperCase() + "%";
		String basic1 = "%" + (String)ob[1].toUpperCase() + "%";
		String basic2 = "%" + (String)ob[2].toUpperCase() + "%";
		String basic3 = "%" + (String)ob[3].toUpperCase() + "%";
		String basic4 = "%" + (String)ob[4].toUpperCase() + "%";
		String basic5 = "%" + (String)ob[5].toUpperCase() + "%";
		String basic6 = "%" + (String)ob[6].toUpperCase() + "%";
		String basic7 = "%" + (String)ob[7].toUpperCase() + "%";
		String basic8 = "%" + (String)ob[8].toUpperCase() + "%";
		String basic9 = "%" + (String)ob[9].toUpperCase() + "%";
		String basic10 = "%" + (String)ob[10].toUpperCase() + "%";
		String delFlagDesc = "%" + (String)ob[11].toUpperCase() + "%";
		//String user = "%" + (String)ob[2].toUpperCase() + "%";
		
				
		Query query = em
				.createQuery("SELECT b FROM TrafficAvgBasicEBean b"
						+" WHERE UPPER(NVL(TO_CHAR(b.changedate, 'dd-MM-yyyy HH24:mi'),' ')) LIKE ?1"
						+" AND UPPER(NVL(b.basic1,'-99999')) LIKE ?2"
						+" AND UPPER(NVL(b.basic2,'-99999')) LIKE ?3"
						+" AND UPPER(NVL(b.basic3,'-99999')) LIKE ?4"
						+" AND UPPER(NVL(b.basic4,'-99999')) LIKE ?5"
						+" AND UPPER(NVL(b.basic5,'-99999')) LIKE ?6"
						+" AND UPPER(NVL(b.basic6,'-99999')) LIKE ?7"
						+" AND UPPER(NVL(b.basic7,'-99999')) LIKE ?8"
						+" AND UPPER(NVL(b.basic8,'-99999')) LIKE ?9"
						+" AND UPPER(NVL(b.basic9,'-99999')) LIKE ?10"
						+" AND UPPER(NVL(b.basic10,'-99999')) LIKE ?11"
						+" AND UPPER(DECODE(b.del_flag,'Y','No','N','Yes')) LIKE ?12"
						//+" AND b.created_by LIKE ?3"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, changedate_s);
		query.setParameter(2, basic1);
		query.setParameter(3, basic2);
		query.setParameter(4, basic3);
		query.setParameter(5, basic4);
		query.setParameter(6, basic5);
		query.setParameter(7, basic6);
		query.setParameter(8, basic7);
		query.setParameter(9, basic8);
		query.setParameter(10, basic9);
		query.setParameter(11, basic10);
		query.setParameter(12, delFlagDesc);
		//query.setParameter(3, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
}
