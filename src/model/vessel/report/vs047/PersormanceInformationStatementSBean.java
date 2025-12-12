package model.vessel.report.vs047;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;

/**
 * Session Bean implementation class PersormanceInformationStatementSBean
 */
@Stateless
public class PersormanceInformationStatementSBean implements PersormanceInformationStatementSBeanRemote, PersormanceInformationStatementSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public PersormanceInformationStatementSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /** Lookup method has been modified by Prosenjit, on 21.05.2013, as instructed by Arnab da **/
	@Override
	public Object lookupVesselNo(Object obj) {
		
		//String param[] = obj.toString().split(",");
		
		//String s="SELECT c FROM ContainerVesselInfoEBean c ORDER BY c.vessel_no";
		/** above query has been modified on 21.05.2013 **/
		
		String s="select vw.vessel_no, (vw.mt_mv||' '||vw.vessel_name) as vessel_name "+
					"from VesselInfoViewEBean vw "+
					//"where vw.sailed_dt between to_date('"+param[0]+"','dd-mm-rrrr') and to_date('"+param[1]+"','dd-mm-rrrr') "+
					"where nvl(vw.zone_id,'ZONE/1') = 'ZONE/1' " +
					"order by vessel_no desc "		//order by added on 21.06.2013. 
					/*+
					" union " +
					" select 'All' vessel_no, 'All' vessel_name from VesselInfoViewEBean " +
					" where 1=2 "*/ ;
   		Query query = em.createQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		ArrayList<Object> newList=new ArrayList<Object>();
   		
   		VesselInfoViewEBean vslInfoViewEBean = new VesselInfoViewEBean();
   		
   		vslInfoViewEBean.setVessel_no("All");
   		vslInfoViewEBean.setVessel_name("All");
   		
   		newList.add(vslInfoViewEBean);
   		
   		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselInfoViewEBean vwEBean = new VesselInfoViewEBean();
			
			if(result[1]!=null)
				vwEBean.setVessel_no(result[0].toString());			//Pk field 
			if(result[1]!=null)
				vwEBean.setVessel_name(result[1].toString());
			
			newList.add(vwEBean);
		}
		
		return newList;
		
	}

}
