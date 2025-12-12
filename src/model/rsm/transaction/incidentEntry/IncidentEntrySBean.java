package model.rsm.transaction.incidentEntry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.Id;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Transient;

import model.equipment.application.equipmentRequisition.EquipmentVcnIndentVWEBean;
import model.rsm.master.dgDescription.DGDescriptionEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBean;
import model.rsm.transaction.dgShiftingEBean.DGShiftingEBeanPK;
import model.rsm.util.FilteredSql;


@Stateless
public class IncidentEntrySBean implements IncidentEntrySBeanLocal, IncidentEntrySBeanRemote{
	@PersistenceContext
	EntityManager em;
    /**
     * Default constructor. 
     */
    public IncidentEntrySBean() {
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
		
   		IncidentEntryEBean incidentEntryEBean = (IncidentEntryEBean) obj;
   		
   				
   		try {
   			//SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy HH:mm");
   			//incidentEntryEBean.setIncident_date(format.parse(incidentEntryEBean.getIncident_date_s()));
   			em.persist(incidentEntryEBean);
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
   	   		
   	   		IncidentEntryEBean incidentEntryEBean = new IncidentEntryEBean();
   	   		incidentEntryEBean = em.find(IncidentEntryEBean.class, new IncidentEntryEBeanPK(arr[0], arr[1]));
  			if(incidentEntryEBean != null)
			{
			    em.remove(incidentEntryEBean);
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
   				.createQuery(" SELECT p FROM IncidentEntryEBean p "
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
   		
   		IncidentEntryEBean incidentEntryEBean = new IncidentEntryEBean();
   		incidentEntryEBean = em.find(IncidentEntryEBean.class, new IncidentEntryEBeanPK(arr[0], arr[1]));
   					
   		return incidentEntryEBean;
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
				.createQuery(" SELECT c FROM IncidentEntryEBean c "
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
		IncidentEntryEBean incidentEntryEBean = em.find(IncidentEntryEBean.class, new IncidentEntryEBeanPK(bean.getVcn(), bean.getImdg_un_no()));
		if(incidentEntryEBean != null){
			return true;
		}
		return false;
	}
	
	@Override
	public Object filteredShow(String[] columnsName, String[] columnsValue) {
		return FilteredSql.filteredShow(columnsName, columnsValue, "IncidentEntryEBean", em);
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getAllUnNumber() {
		
		
		Query query=em.createQuery("SELECT p FROM DGDescriptionEBean p ");
   	   	ArrayList<DGDescriptionEBean> resultList = (ArrayList<DGDescriptionEBean>) query.getResultList();
   		
   		return resultList;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getAllVCN(String un_no) {
		
		ArrayList<IncidentBean> incidentBeans=new ArrayList<IncidentBean>();
		DGShiftingEBean dgShiftEBean =null;
		
		Query query = em.createQuery(" SELECT e FROM EquipmentVcnIndentVWEBean e " );
		
		ArrayList<EquipmentVcnIndentVWEBean> resultList = (ArrayList<EquipmentVcnIndentVWEBean>) query.getResultList();
		for(EquipmentVcnIndentVWEBean view:resultList)
		{
			IncidentBean ib=new IncidentBean();
			dgShiftEBean= em.find(DGShiftingEBean.class, new DGShiftingEBeanPK(view.getCalinv_vcn(),un_no));
			if(dgShiftEBean!=null)
			{
				
				ib.setCa_code_agent(dgShiftEBean.getCa_code_agent());
				ib.setCa_code_pcs(dgShiftEBean.getCa_code_pcs());
			}
			
			ib.setVcn(view.getCalinv_vcn());
			ib.setVesselName(view.getVessel_name());
			
			incidentBeans.add(ib);
		}
		
		

		return incidentBeans;
		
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
