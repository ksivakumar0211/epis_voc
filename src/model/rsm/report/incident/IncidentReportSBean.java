package model.rsm.report.incident;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.transaction.incidentEntry.IncidentBean;
import model.rsm.transaction.incidentEntry.IncidentEntryEBean;
import model.rsm.transaction.incidentEntry.IncidentEntryEBeanPK;
import model.rsm.util.EMail;
import model.rsm.util.FilteredSql;


@Stateless
public class IncidentReportSBean implements IncidentReportSBeanLocal, IncidentReportSBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public IncidentReportSBean() {
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
		
   		IncidentEntryEBean incidentReportEBean = (IncidentEntryEBean) obj;
   		
   				
   		try {
   			em.persist(incidentReportEBean);
   			em.flush();
   			return new String[] { "success", "..."};
   		} catch (Exception e) {
    			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}
   	}

   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		IncidentEntryEBean incidentEntryEBean = (IncidentEntryEBean) obj;
   		
   		try{
   			if((incidentEntryEBean.getIs_reported().equals("Yes")) && (incidentEntryEBean.getEmail_ids().trim().length() > 0)){
   				String smtpHost = "59.162.55.138"; //59.162.55.132
  				String to = incidentEntryEBean.getEmail_ids();
   				String cc = "susim.maiti@in.dclgroup.com";
   				String from = "susim.maiti@in.dclgroup.com";
   				String subject = "Report of incident on DG Handling";
   				String text = "Incident (Accident) Report on Dangerous Goods Handling";
   				
   				text = text + "\nDate: " + incidentEntryEBean.getIncident_date_s();
   				text = text + "\nUN Number of the DG: " + incidentEntryEBean.getImdg_un_no();
   				
   				if(incidentEntryEBean.getLocation_name() != null && incidentEntryEBean.getLocation_name().length() > 0){
   					text = text + "\nLocation: " + incidentEntryEBean.getLocation_name();
   				}
   				
   				if(incidentEntryEBean.getCargo_no() != null && incidentEntryEBean.getCargo_no().length() > 0)
   					text = text + "\nCargo: " + incidentEntryEBean.getCargo_no();
   				
   				if(incidentEntryEBean.getContainer_no() != null && incidentEntryEBean.getContainer_no().length() > 0)
   					text = text + "\nContainer No: " + incidentEntryEBean.getContainer_no();
   				
   				if(incidentEntryEBean.getEquipments_ids()!= null && incidentEntryEBean.getEquipments_ids().length() > 0)
   					text = text + "\nEquipments: " + incidentEntryEBean.getEquipments_ids();
   				
   				if(incidentEntryEBean.getCa_code_pcs()!= null && incidentEntryEBean.getCa_code_pcs().length() > 0)
   					text = text + "\nConsignment (as per PCS): " + incidentEntryEBean.getCa_code_pcs();
   				
   				if(incidentEntryEBean.getCa_code_agent()!= null && incidentEntryEBean.getCa_code_agent().length() > 0)
   					text = text + "\nConsignment (as per Agent): " + incidentEntryEBean.getCa_code_agent();
   				
   				
   				text = text + "\n Causes: " + incidentEntryEBean.getCauses();
   				text = text + "\n Remarks: " + incidentEntryEBean.getRemarks();
   				
   				
   				
   				
   				EMail.sendEmail(to, cc, from, subject, text, smtpHost);
   			
   				Calendar date = Calendar.getInstance();
   				String dateTime = date.get(Calendar.DAY_OF_MONTH) + "-" + (date.get(Calendar.MONTH) + 1) + "-" + date.get(Calendar.YEAR) + "  " + date.get(Calendar.HOUR_OF_DAY) + ":" + date.get(Calendar.MINUTE);
   				incidentEntryEBean.setReport_history(incidentEntryEBean.getReport_history() + " on " + dateTime);
   			}
   		}catch(Exception ex){
   			ex.printStackTrace();
   			incidentEntryEBean.setIs_reported("No");
   			incidentEntryEBean.setReport_history(incidentEntryEBean.getReport_history() + "</br> Send mail error");
   		}
   		
   		try {
   			em.merge(incidentEntryEBean);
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
   			String[] arr = (String[]) obj;
   	   		
   			IncidentEntryEBean incidentReportEBean = new IncidentEntryEBean();
   	   		incidentReportEBean = em.find(IncidentEntryEBean.class, new IncidentEntryEBeanPK(arr[0], arr[1]));
  			if(incidentReportEBean != null)
			{
			    em.remove(incidentReportEBean);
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
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
 
   		Query query = em
   				.createQuery(" SELECT p FROM IncidentReportEBean p "
   						//+ " WHERE p.modified_by = '" + (String)obj+ "'"
   						);
   		
     		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		14-May-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		String[] arr = (String[]) obj;
   		
   		IncidentEntryEBean incidentReportEBean = new IncidentEntryEBean();
   		incidentReportEBean = em.find(IncidentEntryEBean.class, new IncidentEntryEBeanPK(arr[0], arr[1]));
   					
   		return incidentReportEBean;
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
  		
   		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM IncidentReportEBean c "
						+ " WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query
   				.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			duplicatePK
	* Date of Creation:		14-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Boolean
	* Purpose:				To check duplicate pk in DataBase.
	*
	********************************************************************/
	public Boolean duplicatePK(Object obj){
		IncidentEntryEBean bean = (IncidentEntryEBean)obj;
		IncidentEntryEBean incidentReportEBean = em.find(IncidentEntryEBean.class, new IncidentEntryEBeanPK(bean.getVcn(), bean.getImdg_un_no()));
		if(incidentReportEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "IncidentEntryEBean", em);
	}
	
	@Override
	public Object multiLookupEmailIds(Object obj) {
				
		if(obj != null)
		{
			@SuppressWarnings("rawtypes")
			ArrayList logSheetList = (ArrayList)obj;
			
			for(int ctr = 0;logSheetList != null && ctr < logSheetList.size();ctr++)
			{
				IncidentEntryEBean logSheetReconciliationEBean = (IncidentEntryEBean)logSheetList.get(ctr);
				
			}
		}
		
		String queryStr = "SELECT p FROM EmergencyPhoneNoEBean p ";
		Query query = em.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
	}

	@SuppressWarnings("unused")
	@Override
	public Object getConsignment(String un_no, String vcn) {
		DGShiftingEBean dgShiftEBean= em.find(DGShiftingEBean.class, new DGShiftingEBeanPK(vcn,un_no));
		IncidentBean ib=new IncidentBean();
		if(dgShiftEBean!=null)
		{
			ib.setCa_code_agent(dgShiftEBean.getCa_code_agent());
			ib.setCa_code_pcs(dgShiftEBean.getCa_code_pcs());
		}
		return ib;
	}

}
