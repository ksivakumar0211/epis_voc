package model.vessel.report.berthPlanReport;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


/**
 * Session Bean implementation class BerthPlanReportSBean
 */
@Stateless
public class BerthPlanReportSBean implements BerthPlanReportSBeanRemote, BerthPlanReportSBeanLocal {

    /**
     * Default constructor. 
     */
    public BerthPlanReportSBean() {
        // TODO Auto-generated constructor stub
    }
   
    @PersistenceContext
	EntityManager em;
    
	@Override
	public Object lookupAmendmentNo(Object obj) {
		
		Query query = em.createQuery(" SELECT b FROM BerthProgrammeHdrEBean b WHERE TO_CHAR(b.meeting_date,'dd-MM-yyyy') LIKE ?1 " +
									 " ORDER BY b.meeting_amd_no DESC ");
		query.setParameter(1, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
	@Override
	public Object maxAmendmentNo(Object obj) {
		
		Query query = em.createQuery(" SELECT MAX(b.meeting_amd_no) FROM BerthProgrammeHdrEBean b WHERE TO_CHAR(b.meeting_date,'dd-MM-yyyy') LIKE ?1 ");
		query.setParameter(1, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		String maxAmendmentNo="";
		
		if(resultList.get(0)!=null)
		{
			maxAmendmentNo=resultList.get(0).toString();
		}
		
		return maxAmendmentNo;
	}

}
