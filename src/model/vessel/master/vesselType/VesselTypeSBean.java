package model.vessel.master.vesselType;

import java.util.ArrayList;
import java.util.Date;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;



/**
 * Session Bean implementation class VesselTypeSBean
 */
@Stateless
public class VesselTypeSBean implements VesselTypeSBeanRemote, VesselTypeSBeanLocal 
{
	@PersistenceContext
	EntityManager em;
	/**
     * Default constructor. 
     */
    public VesselTypeSBean() {
        // TODO Auto-generated constructor stub
    }

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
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
		
		String q="SELECT v FROM VesselTypeEBean v " +
				 "WHERE v.created_by=?1 and v.created_on >=?2 " +
				 "ORDER BY v.created_on DESC";
		
		Query query = em.createQuery(q);
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
// Priyanka Commented for making vessel type code autogen:starts //
		
//		VesselTypeEBean vslType = (VesselTypeEBean) obj;
//		
//		try 
//		{
//			vslType.setDel_flag("N");
//			
//			em.persist(vslType);
//			em.flush();
//			return new String[] { "success",vslType.getVsl_type_cd()};
//		} 
//		catch (Exception e) 
//		{
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//			return new String[] { "err", e.getMessage() };
//		}
//		
//	}
		
// Priyanka Commented for making vessel type code autogen:ends //
		
// Priyanka Added for making vessel type code autogen:starts //
		
	VesselTypeEBean vslType = (VesselTypeEBean) obj;
	
	try {
		String vslTypeCode = ModelUtil.getMaxValPK("VS_M_VESSELTYPE","VSL_TYPE_CD","VT/",10);
		
		vslType.setVsl_type_cd(vslTypeCode);
		vslType.setDel_flag("N");
		
		em.persist(vslType);
		em.flush();
		return new String[] { "success",vslType.getVsl_type_cd()};
	} catch (Exception e) {
		e.printStackTrace();
		String eMsg="";
		if(e instanceof PersistenceException)
		{
			eMsg=getErrorOracle(e);
		}
		else{
			eMsg=e.getMessage();
		}
		return new String[] { "err", eMsg };
	}
}
// Priyanka Added for making vessel type code autogen:ends //
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		VesselTypeEBean vslType = (VesselTypeEBean) obj;
		
		try 
		{
			em.merge(vslType);
			em.flush();
			return new String[] { "success",vslType.getVsl_type_cd()};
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
	* Date of Creation:		27-APR-2012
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
	* Date of Creation:		27-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		String q=" SELECT v FROM VesselTypeEBean v ORDER BY v.created_on DESC";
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
		
		VesselTypeEBean vslType = new VesselTypeEBean();
		vslType = em.find(VesselTypeEBean.class,(String) obj);
					
		return vslType;
		
	}
// Priyanka Added : starts//
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
	*
	********************************************************************/	
	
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

}

//Priyanka Added : ends//
