package model.cargoOperation.transaction.depositAccount;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.manualEntryReqcac.ManEntryReqcacEBean;
import model.portOperation.transaction.rentRequisition.Party2VwEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class DepositAccountSBean
 */
@Stateless
public class DepositAccountSBean implements DepositAccountSBeanRemote, DepositAccountSBeanLocal {

    /**
     * Default constructor. 
     */
	@PersistenceContext
	EntityManager em;
	
    public DepositAccountSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		11-MARCH-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) 
	{
		// TODO Auto-generated method stub
		
		DepositAccountEBean depositEBean = (DepositAccountEBean) obj;
		
		try
		{	
			String processId = this.getProcessId();
			depositEBean.setTrans_no(processId);
			depositEBean.setTrans_date(new Date());
			em.persist(depositEBean);
			em.flush();
			return new String[] { "success",depositEBean.getTrans_no()};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
    
	/*********************************************************************
   	*
   	* Method Name:			getProcessId
   	* Date of Creation:		30-OCT-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To automatic generation of CFS No.
   	*
   	********************************************************************/
	private String getProcessId() {
		
		try {
			String query="Select GN_TRAN_PRIMARY_KEY_GEN_FN('DNO','PO_TH_DEPOSIT_ACCOUNT','TRANS_NO',4) from dual";
			Query q=em.createNativeQuery(query);
			@SuppressWarnings("rawtypes")
			ArrayList valueList=(ArrayList) q.getResultList();
			return valueList.get(0).toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}

	
    }
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		11-MARCH-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) 
	{
		DepositAccountEBean depositEBean = (DepositAccountEBean) obj;
		
		try {
			em.merge(depositEBean);
			em.flush();
			return new String[] { "success",depositEBean.getTrans_no()};
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	} 
    
	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		11-MARCH-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) 
	{				
		DepositAccountEBean depositEBean = new DepositAccountEBean();
		depositEBean = em.find(DepositAccountEBean.class,(String) obj);
		
		//***Start of Agent Category modified on 07.05.2013 by prosenjit
		Query subQuery1 = em.createQuery(" SELECT DISTINCT p.agent_category FROM Party2VwEBean p " +
				"WHERE p.party_cd = ?1 " );
				
		subQuery1.setParameter(1, depositEBean.getAgent_code());
		@SuppressWarnings("unchecked")
		ArrayList<Object> subQryResultList1 = (ArrayList<Object>) subQuery1.getResultList();
		if(subQryResultList1.size()>0){
			depositEBean.setAgentCategory(subQryResultList1.get(0).toString());
		}
		//***End of Agent Category modified on 07.05.2013
		
		//***Start of Vessel Name modified on 07.05.2013 by prosenjit
		Query subQuery2 = em.createQuery(" SELECT DISTINCT v.vessel_name "+
				"FROM VesselInfoEndorsementViewEBean v " +
				"WHERE v.vessel_no = ?1 " );
				
		subQuery2.setParameter(1, depositEBean.getVessel_no());
		@SuppressWarnings("unchecked")
		ArrayList<Object> subQryResultList2 = (ArrayList<Object>) subQuery2.getResultList();
		if(subQryResultList2.size()>0){
			depositEBean.setVessel_name(subQryResultList2.get(0).toString());
		}
		//***End of Vessel Name modified on 07.05.2013
					
		return depositEBean;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		11-MARCH-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub

   		Query query = em
				.createQuery(" SELECT r " 
						+ " FROM DepositAccountEBean r "						
						+ " WHERE r.created_by = ?1 "
						+ " ORDER BY r.trans_no DESC ");
		query.setParameter(1, (String)obj);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
   	}
	
   	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		11-MARCH-2013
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
		String zone = (String) ob1[2];

		Query query = em
				.createQuery(" SELECT r " 
						+ " FROM DepositAccountEBean r "
						+ " WHERE r.created_by=?1 " 
						+ " AND r.created_on >=?2 "
						+ " AND r.zone_id = ?3 "
						+ " ORDER BY r.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		query.setParameter(3, zone);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
    
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		11-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	 @Override
		public Object filteredShow(Object ob) {
			// TODO Auto-generated method stub
			
			String[] param = (String[])ob;
			
			String trans_no="%"+param[0]+"%";
			String trans_date="%"+param[1]+"%";
			String agent_code="%"+param[2]+"%";
			String vessel_no="%"+param[3]+"%";
			String agentCategory="%"+param[4]+"%";
			String zone="%"+param[6]+"%";
			
			/* Commented By Soumita */
			/*String s=" select a  " +
					 " from DepositAccountEBean a" +
					 " where nvl(a.trans_no,' ') like ?1 " +
					 " and nvl(a.trans_date,' ') like ?2 " +
					 " and nvl(a.agent_code,' ') like ?3 " +
					 " and nvl(a.vessel_no,' ')like ?4 " +
					 " order by a.created_on ";*/
		
			/* Added By Soumita; Modified by Prosenjit on 07.05.2013. */
			String s=" select a.trans_no,a.trans_date,p.agent_nm, a.vessel_no, a.agent_category   " +
					 " from DepositAccountEBean a, Party2VwEBean p" +
					 " where a.agent_code = p.party_cd " +
					 " and a.agent_category=p.agent_category "+
					 " AND nvl(UPPER(a.trans_no),' ') like ?1 " +
					 " and nvl(UPPER(TO_CHAR(a.trans_date,'dd-MM-yyyy HH24:mi')),' ') like ?2 " +
					 " and nvl(UPPER(p.agent_nm),' ') like ?3 " +
					 " and nvl(UPPER(a.vessel_no),' ')like ?4 " +
					 " and nvl(UPPER(a.agent_category),' ') like ?6 " +
					 " and a.zone_id like ?5"+
					 " order by a.created_on desc ";

			
			Query query = em.createQuery(s);
			query.setParameter(1, trans_no);
			query.setParameter(2, trans_date);
			query.setParameter(3, agent_code);
			query.setParameter(4, vessel_no);
			query.setParameter(5, zone);
			query.setParameter(6, agentCategory);
			
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			ArrayList<Object> newList=new ArrayList<Object>();
			for(int i=0;i<resultList.size();i++)
			{
				Object[] result=(Object[]) resultList.get(i);
				DepositAccountEBean depositEBean = new DepositAccountEBean();
				
				depositEBean.setTrans_no(result[0].toString());			//Pk field 
				//manEBean.setCreated_on((Date)result[1]);
				depositEBean.setTrans_date_s(ModelUtil.dateTimeYYYYToString((Date)result[1]));
				
				if(result[2]!=null)
					depositEBean.setAgentNm(result[2].toString());
				
				if(result[3]!=null)
					depositEBean.setVessel_no(result[3].toString());
				
				if(result[4]!=null)
					depositEBean.setAgentCategory(result[4].toString());
				
				newList.add(depositEBean);
			}
			
			return newList;
	    	
	    	
		}
	 
	 public Boolean checkForDuplicatePK(Object obj){
			
		 DepositAccountEBean depositEBean = (DepositAccountEBean) obj;
			
			Query query = em
					.createQuery(" SELECT e FROM DepositAccountEBean e WHERE e.trans_no = ?1 ");
			
			query.setParameter(1, depositEBean.getTrans_no());
								
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			if(resultList.size() > 0)
				return true;
			else
				return false;
		}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	 
	 @Override
	 	public Object lookUpAgent(Object ob) {
		 	/** LOV query modified on 07.05.2013,as instructed by Subhabrata da. **/
	 		/*String s="SELECT i FROM AgentRegistrationEBean i";
	 		Query query = em.createQuery(s);
	 		
	 		@SuppressWarnings("unchecked")
	 		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	 		return holder;*/
		 	
		 /* Commented by Soumita on 30.08.2013 to add Agent restriction */
		 	//String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category from PO_T_PARTY_2VW vw where vw.active_flag = 'Y' Order by UPPER(vw.agent_nm) ";
		 
		 /* Added by Soumita on 30.08.2013 to add Agent restriction */
		 	String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw Order by UPPER(vw.agent_nm) ";
			Query query = em.createNativeQuery(queryStr);
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
			ArrayList<Party2VwEBean> list = new ArrayList<Party2VwEBean>();
			
			for(int i=0;i<resultList.size();i++){				
				Party2VwEBean bean = new Party2VwEBean();
				bean=(Party2VwEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"agent_nm","party_cd","agent_category","message_field","active_flag"},Party2VwEBean.class.getName());		
			    list.add(bean);
			}
			return list;
	 	}
 
	 
	 @Override
	 	public Object lookUpVesselName(Object ob) {
	 		
	 		/*String s="SELECT i FROM DepositAccountViewEBean i order by vessel_no";
	 		Query query = em.createQuery(s);
	 		
	 		@SuppressWarnings("unchecked")
	 		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	 		return holder;*/
		 Object[] param=(Object[]) ob;
		 
		 /** query modified on 07.05.2013 as instructed by Subhabrata da. **/
			Query query = em.createNativeQuery(" SELECT DISTINCT c.calinv_vcn, v.vessel_name, x.vessel_no "+
						"FROM PO_T_CALINV_PCS c, VS_TH_VESPRO_VESSEL_DETAILS  v,  VS_VSINFO_ENDR_VW  x "+ 
						"WHERE c.calinv_vcn=x.calinv_vcn "+  
						"AND c.calinf_closure!='Y' "+ 
						//"and decode(substr(x.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select ZONE_ID from GN_ACTIVE_SESSION),decode(substr(x.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')) "+
						" And NVL(DECODE(SUBSTR(x.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
						"AND c.imo_number=v.imo_number "+ 
						"order by x.vessel_no desc ");
			query.setParameter(1, param[1].toString());  
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
			
			ArrayList<DepositAccountEBean> newList = new ArrayList<DepositAccountEBean>();
			
			for(int i = 0;i<resultList.size();i++){
				DepositAccountEBean depositAc = new DepositAccountEBean();	
				depositAc=(DepositAccountEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vcn","vessel_name","vessel_no"},DepositAccountEBean.class.getName());
				newList.add(depositAc);
			}
			return newList;
		 
	 	}
	 
	 @Override
		public String lookupAutoAgent(String[] params) {
			
		 /* Commented by Soumita on 30.08.2013 to add Agent restriction */
			//String s="SELECT ia_ea_no,cargo_cd_desc,balance_quantity,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no FROM ImportExportApplicationViewEBean i where i.ia_ea_no like :ia_ea_no and i.balance_quantity>0 ORDER BY i.vessel_no desc,i.ia_ea_no asc";
			/*String s="SELECT agent_nm,party_cd,agent_category " +
					"FROM Party2VwEBean i where UPPER(i.agent_nm) like UPPER(:agent_nm) " +
					"AND i.active_flag = 'Y' "+
					"Order by UPPER(i.agent_nm)" ;*/
		 
		 /* Added by Soumita on 30.08.2013 to add Agent restriction */
		 	String queryStr = " Select vw.agent_nm,vw.party_cd,vw.agent_category,vw.MESSAGE_FIELD,vw.ACTIVE_FLAG from PO_T_PARTY_2VW vw where ( UPPER(vw.agent_nm) like UPPER(:agent_nm) ) Order by UPPER(vw.agent_nm) ";
			return ModelUtil.getAutoCompleteLOVNative(em,queryStr,params);
		}
	
	 @Override
		public String lookupAutoVesselName(String[] params) {
			
			//String s="SELECT ia_ea_no,cargo_cd_desc,balance_quantity,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no FROM ImportExportApplicationViewEBean i where i.ia_ea_no like :ia_ea_no and i.balance_quantity>0 ORDER BY i.vessel_no desc,i.ia_ea_no asc";
			String s="SELECT DISTINCT v.vessel_name,x.vessel_no,c.calinv_vcn " +
					"FROM PO_T_CALINV_PCS c, VS_TH_VESPRO_VESSEL_DETAILS  v,  VS_VSINFO_ENDR_VW  x "+
					"WHERE c.calinv_vcn=x.calinv_vcn "+  
					"AND c.calinf_closure!='Y' "+ 
					"AND UPPER(v.vessel_name) like UPPER(:vessel_name) " +
					"AND NVL(DECODE(SUBSTR(x.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zone " +
					"AND c.imo_number=v.imo_number "+ 
					"ORDER BY x.vessel_no desc ";
			//return ModelUtil.getAutoCompleteLOV(em,s,params);
			return ModelUtil.getAutoCompleteLOVNative(em,s,params);
		}
    
}
