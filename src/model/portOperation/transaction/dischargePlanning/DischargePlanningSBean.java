package model.portOperation.transaction.dischargePlanning;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.stowagePlan.StowagePlanHdrEBean;
import model.portOperation.application.stowagePlan.StowagePlanHdrPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class DischargePlanningSBean
 */
@Stateless
public class DischargePlanningSBean implements DischargePlanningSBeanRemote, DischargePlanningSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
    public DischargePlanningSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		
		StowagePlanHdrEBean stowageplanEBean = (StowagePlanHdrEBean) obj;
		
		try{
			String docNumber = stowageplanEBean.getStopln_document_number();
			em.merge(stowageplanEBean);
			em.flush();

			return new String[] { "success", docNumber};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-August-2012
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
	* Date of Creation:		23-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		return null;
		
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		23-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		String[] pkValArry=(String[])obj;
		
		StowagePlanHdrEBean stowageplanhdrEBean = new StowagePlanHdrEBean();
		stowageplanhdrEBean = em.find(StowagePlanHdrEBean.class, new StowagePlanHdrPK(pkValArry[0],pkValArry[1]));
				
		ModelUtil.loadData(stowageplanhdrEBean.getStowagePlanDtl());
		ModelUtil.loadData(stowageplanhdrEBean.getDischargePlanningDtl());
		
		return stowageplanhdrEBean;
	}
	
	// Added By Rittwika
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		23-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj)
	{
		String[] ob = (String[])obj;
		
		String vcn = (String)ob[0];
		String imoNo = (String)ob[1];
		String vslCode = (String)ob[2];
		String voyageNo = (String)ob[3];
						
		if(vcn.equals(""))
			vcn = vcn + "%";
		else
			vcn = "%"+vcn+"%";
		
		if(imoNo.equals(""))
			imoNo = imoNo + "%";
		else
			imoNo = "%"+imoNo+"%";
		
		if(vslCode.equals(""))
			vslCode = vslCode + "%";
		else
			vslCode = "%"+vslCode+"%";
		
		if(voyageNo.equals(""))
			voyageNo = voyageNo + "%";
		else
			voyageNo = "%"+voyageNo+"%";		
		
		Query query = em
				.createQuery(" SELECT a "
						+ " FROM StowagePlanHdrEBean a "						
						+ " WHERE UPPER(a.vcn) LIKE ?1 " 
						+ " AND UPPER(a.imo_no) LIKE ?2 "
						+ " AND UPPER(a.call_sign_vessel_code) LIKE ?3 "
						+ " AND UPPER(a.voyage_number) LIKE ?4 "
						+ " ORDER BY a.vcn");
		
		query.setParameter(1, vcn.toUpperCase());
		query.setParameter(2, imoNo.toUpperCase());
		query.setParameter(3, vslCode.toUpperCase());
		query.setParameter(4, voyageNo.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		return resultList;
	}
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
}
