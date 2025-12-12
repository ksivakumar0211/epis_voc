package model.rsm.transaction.dgNotification;

import java.util.ArrayList;
import java.util.Calendar;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Table;

import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.util.EMail;
import model.rsm.util.FilteredSql;

@Stateless
public class DGNotificationSBean implements DGNotificationSBeanLocal, DGNotificationSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public DGNotificationSBean() {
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
   			
   			try{
   	   			if(dgShiftingEBean.getActive_notification().equals("Yes")){
   	   				String smtpHost = "59.162.55.138"; //59.162.55.132
   	  				String to = dgShiftingEBean.getEmail_ids();
   	   				String cc = "susim.maiti@in.dclgroup.com;" + dgShiftingEBean.getEmail_ids();
   	   				String from = "susim.maiti@in.dclgroup.com";
   	   				String subject = "DG Notifiction for UN - " + dgShiftingEBean.getImdg_un_no() + " and VCN - " + dgShiftingEBean.getVcn();
   	   				String text = "This is a DG Notifiction mail for" 
   	   				+ " UN No - " + dgShiftingEBean.getImdg_un_no()
   	   				+ ",\nVCN -" + dgShiftingEBean.getVcn()
   	   				+ ",\nVoyage - " + dgShiftingEBean.getImport_or_export()
   	   				+ ",\nLocation - " + dgShiftingEBean.getLocation_name();
   	   				
   	   			if(dgShiftingEBean.getCa_code_pcs()!= null && dgShiftingEBean.getCa_code_pcs().length() > 0)
   					text = text + "\nConsignment (as per PCS): " + dgShiftingEBean.getCa_code_pcs();
   				
   				if(dgShiftingEBean.getCa_code_agent()!= null && dgShiftingEBean.getCa_code_agent().length() > 0)
   					text = text + "\nConsignment (as per Agent): " + dgShiftingEBean.getCa_code_agent();
   				
   				text = text +  ",\nNotification Remarks - " + dgShiftingEBean.getNotification_remarks();
  
  
   	   				EMail.sendEmail(to, cc, from, subject, text, smtpHost);
   	   			
   	   				//Calendar date = Calendar.getInstance();
   	   				//String dateTime = date.get(Calendar.DAY_OF_MONTH) + "-" + (date.get(Calendar.MONTH) + 1) + "-" + date.get(Calendar.YEAR) + "  " + date.get(Calendar.HOUR_OF_DAY) + ":" + date.get(Calendar.MINUTE);
   	   			}
   	   		}catch(Exception ex){
   	   			ex.printStackTrace();
   	   			return new String[] { "err", ex.getMessage() };
   	   		}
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
   			DGShiftingEBean dgNotificationEBean = em.find(DGShiftingEBean.class, pk);
			if(dgNotificationEBean != null)
			{
			    em.remove(dgNotificationEBean);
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
 
   		Query query = em
   				.createQuery("SELECT p FROM DGShiftingEBean p order by p.vcn"
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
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
	
	public Object getAllLocationMaster(){
		//@Table(name="VS_MH_LOCMASTER") 
		Query query = em.createQuery("SELECT p FROM LocationEBean p order by p.location_name");
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		return resultList;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "DGShiftingEBean", em);
	}
	
	

}
