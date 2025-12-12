package model.chlp.master.trafficDA;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.chlp.master.trafficDA.Abap;

import model.chlp.master.trafficDA.Abap.Values;
import model.chlp.master.trafficDA.Abap.Values.OUTPUT;
import model.chlp.master.trafficDA.Abap.Values.OUTPUT.Item;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

/**
 * Session Bean implementation class TrafficDASBean
 */
@Stateless
public class TrafficDASBean implements TrafficDASBeanRemote, TrafficDASBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public TrafficDASBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object upload(Object ob) {
		// TODO Auto-generated method stub
		try {
			TrafficDAEBean header=(TrafficDAEBean) ob;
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
				
				
				System.out.println("header.getXmlPath_file() : "+header.getXmlPath_file());
				if(header.getXmlPath_file().equals("zchlp_maint_da.xml")){
					System.out.println("equals()is true");
				}
				if(header.getXmlPath_file() == "zchlp_maint_da.xml"){
					System.out.println("== is true");
				}
				
				if(!header.getXmlPath_file().equals("zchlp_maint_da.xml")){
					return new String[] { "err","Please browse an appropriate XML file to upload"};
				}
			}

			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			
			String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			String xsdFilePath=xsdPath+"zchlp_maint_da.xsd";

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
					Query query = em.createNativeQuery("SELECT DA_EFFECTIVE_DATE,DEL_FLAG FROM CHLP_M_TRAFFIC_DA");
				
					@SuppressWarnings("unchecked")
					ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
					//Checking Duplicate pk and Del Flag (starts)
					if(holder.size() != 0){
						for(int a=0;a<holder.size();a++)
						{
							Object[] res=(Object[]) holder.get(a);
							String effDate = res[0].toString();
							String delFlag = res[1].toString();
							
							if(effDate.equals(String.valueOf(item.getDAEFFECTIVEDATE()))){
								return new String[] { "err","The XML File already exists.Please Upload a new XML"};
							}
						}	
					}
					//Checking Duplicate pk(ends)
					
					//Update the existing Traffic Avg Basic , set the Del Flag to Y (starts)
					Query queryUpdate = em.createNativeQuery("UPDATE CHLP_M_TRAFFIC_DA SET DEL_FLAG = 'Y' WHERE DEL_FLAG = 'N'");
					queryUpdate.executeUpdate();
					//Update the existing Traffic Avg Basic , set the Del Flag to Y (ends)
					
					//Correcting the Date Format (starts)
					String dateStr = item.getDAEFFECTIVEDATE().toString();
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
					TrafficDAEBean objToPersist=new TrafficDAEBean();
					objToPersist.setDa_effective_date_s(String.valueOf(item.getDAEFFECTIVEDATE()));
					objToPersist.setDa_effective_date(date);
					objToPersist.setDa_percentage(String.valueOf(item.getDAPERCENTAGE()));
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
		String da_effective_date_s = "%" + (String)ob[0].toUpperCase() + "%";
		String da_percentage = "%" + (String)ob[1].toUpperCase() + "%";
		String delFlagDesc = "%" + (String)ob[2].toUpperCase() + "%";
		//String user = "%" + (String)ob[2].toUpperCase() + "%";
		
				
		Query query = em
				.createQuery("SELECT b FROM TrafficDAEBean b"
						+" WHERE UPPER(NVL(TO_CHAR(b.da_effective_date, 'dd-MM-yyyy HH24:mi'),' ')) LIKE ?1"
						+" AND UPPER(NVL(b.da_percentage,'-99999')) LIKE ?2"
						+" AND UPPER(DECODE(b.del_flag,'Y','No','N','Yes')) LIKE ?3"
						//+" AND b.created_by LIKE ?3"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, da_effective_date_s);
		query.setParameter(2, da_percentage);
		query.setParameter(3, delFlagDesc);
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
