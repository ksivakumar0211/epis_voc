package model.vessel.report.incomeCodeWiseTransactionDetail;

import java.util.ArrayList;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class FinalBillReportSBean
 */
@Stateless
public class IncomeCodeWiseTransactionDetailSBean implements IncomeCodeWiseTransactionDetailSBeanRemote, IncomeCodeWiseTransactionDetailSBeanLocal{
	
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public IncomeCodeWiseTransactionDetailSBean() {
        // TODO Auto-generated constructor stub
    }
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateGLCodeLookup
	* Date of Creation:		09-SEP-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateGLCodeLookup(Object object) {
		// TODO Auto-generated method stub
		
		Query query = em
			.createNativeQuery("Select 'All' gl_code,'All' gl_code_desc "
				+ " from dual "
				+ " union "
				+ " select distinct " 
				+ " GL_CODE,GL_DESCRIPTION "
				+ " from GN_GLCODE_WISE_REPORT_VW "
				+ " order by 1,2 ");
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<GLCodeDescHolderPojo> list = new ArrayList<GLCodeDescHolderPojo>();
		for(int ctr=0;ctr<resultList.size();ctr++) list.add((GLCodeDescHolderPojo)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(ctr),new String[]{"gl_code","gl_code_desc"},GLCodeDescHolderPojo.class.getName()));				
		return list;
	}

}
