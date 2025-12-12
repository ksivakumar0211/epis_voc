package model.rsm.transaction.dgUnloaded;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.util.FilteredSql;

@Stateless
public class DGUnloadedSBean implements DGUnloadedSBeanLocal, DGUnloadedSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public DGUnloadedSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		return null;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		DGShiftingEBean dgShiftingEBean = (DGShiftingEBean) obj;
   		
   		try {
   			em.merge(dgShiftingEBean);
   			em.flush();
   			return new String[] { "success", "?"};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.
   		
   	}

   	@Override
   	public Object delete(Object obj) {
   		try {
   			String pk = (String)obj;
   			DGShiftingEBean dgUnloadedEBean = em.find(DGShiftingEBean.class, pk);
			if(dgUnloadedEBean != null)
			{
			    em.remove(dgUnloadedEBean);
			    //Remove consignments
			    //Query query = em.createQuery("Delete from SELECT p FROM IFTDGNConsignmentEBean p where p.vcn=" + pk);
			    //IFTDGNConsignmentEBean iftdgnConsignmentEBean = new IFTDGNConsignmentEBean();
			    //iftdgnConsignmentEBean.setVcn(pk);
			    //em.remove(iftdgnConsignmentEBean);
			    
			    Query query = em.createQuery("Delete from DGShiftingEBean p where p.vcn like :vcnValue");
			    query.setParameter("vcnValue", pk);
			    query.executeUpdate();
				return new String[] { "success"};
			}
			return new String[] { "unsuccess"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;

   	}

   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
 
   		Query query = em.createQuery("SELECT p FROM DGShiftingEBean p where p.grant_permission ='Yes' and (p.is_loaded is null or p.is_loaded = 'No') order by p.vcn"
   						//SELECT * FROM DGShiftingEBean p where p.grant_permission ='Yes' and (p.is_loaded is null or p.is_loaded = 'No') order by p.vcn;
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		String pk = (String) obj;
   		
   		DGShiftingEBean dgShiftingEBean = new DGShiftingEBean();
   		dgShiftingEBean = em.find(DGShiftingEBean.class, pk);
   					
   		return dgShiftingEBean;
   	}
   	
   	public Object getByValues(Object obj) {
 	
   		DGShiftingEBean dgSelected = (DGShiftingEBean) obj;
   		
   		String sql = "SELECT p FROM DGShiftingEBean p Where p.vcn = '"+ dgSelected.getVcn()+ "'";
  			
   		if(dgSelected.getImdg_un_no().length() > 0)
   			sql = sql + " AND p.imdg_un_no = '"+ dgSelected.getImdg_un_no()+ "'";
   			   			
   		if(dgSelected.getCa_code_pcs().length() > 0)
   			sql = sql + " AND p.ca_code_pcs = '"+ dgSelected.getCa_code_pcs()+ "'";
   		
   		if(dgSelected.getCa_code_agent().length() > 0)
   			sql = sql + " AND p.ca_code_agent = '"+ dgSelected.getCa_code_agent()+ "'";
   					
    		Query query = em.createQuery(sql);
   		ArrayList<Object> resultList = (ArrayList<Object>)query.getResultList();
   		DGShiftingEBean dgShiftingEBean = (DGShiftingEBean)resultList.get(0);
    	return dgShiftingEBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		04-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	@Override
   	public Object showForAdd(Object obj) {
   		Query query = em
   				.createQuery("SELECT p FROM DGShiftingEBean p");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		04-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		DGShiftingEBean bean = (DGShiftingEBean)obj;
		DGShiftingEBean dgShiftingEBean = em.find(DGShiftingEBean.class, bean.getVcn());
		if(dgShiftingEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		
		StringBuffer sqlBuffer = new StringBuffer();
		//
		sqlBuffer.append("SELECT u FROM  DGShiftingEBean u where u.grant_permission = 'Yes' and  u.import_or_export = 'import' "); 
		
		int size = columnsValue.length;
		int identifier = 0;
		for(int i = 0; i < size; i++){
			if(columnsValue[i].trim().length() > 0){
					identifier++;
					sqlBuffer.append(" AND u." + columnsName[i] + " LIKE ?" + identifier); 
			}
		}

		String sql = sqlBuffer.toString();
		Query query = em.createQuery(sql);
		
		identifier = 0;
		for(int i = 0; i < size; i++){
			if(columnsValue[i].trim().length() > 0){
				identifier++;
				query.setParameter(identifier, "%" + columnsValue[i].trim() + "%");
			}
		}
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

}
