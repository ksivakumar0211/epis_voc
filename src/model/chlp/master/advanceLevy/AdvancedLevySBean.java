package model.chlp.master.advanceLevy;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class AdvancedLevySBean
 */
@Stateless
public class AdvancedLevySBean implements AdvancedLevySBeanRemote, AdvancedLevySBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public AdvancedLevySBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		
		AdvanceLevyEBean header=(AdvanceLevyEBean) obj;
		try {
			String rateCd = ModelUtil.getMaxValPK("CHLP_M_ADV_LEVY_CHG","RATE_CD","RT/",9);
			
			header.setRate_cd(rateCd);
			header.setDel_flag("N");
			if(header.getOp_flag().equals("Y"))
			{
				header.setActivity_zone_flag("SP"+rateCd.substring(2));
				header.setRate_amt_shr(header.getRate_amt_stv());				
				header.setPension_amt_shr(header.getPension_amt_stv());
				header.setRate_amt_stv("");
				header.setPension_amt_stv("");
//				header.setTime_rate_shr(header.getTime_rate_shr_special());
			}
			
			em.persist(header);
			em.flush();
			return new String[] { "success",header.getRate_cd()};
		} 
		catch (Exception e) {
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
				eMsg=e.getMessage();
			return new String[] { "err", eMsg };
		}
	}

	@Override
	public Object edit(Object obj) {
		
		AdvanceLevyEBean header=(AdvanceLevyEBean) obj;
		try {
			
			if(header.getOp_flag().equals("Y"))
			{
				header.setRate_amt_shr(header.getRate_amt_stv());				
				header.setPension_amt_shr(header.getPension_amt_stv());
				header.setRate_amt_stv("");
				header.setPension_amt_stv("");
			}
			em.merge(header);
			em.flush();
			return new String[] { "success",header.getRate_cd()};
		} 
		catch (Exception e) {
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
		
		Query query = em.createQuery("SELECT a FROM AdvanceLevyEBean a ORDER By a.created_on DESC");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		
		AdvanceLevyEBean header = new AdvanceLevyEBean();
		header = em.find(AdvanceLevyEBean.class,(String) obj);
		if(header.getOp_flag().equals("Y"))
		{
			header.setRate_amt_stv(header.getRate_amt_shr());				
			header.setPension_amt_stv(header.getPension_amt_shr());
		}
		return header;
	}

	@Override
	public Object lookUpCargo(Object ob) {
		
		String s="SELECT r FROM CargoEBean r where r.del_flag <> 'Y' ORDER BY r.cargo_cd_desc";
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpUom(Object ob) {
		String paramQuery="SELECT VALUE FROM SYSTEM_PARAMETERS A WHERE A.DESCRIPTION='METRIC TON'";
		Query qu = em.createNativeQuery(paramQuery);
		@SuppressWarnings("unchecked")
		ArrayList<Object> paramList= (ArrayList<Object>) qu.getResultList();
		String params=paramList.get(0).toString();
		
		String s="SELECT u FROM UOMEBean u WHERE instr(?1,u.uom_cd) != 0";
		Query query = em.createQuery(s);
		query.setParameter(1, params);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object showForAdd(Object obj) {
		
		Object[] ob = (Object[]) obj;
		String user = (String) ob[0];
		Date userLastLogindate = (Date) ob[1];
		
		Query query = em.createQuery("SELECT a FROM AdvanceLevyEBean a WHERE a.created_by=?1 and a.created_on >=?2 " +
									 "ORDER BY a.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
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
	public Object lookupCargoOperationType(Object ob) {
		String cargoCd=ob.toString();
		Query query = em.createQuery(" SELECT opr FROM CHLPCargoOperationEBean opr WHERE opr.cargo_cd=?1 ORDER BY  opr.operation_desc asc");
		query.setParameter(1, cargoCd);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}
}
