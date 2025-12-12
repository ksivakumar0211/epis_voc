package model.portOperation.master.partyFunctionCode;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.employee.EmpSkilEBean;
import model.employee.EmpSkilPK;
import model.util.ModelUtil;
/**
 * Session Bean implementation class PartyFunctionCodeSBean
 */
@Stateless
public class PartyFunctionCodeSBean implements PartyFunctionCodeSBeanRemote, PartyFunctionCodeSBeanLocal {


	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public PartyFunctionCodeSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		03-MAY-2012
	* Author Name:			Ranjan Ghosh
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		PartyFunctionCodeEBean partyFunctionCodeEBean = (PartyFunctionCodeEBean) obj;
				
		try {
			partyFunctionCodeEBean.setDel_flag("N");
			
			em.persist(partyFunctionCodeEBean);
			em.flush();
			return new String[] { "success",partyFunctionCodeEBean.getParty_func_qualifier_code()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-MAY-2012
	* Author Name:			Ranjan Ghosh
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		PartyFunctionCodeEBean partyFunctionCodeEBean = (PartyFunctionCodeEBean) obj;
		
		try {
			em.merge(partyFunctionCodeEBean);
			em.flush();
			return new String[] { "success",partyFunctionCodeEBean.getParty_func_qualifier_code()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-MAY-2012
	* Author Name:			Ranjan Ghosh
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		PartyFunctionCodeEBean partyEBean = new PartyFunctionCodeEBean();
		try {
			partyEBean = em.find(PartyFunctionCodeEBean.class, (String) obj);
			em.remove(partyEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		03-MAY-2012
	* Author Name:			Ranjan Ghosh
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
				.createQuery(" SELECT c FROM PartyFunctionCodeEBean c "
						//+ " WHERE c.del_flag =?1 " 
						//+ " c.created_by=?2 "
						+ " ORDER BY c.party_func_qualifier_code ");				

		
//		query.setParameter(1, "N");
//		query.setParameter(2, obj);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		PartyFunctionCodeEBean partyFunctionCodeEBean = new PartyFunctionCodeEBean();
		partyFunctionCodeEBean = em.find(PartyFunctionCodeEBean.class,(String) obj);
					
		return partyFunctionCodeEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		03-MAY-2012
	* Author Name:			Ranjan Ghosh.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM PartyFunctionCodeEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Boolean checkUnique(PartyFunctionCodeEBean bean,String pageName)
	{
		ArrayList<Object> resultList= new ArrayList<Object>();
		if(pageName.equals("add"))
		{
			Query query = em
					.createQuery(" SELECT c FROM PartyFunctionCodeEBean c "
							+ " WHERE c.party_func_qualifier_code=?1 ");
			query.setParameter(1, bean.getParty_func_qualifier_code());
			
			 resultList = (ArrayList<Object>) query.getResultList();
			 if(resultList.size()==0)
					return false;
			
		}
		else if(pageName.equals("edit"))
		{
			return false;
		}
		return true;	
	}


}
