package model.railwayOperation.master.sidingCharge;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.containerLoad.ContainerLoadEBean;
import model.portOperation.transaction.igm.IGMCargoDetailEBean;
import model.portOperation.transaction.igm.IGMContainerDetailEBean;
import model.portOperation.transaction.igm.IGMHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class RailwaySidingSBean
 */
@Stateless
public class SidingChargeSBean implements SidingChargeSBeanRemote, SidingChargeSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public SidingChargeSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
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
		
		String rate_cd = "%" + (String)ob[0].toUpperCase() + "%";
		String cargo_cd ="%" + (String)ob[1].toUpperCase() + "%";		
		String rate_amt = "%" + (String)ob[2].toUpperCase() + "%";
		String eff_from_dt_s = "%" + (String)ob[2].toUpperCase() + "%";
		String eff_to_dt_s = "%" + (String)ob[2].toUpperCase() + "%";
		String user = "%" + (String)ob[3].toUpperCase() + "%";
		
		Query query = em
				.createQuery("SELECT b FROM SidingChargeEBean b"
						+" WHERE UPPER(NVL(b.rate_cd,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.cargo_cd,' ')) LIKE ?2"
						+" AND UPPER(NVL(b.rate_amt,'-99999')) LIKE ?3"
						+" AND UPPER(NVL(TO_CHAR(b.eff_from_dt, 'DD-MM-YYYY'),' ')) LIKE ?4"
						+" AND UPPER(NVL(TO_CHAR(b.eff_to_dt, 'DD-MM-YYYY'),' ')) LIKE ?5"
					//	+" AND b.created_by LIKE ?6"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, rate_cd);
		query.setParameter(2, cargo_cd);
		query.setParameter(3, rate_amt);
		query.setParameter(4, eff_from_dt_s);
		query.setParameter(5, eff_to_dt_s);
	//	query.setParameter(6, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	
	
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-APR-2012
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
				.createQuery(" SELECT c FROM SidingChargeEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	

	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		try
		{
			String rate_cd = ModelUtil.getMaxValPK("RO_M_SIDING_CHARGE","RATE_CD","R/",10);
			
			SidingChargeEBean header=(SidingChargeEBean) obj;
			if(header.getCargo_cont_flag() == null || header.getCargo_cont_flag().length() == 0)
			{
				header.setCargo_cont_flag("C");
			}
			header.setRate_cd(rate_cd);
			em.persist(header);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
		}
		
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		SidingChargeEBean sidingChargeEBean = new SidingChargeEBean();
		sidingChargeEBean = em.find(SidingChargeEBean.class,(String) obj);
					
		return sidingChargeEBean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		SidingChargeEBean sidingChargeEBean = (SidingChargeEBean) obj;
		
		try {
			em.merge(sidingChargeEBean);
			em.flush();
			return new String[] { "success",sidingChargeEBean.getRate_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}
	
	@Override
	public Object lookUpCargoType(Object ob) {
		Query query = em.createQuery("SELECT u FROM POScargoTypeEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpCargo(Object ob) {
		Query query = em.createQuery("SELECT u FROM CargoEBean u WHERE u.del_flag!='Y' ORDER BY u.cmb_srl_no DESC");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpUOM(Object ob) {
		Query query = em.createQuery("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
}
