package model.containerOperations.transaction.containerModification;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.containerOperations.transaction.containerGateIn.ContainerGateInEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ContainerModificationSBean
 */
@Stateless
public class ContainerModificationSBean implements ContainerModificationSBeanRemote, ContainerModificationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public ContainerModificationSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		
		ContainerGateInEBean contGateInEBean = (ContainerGateInEBean) obj;
				
		try {

			Query query = em.createNativeQuery(" select EPISVOC.CT_PROCESS_PKG.GN_CHIT_CODE_GEN_FN "+
					 " ('"+ contGateInEBean.getChit_no().substring(10) +"', 'CT_T_CONTAINER_IN_PORT_AREA', "+
					 " 'CHIT_NO',6,sysdate) from dual " );

			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			
			contGateInEBean.setChit_no(resultList.get(0).toString());
			
			contGateInEBean.setReffer_cont_flg("N");
			contGateInEBean.setPort_in_through("G");
			contGateInEBean.setIn_port_status("Y");
			contGateInEBean.setDel_flag("N");
			
			em.persist(contGateInEBean);
			em.flush();
			return new String[] { "success",contGateInEBean.getChit_no()};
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
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		ContainerGateInEBean contGateInEBean = (ContainerGateInEBean) obj;
		
		contGateInEBean.setReffer_cont_flg("N");
		contGateInEBean.setPort_in_through("G");
		
		if(contGateInEBean.getDel_flag() != null && contGateInEBean.getDel_flag().equalsIgnoreCase("N"))
			contGateInEBean.setIn_port_status("Y");
		else if(contGateInEBean.getDel_flag().equalsIgnoreCase("Y"))
			contGateInEBean.setIn_port_status("N");
		
		try {
			em.merge(contGateInEBean);
			em.flush();
			return new String[] { "success",contGateInEBean.getChit_no()};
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
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete records 
	*
	********************************************************************/	

	@Override
	public Object delete(Object obj) {
			try{
				ContainerGateInEBean contGateInEBean=(ContainerGateInEBean) em.find(ContainerGateInEBean.class, obj.toString());
				em.remove(contGateInEBean);
				return new String[] {"success", obj.toString()};
			}
	   		catch (Exception e) {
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
	* Method Name:			show
	* Date of Creation:		28-NOV-2012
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
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
		ContainerGateInEBean contGateInEBean = new ContainerGateInEBean();
		contGateInEBean = em.find(ContainerGateInEBean.class,(String) obj);
//			contGateInEBean.setFrom_loc_id("LOC/10");
//			contGateInEBean.setFromLocationName("GATE IN(ADMISSION)");
			if(contGateInEBean.getEir()==null){
				contGateInEBean.setEir("0");
			}
		return contGateInEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		
		Date userLastLogindate = (Date) ob1[1];

		Query query = em
				.createQuery(" SELECT c FROM ContainerGateInEBean c "
						+ " WHERE c.created_by=?1 " 
						/* The following line is commented by Achintya on 14012013, and amend the following codes
						 * Reason: As per Susim Da, show only last added record in list */
						+ " and c.created_on >=?2 "
//						+ " AND c.created_on = ( "
//		                + " 	SELECT MAX(x.created_on) "
//		                + "     FROM ContainerGateInEBean x " 
//		                + " 	WHERE x.chit_no LIKE '%GI'"	
//		                + " 					) "
		                /* Achintya End - 14012013 */
						+ " ORDER BY c.created_on DESC ");
		
		query.setParameter(1, user);
		
		/* The following line is commented by Achintya on 14012013, there is no such parameter present in the query statement */
		query.setParameter(2, userLastLogindate);
		/* Achintya End - 14012013 */
		ContainerGateInEBean bean = new ContainerGateInEBean();
		
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			bean=(ContainerGateInEBean)resultList.get(i);
			String agentnm=bean.getParty_cd();
			Query q =em.createQuery("select a.agent_nm from AgentRegistrationEBean a where a.party_cd='"+agentnm+"'");
			ArrayList<Object> resultset = (ArrayList<Object>)q.getResultList();
			if(resultset.size()!=0)
			{
				if(resultset.get(0)==null)
				{
					bean.setParty_name(" ");
				}else
				bean.setParty_name(resultset.get(0).toString());
			}
			else
			{
				bean.setParty_name(" ");
			}
		}

		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String queryStr ="Select c from ContainerGateInEBean c "
						+ " LEFT JOIN c.agent ag "
						+ " WHERE NVL(UPPER(c.chit_no),' ') LIKE ?1 "
						+ " AND UPPER(NVL(TO_CHAR(c.gate_in_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "
						+ " AND UPPER(NVL(TO_CHAR(c.gate_out_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?3 "
						+ " AND UPPER(NVL(TO_CHAR(c.sical_in_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?4 "
						+ " AND UPPER(NVL(TO_CHAR(c.sical_out_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?5 "
						+ " AND UPPER(NVL(TO_CHAR(c.sical_landing_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?6 "
						+ " AND NVL(UPPER(c.eir),' ') LIKE ?7 "
						+ " AND NVL(UPPER(c.vessel_no),' ') LIKE ?8 "
						+ " AND NVL(UPPER(ag.agent_nm),' ') LIKE ?9 "
						+ " AND NVL(UPPER(c.container_no),' ') LIKE ?10 "
						+ " AND NVL(UPPER(DECODE(c.loading_status,'Empty','Empty','Load','Load')),' ') LIKE ?11 " 
						+ " AND NVL(UPPER(c.container_size),' ') LIKE ?12 "
						+ " AND NVL(UPPER(DECODE(c.foreign_coastal_flag,'F','Foreign','C','Coastal')),' ') LIKE ?13 "
						+ " ORDER BY c.chit_no DESC ";
						
				
	
		Query query = em.createQuery(queryStr);
		
		query.setParameter(1, ob[0]);
		query.setParameter(2, ob[1]);
		query.setParameter(3, ob[2]);		
		query.setParameter(4, ob[3]);
		query.setParameter(5, ob[4]);
		query.setParameter(6, ob[5]);
		query.setParameter(7, ob[6]);
		query.setParameter(8, ob[7]);
		query.setParameter(9, ob[8]);
		query.setParameter(10, ob[9]);
		query.setParameter(11, ob[10]);
		query.setParameter(12, ob[11]);
		query.setParameter(13, ob[12]);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
       ContainerGateInEBean bean = new ContainerGateInEBean();
       //ArrayList<ContainerGateInEBean> newlist = (ArrayList<ContainerGateInEBean>) query.getResultList();
       ArrayList<ContainerGateInEBean> newlist = new ArrayList<ContainerGateInEBean>();
       
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
			bean=(ContainerGateInEBean)resultList.get(i);
			String agentnm=bean.getParty_cd();
			Query q =em.createQuery("select a.agent_nm from AgentRegistrationEBean a where a.party_cd='"+agentnm+"'");
			ArrayList<Object> resultset = (ArrayList<Object>)q.getResultList();
			if(resultset.size()!=0)
			{
				if(resultset.get(0)==null)
				{
					bean.setParty_name(" ");
				}else
				bean.setParty_name(resultset.get(0).toString());
			}
			else
			{
				bean.setParty_name(" ");
			}
			newlist.add(bean);
		}
		return newlist;			
		
	}
	
	/*********************************************************************
	*
	* Method Name:			duplicateContainerNo
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To check duplicateContainerNo
	*
	********************************************************************/
	
	public Boolean duplicateContainerNo(Object ob){
		
		ContainerGateInEBean obj = (ContainerGateInEBean)ob;
		
		Query query = em.createQuery(" SELECT c FROM ContainerGateInEBean c "
						+ " WHERE c.container_no = ?1 and c.in_port_status = ?2 ");
		
		query.setParameter(1, obj.getContainer_no());
		query.setParameter(2, "Y");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			validateContainer
	* Date of Creation:		04-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To validate container no
	*
	********************************************************************/
	
	@Override
	public Object validateContainer(Object ob) {
		
		String sql="SELECT PO_PROCESS_PKG.PO_VALIDATE_CONT_NO('"+ob.toString()+"') FROM DUAL";
		Query query=em.createNativeQuery(sql);
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		String queryString="";
		
		if(!result.isEmpty())
			queryString=result.get(0).toString();
		
		return queryString;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupToLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupToLocation(Object obj) {
		
		String s="";
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and location_cd between 'LOC/30'and 'LOC/39' ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 and location_cd between 'LOC/30'and 'LOC/39' " +
					"ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupFromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupFromLocation(Object obj) {
		
		String s="";
		
//		if(obj.toString().equals(""))
//		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='LOC/61' ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
//		else
//		{
//			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 ";
//			Query query = em.createQuery(s);
//			query.setParameter(1, obj);
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//
//			return holder;
//		}
		
	
	/*********************************************************************
	*
	* Method Name:			lookupVslNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupVslNo(Object obj) {
		
		String s="";
		
		s="SELECT vsl FROM ContainerVesselInfoEBean vsl ORDER BY VESSEL_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupAgent(Object obj) {
		
		String s="";
		
		s="SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY AGENT_NM ASC ";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupPort
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupPort(Object obj) {
		
		String s="";
		
		s="SELECT p FROM PortEBean p WHERE p.del_flag='N' ORDER BY PORT_NM ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupCargo(Object obj) {
		
		String s="";
		
		s="SELECT c FROM CargoEBean c WHERE c.del_flag='N' ORDER BY CARGO_CD_DESC ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookupLine
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public Object lookupLine(Object obj) {
		
		String s="";
		
		//s="SELECT s FROM SicalLineEBean s ORDER BY SICAL_LINE_NAME ASC";
		 
		// query (s) changed as instructed by Supratim da .(Nivedita)
			s="select a.agent_nm,a.party_cd "+
				  "	from   AgentRegistrationEBean a, AgentBankDetailsEBean b "+
				  " where  a.party_cd = b.party_cd "+
				  "	and    a.del_flag = 'N' "+
				  "	and    b.agent_category = 'LN' "+
				  "	order by a.party_cd" ;
		
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			ArrayList<ContainerGateInEBean> LightenList = new ArrayList<ContainerGateInEBean>();
			for(int i=0;holder!=null && i<holder.size();i++)
			{
			   	ContainerGateInEBean bean = new ContainerGateInEBean();
				bean=(ContainerGateInEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),new String[]{"sical_line_name","sical_line_code"},ContainerGateInEBean.class.getName());
				LightenList.add(bean);
			}

			return LightenList;
			//return holder;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-NOV-2012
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

	@Override
	public Object generateChitNo(Object obj) {
		
		String st=
		"SELECT "+ 
		"EPISVOC.CT_PROCESS_PKG.GN_CHIT_CODE_GEN_FN('TI', 'CT_T_CONTAINER_IN_PORT_AREA','CHIT_NO',6,sysdate) CHIT_NO_TI, "+
		"EPISVOC.CT_PROCESS_PKG.GN_CHIT_CODE_GEN_FN('TO', 'CT_T_CONTAINER_IN_PORT_AREA','CHIT_NO',6,sysdate) CHIT_NO_TO "+
		"FROM DUAL";			
		Query query = em.createNativeQuery(st);
		ArrayList<Object[]> holder = (ArrayList<Object[]>) query.getResultList();
		return holder.get(0)[0].toString()+"####"+holder.get(0)[1].toString();
	}
}
