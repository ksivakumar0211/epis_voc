package model.vessel.report.VS113_BerthWiseVesselRelatedCharges;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import model.vessel.transaction.vesselEndorsement.VesselEndorsementDetailEBean;



@Stateless
public class BerthWiseVesselRelatedChargesReportSBean implements BerthWiseVesselRelatedChargesReportSBeanLocal,BerthWiseVesselRelatedChargesReportSBeanRemote{

	 /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public BerthWiseVesselRelatedChargesReportSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public Object lookupBerth(Object obj) 
    {
		
		String s="  select distinct endr.LOC_CD_TO berth, mst.LOCATION_NAME from vs_mh_locmaster mst, vs_td_bill_endr endr "+
                 "  where mst.MAN_LOC_CD = endr.LOC_CD_TO order by berth ";
   		Query query = em.createNativeQuery(s);
   		
   		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		ArrayList<Object> newList=new ArrayList<Object>();
   		VesselEndorsementDetailEBean report = new VesselEndorsementDetailEBean();
   		report.setLoc_cd_to("All");
   		report.setLocName("All");
		newList. add(report);
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselEndorsementDetailEBean rep = new VesselEndorsementDetailEBean();
			
			rep.setLoc_cd_to(result[0].toString());
			rep.setLocName(result[1].toString());
			
			newList.add(rep);
		}
		
		return newList;
	
	}
}
