package model.vessel.master.port;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class PortSBean
 */
@Stateless
public class PortSBean implements PortSBeanRemote, PortSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public PortSBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object add(Object obj) {
		
		PortEBean portEBean=(PortEBean)obj;
		
		try {
			String portCode = ModelUtil.getMaxValPK("VS_M_PORT","PORT_CD","PORT/",10);
			portEBean.setPort_cd(portCode);
			portEBean.setDel_flag("N");
			portEBean.setFlag_two("F");
			
			
			em.persist(portEBean);
			em.flush();
			return new String[] { "success",portEBean.getPort_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	@Override
	public Object edit(Object obj) {
		PortEBean portEBean=(PortEBean)obj;
		
		try {
			em.merge(portEBean);
			em.flush();
			return new String[] { "success",portEBean.getPort_cd()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	@Override
	public Object delete(Object obj) {

	return null;
	}

	@Override
	public Object show(Object obj) {

		Query query = em
				.createQuery(" SELECT p FROM PortEBean p "
						+ " ORDER BY p.port_cd");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	@Override
	public Object getByPK(Object obj) {
		PortEBean portEBean=new PortEBean();
		portEBean = em.find(PortEBean.class,(String) obj);
					
		return portEBean;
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
	@SuppressWarnings("unchecked")
	@Override
	public Object showForAdd(Object obj) {
		ArrayList<Object> resultList=null;
		try{
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT p FROM PortEBean p "
						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
						+ " ORDER BY p.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		
		resultList = (ArrayList<Object>) query
				.getResultList();

		
		}catch(Exception e){e.printStackTrace();}
		return resultList;
	}

	@Override
	public Object getCountryList() {
		Query query = em
				.createQuery(" SELECT c FROM CountryEBean c "
						+ " WHERE c.del_flag =?1 " 
						+ " ORDER BY c.country_name asc");
		
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

}
