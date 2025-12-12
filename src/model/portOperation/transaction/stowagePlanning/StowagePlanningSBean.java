package model.portOperation.transaction.stowagePlanning;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class StowagePlanningSBean
 */
@Stateless
public class StowagePlanningSBean implements StowagePlanningSBeanRemote, StowagePlanningSBeanLocal {

	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
	
	public StowagePlanningSBean() {
        // TODO Auto-generated constructor stub
    }
	
	 /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		StowagePlanningHdrEBean stowageplnhdrEBean = (StowagePlanningHdrEBean) obj;
		
		try
		{	
			String docNumber = ModelUtil.getMaxValPK("PO_TH_STOWAGE_PLAN","STOPLN_DOCUMENT_NUMBER","SP/", 10);
			String amndNumber = ModelUtil.getMaxValPK("PO_TH_STOWAGE_PLAN","STOPLN_AMENDMENT_NUMBER","", 3);
			stowageplnhdrEBean.setStopln_document_number(docNumber);
			stowageplnhdrEBean.setStopln_amendment_number(amndNumber);
			stowageplnhdrEBean.setStopln_closure("N");
			stowageplnhdrEBean.setStopln_activity("N");
			stowageplnhdrEBean.setRecord_type("F");
			
			//Records of Detail Tab will be inserted into DB
			if(stowageplnhdrEBean.getStPlDtl() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)stowageplnhdrEBean.getStPlDtl();
				
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					StowagePlanningDtlEBean detailEBean = (StowagePlanningDtlEBean)detailList.get(ctr);
	
					String dtl_sl_number = Integer.toString(ctr + 1);
					detailEBean.setStopln_document_number(stowageplnhdrEBean.getStopln_document_number());
					detailEBean.setStopln_amendment_number(stowageplnhdrEBean.getStopln_amendment_number());
					detailEBean.setDtl_sl_number(dtl_sl_number);
					detailEBean.setRecord_type("F");
					
					detailEBean.setCreated_by(stowageplnhdrEBean.getCreated_by());
					detailEBean.setCreated_on(stowageplnhdrEBean.getCreated_on());
				}
			}
			
			em.persist(stowageplnhdrEBean);
			em.flush();
			return new String[] { "success",stowageplnhdrEBean.getStopln_document_number()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//
	}
	/*********************************************************************
	*
	* Method Name:			getMaxRecordNo
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	********************************************************************/	
	
	private int getMaxDTLSLNo(String docNo, String amendmentNo)
    {
    	Query query = em
		.createQuery("SELECT max(st.dtl_sl_number) "
					+ " FROM StowagePlanningDtlEBean st "
					+ " where st.stopln_document_number LIKE ?1 "
					+ " and st.stopln_amendment_number LIKE ?2 ");
    	
		query.setParameter(1, docNo);
		query.setParameter(2, amendmentNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
				
		if(resultList.get(0) == null)
		{
			return (0);
		}
		else
		{
			return Integer.parseInt((String) resultList.get(0));
		}
    }
	
	/*********************************************************************
	*
	* Method Name:			lookUpVcn
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
	*
	********************************************************************/
    
    @Override
	public Object lookUpVcn(Object ob) {
    	Query query = em.createQuery("SELECT v FROM VesProCalINVEBean v");
					
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		
		return resultList;
	}
	
    /*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		21-SEPTEMBER-2012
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
		
    	StowagePlanningHdrEBean stowageplanEBean = (StowagePlanningHdrEBean) obj;
		
		try{			
			//Records of Header Tab will be modified into DB
			String docNumber = stowageplanEBean.getStopln_document_number();
			String amendmentNumber = stowageplanEBean.getStopln_amendment_number();
			
			if(stowageplanEBean.getRecord_type() == null || stowageplanEBean.getRecord_type() != "F")
			{
				stowageplanEBean.setRecord_type("F");
				
			}	
			stowageplanEBean.setStopln_closure("N");
			stowageplanEBean.setStopln_activity("N");			
			
			//Records of Detail Tab will be modified into DB
			@SuppressWarnings("rawtypes")
			ArrayList detailList = (ArrayList)stowageplanEBean.getStPlDtl();
			if(detailList != null)
			{
				int dtl_sl_number = getMaxDTLSLNo(docNumber,amendmentNumber);
			
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{					
					StowagePlanningDtlEBean detailEBean = (StowagePlanningDtlEBean)detailList.get(ctr);
					
					if((detailEBean.getStopln_document_number() == null || detailEBean.getStopln_document_number().equals(""))
							&& (detailEBean.getStopln_amendment_number() == null || detailEBean.getStopln_amendment_number().equals("")))
					{					
						detailEBean.setStopln_document_number(docNumber);
						detailEBean.setStopln_amendment_number(amendmentNumber);
						detailEBean.setDtl_sl_number(Integer.toString((++dtl_sl_number)));
						detailEBean.setRecord_type("F");
					}
				}// end of for loop.
			}// end of if block.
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
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	* 
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try 
		{
			if(((String[])obj).length == 2)
			{
				StowagePlanningHdrEBean stowageplanEBean = em.find(StowagePlanningHdrEBean.class, new StowagePlanningHdrPK(((String[])obj)[0],((String[])obj)[1]));
				if(stowageplanEBean != null)
				{
				  em.remove(stowageplanEBean);
				}
			}
			else //if(((String[])obj).length == 4)
			{
				String detailBeanName = ((String[])obj)[3];
								
				if(detailBeanName.equals("StowagePlanningDtlEBean"))
				{
					StowagePlanningDtlEBean stowageplandtlEBean = em.find(StowagePlanningDtlEBean.class,new StowagePlanningDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1],((String[])obj)[2]));
	  				if(stowageplandtlEBean != null)
	  				{
	  					em.remove(stowageplandtlEBean);
	  				}
				}
			}// end of outer most if-else block.
			return new String[] { "success"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		21-SEPTEMBER-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
//		Query query = em
//				.createQuery("SELECT a "
//						+ " FROM StowagePlanningHdrEBean a where a.stopln_closure!=?1");
//		query.setParameter(1, "Y");
//		
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		return resultList;
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		21-SEPTEMBER-2012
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
		
		StowagePlanningHdrEBean stowageplanhdrEBean = new StowagePlanningHdrEBean();
		stowageplanhdrEBean = em.find(StowagePlanningHdrEBean.class, new StowagePlanningHdrPK(pkValArry[0],pkValArry[1]));
		
		ModelUtil.loadData(stowageplanhdrEBean.getStPlDtl());		
				
		return stowageplanhdrEBean;
	}
	
	// Added By Rittwika
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		21-SEPTEMBER-2012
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
						+ " FROM StowagePlanningHdrEBean a "						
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
}
