/*********************************************************************
*
* File Name:				BowTypeSBean.java
* Date of Creation:		    24-APR-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.vessel.transaction.preArrivalNotification;


import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;





/**
 * Session Bean implementation class BowTypeSBean
 */
@Stateless

public class PreArrivalNotificationSBean implements PreArrivalNotificationSBeanRemote, PreArrivalNotificationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    
    public PreArrivalNotificationSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		PreArrivalNotificationEBean preArrivalNotiEBean = (PreArrivalNotificationEBean) obj;
				
		try {
			preArrivalNotiEBean.setCalinv_amendment_number("0");
			em.persist(preArrivalNotiEBean);
			em.flush();
			return new String[] { "success",preArrivalNotiEBean.getVessel_no()};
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
	* Method Name:			edit
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		PreArrivalNotificationEBean preArrivalNotiEBean = (PreArrivalNotificationEBean) obj;
		
		try {
			String amendmentNo=preArrivalNotiEBean.getCalinv_amendment_number();
			String amendmentNoForEdit = Integer.toString(Integer.parseInt(amendmentNo)+1);
			preArrivalNotiEBean.setCalinv_amendment_number(amendmentNoForEdit);
			em.merge(preArrivalNotiEBean);
			em.flush();
			return new String[] { "success",preArrivalNotiEBean.getVessel_no()};
		}catch (Exception e) {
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
	* Method Name:			delete
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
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
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		return null;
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
	
		String vesselNo = (String)ob[0];
		String preArrivalNotiFlagDesc = (String)ob[1];	
		String preArrivalNotfDate_s = (String)ob[2];
		String insuranceDocRcvFlagDesc = (String)ob[3];
		String insuranceDocReceiveDate_s = (String)ob[4];
		
		String zoneId=ob[5].toString(); // Priyanka added as per instruction of suvashish da @ 03.04.2013 //
		
		Query query = null;
		
		String 	q = (" SELECT p "+ 
					" FROM PreArrivalNotificationEBean p "+ 
					" WHERE UPPER(NVL(p.vessel_no,' ')) LIKE ?1 "+ 
					" AND UPPER(NVL(DECODE(p.pre_arrival_notf_flag,'Y','Yes','N','No'),' ')) LIKE ?2 "+ 
					" AND UPPER(NVL(TO_CHAR(p.pre_arrival_notf_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?3 "+ 
					" AND UPPER(NVL(DECODE(p.insurance_doc_receive_flag,'Y','Yes','N','No'),' ')) LIKE ?4 "+ 
					" AND UPPER(NVL(TO_CHAR(p.insurance_doc_receive_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "+
					" AND NVL(p.zone_id,'ZONE/1') = '"+zoneId+"' "+  // Priyanka added as per instruction of suvashish da @ 03.04.2013 //
					" ORDER BY p.vessel_no desc "); 
			
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, preArrivalNotiFlagDesc);
			query.setParameter(3, preArrivalNotfDate_s);
			query.setParameter(4, insuranceDocRcvFlagDesc);
			query.setParameter(5, insuranceDocReceiveDate_s);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
}
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		20-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		PreArrivalNotificationEBean preArrivalNotiEBean = new PreArrivalNotificationEBean();
		preArrivalNotiEBean = em.find(PreArrivalNotificationEBean.class,(String) obj);
					
		return preArrivalNotiEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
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

		Query query = em
				.createQuery(" SELECT p FROM PreArrivalNotificationEBean p "
						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
						+ " ORDER BY p.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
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
	
	/*********************************************************************
	*
	* Method Name:			getValue
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the certain field
	*
	********************************************************************/	
	
	
	@Override
	public Object getValue(Object obj) {
		
		Object[] ob =(Object[])obj;
		
		String clssfdtl="";
		String pidtl="";
		
		if(ob[0]!=null) //Priyanka added for resolving bug @ 03.04.2013
		{
			String clssf_cd= ob[0].toString();
			Query query = em.createQuery(" SELECT v.classf_detail FROM VesselClassificationEBean v WHERE v.classf_cd=?1 ");
			query.setParameter(1, clssf_cd);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			if(holder==null || holder.get(0)==null ||  holder.get(0).toString().trim().equals("") )
			{
				clssfdtl="";
			}
			else
				clssfdtl=holder.get(0).toString();
		}
		if(ob[1]!=null) //Priyanka added for resolving bug @ 03.04.2013
		{
			String picd =ob[1].toString();
			Query query1 = em.createQuery(" SELECT v.pi_detail FROM VesselPiDocEBean v WHERE v.pi_cd=?1  ");
			query1.setParameter(1, picd);
			ArrayList<Object> holder1= (ArrayList<Object>) query1.getResultList();
			
			if(holder1==null || holder1.get(0)==null ||  holder1.get(0).toString().trim().equals("") )
			{
				pidtl="";
			}
			else
				pidtl =holder1.get(0).toString();
		}
		
		return new String[]{clssfdtl,pidtl};
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupVslNo(Object obj) {
		Object[] param=(Object[]) obj; // Priyanka added as per instruction of suvashish da @ 03.04.2013 //
		Query query = em.createQuery(" SELECT vslNo FROM VesselInfoViewEBean vslNo WHERE vessel_no " +
									 " not in "+
									 " ( "+
									 " SELECT c.vessel_no from "+
									 " PreArrivalNotificationEBean c "+
									 " ) "+
									 " AND NVL(vslNo.zone_id,'ZONE/1') = '"+param[1]+"' " + //Priyanka added as per instruction of suvashish da @ 03.04.2013//
									 " ORDER BY vslNo.vessel_no desc");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupVslClassification
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupVslClassification(Object obj) {
		
		Query query = em.createQuery(" SELECT v.classf_detail,v.classf_cd FROM VesselClassificationEBean v WHERE v.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//		ArrayList<PreArrivalNotificationEBean> newList= (ArrayList<PreArrivalNotificationEBean>) query.getResultList();query.getResultList(); //Priyanka commented for resolving bug as per instruction of suvashish da @ 03.04.2013
		ArrayList<PreArrivalNotificationEBean> newList= new ArrayList<PreArrivalNotificationEBean>(); //Priyanka added for resolving bug as per instruction of suvashish da @ 03.04.2013
		
		for(int i=0;i<holder.size();i++)
		{
			Object[] result=(Object[]) holder.get(i);
			
			PreArrivalNotificationEBean bean =new PreArrivalNotificationEBean();
			if(result[0]==null)
				bean.setClassf_detail("");
			else
			bean.setClassf_detail(result[0].toString());
			
			if(result[1]==null)
				bean.setClassf_cd("");
			else
			bean.setClassf_cd(result[1].toString());
			
			
			newList.add(bean);
		}
		return newList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPIDoc
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupPIDoc(Object obj) {
		
		Query query = em.createQuery(" SELECT v.pi_detail,v.pi_cd FROM VesselPiDocEBean v WHERE v.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//        ArrayList<PreArrivalNotificationEBean> newList= (ArrayList<PreArrivalNotificationEBean>) query.getResultList(); //Priyanka commented for resolving bug as per instruction of suvashish da @ 03.04.2013
		ArrayList<PreArrivalNotificationEBean> newList= new ArrayList<PreArrivalNotificationEBean>(); //Priyanka added for resolving bug as per instruction of suvashish da @ 03.04.2013
		
		for(int i=0;i<holder.size();i++)
		{
			Object[] result=(Object[]) holder.get(i);
			
			PreArrivalNotificationEBean bean =new PreArrivalNotificationEBean();
			if(result[0]==null)
				bean.setPi_detail("");
			else
			   bean.setPi_detail(result[0].toString());
			
			if(result[1]==null)
				bean.setPi_cd("");
			else
			bean.setPi_cd(result[1].toString());
			
			
			newList.add(bean);
		}
		return newList;
	}



}
