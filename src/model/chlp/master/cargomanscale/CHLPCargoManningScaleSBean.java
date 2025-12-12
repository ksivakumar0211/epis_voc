/*********************************************************************
*
* File Name:				CHLPCargoManningScaleSBean.java
* Date of Creation:		    17-MAY-2012
* Author Name:				Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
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

package model.chlp.master.cargomanscale;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CHLPCargoManningScaleSBean
 */
@Stateless
public class CHLPCargoManningScaleSBean implements CHLPCargoManningScaleSBeanRemote, CHLPCargoManningScaleSBeanLocal {

	@PersistenceContext
	EntityManager em;

    /**
     * Default constructor. 
     */
    public CHLPCargoManningScaleSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CHLPCargoManningScaleHeaderEBean manScaleHeaderEBean = (CHLPCargoManningScaleHeaderEBean) obj;
		Query query = null;
		try {
			query = em.createQuery(" SELECT c FROM CHLPCargoManningScaleHeaderEBean c "
					+ " WHERE c.manning_cargo_type=?1 and c.operation_cd=?2 and c.act_deact_flag =?3 ");
			query.setParameter(1, manScaleHeaderEBean.getManning_cargo_type());
			query.setParameter(2, manScaleHeaderEBean.getOperation_cd());
			query.setParameter(3, "N");

			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query
					.getResultList();
			if (resultList.size() > 0) {
				return new String[] { "duplicate", manScaleHeaderEBean.getCargoDesc() + " For Operation : " + manScaleHeaderEBean.getOperationDesc()};
			}
			
			String manScaleId = ModelUtil.getMaxValPK("CHLP_MH_CARGO_MAN_SCAL_DTLS",
					"MANNING_SCALE_ID", "MS/", 10);

			manScaleHeaderEBean.setManning_scale_id(manScaleId);

			manScaleHeaderEBean.setAct_deact_flag("N");

			// Detail

			if (manScaleHeaderEBean.getManScaleDetail() != null) {
				@SuppressWarnings("rawtypes")
				ArrayList manScaleDetaillList =  (ArrayList) manScaleHeaderEBean.getManScaleDetail();
				
				for (int ctr = 0;manScaleDetaillList != null && ctr < manScaleDetaillList.size();ctr++) {
					CHLPCargoManningScaleDetailEBean manScaleDetailEBean = (CHLPCargoManningScaleDetailEBean) manScaleDetaillList.get(ctr);
					manScaleDetailEBean.setManning_scale_id(manScaleHeaderEBean.getManning_scale_id());
					manScaleDetailEBean.setAct_deact_flag("N");
					manScaleDetailEBean.setCreated_by(manScaleHeaderEBean.getCreated_by());
					manScaleDetailEBean.setCreated_on(new Date());
				}
			}			
			
			em.persist(manScaleHeaderEBean);
			em.flush();

			return new String[] { "success",
					manScaleHeaderEBean.getManning_scale_id() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/			    	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CHLPCargoManningScaleHeaderEBean manScaleHeaderEBean = (CHLPCargoManningScaleHeaderEBean) obj;

		try {

			String manScaleId = manScaleHeaderEBean.getManning_scale_id();

			// Detail
			@SuppressWarnings("rawtypes")
			ArrayList manScaleDetaillList =  (ArrayList) manScaleHeaderEBean.getManScaleDetail();
			if (manScaleDetaillList != null) {				
				for (int ctr = 0;manScaleDetaillList != null && ctr < manScaleDetaillList.size();ctr++) {
					CHLPCargoManningScaleDetailEBean manScaleDetailEBean = (CHLPCargoManningScaleDetailEBean) manScaleDetaillList.get(ctr);
					if(manScaleDetailEBean.getManning_scale_id() == null || manScaleDetailEBean.getManning_scale_id().equals(""))
					{
					  manScaleDetailEBean.setManning_scale_id(manScaleId);
					  manScaleDetailEBean.setAct_deact_flag("N");
					}
				    if(manScaleHeaderEBean.getAct_deact_flag().equalsIgnoreCase("Y")){
					manScaleDetailEBean.setAct_deact_flag("Y");
				    }else{
				    manScaleDetailEBean.setAct_deact_flag("N");	
				    }
					
				}
			}
			em.merge(manScaleHeaderEBean);
			em.flush();

			return new String[] { "success", manScaleId };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
// Commented by Ayan		
//		Query query = em
//				.createQuery(" SELECT cms " 
//						+ " FROM CHLPCargoManningScaleHeaderEBean cms "
//				//		+ " WHERE cms.act_deact_flag = ?1 "
//						+ " ORDER BY cms.created_on DESC ");
		
//		query.setParameter(1, "N");
// Commented by Ayan	
		
		
		Query query = em
				.createQuery( " SELECT cms " 
							+ " FROM CHLPCargoManningScaleHeaderEBean cms " 
							+ " LEFT JOIN cms.cargoEBean cargo " 
							+ " LEFT JOIN cms.operationEBean op "
							+ " ORDER BY cargo.cargo_cd_desc,op.operation_desc ");  // Changed by Ayan
		

		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/		
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		CHLPCargoManningScaleHeaderEBean  manScaleHeaderEBean  = new CHLPCargoManningScaleHeaderEBean();
		manScaleHeaderEBean = em.find(CHLPCargoManningScaleHeaderEBean.class, (String) obj);	
		ModelUtil.loadData(manScaleHeaderEBean.getManScaleDetail());
		return manScaleHeaderEBean;		
	}
    
    /*********************************************************************
	*
	* Method Name:			populateDesignationLookup
	* Date of Creation:		17-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/
	@Override
	public Object populateDesignationLookup() {

//		Query query = em.createQuery(" SELECT distinct desig.designation_id,desig.designation_name FROM CHLPDesignationEBean desig,CHLPDepartmentEBean d,CHLPEmployeeEBean e  " +
//                " WHERE desig.act_deact_flag = ?1 " +
//                " AND desig.designation_name != 'On Board Supervisor' " +
//                " AND d.department_id = '00000001' " +
//                " AND e.department_id = d.department_id " +
//                " AND e.designation_id = desig.designation_id " +
//                " ORDER BY desig.created_on DESC ");
//		query.setParameter(1, "N");
		
		/* Commented by Soumita on 15.02.2017 for manual allocation of OBS and MAISTRY at vessel level */
		//Query query = em
		//		.createQuery(" SELECT desig FROM CHLPDesignationVWEBean desig WHERE desig.short_desg <> 'OBS' ");

		/* Added by Soumita on 15.02.2017 for manual allocation of OBS and MAISTRY at vessel level */
		Query query = em
				.createQuery(" SELECT desig FROM CHLPDesignationVWEBean desig ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
		
	}

    /*********************************************************************
	*
	* Method Name:			populateCargoTypeLookup
	* Date of Creation:		09-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/	
	@Override
	public Object populateCargoTypeLookup() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT cargo FROM CargoEBean cargo where cargo.del_flag <> 'Y' ORDER BY cargo_cd_desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populateRelieverLookup
	* Date of Creation:		22-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/		
	@Override
	public Object populateRelieverLookup() {
		// TODO Auto-generated method stub
		Query query = em
				.createQuery(" SELECT rel FROM CHLPCombDesigViewEBean rel ORDER BY sl_no desc ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

    /*********************************************************************
	*
	* Method Name:			populateDesignationLookup
	* Date of Creation:		27-AUG-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get LOV of from DataBase.
	*
	********************************************************************/	
	@Override
	public Object populateCargoOperationLookup(Object ob) {
		// TODO Auto-generated method stub
		String cargoCd=ob.toString();
		Query query = em
				.createQuery(" SELECT opr FROM CHLPCargoOperationEBean opr WHERE opr.cargo_cd=?1 ORDER BY  opr.operation_desc asc  ");

		query.setParameter(1, cargoCd);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;		
	}

}
