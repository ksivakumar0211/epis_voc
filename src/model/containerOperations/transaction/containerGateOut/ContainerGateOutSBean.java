package model.containerOperations.transaction.containerGateOut;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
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
 * Session Bean implementation class ContainerGateOutSBean
 */
@Stateless
public class ContainerGateOutSBean implements ContainerGateOutSBeanRemote, ContainerGateOutSBeanLocal {

	@PersistenceContext
	EntityManager em;
	private static DateFormat dmy = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    
	/**
     * Default constructor. 
     */
    public ContainerGateOutSBean() {
        // TODO Auto-generated constructor stub
    }
    
    
    @Override
  	public String vehicleNoCheck(Object obj)
  	{
      	ContainerGateInEBean gateOutEBean = (ContainerGateInEBean) obj;
  		Query query = em
  				.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
  		
  		query.setParameter(1, gateOutEBean.getVehicle_no());
  	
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
			em.createNativeQuery("update CT_T_CONTAINER_IN_PORT_AREA set In_port_status='N' where container_no='"+ contGateInEBean.getContainer_no() +"'").executeUpdate();

			contGateInEBean.setChit_no((String)generateChitNo(null));
			contGateInEBean.setReffer_cont_flg("N");
			contGateInEBean.setPort_out_through("G");
			contGateInEBean.setIn_port_status("N");
			
			//Code added to set gate in date time in "dd/MM/yyyy HH:mm:ss format"
			String outDateSt = null;
			outDateSt=dmy.format(new Date());
			contGateInEBean.setGate_out_date_time_s(outDateSt);
			System.out.println("date gate out "+contGateInEBean.getGate_out_date_time_s());
			Date date = dmy.parse(outDateSt);
		    System.out.println("Current date out Date Format: "+date);
		    contGateInEBean.setGate_out_date_time(date);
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
		contGateInEBean.setPort_out_through("G");
		contGateInEBean.setIn_port_status("N");
		
		
		//Code added to concatenate the second part and edit the gatein field (starts)
		String curDt = ModelUtil.dateTimeHHMMSSYYYYToString(new Date());
		String curSecPart = curDt.substring(16);
		String gateOutDtHrMinPart = contGateInEBean.getGate_out_dt_time_s().substring(0,16);
		String totalDateTime = gateOutDtHrMinPart + curSecPart;
		System.out.println("curSecPart : "+curSecPart);
		System.out.println("gateOutDtHrMinPart : "+gateOutDtHrMinPart);
		System.out.println("totalDateTime : "+totalDateTime);
		contGateInEBean.setGate_out_date_time_s(totalDateTime);
		contGateInEBean.setGate_out_date_time(ModelUtil.stringToDateTimeHHMMSSYYYY(totalDateTime));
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
		
		contGateInEBean.setImp_exp_trns("I");
		//contGateInEBean.setVehicle_no("T");
		//contGateInEBean.setGate_out_date_time(new Date());
		contGateInEBean.setTo_loc_id("LOC/11");
		contGateInEBean.setToLocationName("Gate Out");
		
		return contGateInEBean;
	}
	
	/*********************************************************************
	*
	* Method Name:			getByContainerNo
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByContainerNo(Object obj) {
		// TODO Auto-generated method stub
		
		String params=(String) obj;
		String q= " Select c from ContainerGateInEBean c where c.container_no=?1 and c.in_port_status = 'Y' ";
		Query query = em.createQuery(q);
		query.setParameter(1, params);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size()>0)
		{
			ContainerGateInEBean c = (ContainerGateInEBean) holder.get(0);
			c.setGate_out_date_time(new Date());
			c.setImp_exp_trns("I");
			c.setTo_loc_id("LOC/11");
			c.setToLocationName("Gate Out");
			//c.setVehicle_no("T");
			
			return c;
		}
		else
			return null;
	}
	
	public Object lookupContainer(Object obj) {
		// TODO Auto-generated method stub
		
		String q= " Select c from ContainerGateInEBean c where c.container_no like ?1 and c.in_port_status = 'Y' ";
		Query query = em.createQuery(q);
		query.setParameter(1, "%"+obj+"%");
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		if(holder.size()>0)
		{
			ContainerGateInEBean c = (ContainerGateInEBean) holder.get(0);
			c.setGate_out_date_time(new Date());
			c.setImp_exp_trns("I");
			c.setTo_loc_id("LOC/11");
			c.setToLocationName("Gate Out");
			
		}
		return holder;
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
	* Method Name:			showForAdd
	* Date of Creation:		28-NOV-2012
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
				.createQuery(" SELECT c FROM ContainerGateInEBean c "
						+ " WHERE c.created_on = ( "
		                + " 	SELECT MAX(x.created_on) "
		                + "     FROM ContainerGateInEBean x " 
		                + " 	WHERE x.chit_no LIKE '%GO' AND x.created_by=?1 AND x.created_on >=?2 "	
		                + " 					) "
						+ " ORDER BY c.created_on DESC ");

		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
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
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub
		
		String[] ob = (String[])obj;
		
		String queryStr ="Select c from ContainerGateInEBean c "
						+ " LEFT JOIN c.agent ag "
						+ " WHERE NVL(UPPER(c.chit_no),' ') LIKE ?1 "
						+ " AND NVL(UPPER(c.eir),' ') LIKE ?2 "
						+ " AND NVL(UPPER(c.vessel_no),' ') LIKE ?3 "
						+ " AND NVL(UPPER(ag.agent_nm),' ') LIKE ?4 "
						+ " AND NVL(UPPER(c.container_no),' ') LIKE ?5 "
						+ " AND NVL(UPPER(decode(c.loading_status,'Empty','Empty','Load','Load')),' ') LIKE ?6 "
						+ " AND NVL(UPPER(c.container_size),' ') LIKE ?7 "
						+ " AND NVL(UPPER(decode(c.foreign_coastal_flag,'F','Foreign','C','Coastal')),' ') LIKE ?8 "
						+ " AND UPPER(NVL(TO_CHAR(c.gate_out_date_time,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?9 "
						+ " AND NVL(UPPER(c.vehicle_no),' ') LIKE ?10 "
						+ " AND NVL(UPPER(c.chit_no),' ') LIKE '%GO%' "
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
	
		
		//Added and commented off by nivedita for pagination(start)
		Object[] ret = ModelUtil.getEQLRangeQuery(em, queryStr, ob);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
		//ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		//Added and commented off by nivedita for pagination(end)
		
		ContainerGateInEBean bean = new ContainerGateInEBean();
	       //ArrayList<ContainerGateInEBean> newlist = (ArrayList<ContainerGateInEBean>) query.getResultList();
		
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
				//newlist.add(bean);
			}
			//return newlist;	//new list has been commented off by nivedita as it is causing duplicate search result, 
			resultList.add(ret[1]);
			return resultList;			
		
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
		
//		if(obj.toString().equals(""))
//		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='LOC/11' ORDER BY LOCATION_NAME ASC";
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
		
//	}
	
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
		
		if(obj.toString().equals(""))
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 ORDER BY LOCATION_NAME ASC";
			Query query = em.createQuery(s);
			query.setParameter(1, obj);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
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
		
		s="SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag='N' ORDER BY AGENT_NM ASC";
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
		
		String s="select a.party_cd, a.agent_nm "+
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

	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		28-NOV-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To check container no is exsists in db or not
	*
	********************************************************************/	
	
