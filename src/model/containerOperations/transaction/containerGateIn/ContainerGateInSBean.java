package model.containerOperations.transaction.containerGateIn;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ContainerGateInSBean
 */
@Stateless
public class ContainerGateInSBean implements ContainerGateInSBeanRemote, ContainerGateInSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	private static DateFormat dmy = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    /**
     * Default constructor. 
     */
    public ContainerGateInSBean() {
        // TODO Auto-generated constructor stub
    }

    @Override
	public String vehicleNoCheck(Object obj)
	{
    	ContainerGateInEBean gateInEBean = (ContainerGateInEBean) obj;
		Query query = em
				.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
		
		query.setParameter(1, gateInEBean.getVehicle_no());
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String result = resultList.get(0).toString();
		return result;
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

			
			contGateInEBean.setChit_no((String)generateChitNo(null));
			
			contGateInEBean.setReffer_cont_flg("N");
			contGateInEBean.setPort_in_through("G");
			contGateInEBean.setIn_port_status("Y");
			contGateInEBean.setDel_flag("N");
			
			
			//Code added to set gate in date time in "dd/MM/yyyy HH:mm:ss format"
			String inDateSt = null;
			inDateSt=dmy.format(new Date());
			contGateInEBean.setGate_in_date_time_s(inDateSt);
			System.out.println("date gate in "+contGateInEBean.getGate_in_date_time_s());
			Date date = dmy.parse(inDateSt);
		    System.out.println("Current date in Date Format: "+date);
		    contGateInEBean.setGate_in_date_time(date);
		    //Code added to set gate in date time in "dd/MM/yyyy HH:mm:ss format"
		    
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
		
		//Code added to concatenate the second part and edit the gatein field (starts)
		String curDt = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());
		String curTmPart = curDt.substring(16);
		String gateInDtPart = contGateInEBean.getGate_in_dt_time_s().substring(0,16);
		String totalDateTime = gateInDtPart + curTmPart;
		System.out.println("curTmPart : "+curTmPart);
		System.out.println("gateInDtPart : "+gateInDtPart);
		System.out.println("totalDateTime : "+totalDateTime);
		contGateInEBean.setGate_in_date_time_s(totalDateTime);
		contGateInEBean.setGate_in_date_time(ModelUtil.stringToDateTimeHHMMSSYYYY(totalDateTime));
	    //Code added to concatenate the second part and edit the gatein field (ends)
		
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
		                + " 	AND c.chit_no LIKE '%GI'"	
