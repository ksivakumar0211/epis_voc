package model.vessel.transaction.vesselArrival;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class VesselArrivalSBean
 */
@Stateless
public class VesselArrivalSBean implements VesselArrivalSBeanRemote, VesselArrivalSBeanLocal {

	@PersistenceContext
	EntityManager em;
	/**
     * Default constructor. 
     */
    public VesselArrivalSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
 	*
 	* Method Name:			add
 	* Date of Creation:		22-JUNE-2012
 	* Author Name:			Data Core India Pvt. Ltd.
 	* Inputs Params:		Object
 	* Outputs:				Object
 	* Purpose:				To add a record in DataBase.
 	*
 	********************************************************************/

	@Override
	public Object add(Object obj) {
		
		VesselArrivalEBean arrival = (VesselArrivalEBean) obj;
		try 
		{
			arrival.setCalinv_amendment_number("0");
			em.persist(arrival);
			em.flush();
			return new String[] { "success",arrival.getVessel_no()};
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
				if (eMsg != null && eMsg.contains("ORA-00001"))
				{
					 eMsg="Duplicate Primary Key";	
				}
				else
				{
					int se = eMsg.indexOf(":");
		            int ee = eMsg.indexOf("\n");
		            eMsg = eMsg.substring(se,ee);
				}
				
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object edit(Object obj) {
		VesselArrivalEBean arrival = (VesselArrivalEBean) obj;
		try 
		{
			em.merge(arrival);
			em.flush();
			return new String[] { "success",arrival.getVessel_no()};
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
				if (eMsg != null && eMsg.contains("ORA-00001"))
				{
					 eMsg="Duplicate Primary Key";	
				}
				else
				{
					int se = eMsg.indexOf(":");
		            int ee = eMsg.indexOf("\n");
		            eMsg = eMsg.substring(se,ee);
				}
				
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object delete(Object obj) {
		try {
			String pk=obj.toString();
			VesselArrivalEBean arrival=(VesselArrivalEBean) em.find(VesselArrivalEBean.class, pk);
			em.remove(arrival);
			return new String[] {"success", pk};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
//		String q=" SELECT v FROM VesselArrivalEBean v ORDER BY v.created_on DESC"; //Priyanka Commented
		
		String q=" SELECT v FROM VesselArrivalEBean v ORDER BY ORDER BY v.calinv_vcn DESC "; //Priyanka Added
		
		Query query = em.createQuery(q);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		VesselArrivalEBean arrival = new VesselArrivalEBean();
		arrival = em.find(VesselArrivalEBean.class,(String) obj);
					
		return arrival;
	}

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records added after last login
	*
	********************************************************************/

	@Override
	public Object showForAdd(Object obj) 
	{
		
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		// Priyanka Commented
//		String q="SELECT v FROM VesselArrivalEBean v " +
//				 "WHERE v.created_by=?1 and v.created_on >=?2 " +
//				 "ORDER BY v.created_on DESC";
		
		//Priyanka Added	
		
		String q="SELECT v FROM VesselArrivalEBean v " +
				 "WHERE v.created_by=?1 and v.created_on >=?2 " +
				 "ORDER BY v.calinv_vcn DESC ";
	
		Query query = em.createQuery(q);
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			lookUpVesselNumber
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpVesselNumber(Object ob) {
/////////////// priyanka commented ///////////////
//		String s="SELECT v FROM VesselInfoViewEBean v";//this.getQuery("4", "EQL");
/////////////// priyanka commented ///////////////
/////////////// priyanka strats:query change:vessel no which is already arrived will not come next time in lov ///////////////
		Object[] param=(Object[]) ob;
		
		String s=" SELECT v FROM VesselInfoViewEBean v" +
				" WHERE v.vessel_no not in (select vsl.vessel_no FROM VesselArrivalEBean vsl) " +
				" and v.vessel_no not in (select iw.vessel_no FROM IwPilotageCertifEBean iw where iw.direct_berth_flag = 'Y') "+
				" AND NVL(v.zone_id,'ZONE/1') = '"+param[1]+"' "+
				" ORDER BY v.vessel_no DESC ";
/////////////// priyanka ends:query change:vessel no which is already arrived will not come next time in lov ///////////////	
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookUpParty
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate lookup data
	*
	********************************************************************/

	@Override
	public Object lookUpParty(Object ob) {
		String s="SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N'";//this.getQuery("4", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object filteredShow(Object ob) {
		// TODO Auto-generated method stub
		String[] param = (String[])ob;
		
		String vesselNo="%"+param[0]+"%";
		String vessel_name="%"+param[1]+"%";
		String ancDate="%"+param[2]+"%";
		String lattitude="%"+param[3]+"%";
		String longitude="%"+param[4]+"%";
		String bearingFromLightHouse="%"+param[5]+"%";
		String vesselSpeed="%"+param[6]+"%";
		String zoneId=param[7].toString(); //Priyanka added as per instruction of suvashish da @ 03.04.2013//
		String q="SELECT v.vessel_no,vw.vessel_name,v.anchorage_dt,v.lattitude,v.longitude,v.bearing_from_lthouse,v.vessel_speed " +
				"FROM VesselArrivalEBean v,VesselInfoViewEBean vw " +
				"WHERE v.vessel_no=vw.vessel_no " +
				"AND NVL(UPPER(v.vessel_no),' ') LIKE ?1 " +
				"AND NVL(UPPER(vw.vessel_name),' ') LIKE ?2 " +
				"AND NVL(UPPER(TO_CHAR(v.anchorage_dt,'dd-MM-yyyy HH24:mi')),' ') LIKE ?3 " +
				"AND NVL(UPPER(v.lattitude),' ') LIKE ?4 " +
				"AND NVL(UPPER(v.longitude),' ') LIKE ?5 " +
				"AND NVL(UPPER(v.bearing_from_lthouse),' ') LIKE ?6 " +
				"AND NVL(UPPER(v.vessel_speed),' ') LIKE ?7 " +
				" AND NVL(v.zone_id,'ZONE/1') = '"+zoneId+"' "+ //Priyanka added as per instruction of suvashish da @ 03.04.2013//
				"ORDER BY v.created_on DESC";
		
		Query query = em.createQuery(q);
		
		query.setParameter("1", vesselNo);
		query.setParameter("2", vessel_name);
		query.setParameter("3", ancDate);
		query.setParameter("4", lattitude);
		query.setParameter("5", longitude);
		query.setParameter("6", bearingFromLightHouse);
		query.setParameter("7", vesselSpeed);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<VesselArrivalEBean> newList = new ArrayList<VesselArrivalEBean>();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			VesselArrivalEBean bean = new VesselArrivalEBean();
			Object result[]=(Object[]) resultList.get(i);
			if(result[0]==null)
				bean.setVessel_no("");
			else
			bean.setVessel_no(result[0].toString());
			
			if(result[1]==null)
				bean.setVessel_name("");
			else
			bean.setVessel_name(result[1].toString());
			
			if(result[2]==null)
				bean.setAnchorage_dt_s("");
			else
			bean.setAnchorage_dt_s(ModelUtil.dateTimeYYYYToString((Date)result[2]));
			
			if(result[3]==null)
				bean.setLattitude("");
			else
			bean.setLattitude(result[3].toString());
			
			if(result[4]==null)
				bean.setLongitude("");
			else
			bean.setLongitude(result[4].toString());
			
			if(result[5]==null)
				bean.setBearing_from_lthouse("");
			else
			bean.setBearing_from_lthouse(result[5].toString());
			
			if(result[6]==null)
				bean.setVessel_speed("");
			else
			bean.setVessel_speed(result[6].toString());
			
			
		    newList.add(bean);
		}
		
		return newList;
	}
	
///// Endorsed vessel no should be readonly : Priyanka starts : as per instruction of Suvashis da @ 19.04.2013 /////
	
	/*********************************************************************
	*
	* Method Name:			readOnlyDtl
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate Cargo Detail according to VCN
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object readOnlyDtl(Object ob)
	{
		String q= " select count(a) "+
				  " from "+
				  " VesselEndorsementEBean e,VesselArrivalEBean a "+
				  " where e.vessel_no=a.vessel_no " +
				  " and a.vessel_no=?1 ";
		
		Query query = em.createQuery(q);
		query.setParameter(1, ob);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		if(resultList.get(0)!=null)
		{
			int count=Integer.parseInt(resultList.get(0).toString());
			return count;
		}
		else
			return 0;
	}	
	
///// Endorsed vessel no should be readonly : Priyanka ends : as per instruction of Suvashis da @ 19.04.2013 /////
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Oracle error
	*
	********************************************************************/
	
	private String getErrorOracle(Throwable e){
        final String ORACLE = "ORA";
       
        if (e.getCause() != null && e.getCause().toString().contains(ORACLE)){
                return e.getCause().toString();
        } else if(e.getCause() != null){
                return getErrorOracle(e.getCause());
        } else {
                return null;
        }
    }


}
