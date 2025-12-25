package model.containerOperations.transaction.cfsGeneration;

import java.sql.Date;
import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import model.util.ModelUtil;

import controller.util.ControllerUtil;
/**
 * Session Bean implementation class CFSGenerationSBean
 */
@Stateless
public class CFSGenerationSBean implements CFSGenerationSBeanRemote, CFSGenerationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	
    /**
     * Default constructor. 
     */
    public CFSGenerationSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		try {
			AssessedDemandNoteEBean asses=(AssessedDemandNoteEBean) obj;
			System.out.println("ZONE ID-------------->>"+asses.getZone_id());
			String pkQuery="SELECT PO_PROCESS_PKG.GN_TRAN_PRIMARY_KEY_GEN_FN('PYT','CT_T_ASSESS_DEMAND_NOTE','CFS_NO',4,SYSDATE,'"+asses.getZone_id()+"') FROM DUAL";
			Query q=em.createNativeQuery(pkQuery);
			String pk=q.getResultList().get(0).toString();
			em.flush();
			asses.setCfs_no(pk);
			asses.setCfs_date(new java.util.Date());
			
			em.persist(asses);
			em.flush();
			System.out.println("Persist and flush succeeded");
			return new String[] {"success", pk,asses.getDemand_note_id()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
		
	}

	@Override
	public Object edit(Object obj) {
		try {
			AssessedDemandNoteEBean asses=(AssessedDemandNoteEBean) obj;
			em.merge(asses);
			em.flush();
			return new String[] {"success", asses.getCfs_no()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		String showPageQuery="SELECT c FROM AssessedDemandNoteEBean c";
		Query query = em.createQuery(showPageQuery);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		try {
			String pk=obj.toString();
			AssessedDemandNoteEBean assess=(AssessedDemandNoteEBean) em.find(AssessedDemandNoteEBean.class, pk);
			return assess;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new AssessedDemandNoteEBean();
		}
	}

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

	@Override
	public Object lookUpDemandNote(Object ob) {
		String[] params=(String[]) ob.toString().split(",");
		
		String s=" SELECT c " +
				 " FROM CFSGenerationContainerDemandNoteViewEBean c " +
				 " WHERE c.demand_note_type=?1 " +
				 " AND NVL(DECODE(SUBSTR(c.demand_note_id,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?2 " +
				 " ORDER BY c.demand_note_gen_date desc";
		Query query = em.createQuery(s);
		query.setParameter(1, params[0]);
		query.setParameter(2, params[1]);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;
	}
	
	

	// Added by Soumita on 20.06.2013 as instructed by Subharata Da
	@Override
	public String getPenaltyPercent() {
				
		//String s=" select PVAL from TC_GN_M_SYSTEMPARAMS where PKEY='ro.penalty.percentage' " ; // customise with New Gen Penalty Fn.
		String s=" select EPISVOC.GN_PENALTY_PERCENTAGE_FN(sysdate) from DUAL " ;
				 
		Query query = em.createNativeQuery(s);
		
		String holder = query.getSingleResult().toString();
		return holder;
	}
	
	@Override
	public Object filteredShow(Object ob) {
		
		
//		String[] params=(String[]) ob;
//		
//		Query query = null;
//		String q="SELECT a " +
//				"FROM AssessedDemandNoteEBean a " +
//				"LEFT JOIN a.agent ag " +
//				"LEFT JOIN a.sical si " +
//				"WHERE NVL(UPPER(a.cfs_no),' ') LIKE ?1 " +
//				"AND NVL(UPPER(a.demand_note_id),' ') LIKE ?2 " +
//				"AND NVL(UPPER(TO_CHAR(a.demand_note_gen_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?3 " +
//				"AND NVL(UPPER(TO_CHAR(a.payment_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?4 " +
//				"AND NVL(UPPER(TO_CHAR(a.payable_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
//				"AND NVL(UPPER(ag.party_cd),' ') LIKE ?6 " +
//				"AND NVL(UPPER(si.sical_line_code),' ') LIKE ?7 " +
//				"AND NVL(UPPER(a.penalty_days),' ') LIKE ?8 " +
//				"AND NVL(UPPER(a.penalty_amt),' ') LIKE ?9 " +
//				"AND NVL(UPPER(a.grand_total_amt),' ') LIKE ?10 " +
//				"ORDER BY a.cfs_no DESC";
//		
//		query=em.createQuery(q);
//		
//		query.setParameter(1, params[0]);		
//		query.setParameter(2, params[1]);		
//		query.setParameter(3, params[2]);		
//		query.setParameter(4, params[3]);		
//		query.setParameter(5, params[4]);		
//		query.setParameter(6, params[5]);		
//		query.setParameter(7, params[6]);		
//		query.setParameter(8, params[7]);		
//		query.setParameter(9, params[8]);		
//		query.setParameter(10, params[9]);		
//				
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//		return resultList;
		
		String[] params=(String[]) ob;
		Query query = null;
		String q="SELECT a " +
				 "FROM AssessedDemandNoteEBean a " +
				 "LEFT JOIN a.agent ag " +
				 "WHERE NVL(UPPER(a.cfs_no),' ') LIKE ?1 " +
				 "AND NVL(UPPER(a.demand_note_id),' ') LIKE ?2 " +// Added by Soumita on 20.06.2013 as instructed by Subharata Da
				 "AND NVL(UPPER(ag.agent_nm),' ') LIKE ?3 " +
				 "AND NVL(UPPER(TO_CHAR(a.demand_note_gen_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?4 " +
				 "AND NVL(UPPER(TO_CHAR(a.payable_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
				 "AND NVL(DECODE(SUBSTR(a.cfs_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?6 " +
				 "ORDER BY a.cfs_no DESC";
		
		
		query=em.createQuery(q);
		query.setParameter(1, params[0]);
		query.setParameter(2, params[1]);		
		query.setParameter(3, params[2]);		
		query.setParameter(4, params[3]);		
		query.setParameter(5, params[4]);	
		query.setParameter(6, params[6]);	

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;

		

	}

	@Override
	public Object getPenaltyAmount(Object ob) {
		
		Object[] param=(Object[]) ob;
		
		String totalAmount= param[2].toString();
		java.util.Date serviceDate=(java.util.Date) param[0];//new java.sql.Date(((Date) param[0]).getTime());
		java.util.Date cfsDate=(java.util.Date) param[1];//new java.sql.Date(((Date) param[1]).getTime());
		
		String sql="SELECT RO_ASSESS_PENALTY_CHG_FN(?1,?2,?3) FROM DUAL";
		Query query=em.createNativeQuery(sql);
		query.setParameter(1, totalAmount);
		query.setParameter(2, serviceDate);
		query.setParameter(3, cfsDate);
		
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String output="";
		
		if(!result.isEmpty())
			output=result.get(0).toString();
		
		return output;
	}

	@Override
	public String lookUpAutoDemandNote(String[] params) {
		String s=" SELECT c.demand_note_id,TO_CHAR(c.demand_note_gen_date,'dd-MM-yyyy'),agent.agent_nm," +
				 " sical.sical_line_name," +
				 " c.party_cd,c.sical_line_code,c.total_rent_charge,c.service_tax,c.edu_cess," +
				 " c.higher_edu_cess,c.less_tds,c.grand_total_amt " +
				 " FROM CFSGenerationContainerDemandNoteViewEBean c " +
				 " LEFT JOIN c.sical sical " +
				 " LEFT JOIN c.agent agent " +
				 " WHERE c.demand_note_type=:type " +
				 " AND NVL(DECODE(SUBSTR(c.demand_note_id,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId " +
				 " AND UPPER(c.demand_note_id) LIKE UPPER(:note) " +
				 " ORDER BY c.demand_note_gen_date desc";
		
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
}
