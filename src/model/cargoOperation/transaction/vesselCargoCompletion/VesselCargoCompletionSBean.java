package model.cargoOperation.transaction.vesselCargoCompletion;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class VesselCargoCompletionSBean
 */
@Stateless
public class VesselCargoCompletionSBean implements VesselCargoCompletionSBeanRemote, VesselCargoCompletionSBeanLocal {


	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public VesselCargoCompletionSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		VesselCargoCompletionEBean vslCompEBean = (VesselCargoCompletionEBean) obj;
				
		try {
			String exemp_cd = ModelUtil.getMaxValPK("PO_T_VESSEL_COMPLITION_CR","VCC_ID","VCC/",10);
			
			vslCompEBean.setVcc_id(exemp_cd);
			//exemptionEBean.setActive_flag("Y");
			// Duplicate Checking has been added by Prosenjit on 05.12.2012,as instructed by Subhabrata da.
			String duplicate = (String)checkFromDt(vslCompEBean);
			if(duplicate == null)
			{
				em.persist(vslCompEBean);
				em.flush();
				return new String[] { "success",vslCompEBean.getVcc_id()};
			}
			else
			{
				return new String[] { "err", " Duplicate Vessel Name." };
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		VesselCargoCompletionEBean exemptionEBean = (VesselCargoCompletionEBean) obj;
		
		try {			
				em.merge(exemptionEBean);
				em.flush();
				return new String[] { "success",exemptionEBean.getVcc_id()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		VesselCargoCompletionEBean exempEBean = new VesselCargoCompletionEBean();
		try {
			exempEBean = em.find(VesselCargoCompletionEBean.class, (String) obj);
			em.remove(exempEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		/** show() not needed as filteredSearch() has been used. **/
		/*String[] ob = (String[])obj;
		//String ob = (String)obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE c.created_by=?2 "
						+ " ORDER BY c.created_on DESC ");				

		
//		query.setParameter(1, "N");
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;*/
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		VesselCargoCompletionEBean vccEBean = new VesselCargoCompletionEBean();
		vccEBean = em.find(VesselCargoCompletionEBean.class,(String) obj);
		
		//Vessel Name
		Query query1 = em
					.createQuery("SELECT v.vessel_name "
							+"FROM  VesselInfoViewEBean v "
							//+"FROM VesselNoCompletionViewEBean v "
							+"WHERE v.vessel_no = ?1 ");
		
		query1.setParameter(1, vccEBean.getVessel_no());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl= (ArrayList<Object>) query1.getResultList();
				
		if(hl != null && !hl.isEmpty())
			vccEBean.setVesselNameDesc(hl.get(0).toString());
		
		return vccEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		/*Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						+"WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");*/
		
		/** Query modified due to Transient field 'Vessel Name'. **/
		Query query = em
				.createQuery(" SELECT  v.vessel_name, e.import_cargo_commence_date,e.imp_comp_date, e.export_cargo_commence_date,e.exp_comp_date, e.vcc_id " +
						" FROM VesselCargoCompletionEBean e, VesselInfoViewEBean v "+	// VesselNoCompletionViewEBean
						" WHERE v.vessel_no = e.vessel_no "+
						" AND e.created_by=?1 and e.created_on >=?2 "+
						" ORDER BY e.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselCargoCompletionEBean hdrBean=new VesselCargoCompletionEBean();
			
			hdrBean.setVesselNameDesc(result[0].toString());
			if(result[1] != null)
				hdrBean.setImport_cargo_commence_date_s(ModelUtil.dateTimeYYYYToString((Date)result[1]));
			
			if(result[2] != null)
				hdrBean.setImp_comp_date_s(ModelUtil.dateTimeYYYYToString((Date)result[2]));
			
			if(result[3] != null)
				hdrBean.setExport_cargo_commence_date_s(ModelUtil.dateTimeYYYYToString((Date)result[3]));
			
			if(result[4] != null)
				hdrBean.setExp_comp_date_s(ModelUtil.dateTimeYYYYToString((Date)result[4]));	
			
			hdrBean.setVcc_id(result[5].toString());
			newList.add(hdrBean);
		}
		
		return newList;

		//return resultList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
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
		
		/*
		 * 
		String user = (String)str[0];
		String zone = (String)str[2];
		 */
		
		String vesselNo = (String)ob[0];
		String vesNameDesc = (String)ob[1];
		String impDt = (String)ob[2];
		String impCompDt = (String)ob[3];
		String expDt = (String)ob[4];
		String expCompDt = (String)ob[5];
		String zone=(String)ob[6];
		
		vesselNo  = "%" + (String)ob[0].toUpperCase() + "%";
		vesNameDesc  = "%" + (String)ob[1].toUpperCase() + "%";
		impDt  = "%" + (String)ob[2].toUpperCase() + "%";
		impCompDt  = "%" + (String)ob[3].toUpperCase() + "%";
		expDt  = "%" + (String)ob[4].toUpperCase() + "%";
		expCompDt  = "%" + (String)ob[5].toUpperCase() + "%";
				
		
		
		Query query = null;
		
		query = em
				.createQuery(" SELECT e.vessel_no,v.vessel_name, e.import_cargo_commence_date,e.imp_comp_date,e.export_cargo_commence_date, e.exp_comp_date, e.vcc_id " +
						" FROM VesselCargoCompletionEBean e, VesselInfoViewEBean v "+	// VesselNoCompletionViewEBean
						" WHERE v.vessel_no = e.vessel_no" +
						" AND UPPER(NVL(v.vessel_no,' ')) LIKE ?7 "+	//new field added on 31.05.2013,as instructed by Subhabrata da
						" AND UPPER(NVL(v.vessel_name,' ')) LIKE ?1 "+
						" AND UPPER(NVL(TO_CHAR(e.import_cargo_commence_date,'dd-MM-yyyy hh24:mi'),' ')) LIKE ?2"+ 
						" AND UPPER(NVL(TO_CHAR(e.imp_comp_date,'dd-MM-yyyy hh24:mi'),' ')) LIKE ?3"+ 
						" AND UPPER(NVL(TO_CHAR(e.export_cargo_commence_date,'dd-MM-yyyy hh24:mi'),' ')) LIKE ?4"+
						" AND UPPER(NVL(TO_CHAR(e.exp_comp_date,'dd-MM-yyyy hh24:mi'),' ')) LIKE ?5"+
						" AND e.zone_id LIKE ?6 "+
						" ORDER BY e.created_on DESC ");
		
			query.setParameter(1, vesNameDesc);
			query.setParameter(2, impDt);
			query.setParameter(3, impCompDt);
			query.setParameter(4, expDt);
			query.setParameter(5, expCompDt);
			query.setParameter(6, zone);
			query.setParameter(7, vesselNo);
													
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselCargoCompletionEBean hdrBean=new VesselCargoCompletionEBean();
			
			if(result[0] != null)	//new field added on 31.05.2013,as instructed by Subhabrata da
				hdrBean.setVessel_no(result[0].toString());
			
			hdrBean.setVesselNameDesc(result[1].toString());
			
			if(result[2] != null)
				hdrBean.setImport_cargo_commence_date_s(ModelUtil.dateTimeYYYYToString((Date)result[2]));
			
			if(result[3] != null)
				hdrBean.setImp_comp_date_s(ModelUtil.dateTimeYYYYToString((Date)result[3]));
			
			if(result[4] != null)
				hdrBean.setExport_cargo_commence_date_s(ModelUtil.dateTimeYYYYToString((Date)result[4]));
			
			if(result[5] != null)
				hdrBean.setExp_comp_date_s(ModelUtil.dateTimeYYYYToString((Date)result[5]));	
			
			hdrBean.setVcc_id(result[6].toString());
			newList.add(hdrBean);
		}
		
		return newList;
		
   		}


	@Override
	public Object lookUpVesselNo(Object obj) {
		/** query changed on 05.06.2013 **/
		/*Query query = em.createQuery("SELECT s FROM VesselInfoViewEBean s " +
									//" where NVL(DECODE(SUBSTR(s.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
									" Order by s.vessel_no Desc ");*/
		
		Query query = em.createQuery("SELECT s FROM VesselNoCompletionViewEBean s " +
							" where NVL(DECODE(SUBSTR(s.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
							" Order by s.vessel_no Desc ");
		query.setParameter(1, obj.toString());  
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	@Override
	public String lookUpAutoVesselNo(String[] params) {
		
		String s=" SELECT s.vessel_name,s.vessel_no,to_char(s.anchorage_dt,'dd-mm-rrrr hh24:mi') FROM VesselNoCompletionViewEBean s "+ 
				 " WHERE DECODE(SUBSTR(s.vessel_no,1,2),'ZB','ZONE/2','ZONE/1')=:zoneId "+//nvl((select ZONE_ID from GN_ACTIVE_SESSION),decode(substr(x.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')) "+
				 " AND UPPER(s.vessel_name) LIKE UPPER(:vesselName) " +
				 " ORDER BY s.vessel_no DESC ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	
	public Object checkFromDt(Object obj){
		
		VesselCargoCompletionEBean vccEBean = (VesselCargoCompletionEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM VesselCargoCompletionEBean e WHERE e.vessel_no = ?1 ");
		
		query.setParameter(1, vccEBean.getVessel_no());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return "duplicate";
		else
			return null;
	}


}
