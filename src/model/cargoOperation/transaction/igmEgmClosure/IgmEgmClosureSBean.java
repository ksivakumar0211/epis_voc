package model.cargoOperation.transaction.igmEgmClosure;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.calinf.CALINFHeaderEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class IgmEgmClosureSBean
 */
@Stateless
public class IgmEgmClosureSBean implements IgmEgmClosureSBeanRemote, IgmEgmClosureSBeanLocal {


	@PersistenceContext
	EntityManager em;	
	
	/**
     * Default constructor. 
     */
    public IgmEgmClosureSBean() {
        // TODO Auto-generated constructor stub
    }
    

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		IgmEgmClosureEBean exemptionEBean = (IgmEgmClosureEBean) obj;
				
		try {
			String closure_id = ModelUtil.getMaxValPK("PO_T_IGM_EGM_CLOSURE_CR","IGM_EGM_CLOSURE_ID","IEC/",10);
			
			exemptionEBean.setIgm_egm_closure_id(closure_id);
			//exemptionEBean.setActive_flag("Y");
			// Duplicate Checking has been added by Prosenjit on 05.12.2012,as instructed by Subhabrata da.
			//String duplicate = (String)checkFromDt(exemptionEBean);
			//if(duplicate == null)
			//{
				em.persist(exemptionEBean);
				em.flush();
				return new String[] { "success",closure_id};
			//}
			/*else
			{
				return new String[] { "err", " Duplicate Vessel Name." };
			}*/
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		IgmEgmClosureEBean exemptionEBean = (IgmEgmClosureEBean) obj;
		
		try {			
				em.merge(exemptionEBean);
				em.flush();
				return new String[] { "success",exemptionEBean.getIgm_egm_closure_id()};
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
		
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object delete(Object obj) {

		//String[] arr = (String[]) obj;
		IgmEgmClosureEBean exempEBean = new IgmEgmClosureEBean();
		try {
			exempEBean = em.find(IgmEgmClosureEBean.class, (String) obj);
			em.remove(exempEBean);
			em.flush();
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "ERR", e.getMessage() };
		}
		return null;

	}
	
	
    /*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		
		/** show() not needed as filteredSearch() has been used. **/
		/*String[] ob = (String[])obj;
		//String ob = (String)obj;
		
		String user = (String)ob[0];
		
		Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						//+ " WHERE c.del_flag =?1 " 
						+ " WHERE c.created_by=?2 "
						+ " ORDER BY c.created_on DESC ");				

		
//		query.setParameter(1, "N");
		query.setParameter(2, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;*/
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key for Edit
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		IgmEgmClosureEBean vccEBean = new IgmEgmClosureEBean();
		vccEBean = em.find(IgmEgmClosureEBean.class,(String) obj);
		
		//Vessel Name
		/*Query query1 = em
					.createQuery("SELECT v.vessel_name "
							+"FROM  VesselInfoViewEBean v "
							+"WHERE v.vessel_no = ?1 ");
		
		query1.setParameter(1, vccEBean.getVessel_no());
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> hl= (ArrayList<Object>) query1.getResultList();
				
		if(hl != null && !hl.isEmpty())
			vccEBean.setVesselNameDesc(hl.get(0).toString());*/
		
		return vccEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		27-APR-2012
	* Author Name:			Prosenjit Dutta.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query for Add
	*
	********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];

		/*Query query = em
				.createQuery(" SELECT c FROM VesselCargoCompletionEBean c "
						+"WHERE c.created_by=?1 and c.created_on >=?2 "
						+ " ORDER BY c.created_on DESC ");*/
		
		/** Query modified due to Transient field 'Vessel Name'. **/
		/*Query query = em
				.createQuery(" SELECT  v.vessel_name, e.imp_comp_date, e.exp_comp_date, e.vcc_id " +
						" FROM VesselCargoCompletionEBean e, VesselInfoViewEBean v "+
						" WHERE v.vessel_no = e.vessel_no "+
						" AND e.created_by=?1 and e.created_on >=?2 "+
						" ORDER BY e.created_on DESC ");*/
		Query query = em
				.createQuery(" SELECT i FROM IgmEgmClosureEBean i "+
						" WHERE i.created_by=?1 and i.created_on >=?2 "+
						" ORDER BY i.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		/*ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			VesselCargoCompletionEBean hdrBean=new VesselCargoCompletionEBean();
			
			hdrBean.setVesselNameDesc(result[0].toString());
			if(result[1] != null)
				hdrBean.setImp_comp_date_s(ModelUtil.dateTimeYYYYToString((Date)result[1]));
			if(result[2] != null)
				hdrBean.setExp_comp_date_s(ModelUtil.dateYYYYToString((Date)result[2]));	
			
			hdrBean.setVcc_id(result[3].toString());
			newList.add(hdrBean);
		}*/
		
