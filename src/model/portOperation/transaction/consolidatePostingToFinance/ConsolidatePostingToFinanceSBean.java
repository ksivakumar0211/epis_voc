/*********************************************************************
*
* File Name:				ConsolidatePostingToFinanceSBean.java
* Date of Creation:		    26-OCT-2012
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


package model.portOperation.transaction.consolidatePostingToFinance;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class ConsolidatePostingToFinanceSBean
 */
@Stateless
public class ConsolidatePostingToFinanceSBean implements ConsolidatePostingToFinanceSBeanRemote, ConsolidatePostingToFinanceSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ConsolidatePostingToFinanceSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ConsolidatePostingToFinanceHeaderEBean consolidatePostingToFinanceHeaderEBean = (ConsolidatePostingToFinanceHeaderEBean) obj;
		
		consolidatePostingToFinanceHeaderEBean.setReference_dt(new Date());
		consolidatePostingToFinanceHeaderEBean.setType_of_transaction("E"); // E-Endorsement

		
		try {			
			String billNo = this.getBillNumber();
			String referenceNo = this.getReferenceNumber();

			consolidatePostingToFinanceHeaderEBean.setBill_no(billNo);
			consolidatePostingToFinanceHeaderEBean.setReference_no(referenceNo);
			
			double sumOfFeeAmt = 0,sumOfSTAmt = 0,sumOfEduCess = 0,sumOfHigherEduCess = 0,sumOfTDSAmt = 0,sumOfTotalAmount = 0; 
			
			// Detail
			if(consolidatePostingToFinanceHeaderEBean.getConsolidatePostingToFinanceDetails() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)consolidatePostingToFinanceHeaderEBean.getConsolidatePostingToFinanceDetails();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					ConsolidatePostingToFinanceDetailEBean consolidatePostingToFinanceDetailEBean = (ConsolidatePostingToFinanceDetailEBean)detailList.get(ctr);

					/* Sets PK(s) here for Detail - Start */
					consolidatePostingToFinanceDetailEBean.setReference_no(consolidatePostingToFinanceHeaderEBean.getReference_no());
					consolidatePostingToFinanceDetailEBean.setReference_dtl_serial(Integer.toString(ctr + 1));
					/* Sets PK(s) here for Detail - End */
					
					/* Calculate Total Amount(s) Here -  Start */					
					sumOfFeeAmt += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getFee_amt());
					sumOfSTAmt += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getSt_amt());
					sumOfEduCess += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getEdu_cess());
					sumOfHigherEduCess += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getH_edu_cess());
					sumOfTDSAmt += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getTds_amt());
					sumOfTotalAmount += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getTot_assess_amt());
					/* Calculate Total Amount(s) Here -  End */
				}// End of for loop.
			}// End of if block.
			
			/* Set Total Amount(s) in Header Here -  Start */
			consolidatePostingToFinanceHeaderEBean.setReference_amt(Double.toString(sumOfFeeAmt));
			consolidatePostingToFinanceHeaderEBean.setReference_st(Double.toString(sumOfSTAmt));
			consolidatePostingToFinanceHeaderEBean.setReference_edu_cess(Double.toString(sumOfEduCess));
			consolidatePostingToFinanceHeaderEBean.setReference_h_edu_cess(Double.toString(sumOfHigherEduCess));
			consolidatePostingToFinanceHeaderEBean.setReference_tds(Double.toString(sumOfTDSAmt));
			consolidatePostingToFinanceHeaderEBean.setReference_tot_amt(Double.toString(sumOfTotalAmount));
			/* Set Total Amount(s) in Header Here -  End */
			
			em.persist(consolidatePostingToFinanceHeaderEBean);
			em.flush();
			return new String[] { "success",consolidatePostingToFinanceHeaderEBean.getReference_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		03-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		ConsolidatePostingToFinanceHeaderEBean consolidatePostingToFinanceHeaderEBean = (ConsolidatePostingToFinanceHeaderEBean) obj;
		
		try {			
			double sumOfFeeAmt = 0,sumOfSTAmt = 0,sumOfEduCess = 0,sumOfHigherEduCess = 0,sumOfTDSAmt = 0,sumOfTotalAmount = 0; 
			
			// Detail
			if(consolidatePostingToFinanceHeaderEBean.getConsolidatePostingToFinanceDetails() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)consolidatePostingToFinanceHeaderEBean.getConsolidatePostingToFinanceDetails();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					ConsolidatePostingToFinanceDetailEBean consolidatePostingToFinanceDetailEBean = (ConsolidatePostingToFinanceDetailEBean)detailList.get(ctr);

					int maxRefDtlSlNo = getMaxRefDtlSrlNo(consolidatePostingToFinanceHeaderEBean.getReference_no());
					
					if(consolidatePostingToFinanceDetailEBean.getReference_no() != null && consolidatePostingToFinanceDetailEBean.getReference_no().length() <= 0)
					{//If New Detail Added				
						/* Sets PK(s) here for Detail - Start */
						consolidatePostingToFinanceDetailEBean.setReference_no(consolidatePostingToFinanceHeaderEBean.getReference_no());
						consolidatePostingToFinanceDetailEBean.setReference_dtl_serial(Integer.toString(++maxRefDtlSlNo));
						/* Sets PK(s) here for Detail - End */
					}// End of if block.
					
					/* Calculate Total Amount(s) Here -  Start */
					sumOfFeeAmt += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getFee_amt());
					sumOfSTAmt += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getSt_amt());
					sumOfEduCess += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getEdu_cess());
					sumOfHigherEduCess += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getH_edu_cess());
					sumOfTDSAmt += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getTds_amt());
					sumOfTotalAmount += Double.parseDouble(consolidatePostingToFinanceDetailEBean.getTot_assess_amt());
					/* Calculate Total Amount(s) Here -  End */
				}// End of for loop.
			}// End of if block.
			
			/* Set Total Amount(s) in Header Here -  Start */
			consolidatePostingToFinanceHeaderEBean.setReference_amt(Double.toString(sumOfFeeAmt));
			consolidatePostingToFinanceHeaderEBean.setReference_st(Double.toString(sumOfSTAmt));
			consolidatePostingToFinanceHeaderEBean.setReference_edu_cess(Double.toString(sumOfEduCess));
			consolidatePostingToFinanceHeaderEBean.setReference_h_edu_cess(Double.toString(sumOfHigherEduCess));
			consolidatePostingToFinanceHeaderEBean.setReference_tds(Double.toString(sumOfTDSAmt));
			consolidatePostingToFinanceHeaderEBean.setReference_tot_amt(Double.toString(sumOfTotalAmount));			
			/* Set Total Amount(s) in Header Here -  End */
			
			em.merge(consolidatePostingToFinanceHeaderEBean);
			em.flush();
			return new String[] { "success",consolidatePostingToFinanceHeaderEBean.getReference_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		03-NOV-2012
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
				ConsolidatePostingToFinanceHeaderEBean headerEBean = em.find(ConsolidatePostingToFinanceHeaderEBean.class, ((String[])obj)[0]);
				if(headerEBean != null)
				{
				  em.remove(headerEBean);
				}
			}
			else if(((String[])obj).length == 2)
			{
				ConsolidatePostingToFinanceDetailEBean detailEBean = em.find(ConsolidatePostingToFinanceDetailEBean.class,
						new ConsolidatePostingToFinanceDetailPK(((String[])obj)[0],((String[])obj)[1]));
				if(detailEBean != null)
	  			{
	  				em.remove(detailEBean);
	  			}		
			}// end of outer most if-else block.
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		01-NOV-2012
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
				.createQuery(" SELECT h " 
						+ " FROM ConsolidatePostingToFinanceHeaderEBean h "						
						+ " ORDER BY h.reference_no DESC ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;		
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		01-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/		
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ConsolidatePostingToFinanceHeaderEBean consolidatePostingToFinanceHeaderEBean = em.find(ConsolidatePostingToFinanceHeaderEBean.class, obj);
		
		ModelUtil.loadData(consolidatePostingToFinanceHeaderEBean.getConsolidatePostingToFinanceDetails());

		return consolidatePostingToFinanceHeaderEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateBillToPartyLookup
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateBillToPartyLookup(Object obj) {
		
		Query query = em
			.createQuery(" SELECT a "
				+ " FROM AgentRegistrationEBean a "
				+ " WHERE a.del_flag = ?1 "				
				+ " ORDER BY a.agent_nm ");
		query.setParameter(1, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateApplicationTypeLookup
	* Date of Creation:		31-OCT-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateApplicationTypeLookup(Object obj) {
		
		Object obArry[] = (Object [])obj;
		
		@SuppressWarnings("rawtypes")
		ArrayList detailList = (ArrayList)obArry[1];
		
		String applDocumentNoList = "'Z'";
		
		for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
		{
			ConsolidatePostingToFinanceDetailEBean detailEBean = (ConsolidatePostingToFinanceDetailEBean)detailList.get(ctr);
			if(!(applDocumentNoList.equals("'Z'")))
			{
				applDocumentNoList += ",'" + detailEBean.getAppl_document_no() + "'";
			}
			else
			{
				applDocumentNoList = "'" + detailEBean.getAppl_document_no() + "'";
			}
		}// End of for-loop.		
		
		Query query = em
			.createQuery(" SELECT v "
				+ " FROM ConsolidatePostingToFinanceViewEBean v "
				+ " WHERE v.appl_type = ?1 "
				+ " AND v.appl_document_no NOT IN (" + applDocumentNoList + ") ");
		
		query.setParameter(1, obArry[0].toString());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getReferenceNumber
	* Date of Creation:		01-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate Reference Number
	*
	********************************************************************/
	
	private String getReferenceNumber()
	{
		String refNo = null;
		
		Query query = em.
				createNativeQuery(" SELECT PO_PROCESS_PKG.GEN_PO_ENDORSE_NO_FN_FIN_POST() FROM dual ");
		query.executeUpdate();
			
		refNo = query.getResultList().get(0).toString();
			
		return refNo;
	}
	
	/*********************************************************************
	*
	* Method Name:			getBillNumber
	* Date of Creation:		01-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To generate Bill Number
	*
	********************************************************************/
	
	private String getBillNumber()
	{
		String billNo = null;

		Query query = em.
			createNativeQuery(" SELECT PO_PROCESS_PKG.GEN_PO_BILL_NO_FIN_POST_END() FROM dual ");
		query.executeUpdate();
		
		billNo = query.getResultList().get(0).toString();
		
		return billNo;
	}
	
	/*********************************************************************
	*
	* Method Name:			getMaxRefDtlSrlNo
	* Date of Creation:		03-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String
	* Outputs:				String
	* Purpose:				To maximum Detail Serial Number for a particular Header of Consolidate Posting To Finance Page.
	*
	********************************************************************/	
	
    private int getMaxRefDtlSrlNo(String refNo)
    {
    	Query query = em
		.createQuery("SELECT MAX(d.reference_dtl_serial) "
				+ " FROM ConsolidatePostingToFinanceDetailEBean d " 
				+ " WHERE d.reference_no LIKE ?1 ");
		query.setParameter(1, refNo);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
				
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
	* Method Name:			filteredShow
	* Date of Creation:		05-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@Override
	public Object filteredShow(Object obj) {		
		// TODO Auto-generated method stub
		
		String ob[] = (String[])obj;
		
		Query query = em
				.createQuery(" SELECT h " 
						+ " FROM ConsolidatePostingToFinanceHeaderEBean h "
						+ " WHERE NVL(UPPER(h.reference_no),' ') LIKE ?1 " 						
						+ " AND NVL(TO_CHAR(h.reference_dt,'DD-MM-YYYY'),' ') LIKE ?2 "
						+ " AND NVL(UPPER(h.reference_amt),' ') LIKE  ?3 "						
						+ " AND NVL(UPPER(h.reference_st),' ') LIKE  ?4 "
						+ " AND NVL(UPPER(h.reference_edu_cess),' ') LIKE  ?5 "
						+ " AND NVL(UPPER(h.reference_h_edu_cess),' ') LIKE  ?6 "
						+ " AND NVL(UPPER(h.reference_tds),' ') LIKE  ?7 "
						+ " AND NVL(UPPER(h.reference_tot_amt),' ') LIKE  ?8 "
						+ " AND NVL(UPPER(h.agent_customer_name),' ') LIKE  ?9 "						
						+ " AND NVL(UPPER(DECODE(h.status_flag,'D','Draft','S','Submit')),' ') LIKE ?10 "
						+ " ORDER BY h.reference_no DESC ");
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);		
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		query.setParameter(8, ob[7]);		
		query.setParameter(9, ob[8]);
		query.setParameter(10, ob[9]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
}// End of SBean Class.
