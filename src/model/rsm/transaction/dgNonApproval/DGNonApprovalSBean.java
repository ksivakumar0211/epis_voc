package model.rsm.transaction.dgNonApproval;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import controller.rsm.transaction.dgNonApproval.DGNonApprovalAction;

import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.util.EMail;
import model.rsm.util.FilteredSql;

@Stateless
public class DGNonApprovalSBean implements DGNonApprovalSBeanLocal, DGNonApprovalSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public DGNonApprovalSBean() {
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
   			DGShiftingEBean dgNonApprovalEBean = em.find(DGShiftingEBean.class, pk);
			if(dgNonApprovalEBean != null)
			{
			    em.remove(dgNonApprovalEBean);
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
   				.createQuery("SELECT p FROM DGShiftingEBean p where p.approval_marine_dept ='No' order by p.vcn"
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
   	
   	public Object getByValuesDGShiftingEBean(Object obj) {
 	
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
   	
   	public Object getByValuesDGNonApprovalEBean(Object obj) {
   	 	
   		DGShiftingEBean dgSelected = (DGShiftingEBean) obj;
   		
   		String sql = "SELECT p FROM DGNonApprovalEBean p Where p.vcn = '"+ dgSelected.getVcn()+ "'";
   		
  			
   		if(dgSelected.getImdg_un_no().length() > 0)
   			sql = sql + " AND p.imdg_un_no = '"+ dgSelected.getImdg_un_no()+ "'";
   			   			
   		if(dgSelected.getCa_code_pcs().length() > 0)
   			sql = sql + " AND p.ca_code_pcs = '"+ dgSelected.getCa_code_pcs()+ "'";
   		
   		if(dgSelected.getCa_code_agent().length() > 0)
   			sql = sql + " AND p.ca_code_agent = '"+ dgSelected.getCa_code_agent()+ "'";
   					
    	Query query = em.createQuery(sql);
   		ArrayList<Object> resultList = (ArrayList<Object>)query.getResultList();
   		if(resultList.size() > 0){
   			DGNonApprovalEBean dgNonApprovalEBean = (DGNonApprovalEBean)resultList.get(0);
   			return dgNonApprovalEBean;
   		}
    	return null;
   	}
   	
   	public Object addOrUpdate(Object obj) {
    		
   		DGNonApprovalEBean dgNonApprovalEBean = (DGNonApprovalEBean)obj;

   		boolean mail_sent = false;
   		try{
   			if(dgNonApprovalEBean.getMail_sent().equals("Yes")){
   				String smtpHost = "59.162.55.138"; //59.162.55.132
  				String to = "susim.maiti@in.dclgroup.com";
  				
  				if(dgNonApprovalEBean.getAgent_email_id() != null && dgNonApprovalEBean.getAgent_email_id().length() > 0){
  					to = to + ";" + dgNonApprovalEBean.getAgent_email_id();
  				}
  				
  				if(dgNonApprovalEBean.getMarine_dept_email_id() != null && dgNonApprovalEBean.getMarine_dept_email_id().length() > 0){
  					to = to + ";" + dgNonApprovalEBean.getMarine_dept_email_id();
  				}
  				
  				if(dgNonApprovalEBean.getFire_n_safety_dept_email_id() != null && dgNonApprovalEBean.getFire_n_safety_dept_email_id().length() > 0){
  					to = to + ";" + dgNonApprovalEBean.getFire_n_safety_dept_email_id();
  				}
  				
   				String cc = "susim.maiti@in.dclgroup.com";
   				String from = "susim.maiti@in.dclgroup.com";
   				String subject = "DG (" + dgNonApprovalEBean.getImdg_un_no()+ ") Not Approved";
   				String text = "DG (" + dgNonApprovalEBean.getImdg_un_no()+ ") Not Approved";
   				
				if(dgNonApprovalEBean.getCa_code_pcs()!= null && dgNonApprovalEBean.getCa_code_pcs().length() > 0)
   					text = text + "\nConsignment (as per PCS): " + dgNonApprovalEBean.getCa_code_pcs();
   				
   				if(dgNonApprovalEBean.getCa_code_agent()!= null && dgNonApprovalEBean.getCa_code_agent().length() > 0)
   					text = text + "\nConsignment (as per Agent): " + dgNonApprovalEBean.getCa_code_agent();
  
   				text = text + "\nRemarks: " + dgNonApprovalEBean.getRemarks();
   				
   				EMail.sendEmail(to, cc, from, subject, text, smtpHost);
   				mail_sent = true;
   				Calendar date = Calendar.getInstance();
   				String dateTime = date.get(Calendar.DAY_OF_MONTH) + "-" + (date.get(Calendar.MONTH) + 1) + "-" + date.get(Calendar.YEAR) + "  " + date.get(Calendar.HOUR_OF_DAY) + ":" + date.get(Calendar.MINUTE);
   				dgNonApprovalEBean.setMail_sent_history(dgNonApprovalEBean.getMail_sent_history() + " on " + dateTime);
   			}
   		}catch(Exception ex){
   			ex.printStackTrace();
   			dgNonApprovalEBean.setMail_sent("No");
   			dgNonApprovalEBean.setMail_sent_history(dgNonApprovalEBean.getMail_sent_history() + "</br> Send mail error");
   		}
   		
   		DGNonApprovalEBeanPK pk = new DGNonApprovalEBeanPK(dgNonApprovalEBean.getVcn(), dgNonApprovalEBean.getImdg_code_or_page_no(),dgNonApprovalEBean.getImdg_un_no());
   		try{
   			DGNonApprovalEBean oldBean = em.find(DGNonApprovalEBean.class, pk);
   			 if(oldBean != null){
   				 if(mail_sent){
   					dgNonApprovalEBean.setMail_sent_history(dgNonApprovalEBean.getMail_sent_history() + "</br>" + oldBean.getMail_sent_history()); 
   				 }else{
   					dgNonApprovalEBean.setMail_sent_history(dgNonApprovalEBean.getMail_sent_history());
   				 }
   				 
   				 em.merge(dgNonApprovalEBean);
   				 em.flush();
   			 }else{
   				em.persist(dgNonApprovalEBean);
   	   			em.flush();
   			 }
   		}
   		catch(Exception ex){
   	   		ex.printStackTrace();	
  		}
   		return dgNonApprovalEBean;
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
		int size = columnsValue.length;
		for(int i = 0; i < size; i++){
			if(columnsName[i].equals("approval_marine_dept")){
				columnsValue[i] = "No";
			}
		}
		return FilteredSql.filteredShow(columnsName, columnsValue, "DGShiftingEBean", em);
	}

}