//		                + " 					) "
		                /* Achintya End - 14012013 */
						+ " ORDER BY c.created_on DESC ");
		
		query.setParameter(1, user);
		
		/* The following line is commented by Achintya on 14012013, there is no such parameter present in the query statement */
		query.setParameter(2, userLastLogindate);
		/* Achintya End - 14012013 */

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		 ContainerGateInEBean bean = new ContainerGateInEBean();
			
			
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
						+ " WHERE UPPER(NVL(TO_CHAR(c.gate_in_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?1 "
						+ " AND NVL(UPPER(c.chit_no),' ') LIKE ?2 "
						+ " AND NVL(UPPER(c.eir),' ') LIKE ?3 "
						+ " AND NVL(UPPER(c.vessel_no),' ') LIKE ?4 "
						+ " AND NVL(UPPER(ag.agent_nm),' ') LIKE ?5 "
						+ " AND NVL(UPPER(c.container_no),' ') LIKE ?6 "
						+ " AND NVL(UPPER(DECODE(c.loading_status,'Empty','Empty','Load','Load')),' ') LIKE ?7 " 
						+ " AND NVL(UPPER(c.container_size),' ') LIKE ?8 "
						+ " AND NVL(UPPER(DECODE(c.foreign_coastal_flag,'F','Foreign','C','Coastal')),' ') LIKE ?9 "
						+ " AND NVL(UPPER(c.vehicle_no),' ') LIKE ?10 "
						+ " AND NVL(UPPER(c.chit_no),' ') LIKE '%GI%' "
						+ " ORDER BY c.chit_no DESC ";
						

		Object[] ret = ModelUtil.getEQLRangeQuery(em, queryStr, ob);
		
		ArrayList<Object> resultList = (ArrayList<Object>)ret[0];

	 	for(int i=0;resultList!=null && i<resultList.size();i++)
		{
	 		ContainerGateInEBean bean=(ContainerGateInEBean)resultList.get(i);
	 		if(bean.getAgent()!=null)bean.setParty_name(bean.getAgent().getAgent_nm());
		}

	 	resultList.add(ret[1]);
		return resultList;			
		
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
		
		Query query = em.createNativeQuery(" SELECT * FROM CT_T_CONTAINER_IN_PORT_AREA c "+
											" WHERE c.container_no = ?1 and c.in_port_status =?2 "+
											 " and to_char(c.gate_in_date_time,'dd-mm-rrrr') = to_char(sysdate,'dd-mm-rrrr')");
		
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
		/*select * from vs_vsinfo_vw order by vessel_name asc, VESSEL_NO desc*/ //query given by Supratim da
		s="select vsl from VesselInfoEBean vsl order by vessel_no desc";
		//s="SELECT vsl FROM ContainerVesselInfoEBean vsl ORDER BY VESSEL_NAME ASC";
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
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupLine(Object obj) {
		
		String s="";
		
		s="select a.party_cd, a.agent_nm "+
		  "	from   po_mh_agent a, po_md_agent_bank b "+
		  " where  a.party_cd = b.party_cd "+
		  "	and    a.del_flag = 'N' "+
		  "	and    b.agent_category = 'LN' "+
		  "	order by a.party_cd" ;
			Query query = em.createNativeQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			ArrayList<ContainerGateInEBean> LightenList = new ArrayList<ContainerGateInEBean>();
			for(int i=0;holder!=null && i<holder.size();i++)
			{
			   	ContainerGateInEBean bean = new ContainerGateInEBean();
				bean=(ContainerGateInEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),new String[]{"sical_line_code","sical_line_name"},ContainerGateInEBean.class.getName());
				LightenList.add(bean);
			}

			return LightenList;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpShipper
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupShipper(Object obj) {
		
		String s="";
		
		s="SELECT s FROM ConsigneeExporterMasterEBean s where s.active_flag='Y'  ORDER BY s.consign_name ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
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
		
		String s="SELECT CT_PROCESS_PKG.GN_CHIT_CODE_GEN_VW_FN ('GI', 'CT_CHIT_NO_VW','CHIT_NO',6,SYSDATE) FROM DUAL";
		
		Query query = em.createNativeQuery(s);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder.get(0).toString();
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpToLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public String lookUpToLocation(String[] params) {
		
		//String[] params =(String[])obj;
		String s="";
		
		if(params[3].toString().equals(""))
		{
		    String[] prms={};
		    prms[0]=params[0];
		    prms[1]=params[1];
			s="SELECT loc.location_name,loc.location_cd FROM LocationEBean loc WHERE loc.del_flag='N' AND UPPER(loc.location_name) like UPPER(:location_name) and location_cd between 'LOC/30'and 'LOC/39' ORDER BY LOCATION_NAME ASC";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,prms);
		}
		else
		{
		//	params=null;
			s="SELECT loc.location_name,loc.location_cd FROM LocationEBean loc WHERE loc.del_flag='N' AND UPPER(loc.location_name) like UPPER(:location_name) AND UPPER(loc.location_cd)!=UPPER(:location_id) and location_cd between 'LOC/30'and 'LOC/39' " +
					"ORDER BY LOCATION_NAME ASC";
//			Query query = em.createQuery(s);
//			query.setParameter(1, obj);
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpFromLocation
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public String lookUpFromLocation(String[] params) {
		
		String s="";
		//String[] params =(String[])obj;
		params=null;
//		if(obj.toString().equals(""))
//		{
			s="SELECT loc.location_name,loc.location_cd FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='LOC/61' ORDER BY LOCATION_NAME ASC";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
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
	* Method Name:			lookUpVslNo
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@Override
	public String lookUpVslNo(String[] params) {
		
		String s="";
		 //s = "SELECT vsl.vessel_name,vsl.vessel_no,vsl.voyage_number FROM VesselInfoEBean vsl WHERE  UPPER(vsl.vessel_name) like UPPER(:vessel_name) ORDER BY vessel_name ";

		s = "SELECT vsl.vessel_name,vsl.vessel_no,vsl.voyage_number FROM VesselInfoEBean vsl WHERE  UPPER(vsl.vessel_name) like UPPER(:vessel_name) ORDER BY vessel_no DESC";
		  System.out.println("s**** "+s);
		//		String[] params =(String[])obj;
	//	params=null;
//		s="SELECT vsl.vessel_name,vsl.vessel_no,vsl.voyage_number FROM VesselInfoEBean vsl WHERE  UPPER(vsl.vessel_no) like UPPER(:vessel_name) ORDER BY vessel_name ";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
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
	public String lookUpAgent(String[] params) {
		
		String s="";
		//String[] params =(String[])obj;
	//	params=null;
		s="SELECT a.agent_nm,a.party_cd FROM AgentRegistrationEBean a WHERE a.del_flag='N' AND  UPPER(a.agent_nm) like UPPER(?1) ORDER BY AGENT_NM ASC ";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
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
	public String lookUpPort(String[] params) {
		
		String s="";
		//String[] params =(String[])obj;
	//	params=null;
		s="SELECT p.port_nm,p.man_port_cd FROM PortEBean p WHERE p.del_flag='N' AND  (UPPER(p.port_nm) like UPPER(?1) OR UPPER(p.man_port_cd) like UPPER(?1)) ORDER BY PORT_NM ASC";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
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
	public String lookUpCargo(String[] params) {
		
		String s="";
//		String[] params =(String[])obj;
	//	params=null;	
		s="SELECT c.cargo_cd_desc,c.cargo_cd FROM CargoEBean c WHERE c.del_flag='N' AND  UPPER(c.cargo_cd_desc) like UPPER(?1) ORDER BY CARGO_CD_DESC ASC";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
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
	public String lookUpLine(String[] params) {
		
		String s="";
		//params=null;
		
	//	s="SELECT s.sical_line_name,s.sical_line_code FROM SicalLineEBean s WHERE  UPPER(s.sical_line_name) like UPPER(?1) ORDER BY SICAL_LINE_NAME ASC";
		s="select a.agent_nm,a.party_cd "+
				  "	from   AgentRegistrationEBean a, AgentBankDetailsEBean b "+
				  " where  a.party_cd = b.party_cd "+
				  "	and    a.del_flag = 'N' "+
				  "	and    b.agent_category = 'LN' "+
				  " and  UPPER(a.agent_nm) like UPPER(?1)"+
				  "	order by a.party_cd" ;
		
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpShipper
	* Date of Creation:		28-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public String lookUpShipper(String[] params) {
		
		String s="";
		
	//	params=null;
		s="SELECT s.consign_name,s.consignee_code FROM ConsigneeExporterMasterEBean s where s.active_flag='Y' AND  UPPER(s.consign_name) like UPPER(?1) ORDER BY s.consign_name ASC";
		
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
	}

}
