package model.vessel.transaction.tugUtilization;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;


/**
 * Session Bean implementation class TugUtilizationSBean
 */
@Stateless
public class TugUtilizationSBean implements TugUtilizationSBeanRemote, TugUtilizationSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public TugUtilizationSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		TugUtilizationEBean tugUtilizationEBean = (TugUtilizationEBean) obj;
				
		try {
			Query q = em.createNativeQuery(" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('TUZ','VS_T_TUG_UTILIZATION','TUG_UTIL_NO',5,sysdate) FROM DUAL ");
   			ArrayList<Object> tugUtilizationNo= (ArrayList<Object>) q.getResultList();
   			if(tugUtilizationNo != null && !tugUtilizationNo.isEmpty())
   			{
   				tugUtilizationEBean.setTug_util_no(tugUtilizationNo.get(0).toString());
   			}
			
			em.persist(tugUtilizationEBean);
			em.flush();
			return new String[] { "success",tugUtilizationEBean.getTug_util_no()};
		} catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}

	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		TugUtilizationEBean tugUtilizationEBean = (TugUtilizationEBean) obj;
		
		try {
			em.merge(tugUtilizationEBean);
			em.flush();
			return new String[] { "success",tugUtilizationEBean.getTug_util_no()};
		}catch (Exception e) {
			e.printStackTrace();
			String eMsg="";
			if(e instanceof PersistenceException)
			{
				eMsg=getErrorOracle(e);
			}
			else{
				eMsg=e.getMessage();
			}
			return new String[] { "err", eMsg };
		}
	}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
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
	* Date of Creation:		23-APR-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		Query query = em
				.createQuery(" SELECT t FROM TugUtilizationEBean t "
						+ " ORDER BY t.tug_util_no ");
		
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
		
		TugUtilizationEBean tugUtilizationEBean = new TugUtilizationEBean();
		tugUtilizationEBean = em.find(TugUtilizationEBean.class,(String) obj);
					
		return tugUtilizationEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		20-APR-2012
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
				.createQuery(" SELECT t FROM TugUtilizationEBean t "
						+ " WHERE t.created_by=?1 and t.created_on >=?2 "
						+ " ORDER BY t.created_on DESC ");
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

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
		
		String vesselNo= (String)ob[0];
		String vesselNm = (String)ob[1];
		String agentNm= (String)ob[2];
		String voyageFlag= (String)ob[3];
		String startTime= (String)ob[4];
		String endTime= (String)ob[5];
		
		vesselNo= "%" + (String)ob[0].toUpperCase() + "%";
		vesselNm = "%" + (String)ob[1].toUpperCase() + "%";
		agentNm= "%" + (String)ob[2].toUpperCase() + "%";
		voyageFlag= "%" + (String)ob[3].toUpperCase() + "%";
		startTime= "%" + (String)ob[4].toUpperCase() + "%";
		endTime= "%" + (String)ob[5].toUpperCase() + "%";
		
		String zoneId=ob[7].toString();
		
		Query query = null;
		
		String q=" SELECT t " +
				" FROM TugUtilizationEBean t " +
				" LEFT JOIN t.view vw " +
				" LEFT JOIN t.agent ag " +
				" WHERE " +
				" NVL(UPPER(t.vessel_no),' ') LIKE ?1 " +
				" AND NVL(UPPER(vw.vessel_name),' ') LIKE ?2 " +
				" AND NVL(UPPER(ag.agent_nm),' ') LIKE ?3 " +
				" AND NVL(UPPER(DECODE(t.status_foreign_coastal,'F','Foreign','C','Coastal')),' ') LIKE ?4 " +
				" AND NVL(UPPER(TO_CHAR(t.start_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
				" AND NVL(UPPER(TO_CHAR(t.end_time,'dd-MM-yyyy HH24:mi')),' ') LIKE ?6 " +
				" AND NVL(t.zone_id,'ZONE/1') = '"+zoneId+"')"+
				" ORDER BY c.created_on DESC";

		
			query = em.createQuery(q);	
			
			query.setParameter(1, vesselNo);
			query.setParameter(2, vesselNm);
			query.setParameter(3, agentNm);
			query.setParameter(4, voyageFlag);
			query.setParameter(5, startTime);
			query.setParameter(6, endTime);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		return resultList;
		
	}
	
   	
   	/*********************************************************************
	*
	* Method Name:			lookUpIndentNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
   	@Override
	@SuppressWarnings("unchecked")
	public String lookUpIndentNo(String[] params){
   		
   		String s=" SELECT ind.tug_indent_no,ind.vessel_no,vw.vessel_name, "+
   				" (SELECT ag.agent_nm FROM po_mh_agent ag WHERE ag.party_cd = ind.party_cd) as agent, "+ 
   				" DECODE(ind.status_foreign_coastal,'F','Foreign','C','Coastal'),vw.voyage_number, " +
   				" ind.status_foreign_coastal , ind.status_foreign_coastal as  voyageDesc,ind.party_cd "+
   				" FROM vs_t_tug_indent ind, vs_vsinfo_vw vw "+
   				" WHERE ind.vessel_no = vw.vessel_no "+
   				" AND ind.zone_id = '"+params[0]+"' " +
   				" AND ind.tug_indent_no not in  (select utz.tug_indent_no  from vs_t_tug_utilization utz where utz.tug_indent_no is not null) "+ 
   				" ORDER BY ind.tug_indent_no DESC, ind.vessel_no ";
   		
   		
		Query q = em.createNativeQuery(s);
		
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		String ret = "Tug Indent No:80,,Vessel No:100,,Vessel Name:100,,Agent:100,,Voyage:0,,Voyage No:0,,Fc:0,,FcD:0,,PartyCd:0####"+sb.substring(2);
		
		return ret;
	}
   	
   	
   	
   	@Override
	public String lookUpIndentNos(Object ob){
   		
   		Object[] obj=(Object[]) ob;
   		@SuppressWarnings("unchecked")
		Map<Object,Object> param=(Map<Object,Object>) obj[0];
   		String zoneId=obj[1].toString();
   		
   		String s=" SELECT ind.tug_indent_no,ind.vessel_no,vw.vessel_name, "+
   				" (SELECT ag.agent_nm FROM po_mh_agent ag WHERE ag.party_cd = ind.party_cd) as agent, "+ 
   				" DECODE(ind.status_foreign_coastal,'F','Foreign','C','Coastal'),vw.voyage_number, " +
   				" ind.status_foreign_coastal , ind.status_foreign_coastal as  voyageDesc,ind.party_cd,NVL(ind.tug_indt_purpose,' '),to_char(ind.tug_req_from,'dd-mm-rrrr hh24:mi'),to_char(ind.tug_req_to,'dd-mm-rrrr hh24:mi'),ind.tug_req_hour "+
   				" FROM vs_t_tug_indent ind, vs_vsinfo_vw vw "+
   				" WHERE  UPPER(ind.tug_indent_no) like  UPPER(:sl_all) and ind.vessel_no = vw.vessel_no "+
   				" AND ind.zone_id = '"+zoneId+"' " +
   				" AND ind.tug_indent_no not in (select utz.tug_indent_no  from vs_t_tug_utilization utz where utz.tug_indent_no is not null) "+ 
   				" ORDER BY ind.tug_indent_no DESC, ind.vessel_no ";
   		
		return ModelUtil.getLookupDataFromNativeSql(em,s,param,"Tug Indent No:100,,Vessel No:100,,Vessel Name:150,,Agent:200,,Voyage:0,,Voyage No:0,,Fc:0,,FcD:0,,PartyCd:0,,purpose:0,,reqFrm:0,,reqTo:0,,reqDiff:0");
	}
   	/*********************************************************************
	*
	* Method Name:			lookUpAutoIndentNo
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	public String lookUpAutoIndentNo(String[] params){
		
		String s=" SELECT ind.tug_indent_no,ind.vessel_no,vw.vessel_name, "+
   				" (SELECT ag.agent_nm FROM AgentRegistrationEBean ag WHERE ag.party_cd = ind.party_cd) as agent, "+ 
   				" vw.voyage_number, " +
   				" ind.status_foreign_coastal , ind.status_foreign_coastal as  voyageDesc,ind.party_cd,ind.tug_indt_purpose,ind.tug_req_from,ind.tug_req_to,ind.tug_req_hour "+
   				" FROM TugIndentEBean ind, VesselInfoViewEBean vw "+
   				" WHERE ind.vessel_no = vw.vessel_no "+
   				" AND UPPER(ind.tug_indent_no) like UPPER(:tug_indent_no) " +
   				" AND ind.zone_id = '"+params[2]+"' " +
   				" AND ind.tug_indent_no not in (select utz.tug_indent_no  from TugUtilizationEBean utz) "+ 
   				" ORDER BY ind.tug_indent_no DESC, ind.vessel_no ";
		
		return ModelUtil.getAutoCompleteLOV(em,s,new String[]{params[0],params[1]});
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpTug
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
   	@Override
	@SuppressWarnings("unchecked")
	public String lookUpTug(String[] params){
   		
   		String s=" SELECT tug.tug_nm, "+
   				" DECODE(tug.tug_type, 'TT','Tractor Tug','PL','Pilot Launch','ML','Mooring Boat', "+
   				" 'PB','Patrol Boat','CP','Crane Pontoon','MT','Mooring Tug','ML','Mooring Launch','FC','Floating Craft')," +
   				" tug.tug_type,tug.tug_type as tugTypeDesc,tug.tug_cd "+    
   				" FROM VS_M_TUG tug "+
   				" WHERE tug.del_flag ='N' ";
   		
		Query q = em.createNativeQuery(s);
		
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		String ret = "Tug Name:100,,Category:80,,tugType:0,,tugTypeDesc:0,,tugCd:0####"+sb.substring(2);
		return ret;
	}
   	
	@Override
	public String lookUpTugs(Map<?,?> param){
   		
		String s=" SELECT tug.tug_nm, "+
   				" DECODE(tug.tug_type, 'TT','Tractor Tug','PL','Pilot Launch','MB','Mooring Boat', "+
   				" 'PB','Patrol Boat','CP','Crane Pontoon','MT','Mooring Tug','ML','Mooring Launch','FC','Floating Craft')," +
   				" tug.tug_type,tug.tug_type as tugTypeDesc,tug.tug_cd "+    
   				" FROM VS_M_TUG tug "+
   				" WHERE UPPER(tug.tug_nm) like  UPPER(:sl_txt) and tug.del_flag ='N' ";
   		
		return ModelUtil.getLookupDataFromNativeSql(em,s,param,"Tug Name:180,,Category:150,,tugType:0,,tugTypeDesc:0,,tugCd:0");
	}
   	
   	/*********************************************************************
	*
	* Method Name:			lookUpAutoTug
	* Date of Creation:		25-APRIL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	public String lookUpAutoTug(String[] params){
		
		String s=" SELECT tug.tug_nm, "+
   				" tug.tug_type,tug.tug_type as tugTypeDesc,tug.tug_cd "+    
   				" FROM TugEBean tug "+
   				" WHERE tug.del_flag ='N'" +
   				" AND UPPER(tug.tug_nm) like UPPER(:tug_nm) " ;

		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get Actual oracle error msg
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

}
