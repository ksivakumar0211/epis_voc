package model.cargoOperation.master.consigneeExporterMaster;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.master.exemption.ExemptionEBean;

/**
 * Session Bean implementation class ConsigneeExporterMasterSBean
 */
@Stateless
public class ConsigneeExporterMasterSBean implements ConsigneeExporterMasterSBeanRemote, ConsigneeExporterMasterSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public ConsigneeExporterMasterSBean() {
        // TODO Auto-generated constructor stub
    }
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-FEB-2013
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
		
		ConsigneeExporterMasterEBean consigneeExporterMasterEBean = (ConsigneeExporterMasterEBean) obj;
		String pk= this.getConsigneeCode(null);
		consigneeExporterMasterEBean.setConsignee_code(pk);
		try
		{	
			consigneeExporterMasterEBean.setActive_flag("Y");
			em.persist(consigneeExporterMasterEBean);
			em.flush();
			return new String[] { "success",consigneeExporterMasterEBean.getConsignee_code()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		ConsigneeExporterMasterEBean consigneeExporterMasterEBean = (ConsigneeExporterMasterEBean) obj;
		
		try {
			em.merge(consigneeExporterMasterEBean);
			em.flush();
			return new String[] { "success",consigneeExporterMasterEBean.getConsignee_code()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	} 
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		ConsigneeExporterMasterEBean consigneeExporterMasterEBean = new ConsigneeExporterMasterEBean();
		consigneeExporterMasterEBean = em.find(ConsigneeExporterMasterEBean.class,(String) obj);
					
		return consigneeExporterMasterEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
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
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj)
	{
		Query query = em.createQuery("SELECT c FROM ConsigneeExporterMasterEBean c "
				+"order by c.created_on desc ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-FEB-2013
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
				.createQuery(" SELECT r " 
						+ " FROM ConsigneeExporterMasterEBean r "
						+ " WHERE r.created_by=?1 " 
						+ " AND r.created_on >=?2 "
						+ " ORDER BY r.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Boolean checkForDuplicatePK(Object obj){
		
		ConsigneeExporterMasterEBean consigneeExporterMasterEBean = (ConsigneeExporterMasterEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM ConsigneeExporterMasterEBean e WHERE e.consignee_code = ?1 ");
		
		query.setParameter(1, consigneeExporterMasterEBean.getConsignee_code());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return true;
		else
			return false;
	}
	
	private String getConsigneeCode(Object ob)
	{
		String pk="";
		String s="SELECT 'CE/'||LPAD(GN_AUTO_CNT_GEN(2),7,'0') FROM DUAL";
		Query q=em.createNativeQuery(s);
		pk=q.getResultList().get(0).toString();
		return pk;
	}
}
