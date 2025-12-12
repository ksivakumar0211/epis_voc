package model.vessel.transaction.currencyExchangeRate;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.cargoOperation.master.gatePassLicenceRate.GatePassLicenceRateEBean;
import model.util.ModelUtil;



/**
 * Session Bean implementation class VesselSailOutSBean
 */
@Stateless
public class CurrencyExchangeRateSBean implements CurrencyExchangeRateSBeanLocal,CurrencyExchangeRateSBeanRemote
{
	
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public CurrencyExchangeRateSBean() {
        // TODO Auto-generated constructor stub
    }
	
    /*********************************************************************
   	*
   	* Method Name:			showForCurrencyExchangeRate
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	@Override
	public Object showForCurrencyExchangeRate(Object obj) {
		// TODO Auto-generated method stub

   		Object[] ob1 = (Object[]) obj;
   		String user = (String) ob1[0];
   		Date userLastLogindate = (Date) ob1[1];

   		Query query = em
   				.createQuery(" SELECT c FROM CurrencyExchangeRateEBean c "
   						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
   						+ " ORDER BY c.exchange_date DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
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
		CurrencyExchangeRateEBean currencyExchangeRateEBean = (CurrencyExchangeRateEBean) obj;
   		String exchange_sl_no= ModelUtil.getMaxValPK("VS_T_USD_EXCHANGE_RATE","EXCHANGE_SL_NO","",1); 
   		try {
   			currencyExchangeRateEBean.setDel_flag("N");
   			if(currencyExchangeRateEBean.getExchange_sl_no().equals(""))
   			{
   				currencyExchangeRateEBean.setExchange_sl_no(exchange_sl_no);
   				em.persist(currencyExchangeRateEBean);
	   			em.flush();
   			}
   			else
   			{   
	   			em.merge(currencyExchangeRateEBean);
	   			em.flush();
   			}
   			return new String[] { "success",currencyExchangeRateEBean.getExchange_sl_no()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
				if (eMsg != null && eMsg.contains("ORA-00001"))
				{
					 eMsg="Duplicate Record Found In The System";	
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
   		}//end of try-catch block.
   		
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
		// TODO Auto-generated method stub
//		Query query = em
//   				.createQuery(" SELECT c FROM CurrencyExchangeRateEBean c "
//   			//			+ " WHERE p.del_flag =?1 " 
////   						+ " c.created_by=?2 "
//   						+ " ORDER BY c.exchange_sl_no ");
//   		
////   		query.setParameter(1, "N");
////   		query.setParameter(2, obj);
//   		
//   		@SuppressWarnings("unchecked")
//   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//
//   		return resultList;
		return null;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on filtered query
   	*
   	********************************************************************/	
	@Override
	public Object filteredShow(Object ob) 
	{
		String[] obj = (String[])ob;
		
		String exchangerate = "%" + (String)obj[0].toUpperCase() + "%";
		String exchangedate = "%" + (String)obj[1].toUpperCase() + "%";
//		String createdBy=(String)obj[2];
		
		String q="SELECT c " +
				"FROM CurrencyExchangeRateEBean c " +
				"WHERE NVL(UPPER(c.exchange_rate),' ') LIKE ?1 " +
				"AND NVL(UPPER(TO_CHAR(c.exchange_date,'dd-MM-yyyy HH24:mi')),' ') LIKE ?2 " +
			//	"AND c.created_by=?3 " +
				"ORDER BY c.exchange_date DESC "; // Priyanka Added
		
		Query query = em.createQuery(q);
		
		query.setParameter(1, exchangerate);
		query.setParameter(2, exchangedate);
	//	query.setParameter(3, createdBy);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}

	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-APR-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		CurrencyExchangeRateEBean currencyExchangeRateEBean = new CurrencyExchangeRateEBean();
		currencyExchangeRateEBean = em.find(CurrencyExchangeRateEBean.class,(String) obj);
   					
   		return currencyExchangeRateEBean;
		
	}
	
		
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		22-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Oracle error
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
//------------------------------ No work Method of IGeneric---------------------------------------------------
/*************************************************************************************************************	
 ************************************************************************************************************/
//------------------------------------------------------------------------------------------------------------
	
	
	/*
	 * 
	 * (non-Javadoc)
	 * @see model.util.IGenericSBean#add(java.lang.Object)
	 */
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*
	 * 
	 * (non-Javadoc)
	 * @see model.util.IGenericSBean#delete(java.lang.Object)
	 */
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	
public Boolean checkForDuplicateDate(Object obj){
		
	CurrencyExchangeRateEBean currencyExchangeRateEBean = (CurrencyExchangeRateEBean) obj;
		
		Query query = em
				.createQuery(" SELECT e FROM CurrencyExchangeRateEBean e WHERE e.exchange_date = ?1 ");
		
		query.setParameter(1, currencyExchangeRateEBean.getExchange_date());
							
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size() > 0)
			return true;
		else
			return false;
	}
	
}
