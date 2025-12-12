/*********************************************************************
*
* File Name:				NoticeToVacateBerthSBean.java
* Date of Creation:		    29-JUN-2012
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

package model.vessel.transaction.noticeToVacateBerth;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;
import model.vessel.common.VesselFinancialYearEBean;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.berthPilotageMovementMod.BerthPilotageMovementModPOJO;

/**
 * Session Bean implementation class NoticeToVacateBerthSBean
 */
@Stateless
public class NoticeToVacateBerthSBean implements NoticeToVacateBerthSBeanRemote, NoticeToVacateBerthSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public NoticeToVacateBerthSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		29-JUN-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		NoticeToVacateBerthEBean noticeToVacateBerthEBean = (NoticeToVacateBerthEBean) obj;
   				
   		try {
   			String finYr = this.getFinancialYear(noticeToVacateBerthEBean.getNotice_issued_dt());
   			String noticeVBId = ModelUtil.getMaxValPK("VS_T_NOTICE_VBERTH","NOTICE_VB_ID","NVB/"+finYr+"/",14);
   			
   			noticeToVacateBerthEBean.setNotice_vb_id(noticeVBId);
   			noticeToVacateBerthEBean.setDel_flag("N");
   			
   			em.persist(noticeToVacateBerthEBean);
   			em.flush();
   			return new String[] { "success",noticeToVacateBerthEBean.getNotice_vb_id()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   	}

   	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		NoticeToVacateBerthEBean noticeToVacateBerthEBean = (NoticeToVacateBerthEBean) obj;
		
		try {
			em.merge(noticeToVacateBerthEBean);
			em.flush();
			return new String[] { "success",noticeToVacateBerthEBean.getNotice_vb_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase (NOT IN USE).
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		29-JUN-2012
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
			.createQuery(" SELECT nvb "
				+ " FROM NoticeToVacateBerthEBean nvb "
				+ " WHERE nvb.del_flag = ?1 ");
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
			.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		29-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		NoticeToVacateBerthEBean noticeToVacateBerthEBean = em.find(NoticeToVacateBerthEBean.class, obj);

		return noticeToVacateBerthEBean;
	}

	/*********************************************************************
	* 
	* Method Name:			populateVesselInfoLookup
	* Date of Creation:		02-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVesselInfoLookup(Object obj) {
		//Object[] param=(Object[]) obj; //Priyanka added as per instruction of suvashish da @ 03.04.2013 //
		
		/* Added by Soumita on 23-04-2015 as per mail sent on 22-04-2015 */
		Object ob[] =(Object[])obj;
		String zonefiltr=ob[0].toString();
		String index=ob[1].toString();
		String searchfld=ob[2].toString();
		String searchVal=ob[3].toString();
		String tableAlias = "";
		/* Adding Ends - Soumita (23-04-2015) */
		
		/* Commented by Soumita on 23-04-2015 as per mail sent on 22-04-2015 */
		/*Query query = em
				.createQuery(" SELECT  a.vessel_no, a.vessel_name, a.calinv_vcn, a.party_cd, c.agent_nm, b.loc_cd_to, d.location_name "
						+ " FROM VesselInfoViewEBean a, ActualBerthingDtlEBean b,AgentRegistrationEBean c,LocationEBean d "
						+ " WHERE a.vessel_no = b.vessel_no "
						+ " AND a.party_cd = c.party_cd "
						+ " AND b.loc_cd_to = d.location_cd "
						+ " AND a.zone_id=NVL('"+param[1]+"','ZONE/1')" //Priyanka added as per instruction of suvashish da @ 03.04.2013 //
						+ " AND (a.vessel_no, b.shifting_sl_no) IN ( "
						+ " 										SELECT  e.vessel_no,  MAX(e.shifting_sl_no) "
						+ " 										FROM ActualBerthingDtlEBean e " 
						+ "											GROUP BY  e.vessel_no"
						+ " 										) "
						+ " AND a.vessel_no NOT IN ( "
						+ " 						SELECT f.vessel_no" 
						+ " 						FROM NoticeToVacateBerthEBean f " 
						+ "							WHERE f.del_flag = ?1) ");*/
		
		/* Added by Soumita on 23-04-2015 as per mail sent on 22-04-2015 */
		if(searchfld.equalsIgnoreCase("VESSEL_NO"))
		{
			searchfld="vessel_no";
			tableAlias = "c.";
		}
		else if(searchfld.equalsIgnoreCase("VESSEL_NAME"))
		{
			searchfld="vessel_nm";
			tableAlias = "a.";
		}
		String s = "";
		if(searchfld.equals(""))
		{
			s= " SELECT   c.vessel_no, a.vessel_name, e.calinv_vcn, c.party_cd, h.agent_nm,"+
					   " b.loc_cd_to, l.location_name "+
					   " FROM vs_th_vespro_vessel_details a, "+
					   " vs_t_vessel_number c, "+
					   " po_t_calinv_pcs e, "+
					   " vs_td_berth_actual b, "+
					   " po_mh_agent h, "+
					   " vs_mh_locmaster l "+
					   " WHERE l.berth_flag = 'Y' "+
					   " AND e.calinv_vcn = c.calinv_vcn "+
					   " AND e.imo_number = a.imo_number "+
					   " AND c.vessel_no = b.vessel_no "+
					   " AND c.party_cd = h.party_cd "+
					   " AND b.loc_cd_to = l.location_cd "+
					   " AND e.calinv_amendment_number = '0' "+
					   " AND (c.vessel_no, b.shifting_sl_no) IN ( "+
					   "  SELECT   f.vessel_no, "+
					   " MAX (f.shifting_sl_no) "+
					   " FROM vs_td_berth_actual f "+
					   " GROUP BY f.vessel_no) "+
					   " AND c.zone_id = NVL ('"+zonefiltr+"', 'ZONE/1') "+
					   " AND c.vessel_no NOT IN (SELECT f.vessel_no "+
					   " FROM vs_t_notice_vberth f "+
					   " WHERE f.del_flag = 'N') "+
					   " ORDER BY c.vessel_no desc ";
		}else{
			s= " SELECT   c.vessel_no, a.vessel_name, e.calinv_vcn, c.party_cd, h.agent_nm,"+
					   " b.loc_cd_to, l.location_name "+
					   " FROM vs_th_vespro_vessel_details a, "+
					   " vs_t_vessel_number c, "+
					   " po_t_calinv_pcs e, "+
					   " vs_td_berth_actual b, "+
					   " po_mh_agent h, "+
					   " vs_mh_locmaster l "+
					   " WHERE l.berth_flag = 'Y' "+
					   " AND e.calinv_vcn = c.calinv_vcn "+
					   " AND e.imo_number = a.imo_number "+
					   " AND c.vessel_no = b.vessel_no "+
					   " AND c.party_cd = h.party_cd "+
					   " AND b.loc_cd_to = l.location_cd "+
					   " AND e.calinv_amendment_number = '0' "+
					   " AND (c.vessel_no, b.shifting_sl_no) IN ( "+
					   "  SELECT   f.vessel_no, "+
					   " MAX (f.shifting_sl_no) "+
					   " FROM vs_td_berth_actual f "+
					   " GROUP BY f.vessel_no) "+
					   " AND c.zone_id = NVL ('"+zonefiltr+"', 'ZONE/1') "+
					   " AND c.vessel_no NOT IN (SELECT f.vessel_no "+
					   " FROM vs_t_notice_vberth f "+
					   " WHERE f.del_flag = 'N') "+
			"AND upper("+tableAlias+searchfld+") LIKE upper('"+searchVal+"') "+
			" order by c.VESSEL_NO desc";
		}
		//query.setParameter(1, "N");
		
		
		/*@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();*/
		ArrayList<Object> resultList= new ArrayList<Object>();
		String[] params={index,searchfld,searchVal};
        resultList = ModelUtil.getNativeResultsetLookupPagination(em,s,params);
		//ArrayList<VesselInfoViewEBean> resultList = new ArrayList<VesselInfoViewEBean>();
		ArrayList<NoticeToVacateBerthPojo> newList = new ArrayList<NoticeToVacateBerthPojo>();	
		
		
        for(int ctr = 0;ctr < resultList.size();ctr++){
			
        	NoticeToVacateBerthPojo noticeToVacateBerthPojo = new NoticeToVacateBerthPojo();
        	noticeToVacateBerthPojo=(NoticeToVacateBerthPojo)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"vessel_no","vessel_name","calinv_vcn","party_cd","agent","currentLocationCode","currentLocationName"},NoticeToVacateBerthPojo.class.getName());
        	//noticeToVacateBerthPojo=(NoticeToVacateBerthPojo)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"vessel_no","vesselName"},NoticeToVacateBerthPojo.class.getName());
        	newList.add(noticeToVacateBerthPojo);
		}
		/* Adding Ends - Soumita (24-04-2015) */
		return newList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getFinancialYear
	* Date of Creation:		02-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.util.Date
	* Outputs:				java.lang.String
	* Purpose:				To get the Financial Year for a I/P date.
	*
	********************************************************************/
	private String getFinancialYear(Date noticeIssueDt)
	{
		Query query = em
				.createQuery(" SELECT fy "
						+ " FROM VesselFinancialYearEBean fy " 
						+ " WHERE ?1 BETWEEN fy.start_date AND fy.end_date ");			
		query.setParameter(1, noticeIssueDt);
						
		@SuppressWarnings("unchecked")
		ArrayList<VesselFinancialYearEBean> resultList = (ArrayList<VesselFinancialYearEBean>) query
					.getResultList();

		if(resultList.get(0) != null)
			return resultList.get(0).getFin_year_desc();
		else
			return "00-00";
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		String zoneId=ob1[2].toString();
		
		Query query = em
				.createQuery(" SELECT n " 
						+ " FROM NoticeToVacateBerthEBean n "
						+ " WHERE n.created_by = ?1 " 
						+ " AND n.created_on >= ?2 "
						+ " AND NVL(n.zone_id,'ZONE/1') = '"+zoneId+"' " //Priyanka added as per instruction of suvashish da @ 03.04.2013
						+ " ORDER BY n.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}// End of Method.

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		09-JUL-2012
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
		
		String vesselNo = "%" + (String)ob[0].toUpperCase() + "%";			
		String vesselName = "%" + (String)ob[1].toUpperCase() + "%";		
		String calinvVCN = "%" + (String)ob[2].toUpperCase() + "%";		
		String agentName = "%" + (String)ob[3].toUpperCase() + "%";		
		String currentLocation = "%" + (String)ob[4] + "%";
		String noticeIssuedDt_s = "%" + (String)ob[5].toUpperCase() + "%";
		String additionalChargeStartDt_s = "%" + (String)ob[6].toUpperCase() + "%";
		String zoneId=ob[8].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		Query query = em
			.createQuery(" SELECT nvb "
				+ " FROM NoticeToVacateBerthEBean nvb, VesselInfoViewEBean vi, AgentRegistrationEBean a,LocationEBean l "
				+ " WHERE nvb.del_flag = ?8 "
				+ " AND vi.calinv_vcn = nvb.calinv_vcn "
				+ " AND nvb.party_cd = a.party_cd "
				+ " AND nvb.current_location_cd = l.location_cd "
				+ " AND NVL(UPPER(nvb.vessel_no),' ') LIKE ?1 "
				+ " AND NVL(UPPER(vi.vessel_name),' ') LIKE ?2 "
				+ " AND NVL(UPPER(nvb.calinv_vcn),' ') LIKE ?3 "
				+ " AND NVL(UPPER(a.agent_nm),' ') LIKE ?4 "	
				+ " AND NVL(UPPER(l.location_name),' ') LIKE ?5 "	
				+ " AND NVL(TO_CHAR(nvb.notice_issued_dt,'DD-MM-YYYY HH24:MI'),' ') LIKE ?6 "
				+ " AND NVL(TO_CHAR(nvb.add_charg_st_dt,'DD-MM-YYYY HH24:MI'),' ') LIKE ?7 "
				+ " AND nvb.zone_id=NVL('"+zoneId+"','ZONE/1')"); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, vesselName);
		query.setParameter(3, calinvVCN);		
		query.setParameter(4, agentName);		
		query.setParameter(5, currentLocation);
		query.setParameter(6, noticeIssuedDt_s);
		query.setParameter(7, additionalChargeStartDt_s);
		query.setParameter(8, "N");	
		
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;			
	}
}
