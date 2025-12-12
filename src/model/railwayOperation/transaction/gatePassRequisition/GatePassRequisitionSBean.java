package model.railwayOperation.transaction.gatePassRequisition;

import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;

import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingDetailEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingEBean;
import model.railwayOperation.transaction.placementForLoading.PlacementForLoadingPK;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakeHdrEBean;
import model.railwayOperation.transaction.rakeDeparture.GatePassRakePK;
import model.railwayOperation.transaction.rakeGeneration.RakeGenerationHdrEBean;
import model.railwayOperation.transaction.rakeGeneration.VesselDetailEBean;
import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class GatePassRequisitionSBean
 */
@Stateless
public class GatePassRequisitionSBean implements GatePassRequisitionSBeanRemote, GatePassRequisitionSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	private final DateFormat yyFormat = new SimpleDateFormat("yy");
	private final SimpleDateFormat sdf = new SimpleDateFormat("MM"); 
		
    public GatePassRequisitionSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/	
    @Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
    	
    	GatePassRakeHdrEBean gatePassHdrBean = (GatePassRakeHdrEBean) obj;
    	String inOrOut = gatePassHdrBean.getGate_in_gate_out_pass_flag();

		try {
			
			String gatePassNo = this.getAutoGenPKForGatePassNo(inOrOut);
			gatePassHdrBean.setGate_pass_no(gatePassNo);
			if(gatePassHdrBean.getDetailList() != null)
			{
				ArrayList detailList = (ArrayList)gatePassHdrBean.getDetailList();
				for(int srl = 0;detailList != null && srl < detailList.size();srl++)
				{
					GatePassRakeEBean detailEBean = (GatePassRakeEBean)detailList.get(srl);
					detailEBean.setGate_pass_no(gatePassHdrBean.getGate_pass_no());
				}
			}
			em.persist(gatePassHdrBean);
			em.flush();
			return new String[] { "success",gatePassHdrBean.getGate_pass_no()};	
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
	* Method Name:			getAutoGenPKForRakeNo
	* Date of Creation:		22-JUN-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPKForGatePassNo(String inOrOutparam)
	{
		
		// ’Financial Year(11-12)’/A/Auto Generated No //
				Date finYr=new Date();
				String sqlQuery = null;
				
				ArrayList<String> resultList = new ArrayList<String>();
				String maxPk ="";
				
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
				
				if(inOrOutparam.equals("O"))
				{
					sqlQuery = " SELECT CAST(MAX(to_number(substr(r.gate_pass_no,11))) AS VARCHAR2(5)) X FROM RO_TH_REQ_GATE_PASS_RAKE r WHERE SUBSTR(r.gate_pass_no,1,5)='"+finYearFormat+"' and r.GATE_IN_GATE_OUT_PASS_FLAG ='O'";
					Query query = em.createNativeQuery(sqlQuery);
					resultList = (ArrayList<String>) query.getResultList();
					if(resultList.get(0) != null)
					{
						maxPk = finYearFormat+"/OUT/"+(Integer.parseInt(resultList.get(0)) + 1);
					}else{
						//Default value; when no data in the Table. 
						maxPk = finYearFormat+"/OUT/1";
					}
				
				
				}else{
					
					sqlQuery = " SELECT CAST(MAX(to_number(substr(r.gate_pass_no,10))) AS VARCHAR2(5)) X FROM RO_TH_REQ_GATE_PASS_RAKE r WHERE SUBSTR(r.gate_pass_no,1,5)='"+finYearFormat+"' and r.GATE_IN_GATE_OUT_PASS_FLAG ='I'";
					Query query = em.createNativeQuery(sqlQuery);
					resultList = (ArrayList<String>) query.getResultList();
					if(resultList.get(0) != null)
					{
						maxPk = finYearFormat+"/IN/"+ (Integer.parseInt(resultList.get(0)) + 1);
					}else{
						//Default value; when no data in the Table. 
						maxPk = finYearFormat+"/IN/1";
					}
				}
				
				return maxPk;
		
		

	}


	@Override
	public Object edit(Object obj) {
		
		try {
			GatePassRakeHdrEBean headerEBean=(GatePassRakeHdrEBean) obj;
			if(headerEBean.getDetailList() != null)
			{								
				ArrayList<GatePassRakeEBean> detailList = (ArrayList<GatePassRakeEBean>)headerEBean.getDetailList();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					GatePassRakeEBean detailEBean = (GatePassRakeEBean)detailList.get(ctr);
					detailEBean.setGate_pass_no(headerEBean.getGate_pass_no());
					detailEBean.setCreated_by(headerEBean.getCreated_by());
					detailEBean.setCreated_on(headerEBean.getCreated_on());
					detailEBean.setModified_by(headerEBean.getModified_by());
					detailEBean.setModified_on(headerEBean.getModified_on());
				}
			
			em.merge(headerEBean);
			em.flush();
			return new String[] {"success", headerEBean.getGate_pass_no()};
			} 
		}catch (Exception e) {
			e.printStackTrace();
			return new String[] {"err", e.getMessage() };
		}
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		
		try {
			String pk= obj.toString();
			GatePassRakeHdrEBean header=(GatePassRakeHdrEBean) em.find(GatePassRakeHdrEBean.class, pk);
			
			ModelUtil.loadData(header.getDetailList());
		
			return header;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		06-JUNE-2012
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
		
		String gate_pass_no = "%" + (String)ob[0].toUpperCase() + "%";
		String agent_cd ="%" + (String)ob[1].toUpperCase() + "%";		
		String gate_pass_sub_date_s = "%" + (String)ob[2].toUpperCase() + "%";
		String gate_pass_accp_date_s = "%" + (String)ob[3].toUpperCase() + "%";
		String user = "%" + (String)ob[4].toUpperCase() + "%";

		
		Query query = em
				.createQuery("SELECT b FROM GatePassRakeHdrEBean b"
						+" WHERE UPPER(NVL(b.gate_pass_no,' ')) LIKE ?1"
						+" AND UPPER(NVL(b.agent_cd,' ')) LIKE ?2"
						+" AND UPPER(NVL(TO_CHAR(b.gate_pass_sub_date, 'DD-MM-YYYY'),' ')) LIKE ?3"
						+" AND UPPER(NVL(TO_CHAR(b.gate_pass_accp_date, 'DD-MM-YYYY'),' ')) LIKE ?4"
						+" AND b.created_by LIKE ?5"
						+" ORDER BY b.created_on DESC");
		
		query.setParameter(1, gate_pass_no);
		query.setParameter(2, agent_cd);
		query.setParameter(3, gate_pass_sub_date_s);
		query.setParameter(4, gate_pass_accp_date_s);
		query.setParameter(5, user);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		
		return resultList;
	}
	
	@Override
	public Object lookUpAgent(Object ob) {
		Query query = em.createQuery("SELECT u FROM AgentRegistrationEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	public Object lookUpDestination(Object ob) {
		Query query = em.createQuery("SELECT u FROM RailwayStationEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	public Object lookUpFromORCode(Object ob) {
		Query query = em.createQuery("SELECT u FROM OwingRailwayEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	public Object lookUpToORCode(Object ob) {
		Query query = em.createQuery("SELECT u FROM OwingRailwayEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	
	
	
	public Object lookUpRakeNumber(Object ob) {
		
		String[] obj = ((String)ob).split(",");
		String agent = (String)obj[0];
		String inOutFlag =(String)obj[1];
		Query query = null;
		
		if(inOutFlag.equals("I")){
			
			/*query = em.createQuery("select a.rake_no from RakeGenerationHdrEBean a where (a.departure_flag='N' OR a.departure_flag=null)"+
				      " and a.agent_cd = ?1 and a.rake_no not in (select b.rake_no from GatePassRakeEBean b,GatePassRakeHdrEBean c where"+
					  " b.gate_pass_no=c.gate_pass_no and c.gate_in_gate_out_pass_flag='I' )" );*/
			
			query = em.createQuery("select a.rake_no from RakeGenerationHdrEBean a where (a.departure_flag <> 'N' OR a.departure_flag !=null) "+
								   " and a.agent_cd = ?1 ");
			
		     }else{
		    	 
		    	 if(inOutFlag.equals("O")){
		 			/*query = em.createQuery("select a.rake_no from RakeGenerationHdrEBean a where (a.departure_flag='N' OR a.departure_flag=null)"+
		 				      " and a.agent_cd = ?1 and a.rake_no  in (select b.rake_no from GatePassRakeEBean b,GatePassRakeHdrEBean c where"+
		 					  " b.gate_pass_no=c.gate_pass_no and c.gate_in_gate_out_pass_flag='I' )" );*/
		    query = em.createQuery("select a.rake_no from RakeGenerationHdrEBean a where (a.departure_flag <> 'N' OR a.departure_flag !=null) "+
							   " and a.agent_cd = ?1 ");
		  
		 		}
		     }
		
		query.setParameter(1, agent);
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newResultList = new ArrayList<Object>();
		for(int i = 0;i<resultList.size();i++){
			RakeGenerationHdrEBean rakeGenerationHdrEBean = new RakeGenerationHdrEBean();
			rakeGenerationHdrEBean.setRake_no(resultList.get(i).toString());
			newResultList.add(rakeGenerationHdrEBean);
		}
		return newResultList;
	}

	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		30-NOV-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object deleteDetail(Object obj) {
		try{
			if(((String[])obj).length == 3)
			{
			GatePassRakeEBean detailBean = em.find(GatePassRakeEBean.class,new GatePassRakePK(
                        ((String[])obj)[0],((String[])obj)[1]));
			if(detailBean != null)
			{
			  em.remove(detailBean);
			}
			}
			return new String[] {"success"};
		}
		catch (Exception e) {
		e.printStackTrace();
		String eMsg=getErrorOracle(e);
		if(eMsg==null)
		eMsg=e.getMessage();
		return new String[] { "err", eMsg };
		}
	}
	
	@Override
	public Object delete(Object obj) {
		try{
			String pk=obj.toString();
			GatePassRakeHdrEBean header=(GatePassRakeHdrEBean) em.find(GatePassRakeHdrEBean.class, pk);
			em.remove(header);
			return new String[] {"success", pk};
			}
			catch (Exception e) {
				e.printStackTrace();
				String eMsg=getErrorOracle(e);
				if(eMsg==null)
					eMsg=e.getMessage();
				return new String[] { "err", eMsg };
			}
	}
	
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
	 * Method Name:			getWagonNumberStatus
	 * Date of Creation:	02-MARCH-2013
	 * Author Name:			Data Core India Pvt. Ltd.
	 * Inputs Params:		Object
	 * Outputs:				Object
	 * Purpose:				To Calculate the values by the RO_RAIL_ASSESSMENT_CHG_FN function
	 *
	 ********************************************************************/

	@Override
	public Object getWagonNumberStatus(String rake_no,String agent_cd,String gate_pass_type) {

		try {
					
			Connection conn = ModelUtil.getDSConnection();
			CallableStatement cs = null;
		
			String srl = "";

			try {
			//	cs = conn.prepareCall("{? = call EPISVOC.RO_RAIL_GP_WAGON_STATUS_FN(?,?,?)}");
				cs = conn.prepareCall("{? = call EPISVOC.RO_RAIL_WAGON_RETURN_FN(?,?,?)}");
				cs.registerOutParameter(1,Types.VARCHAR);
				cs.setString(2,rake_no);
				cs.setString(3,agent_cd);
				cs.setString(4,gate_pass_type);
				
				cs.execute();			
				srl = cs.getString(1);
				
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				cs.close();
	   			
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}	
			
					

			return srl;
		} catch (Exception ex) {
			ex.printStackTrace();
		} 
		return null;
	}
	
	
	@Override
	public Object lookUpIaEaNumnber(Object ob) {
		String[] param=ob.toString().split(",");
	//	String s="SELECT i FROM ImportExportApplicationViewEBean i WHERE i.vcn=?1 AND DECODE(i.application_type,'Import','I','Export','E','Transhipment','T')=?2 ORDER BY i.ia_ea_no";//this.getQuery("4", "EQL");
		String s="SELECT distinct i FROM ImportExportApplicationViewEBean i  ORDER BY i.ia_ea_no";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpVesselNumber(Object ob) {
		
		Query query = em.createQuery("SELECT p FROM PortVesselInfoViewEBean p WHERE p.vessel_no IS NOT NULL ORDER BY p.vessel_name ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		return holder;

	}
	
	

}