	@Override
	public Boolean chkForExsistingContainerNo(Object ob) {
		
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

	@Override
	public Object generateChitNo(Object obj) {
		
		String s="SELECT CT_PROCESS_PKG.GN_CHIT_CODE_GEN_VW_FN ('GO', 'CT_CHIT_NO_VW','CHIT_NO',6,SYSDATE) FROM DUAL";
		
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
		
//		if(params[0].toString().equals(""))
//		{
			params=null;
			s="SELECT loc FROM LocationEBean loc WHERE loc.del_flag='N' and loc.location_cd='LOC/11' ORDER BY LOCATION_NAME ASC";
//			Query query = em.createQuery(s);
//			
//			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return ModelUtil.getAutoCompleteLOV(em,s,params);
//		}
//		else
//		{
//			params=null;
//			s="SELECT loc.location_name,loc.location_cd FROM LocationEBean loc WHERE loc.del_flag='N' AND loc.location_cd!=?1 and location_cd between 'LOC/30'and 'LOC/39' " +
//					"ORDER BY LOCATION_NAME ASC";
////			Query query = em.createQuery(s);
////			query.setParameter(1, obj);
////			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
//
//			return ModelUtil.getAutoCompleteLOV(em,s,params);
//		}
		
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
		
			if(params[3].toString().equals(""))
			{
			    String[] prms={};
			    prms[0]=params[0];
			    prms[1]=params[1];
				s="SELECT loc.location_name,loc.location_cd FROM LocationEBean loc WHERE loc.del_flag='N' AND UPPER(loc.location_name) like UPPER(:location_name) and location_cd between 'LOC/30'and 'LOC/39' ORDER BY LOCATION_NAME ASC";
				return ModelUtil.getAutoCompleteLOV(em,s,prms);
			}
			else
			{
					s="SELECT loc.location_name,loc.location_cd FROM LocationEBean loc WHERE loc.del_flag='N' AND UPPER(loc.location_name) like UPPER(:location_name) AND UPPER(loc.location_cd)!=UPPER(:location_id) and location_cd between 'LOC/30'and 'LOC/39' " +
						"ORDER BY LOCATION_NAME ASC";
	
				return ModelUtil.getAutoCompleteLOV(em,s,params);
			}
		}
		
	
	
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
//		String[] params =(String[])obj;
	//	params=null;
		//s="SELECT vsl.vessel_no,vsl.vessel_name FROM ContainerVesselInfoEBean vsl WHERE  UPPER(vsl.vessel_no) like UPPER(:vessel_no) ORDER BY VESSEL_NAME ASC";
		  s = "SELECT vsl.vessel_name,vsl.vessel_no,vsl.voyage_number FROM VesselInfoEBean vsl WHERE  UPPER(vsl.vessel_name) like UPPER(:vessel_name) ORDER BY vessel_no DESC";
		  System.out.println("s**** "+s);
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
	* Method Name:			lookupShipper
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
											 " and to_char(c.gate_out_date_time,'dd-mm-rrrr') = to_char(sysdate,'dd-mm-rrrr')");
		
		query.setParameter(1, obj.getContainer_no());
		query.setParameter(2, "N");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(resultList.size()>0){
			return true;
		}else return false;
		
	}

}

