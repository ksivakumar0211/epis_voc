package model.portOperation.master.containerISOCode;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;


/**
 * Session Bean implementation class ContainerISOCodeSBean
 */
@Stateless
public class ContainerISOCodeSBean implements ContainerISOCodeSBeanRemote, ContainerISOCodeSBeanLocal {

	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public ContainerISOCodeSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records added after last login
	*
	********************************************************************/

	@Override
	public Object showForAdd(Object obj) 
	{
		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		
		String q="SELECT c FROM ContainerISOCodeEBean c " +
				 "WHERE c.created_by=?1 and c.created_on >=?2 " +
				 "ORDER BY c.created_on DESC";
		
		Query query = em.createQuery(q);
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			lookupContainerType
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				Object
	* Purpose:				Lookup window's query is written here
	*
	********************************************************************/

	@Override
	public Object lookupContainerType(Object obj) 
	{
		Query query = em.createQuery("SELECT c FROM ContainerTypeEBean c WHERE c.del_flag='N' ORDER BY c.cont_type_name ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> result= (ArrayList<Object>) query.getResultList();
		return result;
	}

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/

	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ContainerISOCodeEBean containerIso = (ContainerISOCodeEBean) obj;
		
		try 
		{
			containerIso.setDel_flag("N");
			
			em.persist(containerIso);
			em.flush();
			return new String[] { "success",containerIso.getCtr_iso_cd()};
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
				if (eMsg != null && eMsg.contains("ORA-00001"))
				{
					 eMsg="Duplicate Primary Key";	
				}
				else
				{
					int se = eMsg.indexOf(":");
		            int ee = eMsg.indexOf("\n");
		            eMsg = eMsg.substring(se,ee);
				}
				
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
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

//	private String processErrorMsg(Throwable e)
//	{
//		String errorMsg=getErrorOracle(e);
//		
//		return null;
//	}
	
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
		ContainerISOCodeEBean containerIso = (ContainerISOCodeEBean) obj;
		
		try 
		{
			em.merge(containerIso);
			em.flush();
			return new String[] { "success",containerIso.getCtr_iso_cd()};
		} 
		catch (Exception e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		26-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record in DataBase.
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
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		String q=" SELECT c FROM ContainerISOCodeEBean c ORDER BY c.created_on DESC";
		Query query = em.createQuery(q);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		25-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		ContainerISOCodeEBean containerIso = new ContainerISOCodeEBean();
		containerIso = em.find(ContainerISOCodeEBean.class,(String) obj);
					
		return containerIso;
	}

	@Override
	public Object checkDuplicateDescription(Object obj) {
		// TODO Auto-generated method stub
		Object[] ob=(Object[]) obj;
		String pk=ob[0].toString();
		String param=ob[1].toString().trim().toUpperCase().replaceAll("\\s+", " "); 
		
		Query query;
		if (pk.equals("")) {
			String s = "SELECT c FROM ContainerISOCodeEBean c WHERE UPPER(c.ctr_desc) LIKE ?1";
			query = em.createQuery(s);
			query.setParameter(1, param);
		}
		else
		{
			String s = "SELECT c FROM ContainerISOCodeEBean c WHERE UPPER(c.ctr_desc) LIKE ?1 AND c.ctr_iso_cd != ?2";
			query = em.createQuery(s);
			query.setParameter(1, param);
			query.setParameter(2, pk);
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		if(holder.isEmpty())
			return false;
		else
			return true;
	}

}
