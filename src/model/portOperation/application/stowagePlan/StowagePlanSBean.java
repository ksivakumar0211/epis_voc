/*********************************************************************
*
* File Name:				Stowage Plan.java
* Date of Creation:		    16-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					Process Controller request  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/

package model.portOperation.application.stowagePlan;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class StowagePlanSBean
 */
@Stateless
public class StowagePlanSBean implements StowagePlanSBeanRemote, StowagePlanSBeanLocal
{
	@PersistenceContext
	EntityManager em;	
	/**
     * Default constructor. 
     */
	
	public StowagePlanSBean() {
        // TODO Auto-generated constructor stub
    }
	
	 /*********************************************************************
		*
		* Method Name:			add
		* Date of Creation:		16-MAY-2012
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
			
			StowagePlanHdrEBean stowageplnhdrEBean = (StowagePlanHdrEBean) obj;
			
			try
			{	
				String docNumber = ModelUtil.getMaxValPK("PO_TH_STOPLN_PCS","STOPLN_DOCUMENT_NUMBER","SP/", 10);
				String amndNumber = ModelUtil.getMaxValPK("PO_TH_STOPLN_PCS","STOPLN_AMENDMENT_NUMBER","", 3);
				stowageplnhdrEBean.setStopln_document_number(docNumber);
				stowageplnhdrEBean.setStopln_amendment_number(amndNumber);
				stowageplnhdrEBean.setStopln_closure("N");
				stowageplnhdrEBean.setStopln_activity("N");
				stowageplnhdrEBean.setRecord_type("F");
				
				//Records of Detail Tab will be inserted into DB
				if(stowageplnhdrEBean.getStowagePlanDtl() != null)
				{
					@SuppressWarnings("rawtypes")
					ArrayList detailList = (ArrayList)stowageplnhdrEBean.getStowagePlanDtl();
					
					for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
					{
						StowagePlanDtlEBean detailEBean = (StowagePlanDtlEBean)detailList.get(ctr);
		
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
			}//end of try-catch block.
		}
		 /*********************************************************************
		*
		* Method Name:			getMaxRecordNo
		* Date of Creation:		16-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		String
		* Outputs:				String
		* Purpose:				To generate Record No. as PK depending on Document No and Ammendment No.
		*
		********************************************************************/	
		
	    private int getMaxDTLSLNo(String docNo, String amendmentNo)
	    {
	    	Query query = em
			.createQuery("SELECT max(ad.dtl_sl_number) "
						+ " FROM StowagePlanDtlEBean ad "
						+ " where ad.stopln_document_number LIKE ?1 "
						+ " and ad.stopln_amendment_number LIKE ?2 ");
	    	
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
		* Date of Creation:		06-JUN-2012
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
		* Date of Creation:		16-MAY-2012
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
				//Records of Header Tab will be modified into DB
				String docNumber = stowageplanEBean.getStopln_document_number();
				String amendmentNumber = stowageplanEBean.getStopln_amendment_number();
				
				if(stowageplanEBean.getRecord_type() == null || stowageplanEBean.getRecord_type() != "F")
				{
					stowageplanEBean.setRecord_type("F");
					
				}	
				stowageplanEBean.setStopln_closure("N");
				stowageplanEBean.setStopln_activity("N");
				stowageplanEBean.setRecord_type("F");
				
				//Records of Detail Tab will be modified into DB
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)stowageplanEBean.getStowagePlanDtl();
				if(detailList != null)
				{
					int dtl_sl_number = getMaxDTLSLNo(docNumber,amendmentNumber);
				
					for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
					{					
						StowagePlanDtlEBean detailEBean = (StowagePlanDtlEBean)detailList.get(ctr);
						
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
		* Date of Creation:		16-MAY-2012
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
					StowagePlanHdrEBean stowageplanEBean = em.find(StowagePlanHdrEBean.class, new StowagePlanHdrPK(((String[])obj)[0],((String[])obj)[1]));
					if(stowageplanEBean != null)
					{
					  em.remove(stowageplanEBean);
					}
				}
				else //if(((String[])obj).length == 4)
				{
					String detailBeanName = ((String[])obj)[3];
									
					if(detailBeanName.equals("StowagePlanDtlEBean"))
					{
						StowagePlanDtlEBean stowageplandtlEBean = em.find(StowagePlanDtlEBean.class,new StowagePlanDtlPK(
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
		* Date of Creation:		18-MAY-2012
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To display records based on query
		*
		********************************************************************/	
		@Override
		public Object show(Object obj) {
			// TODO Auto-generated method stub
			Query query = em
					.createQuery("SELECT a "
							+ " FROM StowagePlanHdrEBean a where a.stopln_closure!=?1");
			query.setParameter(1, "Y");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			return resultList;
			
		}

		/*********************************************************************
		*
		* Method Name:			getByPK
		* Date of Creation:		05-MAY-2012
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
			return obj;
			
		}
}
