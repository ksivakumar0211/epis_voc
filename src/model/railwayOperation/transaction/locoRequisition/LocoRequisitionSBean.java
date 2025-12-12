package model.railwayOperation.transaction.locoRequisition;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.util.ModelUtil;



/**
 * Session Bean implementation class LocoRequisitionSBean
 */
@Stateless
public class LocoRequisitionSBean implements LocoRequisitionSBeanRemote, LocoRequisitionSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	private final DateFormat yyFormat = new SimpleDateFormat("yy");
	private final SimpleDateFormat sdf = new SimpleDateFormat("MM");
	
	ModelUtil modelUtil = new ModelUtil();
	
    public LocoRequisitionSBean() {
        // TODO Auto-generated constructor stub
    }
    
    

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		LocoRequisitionEBean locoRequisitionEBean = (LocoRequisitionEBean) obj;
		
		try {
			String locoindno = this.getAutoGenPK();
   			
			locoRequisitionEBean.setLoco_ind_no(locoindno);
			locoRequisitionEBean.setDel_flg("N");
   			
   			em.persist(locoRequisitionEBean);
   			em.flush();
   			return new String[] { "success",locoRequisitionEBean.getLoco_ind_no()};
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
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		LocoRequisitionEBean locoRequisitionEBean = (LocoRequisitionEBean) obj;
   		try {
   			em.merge(locoRequisitionEBean);
   			em.flush();
   			return new String[] { "success",locoRequisitionEBean.getLoco_ind_no()};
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
   	* Method Name:			show
   	* Date of Creation:		23-MAY-2012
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
				.createQuery(" SELECT r " 
						+ " FROM LocoRequisitionEBean r "						
						+ " WHERE r.created_by = ?1 "
						+ " ORDER BY r.loco_ind_no DESC ");
		query.setParameter(1, (String)obj);
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
   	}

   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub
   		
   		LocoRequisitionEBean locoRequisitionEBean = new LocoRequisitionEBean();
   		locoRequisitionEBean = em.find(LocoRequisitionEBean.class,(String) obj);

		return locoRequisitionEBean;
   	}
   	
   	/*********************************************************************
	*
	* Method Name:			getAutoGenPK
	* Date of Creation:		23-JUL-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPK()
	{
		/*Date finYr=new Date();

		String month = sdf.format(finYr);
		String yr = yyFormat.format(finYr);
		int currentYear=Integer.parseInt(yr);
		int currentMonth = Integer.parseInt(month);
		int nextYear =0;
		int prevYear =0;
		String finYearFormat ="";
		if(currentMonth>3)
		{
			nextYear = currentYear+1 ;
			finYearFormat=Integer.toString(currentYear)+"-"+Integer.toString(nextYear);
		}else{
			prevYear = currentYear-1;
			finYearFormat=Integer.toString(prevYear)+"-"+Integer.toString(currentYear);
		}
		
		Query query = em.createNativeQuery(" SELECT  lpad(MAX(to_number(substr(e.loco_ind_no,7,5))+1),5,'0') FROM RO_T_LOCO_REQUISITION e ");		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		String maxPk ="";  
		if(resultList.get(0) != null)
		{
			maxPk = finYearFormat+"/"+resultList.get(0)+"/LOCO";
		}else{
			//Default value; when no data in the Table. 
			maxPk = finYearFormat+"/00001/LOCO";
		}
    	return maxPk;*/
		
		String maxPk ="";
	//	Query query = em.createNativeQuery(" select GN_TRAN_PRIMARY_KEY_GEN_FN('LOC','RO_T_LOCO_REQUISITION','loco_ind_no',5,sysdate) from dual");		
		Query query = em.createNativeQuery("select RO_LOCO_PK_GEN_FN('LOCO',sysdate) from dual");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		maxPk = (String)resultList.get(0);
        		
		return maxPk;
	}
   	
   	/**********************************************************************
   	* Method Name:			showForAdd
   	* Date of Creation:		23-MAY-2012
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
   				.createQuery(" SELECT o FROM LocoRequisitionEBean o "+
	   						" WHERE o.created_by=?1 and o.created_on >=?2 "+
	   						" ORDER BY o.created_on DESC ");
   	
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;   	
   	}
   	
	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		23-MAY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	
   	@Override
   	public Object delete(Object obj) {
   		try{
   			LocoRequisitionEBean locoRequisitionEBean=(LocoRequisitionEBean) em.find(LocoRequisitionEBean.class, obj.toString());
			em.remove(locoRequisitionEBean);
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
	* Method Name:			lookupStationCode
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupStationCode(Object obj) {
		
		Query query = em.createQuery("SELECT r FROM RailwayStationEBean r WHERE r.stn_cd<>'NULL' ORDER BY r.stn_name ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	/*********************************************************************
	*
	* Method Name:			lookupAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object lookupAgent(Object obj) {
		
		Query query = em.createQuery("SELECT r FROM AgentRegistrationEBean r WHERE r.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public Object lookUpForVslDtl(Object ob) {

		Query query = em.createQuery("SELECT view FROM VesselInfoViewEBean view ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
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
		
		String locoIndNo = (String)ob[0];
		String indAcpTs_s = (String)ob[1];
		String indSubTs_s = (String)ob[2];	
		String agentCd = (String)ob[3];
		String cargoQty = (String)ob[4];
		String locoHireTs_s = (String)ob[5];	
		String locoRelTs_s = (String)ob[6];
		String delFlagDesc = (String)ob[7];

		
		locoIndNo   = "%" + (String)ob[0].toUpperCase() + "%";
		indAcpTs_s   = "%" + (String)ob[1].toUpperCase() + "%";
		indSubTs_s  = "%" + (String)ob[2].toUpperCase() + "%";
		agentCd  = "%" + (String)ob[3].toUpperCase() + "%";
		cargoQty  = "%" + (String)ob[4].toUpperCase() + "%";
		locoHireTs_s = "%" + (String)ob[5].toUpperCase() + "%";
		locoRelTs_s  = "%" + (String)ob[6].toUpperCase() + "%";
		delFlagDesc  = "%" + (String)ob[7].toUpperCase() + "%";


		Query query = null;
		/*String 	q = ("SELECT lr.loco_ind_no,lr.ind_acp_ts,lr.ind_sub_ts,a.agent_nm,lr.cargo_qty,lr.loco_hire_ts,lr.loco_rel_ts,lr.del_flg,lr.created_on"+
						 " FROM LocoRequisitionEBean lr, AgentRegistrationEBean a "+
						 " WHERE UPPER(lr.loco_ind_no) LIKE ?1 " +
						 " AND UPPER(TO_CHAR(lr.ind_acp_ts,'dd-MM-yyyy HH24:mi')) LIKE ?2 "+
						 " AND UPPER(TO_CHAR(lr.ind_sub_ts,'dd-MM-yyyy HH24:mi')) LIKE ?3 "+
						 " AND UPPER(a.agent_nm) LIKE ?4 "+
						 " AND UPPER(lr.cargo_qty) LIKE ?5 "+
						 " AND UPPER(TO_CHAR(lr.loco_hire_ts,'dd-MM-yyyy HH24:mi')) LIKE ?6 "+
						 " AND UPPER(TO_CHAR(lr.loco_rel_ts,'dd-MM-yyyy HH24:mi')) LIKE ?7 "+
						 " AND UPPER(DECODE(lr.del_flg,'N','Yes','Y','No')) LIKE ?8 "+
    					 " AND a.party_cd = lr.agent_cd "+
						 " ORDER BY lr.created_on DESC");*/
		String 	q = ("SELECT lr.loco_ind_no,lr.ind_acp_ts,lr.ind_sub_ts,a.agent_nm,lr.cargo_qty,lr.loco_hire_ts,lr.loco_rel_ts,lr.del_flg,lr.created_on"+
				 " FROM LocoRequisitionEBean lr, AgentRegistrationEBean a "+
				 " WHERE UPPER(lr.loco_ind_no) LIKE ?1 " +
				 " AND a.party_cd = lr.agent_cd "+
				 " ORDER BY lr.created_on DESC");				
			
			query = em.createQuery(q);	
	
			query.setParameter(1, locoIndNo);
			/*query.setParameter(2, indAcpTs_s);
			query.setParameter(3, indSubTs_s);
			query.setParameter(4, agentCd);
			query.setParameter(5, cargoQty);
			query.setParameter(6, locoHireTs_s);
			query.setParameter(7, locoRelTs_s);
			query.setParameter(8, delFlagDesc);*/


		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			LocoRequisitionEBean locoRequisition=new LocoRequisitionEBean();
			locoRequisition.setLoco_ind_no(result[0].toString());
			locoRequisition.setInd_acp_ts_s(ModelUtil.dateYYYYToString((Date)result[1]));
			locoRequisition.setInd_acp_ts((Date)result[1]);
			locoRequisition.setInd_sub_ts_s(ModelUtil.dateYYYYToString((Date)result[2]));
			locoRequisition.setInd_sub_ts((Date)result[2]);
			if(result[3]!=null)
			locoRequisition.setAgent_cd(result[3].toString());
			locoRequisition.setCargo_qty(result[4].toString());
			locoRequisition.setLoco_hire_ts_s(ModelUtil.dateYYYYToString((Date)result[5]));
			locoRequisition.setLoco_hire_ts((Date)result[5]);
			locoRequisition.setLoco_rel_ts_s(ModelUtil.dateYYYYToString((Date)result[6]));
			locoRequisition.setLoco_rel_ts((Date)result[6]);
			locoRequisition.setDelFlagDesc(result[7].toString());
			
			if(locoRequisition.getDelFlagDesc().equalsIgnoreCase("N"))
				{
				locoRequisition.setDelFlagDesc("Yes");
				}
			else if(locoRequisition.getDelFlagDesc().equalsIgnoreCase("Y"))
				{
				locoRequisition.setDelFlagDesc("No");
				}
				
			newList.add(locoRequisition);
		}
		
		return newList;
		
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
	
	
	/*********************************************************************
	 *
	 * Method Name:			lookUpCargo
	 * Date of Creation:		20-JULY-2012
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To populate the lookup
	 *
	 ********************************************************************/

	@Override
	public Object lookUpCargo() {
		Query query = em.createQuery("SELECT cargo FROM CargoEBean cargo" );
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object lookUpIaEaNumnber(Object ob) {
		String[] param=ob.toString().split(",");
		String s="SELECT i FROM ImportExportApplicationViewEBean i  ORDER BY i.ia_ea_no";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
}
	
	
	
