package model.chlp.transaction.incentive;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class IncentiveSBean
 */
@Stateless
public class IncentiveSBean implements IncentiveSBeanRemote, IncentiveSBeanLocal {

	/**
     * Default constructor. 
     */
	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public IncentiveSBean() {
        // TODO Auto-generated constructor stub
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
		String s="SELECT i FROM IncentiveEBean i ORDER BY i.created_on DESC";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		Object[] pk=(Object[]) obj;
		Date incentiveDate=ModelUtil.stringToDateYYYY(pk[2].toString());
		IncentiveEBean incentive=
				(IncentiveEBean) em.find(IncentiveEBean.class, 
						new IncentivePK(pk[0].toString(),pk[1].toString(),incentiveDate,pk[3].toString(),pk[4].toString()));
		
		return incentive;
	}

	@Override
	public Object filteredShow(Object ob) {
		
		String[] obj = (String[])ob;
		
		String incentiveDate="%" + obj[0].toUpperCase() +"%";
		String shift="%" + obj[1].toUpperCase() +"%";
		String employeeName="%" + obj[2].toUpperCase() +"%";
		String cargoName="%" + obj[3].toUpperCase() +"%";
		String vcn="%" + obj[4].toUpperCase() +"%";
		String amount="%" + obj[5].toUpperCase() +"%";
		String dustAllow="%" + obj[6].toUpperCase() +"%";
		String craneAllow="%" + obj[7].toUpperCase() +"%";
		String stAgent="%" + obj[8].toUpperCase() +"%";
		
		String s=" SELECT i " +
				 " FROM IncentiveEBean i,CHLPShiftEBean s,CHLPEmployeeEBean e,CargoEBean c,AgentRegistrationEBean a " +
				 " WHERE i.shift=s.shift_id " +
				 " AND i.emp_no=e.employee_roll " +
				 " AND i.cargo=c.cargo_cd " +
				 " AND i.stevedor_agent=a.party_cd " +
				 " AND UPPER(NVL(TO_CHAR(i.incentive_dt,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?1 " +
				 " AND UPPER(s.shift_name) LIKE ?2 " +
				 " AND UPPER(e.employee_name) LIKE ?3 " +
				 " AND UPPER(c.cargo_cd_desc) LIKE ?4 " +
				 " AND UPPER(i.vcn) LIKE ?5 " +
				 " AND UPPER(i.incentive_amt) LIKE ?6 " +
				 " AND UPPER(i.dust_allow) LIKE ?7 " +
				 " AND UPPER(i.crane_allow) LIKE ?8 " +
				 " AND UPPER(a.agent_nm) LIKE ?9 " +
				 " ORDER BY i.created_on DESC";
		
		
		Query query = em.createQuery(s);
		query.setParameter(1, incentiveDate);
		query.setParameter(2, shift);
		query.setParameter(3, employeeName);
		query.setParameter(4, cargoName);
		query.setParameter(5, vcn);
		query.setParameter(6, amount);
		query.setParameter(7, dustAllow);
		query.setParameter(8, craneAllow);
		query.setParameter(9, stAgent);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

}
