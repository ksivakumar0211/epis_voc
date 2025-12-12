package model.portOperation.master.pcsCargoTransportType;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

/**
 * Session Bean implementation class CargoTransportTypeSBean
 */
@Stateless
public class PCSCargoTransportTypeSBean implements PCSCargoTransportTypeSBeanRemote, PCSCargoTransportTypeSBeanLocal {
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public PCSCargoTransportTypeSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		01-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	@Override
   	public Object showForAdd(Object obj) {
   		System.out.println("sb : showForAdd");
   		Object[] ob1 = (Object[]) obj;
   		String user = (String) ob1[0];
   		Date userLastLogindate = (Date) ob1[1];

   		Query query = em
   				.createQuery(" SELECT c FROM PCSCargoTransportTypeEBean c "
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
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		System.out.println("sb : add");
		PCSCargoTransportTypeEBean cargoTransportTypeEBean = (PCSCargoTransportTypeEBean) obj;
				
		try {
			cargoTransportTypeEBean.setDel_flag("N");
			
			em.persist(cargoTransportTypeEBean);
			em.flush();
			return new String[] { "success",cargoTransportTypeEBean.getCargo_trans_type_id()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		System.out.println("sb : duplicatePK");
		PCSCargoTransportTypeEBean cargoTransportTypeEBean = (PCSCargoTransportTypeEBean) obj;
		
		Query query = em
				.createQuery(" SELECT c FROM PCSCargoTransportTypeEBean c "+
								"WHERE c.cargo_trans_type_id = ?1 ");
		query.setParameter(1, cargoTransportTypeEBean.getCargo_trans_type_id());
						
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0){
			return true;
		}
		else 
			return false;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		System.out.println("sb : show");
		String q=" SELECT c FROM PCSCargoTransportTypeEBean c ORDER BY c.created_on DESC";
		Query query = em.createQuery(q);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		PCSCargoTransportTypeEBean cargoTransportTypeEBean = new PCSCargoTransportTypeEBean();
		cargoTransportTypeEBean = em.find(PCSCargoTransportTypeEBean.class,(String) obj);
					
		return cargoTransportTypeEBean;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		PCSCargoTransportTypeEBean cargoTransportType = (PCSCargoTransportTypeEBean) obj;
		
		try 
		{
			em.merge(cargoTransportType);
			em.flush();
			return new String[] { "success",cargoTransportType.getCargo_trans_type_id()};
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
	* Date of Creation:		01-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try {
			if(((String[])obj).length == 1)
			{
				PCSCargoTransportTypeEBean cargoTransportTypeEBean = em.find(PCSCargoTransportTypeEBean.class, ((String[])obj)[0]);
				if(cargoTransportTypeEBean != null)
				{
				     em.remove(cargoTransportTypeEBean);
					//cargoTransportTypeEBean.setDelFlagDesc("Y");
				}
			}
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}


}
