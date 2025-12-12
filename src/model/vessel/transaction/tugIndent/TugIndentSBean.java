package model.vessel.transaction.tugIndent;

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
 * Session Bean implementation class TugIndentSBean
 */
@Stateless
public class TugIndentSBean implements TugIndentSBeanRemote, TugIndentSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    public TugIndentSBean() {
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
    		
    		TugIndentEBean tugIndentEBean = (TugIndentEBean) obj;
    				
    		try {
    			Query q = em.createNativeQuery(" SELECT GN_TRAN_PRIMARY_KEY_GEN_FN('TID','VS_T_TUG_INDENT','TUG_INDENT_NO',4,sysdate) FROM DUAL ");
       			ArrayList<Object> tugIndentNo= (ArrayList<Object>) q.getResultList();
       			if(tugIndentNo != null && !tugIndentNo.isEmpty())
       			{
       				tugIndentEBean.setTug_indent_no(tugIndentNo.get(0).toString());
       			}
       			
    			em.persist(tugIndentEBean);
    			em.flush();
    			return new String[] { "success",tugIndentEBean.getTug_indent_no()};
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
    		
    		TugIndentEBean tugIndentEBean = (TugIndentEBean) obj;
    		
    		try {
    			em.merge(tugIndentEBean);
    			em.flush();
    			return new String[] { "success",tugIndentEBean.getTug_indent_no()};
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

    		return null;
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
    		
    		TugIndentEBean tugIndentEBean = new TugIndentEBean();
    		tugIndentEBean = em.find(TugIndentEBean.class,(String) obj);
    					
    		return tugIndentEBean;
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
    				.createQuery(" SELECT t FROM TugIndentEBean t "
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
    		String tugReqFrm= (String)ob[4];
    		String tugReqTo= (String)ob[5];
    		
    		vesselNo= "%" + (String)ob[0].toUpperCase() + "%";
    		vesselNm = "%" + (String)ob[1].toUpperCase() + "%";
    		agentNm= "%" + (String)ob[2].toUpperCase() + "%";
    		voyageFlag= "%" + (String)ob[3].toUpperCase() + "%";
    		tugReqFrm= "%" + (String)ob[4].toUpperCase() + "%";
    		tugReqTo= "%" + (String)ob[5].toUpperCase() + "%";
    		
    		String zoneId=ob[7].toString();
    		
    		Query query = null;
    		
    		String q=" SELECT t " +
    				" FROM TugIndentEBean t " +
    				" LEFT JOIN t.view vw " +
    				" LEFT JOIN t.agent ag " +
    				" WHERE " +
    				" NVL(UPPER(t.vessel_no),' ') LIKE ?1 " +
    				" AND NVL(UPPER(vw.vessel_name),' ') LIKE ?2 " +
    				" AND NVL(UPPER(ag.agent_nm),' ') LIKE ?3 " +
    				" AND NVL(UPPER(DECODE(t.status_foreign_coastal,'F','Foreign','C','Coastal')),' ') LIKE ?4 " +
    				" AND NVL(UPPER(TO_CHAR(t.tug_req_from,'dd-MM-yyyy HH24:mi')),' ') LIKE ?5 " +
    				" AND NVL(UPPER(TO_CHAR(t.tug_req_to,'dd-MM-yyyy HH24:mi')),' ') LIKE ?6 " +
    				" AND NVL(t.zone_id,'ZONE/1') = '"+zoneId+"')"+
    				" ORDER BY c.created_on DESC";

    		
    			query = em.createQuery(q);	
    			
    			query.setParameter(1, vesselNo);
    			query.setParameter(2, vesselNm);
    			query.setParameter(3, agentNm);
    			query.setParameter(4, voyageFlag);
    			query.setParameter(5, tugReqFrm);
    			query.setParameter(6, tugReqTo);

    		@SuppressWarnings("unchecked")
    		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
    		
    		return resultList;
    		
    	}
       	
       	/*********************************************************************
    	*
    	* Method Name:			lookUpVslNo
    	* Date of Creation:		25-APRIL-2012
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To populate the lookup table
    	*
    	********************************************************************/	
    	
       	@Override
    	@SuppressWarnings("unchecked")
    	public String lookUpVslNo(String[] params){
       		
       		String s=" Select vw.vessel_no,vw.vessel_name,(select ag.agent_nm from po_mh_agent ag where ag.party_cd = vw.party_cd) as agent,vw.voyage_number," +
       				 " DECODE(vw.status_foreign_coastal,'F','Foreign','C','Coastal') as voyageDesc, "+
					 " vw.status_foreign_coastal,vw.status_foreign_coastal as voyageFlag,vw.party_cd "+
					 " from vs_vsinfo_vw vw " +
					 " where vw.zone_id = '"+params[0]+"' " +
					 " order by  vw.vessel_no desc";
       		
    		Query q = em.createNativeQuery(s);
    		
    		List<Object[]> list = q.getResultList();
    		StringBuffer sb = new StringBuffer(); 
    		for(Object[] oba:list){
    			for(Object ob:oba){
    				sb.append(",,");
    				if(ob!=null)sb.append(ob);
    			}
    		}
    		String ret = "Vessel No:80,,Vessel Name:100,,Agent:100,,Voyage No:80,,Voyage:0,,Fc:0,,FcD:0,,PartyCd:0####"+sb.substring(2);
    		
    		return ret;
    	}
       	
       	
       	@Override
    	public String lookUpVslNos(Object ob){
       		Object[] obj=(Object[]) ob;
       		Map<?,?> param=(Map<?, ?>) obj[0];
       		String zoneId=obj[1].toString();
       		
       		String s=" Select vw.vessel_no,vw.vessel_name,(select ag.agent_nm from po_mh_agent ag where ag.party_cd = vw.party_cd) as agent,vw.voyage_number," +
      				 " DECODE(vw.status_foreign_coastal,'F','Foreign','C','Coastal') as voyageDesc, "+
					 " vw.status_foreign_coastal,vw.status_foreign_coastal as voyageFlag,vw.party_cd "+
					 " from vs_vsinfo_vw vw " +
					 " where UPPER(VESSEL_NO) LIKE UPPER(:sl_all) and vw.zone_id = '"+zoneId+"' " +
					 " order by  vw.vessel_no desc";
       		
    		return ModelUtil.getLookupDataFromNativeSql(em,s,param,"Vessel No:100,,Vessel Name:180,,Agent:180,,Voyage No:100,,Voyage:0,,Fc:0,,FcD:0,,PartyCd:0");
    	}
       	
       	/*********************************************************************
    	*
    	* Method Name:			lookUpAutoVslNo
    	* Date of Creation:		25-APRIL-2012
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To populate the lookup table
    	*
    	********************************************************************/	
    	
    	public String lookUpAutoVslNo(String[] params){
    		
    		String s=" Select vw.vessel_no, vw.vessel_name,vw.status_foreign_coastal,vw.status_foreign_coastal as voyageFlag,vw.party_cd, "+
					 " vw.voyage_number,(select ag.agent_nm from AgentRegistrationEBean ag where ag.party_cd = vw.party_cd) as agent "+
    				 "  from VesselInfoViewEBean vw " +
    				 " where UPPER(vw.vessel_no) like UPPER(:vessel_no) " +
    				 " AND vw.zone_id = '"+params[2]+"' " +
    				 " order by  vw.vessel_no desc";
    		
    		return ModelUtil.getAutoCompleteLOV(em,s,new String[]{params[0],params[1]});
    	}
    	
    	/*********************************************************************
    	*
    	* Method Name:			lookUpAgent
    	* Date of Creation:		25-APRIL-2012
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To populate the lookup table
    	*
    	********************************************************************/	
    	
       	@Override
    	@SuppressWarnings("unchecked")
    	public String lookUpAgent(String[] params){
       		
       		String s=" select distinct (select ag.agent_nm from PO_MH_AGENT ag where ag.party_cd = cv.agent_code) as agent ,cv.agent_code " +
       				 " from PO_T_CALINV_PCS cv, VS_VSINFO_VW vw " +
       				 " where cv.calinv_vcn = vw.calinv_vcn " +
//       				 " and vw.vessel_no = '"+params[0]+"' " +
       				 " order by agent " ;
       		
    		Query q = em.createNativeQuery(s);
    		
    		List<Object[]> list = q.getResultList();
    		StringBuffer sb = new StringBuffer(); 
    		for(Object[] oba:list){
    			for(Object ob:oba){
    				sb.append(",,");
    				if(ob!=null)sb.append(ob);
    			}
    		}
    		String ret = "Agent:400,,agCd:0####"+sb.substring(2);
    		return ret;
    	}
       	
       	
       	@Override
    	public String lookUpAgents(Map<?,?> param){
       		
//       		String s=
//       		"select agent,agent_code from (\n"+
//       		"select distinct (select ag.agent_nm from PO_MH_AGENT ag where ag.party_cd = cv.agent_code) as agent ,cv.agent_code\n"+ 
//       		"from PO_T_CALINV_PCS cv, VS_VSINFO_VW vw\n"+
//       		"where cv.calinv_vcn = vw.calinv_vcn and vw.vessel_no = :vessel_no\n"+
//       		")\n"+
//       		"where UPPER(agent) LIKE UPPER(:sl_txt)\n"+
//       		"order by agent";
       		
       		String s=
       	       		" select trim(ag.AGENT_NM) as agent,ag.PARTY_CD from  PO_MH_AGENT ag where ag.DEL_FLAG = 'N' "+
       	       		" and UPPER(AGENT_NM) LIKE UPPER(:sl_txt) "+
       	       		" order by agent ";
       		
    		return ModelUtil.getLookupDataFromNativeSql(em,s,param,"Agent:400,,agCd:0");
    	}
       	
       	/*********************************************************************
    	*
    	* Method Name:			lookUpAutoAgent
    	* Date of Creation:		25-APRIL-2012
    	* Author Name:			Data Core India Pvt. Ltd.
    	* Inputs Params:		Object
    	* Outputs:				Object
    	* Purpose:				To populate the lookup table
    	*
    	********************************************************************/	
    	
    	public String lookUpAutoAgent(String[] params){
    		
//    		String s=" select distinct agent.agent_nm , cv.agent_code " +
//       				" from CALINVEBean cv, VesselInfoViewEBean vw, AgentRegistrationEBean agent " +
//       				" where cv.calinv_vcn = vw.calinv_vcn " +
//       				" AND agent.party_cd = cv.agent_code " +
//       				" AND UPPER(agent.agent_nm) like UPPER(:agent_nm) " +
//       				" and vw.vessel_no = :vessel_no " +
////       				" and vw.vessel_no = '"+params[2]+"' " +
//       				" order by agent.agent_nm " ;

    		
    		String s=" select trim(ag.agent_nm),ag.party_cd from  AgentRegistrationEBean ag where ag.del_flag = 'N' "+
    				" AND UPPER(ag.agent_nm) like UPPER(:agent_nm) " +
    				" order by trim(ag.agent_nm)";
    		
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
