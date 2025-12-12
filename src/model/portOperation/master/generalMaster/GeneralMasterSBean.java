package model.portOperation.master.generalMaster;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

@Stateless
public class GeneralMasterSBean implements GeneralMasterSBeanRemote,GeneralMasterSBeanLocal {
	
	@PersistenceContext
	EntityManager em;
	
	public GeneralMasterSBean() {
        // TODO Auto-generated constructor stub
    }

	/* ********************************************************************
	*																	  *
	* Method Name:			add											  * 	
	* Date of Creation:		16-MAY-2012									  *
	* Author Name:			Data Core India Pvt. Ltd.					  *
	* Inputs Params:		Object										  *
	* Outputs:				Object										  *
	* Purpose:				To add a record in DataBase.				  *
	*																	  *
	* ********************************************************************/
	
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		Object[] ob=(Object[]) obj;
		GeneralMasterHdrEBean generalMasterHdrEBean = (GeneralMasterHdrEBean) ob[0];
		
		try
		{			
			//Records of Header Tab will be inserted into DB

			
			//Records of Detail Tab will be inserted into DB
			if(generalMasterHdrEBean.getGeneralMasterDtl() != null)
			{
				@SuppressWarnings("rawtypes")
				ArrayList detailList = (ArrayList)generalMasterHdrEBean.getGeneralMasterDtl();
				
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					GeneralMasterDtlEBean detailEBean = (GeneralMasterDtlEBean)detailList.get(ctr);
					
					String fieldCode = Integer.toString(ctr + 1);//Incremented for the detail table
					detailEBean.setTabtype((generalMasterHdrEBean.getTabtype()));
					detailEBean.setField_code(fieldCode);
					
					detailEBean.setTabtype(generalMasterHdrEBean.getTabtype());
					detailEBean.setCreated_by(ob[1].toString());
					detailEBean.setCreated_on(generalMasterHdrEBean.getCreated_on());
				}
			}
			