		//return newList;

		return resultList;
	}
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		21-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String iaea = (String)ob[0];
		String cha = (String)ob[1];
		String vesName = (String)ob[2];
		String cargoName = (String)ob[3];
		String dclrNo = (String)ob[4];
		String dclrDate = (String)ob[5];
		String iaeaFlag = (String)ob[6];
		
		iaea  = "%" + (String)ob[0].toUpperCase() + "%";
		cha  = "%" + (String)ob[1].toUpperCase() + "%";
		vesName  = "%" + (String)ob[2].toUpperCase() + "%";
		cargoName  = "%" + (String)ob[3].toUpperCase() + "%";
		dclrNo  = "%" + (String)ob[4].toUpperCase() + "%";
		dclrDate  = "%" + (String)ob[5].toUpperCase() + "%";
		iaeaFlag  = "%" + (String)ob[6].toUpperCase() + "%";
		
		Query query = null;
		
		query = em.createQuery(" SELECT i.ia_ea_no,i.cha_name,v.vessel_name,v.cargo_cd_desc,i.igm_sb_cust_dclr_no,i.igm_sb_cust_dclr_date,v.application_type,i.igm_egm_closure_id " +
							" FROM IgmEgmClosureEBean i, IgmEgmViewEBean v "+
							" WHERE i.ia_ea_no=v.ia_ea_no AND i.cargo_cd=v.cargo_cd" +
							" AND UPPER(NVL(i.ia_ea_no,' ')) LIKE ?1 "+
							" AND UPPER(NVL(i.cha_name,' ')) LIKE ?2 "+
							" AND UPPER(NVL(v.vessel_name,' ')) LIKE ?3 "+
							" AND UPPER(NVL(v.cargo_cd_desc,' ')) LIKE ?4 "+
							" AND UPPER(NVL(i.igm_sb_cust_dclr_no,' ')) LIKE ?5 "+
							" AND UPPER(NVL(TO_CHAR(i.igm_sb_cust_dclr_date,'dd-MM-yyyy'),' ')) LIKE ?6"+ 
							" AND UPPER(NVL(v.application_type,' ')) LIKE ?7 "+
							" ORDER BY i.created_on DESC ");
		
			query.setParameter(1, iaea);
			query.setParameter(2, cha);
			query.setParameter(3, vesName);
			query.setParameter(4, cargoName);
			query.setParameter(5, dclrNo);
			query.setParameter(6, dclrDate);
			query.setParameter(7, iaeaFlag);
													
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			IgmEgmClosureEBean igmEgmHdr = new IgmEgmClosureEBean();
			
			igmEgmHdr.setIa_ea_no(result[0].toString());
			if(result[1]!=null)
				igmEgmHdr.setCha_name(result[1].toString());
			if(result[2]!=null)
				igmEgmHdr.setVesselNameDesc(result[2].toString());
			if(result[3]!=null)
				igmEgmHdr.setCargoNameDesc(result[3].toString());
			if(result[4]!=null)
				igmEgmHdr.setIgm_sb_cust_dclr_no(result[4].toString());
			//calinfHdr.setExpected_arrival_date((Date)result[5]);
			if(result[5]!=null)
				igmEgmHdr.setIgm_sb_cust_dclr_date_s(ModelUtil.dateYYYYToString((Date)result[5]));
			if(result[6]!=null)
				igmEgmHdr.setIaEaFlagDesc(result[6].toString());						
			
			igmEgmHdr.setIgm_egm_closure_id(result[7].toString());			//Pk field
			
			newList.add(igmEgmHdr);
		}
		
		return newList;
		
   		}


	@Override
	public Object lookUpVesselNo(Object obj) {
		
		Query query = em.createQuery("SELECT i FROM IgmEgmViewEBean i ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	
	public Object checkFromDt(Object obj){
		
//		IgmEgmClosureEBean vccEBean = (IgmEgmClosureEBean) obj;
//		
//		Query query = em
//				.createQuery(" SELECT e FROM IgmEgmClosureEBean e WHERE e.vessel_no = ?1 ");
//		
//		query.setParameter(1, vccEBean.getVessel_no());
//							
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		
//		if(resultList.size() > 0)
//			return "duplicate";
//		else
			return null;
	}


}