			em.persist(generalMasterHdrEBean);
			em.flush();
			return new String[] { "success",generalMasterHdrEBean.getTabtype()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	
   /* ********************************************************************
	*																	 *
	* Method Name:			getMaxFieldCode								 *
	* Date of Creation:		16-MAY-2012									 *
	* Author Name:			Data Core India Pvt. Ltd.					 *
	* Inputs Params:		String										 *
	* Outputs:				String										 *
	* Purpose:				To generate Record No. as PK depending on 	 *
	* 						Document No and Ammendment No.				 *
	*																	 *
	* ********************************************************************/	
	
    private int getMaxFieldCode(String tabType)
    {
    	Query query = em
		.createQuery("SELECT max(gm.field_code) "
					+ " FROM GeneralMasterDtlEBean gm "
					+ " where gm.tabtype LIKE ?1 ");
					
		query.setParameter(1, tabType);
		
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
    
    /* ****************************************************************** *
	*																	  *
	* Method Name:			edit										  *
	* Date of Creation:		16-MAY-2012									  *
	* Author Name:			Data Core India Pvt. Ltd.					  *
	* Inputs Params:		Object										  *
	* Outputs:				Object										  *
	* Purpose:				To edit a record in DataBase.				  *
	*																	  *
	* ******************************************************************* */	
    
    @Override
	public Object edit(Object obj) 
	{
		// TODO Auto-generated method stub
		Object[] ob=(Object[]) obj;
    	GeneralMasterHdrEBean generalMasterHdrEBean = (GeneralMasterHdrEBean) ob[0];
		
		try{			
			//Records of Header Tab will be modified into DB
			/*String docNumber = dailyTranSummaryHdrEBean.getDlysum_document_number();
			String ammendmentNumber = dailyTranSummaryHdrEBean.getDlysum_amendment_number();
			
			dailyTranSummaryHdrEBean.setRecord_type("F");
			dailyTranSummaryHdrEBean.setDlysum_closure("N");
			dailyTranSummaryHdrEBean.setDlysum_activity("N");*/
			
			String tabType = generalMasterHdrEBean.getTabtype();
			
			/*if(dailyTranSummaryHdrEBean.getRecord_type() == null || dailyTranSummaryHdrEBean.getRecord_type() != "F")
			{
				dailyTranSummaryHdrEBean.setRecord_type("F");
			}			*/
			
			//Records of Detail Tab will be modified into DB
			ArrayList detailList = (ArrayList)generalMasterHdrEBean.getGeneralMasterDtl();
			if(detailList != null)
			{
				int maxFieldCode = getMaxFieldCode(tabType);
			
				for(int ctr = 0;detailList !=null && ctr < detailList.size();ctr++)
				{					
					GeneralMasterDtlEBean detailEBean = (GeneralMasterDtlEBean)detailList.get(ctr);
					
					if((detailEBean.getTabtype() == null || detailEBean.getTabtype().equals(""))
							&& (detailEBean.getField_code() == null || detailEBean.getField_code().equals("")))
					{					
						detailEBean.setTabtype(tabType);
						detailEBean.setField_code(Integer.toString((++maxFieldCode)));
					}
					detailEBean.setCreated_by(ob[1].toString());
					
				}// end of for loop.
			}// end of if block.
			em.merge(generalMasterHdrEBean);
			em.flush();

			return new String[] { "success", tabType};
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
			if(((String[])obj).length == 1)
			{
				GeneralMasterHdrEBean generalMasterHdrEBean = em.find(GeneralMasterHdrEBean.class,((String[])obj)[0]);
				if(generalMasterHdrEBean != null)
				{
				  em.remove(generalMasterHdrEBean);
				  em.flush();
				}
			}
			else if(((String[])obj).length == 2)
			{
				String detailBeanName = ((String[])obj)[1];
								
				if(detailBeanName.equals("GeneralMasterDtlEBean"))
				{
					GeneralMasterDtlEBean dailyTransactionDetailEBean = em.find(GeneralMasterDtlEBean.class,new GeneralMasterDtlPK(
	  						                        ((String[])obj)[0],((String[])obj)[1]));
	  				if(dailyTransactionDetailEBean != null)
	  				{
	  					em.remove(dailyTransactionDetailEBean);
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
	
	/* ****************************************************************** *
	*																	  *
	* Method Name:			show										  *
	* Date of Creation:		16-MAY-2012									  *
	* Author Name:			Data Core India Pvt. Ltd.					  *
	* Inputs Params:		Object										  *
	* Outputs:				Object										  *
	* Purpose:				To display records based on query			  *
	*																	  *
	* ******************************************************************* */	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		Query query = em.createQuery(" SELECT gm "	+ " FROM GeneralMasterHdrEBean gm");
		//Query query = em.createQuery("SELECT d FROM DailyTransactionSummaryHdrEBean d ORDER BY d.created_on DESC");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		

		return resultList;
	}
	
	/* ***************************************************************** *
	*																	 *
	* Method Name:			getByPK										 *
	* Date of Creation:		16-MAY-2012									 *
	* Author Name:			Data Core India Pvt. Ltd.					 *
	* Inputs Params:		Object										 *
	* Outputs:				Object										 *
	* Purpose:				To retrieve a particular record by primary	 * 
	* 						key											 *
	*																	 *
	* ****************************************************************** */	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		String[] pkValArry=(String[])obj;
		
		GeneralMasterHdrEBean generalMasterHdrEBean = new GeneralMasterHdrEBean();
		//generalMasterHdrEBean = em.find(GeneralMasterHdrEBean.class, (String)obj);
		generalMasterHdrEBean = em.find(GeneralMasterHdrEBean.class, pkValArry[0]);
		
		ModelUtil.loadData(generalMasterHdrEBean.getGeneralMasterDtl());
				
		return generalMasterHdrEBean;
	}

	/* ***************************************************************** *
	*																	 *
	* Method Name:			showForAdd									 *
	* Date of Creation:		03-MAY-2012									 *
	* Author Name:			Data Core India Pvt. Ltd..					 *
	* Inputs Params:		Object										 *
	* Outputs:				Object										 *
	* Purpose:				To display records based on query for Add	 *
	*																	 *
	* ****************************************************************** */
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT gm FROM GeneralHdrMasterEBean gm "
						+ " WHERE gm.created_by=?1 and gm.created_on >=?2 "
						+ " ORDER BY gm.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
	
	public Boolean checkUnique(GeneralMasterHdrEBean bean,String pageName)
	{
		ArrayList<Object> resultList= new ArrayList<Object>();
		if(pageName.equals("add"))
		{
			Query query = em
					.createQuery(" SELECT gm FROM GeneralMasterHdrEBean gm "
							+ " WHERE gm.tabtype=?1 ");
			query.setParameter(1, bean.getTabtype());
			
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
