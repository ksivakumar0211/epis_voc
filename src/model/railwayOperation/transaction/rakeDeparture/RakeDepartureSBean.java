package model.railwayOperation.transaction.rakeDeparture;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;


import model.railwayOperation.transaction.rakeGeneration.WagonDetailEBean;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.transaction.actualBerthing.ActualBerthingDtlEBean;

/**
 * Session Bean implementation class WagonDepartureSBean
 */
@Stateless
public class RakeDepartureSBean implements RakeDepartureSBeanRemote, RakeDepartureSBeanLocal {

	
	@PersistenceContext
	EntityManager em;
	 
    /**
     * Default constructor. 
     */
    public RakeDepartureSBean() {
        // TODO Auto-generated constructor stub
    }

    private final DateFormat yyFormat = new SimpleDateFormat("yy");
	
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
	
	private String getAutoGenPKForRakeNo()
	{
		Query query = em.createNativeQuery(" SELECT MAX(to_number(substr(r.departure_rake_no,9))) FROM RO_TH_RAKE_DEPARTURE r ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		// ’Financial Year(11-12)’/D/Auto Generated No //
		Date finYr=new Date();
		String yr = yyFormat.format(finYr);
		int currentYear=Integer.parseInt(yr);
		int prevYear=currentYear-1;
		String finYearFormat=Integer.toString(prevYear)+"-"+Integer.toString(currentYear);
		String maxPk = finYearFormat+"/D/1"; // Default value; when no data in the Table.
		if(resultList.get(0) != null)
		{
			maxPk = finYearFormat+"/D/" + Integer.toString(Integer.parseInt(resultList.get(0).toString()) + 1);
		}
		
		return maxPk;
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
		try {
			RakeDepartureHdrEBean header=(RakeDepartureHdrEBean) obj;
			
		//	String depRakeNo = this.getAutoGenPKForRakeNo();
			
			header.setDeparture_rake_no(header.getRake_no());
			
			@SuppressWarnings("rawtypes")
			ArrayList rakeDetailList=(ArrayList) header.getRakeDepartureDetail();
			for(int i=0;i<rakeDetailList.size();i++)
			{
				RakeDepartureDetailEBean detail=(RakeDepartureDetailEBean) rakeDetailList.get(i);
				detail.setDeparture_rake_no(header.getDeparture_rake_no());
				detail.setCreated_by(header.getCreated_by());
				detail.setCreated_on(header.getCreated_on());
				/*detail.setLoad_empty_flag(detail.getLoadEmptyDesc());
				detail.setCont1_load_empty_flag(detail.getCont1LoadEmptyDesc());
				detail.setCont2_load_empty_flag(detail.getCont2LoadEmptyDesc());
				detail.setCont_size1(detail.getContSize1Desc());
				detail.setCont_size2(detail.getContSize2Desc());
				detail.setCargo_cont_flag(detail.getCargoContFlagDesc());*/
				
				detail.setLoad_empty_flag(detail.getLoad_empty_flag());
				detail.setCont1_load_empty_flag(detail.getCont1_load_empty_flag());
				detail.setCont2_load_empty_flag(detail.getCont2_load_empty_flag());
				detail.setCont_size1(detail.getCont_size1());
				detail.setCont_size2(detail.getCont_size2());
				detail.setCargo_cont_flag(detail.getCargo_cont_flag());
				detail.setCargo_type_cd(detail.getCargo_type_cd());
				detail.setCargo_cd(detail.getCargo_cd());
			}
			
			@SuppressWarnings("rawtypes")
			ArrayList vesselList = (ArrayList)header.getVesselDetail();
			
			for(int i = 0;i<vesselList.size();i++)
			{
				RakeDepartureVesselDetailEBean vesselEBean = (RakeDepartureVesselDetailEBean)vesselList.get(i);
				vesselEBean.setDeparture_rake_no(header.getDeparture_rake_no());
				vesselEBean.setCreated_by(header.getCreated_by());
				vesselEBean.setCreated_on(header.getCreated_on());
			}
			
			em.persist(header);
			em.flush();
			
			updateRO_TH_RAKE_GENERATION(header.getRake_no());
			return new String[] { "success",header.getRake_no()};	
			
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
	* Method Name:			updateRO_TH_RAKE_GENERATION
	* Date of Creation:		09-03-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update DEPARTURE_FLAG flag to Y in the RO_TH_RAKE_GENERATION after Rake Departure
	*
	********************************************************************/	
	
	private void updateRO_TH_RAKE_GENERATION(String rake_No)
	{
		 Connection conn = ModelUtil.getDSConnection();
			PreparedStatement ps = null;
		
			try {
				ps = conn.prepareStatement("UPDATE RO_TH_RAKE_GENERATION SET  DEPARTURE_FLAG = 'Y'  WHERE RAKE_NO =?");
				ps.setString(1,rake_No);
				ps.execute();
			
			} catch (Exception ex) {
				ex.printStackTrace();
			}finally {
	   			try {
	   				ps.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}

	   			try {
	   				conn.close();
	   			} catch (Exception ignore) {
	   				ignore.printStackTrace();
	   			}
	   		}	
	}
	
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	

	@Override
	public Object edit(Object obj) {
		try {
			RakeDepartureHdrEBean header=(RakeDepartureHdrEBean) obj;
			
			@SuppressWarnings("rawtypes")
			ArrayList rakeDetailList=(ArrayList) header.getRakeDepartureDetail();
			for(int i=0;i<rakeDetailList.size();i++)
			{
				RakeDepartureDetailEBean detail=(RakeDepartureDetailEBean) rakeDetailList.get(i);
				detail.setDeparture_rake_no(header.getDeparture_rake_no());
				detail.setCreated_by(header.getCreated_by());
				detail.setCreated_on(header.getCreated_on());
				
				/*detail.setLoad_empty_flag(detail.getLoadEmptyDesc());
				detail.setCont1_load_empty_flag(detail.getCont1LoadEmptyDesc());
				detail.setCont2_load_empty_flag(detail.getCont2LoadEmptyDesc());
				detail.setCont_size1(detail.getContSize1Desc());
				detail.setCont_size2(detail.getContSize2Desc());
				detail.setCargo_cont_flag(detail.getCargoContFlagDesc());*/
				
				detail.setLoad_empty_flag(detail.getLoad_empty_flag());
				detail.setCont1_load_empty_flag(detail.getCont1_load_empty_flag());
				detail.setCont2_load_empty_flag(detail.getCont2_load_empty_flag());
				detail.setCont_size1(detail.getCont_size1());
				detail.setCont_size2(detail.getCont_size2());
				detail.setCargo_cont_flag(detail.getCargo_cont_flag());
				detail.setCargo_type_cd(detail.getCargo_type_cd());
				detail.setCargo_cd(detail.getCargo_cd());
			}
			
			@SuppressWarnings("rawtypes")
			ArrayList vesselList = (ArrayList)header.getVesselDetail();
			
			for(int i = 0;i<vesselList.size();i++)
			{
				RakeDepartureVesselDetailEBean vesselEBean = (RakeDepartureVesselDetailEBean)vesselList.get(i);
				vesselEBean.setDeparture_rake_no(header.getDeparture_rake_no());
				vesselEBean.setCreated_by(header.getCreated_by());
				vesselEBean.setCreated_on(header.getCreated_on());
			}
			
			em.merge(header);
			em.flush();
			
			return new String[] { "success",header.getRake_no()};	
			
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
	* Method Name:			delete
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object delete(Object obj) {
		try {
			RakeDepartureHdrEBean header=(RakeDepartureHdrEBean) em.find(RakeDepartureHdrEBean.class,obj.toString());
			em.remove(header);
			return new String[] { "success",header.getDeparture_rake_no()};
		}  catch (Exception e) {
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
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	
	@Override
	public Object show(Object obj) {

		return null;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		
		String pk=(String) obj;
		RakeDepartureHdrEBean rakeDeptHdr=(RakeDepartureHdrEBean) em.find(RakeDepartureHdrEBean.class,obj.toString());
		ModelUtil.loadData(rakeDeptHdr.getRakeDepartureDetail());
		ModelUtil.loadData(rakeDeptHdr.getVesselDetail());
		
		try {
				ArrayList rakeDepList = (ArrayList)ModelUtil.getArrayListFromPersistanceBag(rakeDeptHdr.getRakeDepartureDetail().toArray(), RakeDepartureDetailEBean.class.getName());
				for(int i=0;i<rakeDepList.size();i++)
				{
					RakeDepartureDetailEBean dtlEBean=(RakeDepartureDetailEBean) rakeDepList.get(i);
				
					dtlEBean.setLoadEmptyDesc(dtlEBean.getLoad_empty_flag());
					dtlEBean.setCont1LoadEmptyDesc(dtlEBean.getCont1_load_empty_flag());
					dtlEBean.setCont2LoadEmptyDesc(dtlEBean.getCont2_load_empty_flag());
					dtlEBean.setContSize1Desc(dtlEBean.getCont_size1());
					dtlEBean.setContSize2Desc(dtlEBean.getCont_size2());
					dtlEBean.setCargoContFlagDesc(dtlEBean.getCargo_cont_flag());
				}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return rakeDeptHdr;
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

		String[] ob = (String[])obj;
		
		String deptRakeNo = "%" + (String)ob[0].toUpperCase() + "%";
		String rakeNo = "%" + (String)ob[1].toUpperCase() + "%";
		String deptDt = "%" + (String)ob[2].toUpperCase() + "%";
		String gatePassNo = "%" + (String)ob[3].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = ("SELECT r from RakeDepartureHdrEBean r " +
					" WHERE NVL(UPPER(r.departure_rake_no),' ') LIKE ?1 "+
					" AND NVL(UPPER(r.rake_no),' ') LIKE ?2 "+
				  	" AND UPPER(NVL(TO_CHAR(r.departure_date,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?3 "+
				 	" AND NVL(UPPER(r.gate_pass_no),' ') LIKE ?4 ");
			
			query = em.createQuery(q);
		
		query.setParameter(1, deptRakeNo);
		query.setParameter(2, rakeNo );
		query.setParameter(3, deptDt);
		query.setParameter(4, gatePassNo);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
	}

	/*********************************************************************
	*
	* Method Name:			deleteVessel
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete from database
	*
	********************************************************************/	
	
	@Override
	public Object deleteVessel(Object obj) {
		try {
			String[] pk=(String[]) obj;
			RakeDepartureVesselDetailEBean vessel=(RakeDepartureVesselDetailEBean) em.find(RakeDepartureVesselDetailEBean.class,new RakeDepartureVesselDetailPK(pk[0],pk[1]));
			em.remove(vessel);
			return new String[] { "success",vessel.getDeparture_rake_no()};
		}  catch (Exception e) {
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
	* Method Name:			lookupRakeNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupRakeNo(Object obj) {
		/*Query query = em.createQuery("SELECT a from RakeGenerationHdrEBean a,GatePassRakeEBean b " +
									" WHERE a.rake_no=b.rake_no and a.departure_flag='N' AND  " +
									" AND a.rake_no not in (select c.rake_no from RakeDepartureHdrEBean c where ) ");*/
		
		/*Query query = em.createQuery("select a  from GatePassRakeEBean a,GatePassRakeHdrEBean b  where a.gate_pass_no=b.gate_pass_no " +
				                     "and  b.gate_in_gate_out_pass_flag='I' and a.rake_no not in (select c.rake_no from RakeDepartureHdrEBean c) ") ;*/
		
		Query query = em.createQuery("SELECT a from RakeGenerationHdrEBean a " +
									" WHERE  a.departure_flag='N'  ") ;
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpGatePassNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpGatePassNo(Object obj) {
		Query query = em.createQuery("SELECT g from GatePassRakeEBean g WHERE g.rake_no = ?1" );
		query.setParameter(1, obj);							
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupWagonNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupWagonNo(Object obj) {
		/*String[] params=(String[])obj.toString().split("#");
		String wagon="";
		String rakeNo=params[0];
		if(params.length >1 )
			wagon=params[1];
		if(wagon.length()>0)
		{
			Query query = em.createNativeQuery(" SELECT c.rake_no, c.wagon_no,load_emp_flag,cargo_cont_flag,cont_no1, " +
											" cont_no2, cont_size1, cont_size2,cont1_load_empty_flag, cont2_load_empty_flag, cons_cd, consig_cd, " +
											" cargo_type, c.cargo_cd,cargotype.cargo_type_desc,cargo.cargo_cd_desc,cons.agent_nm,consig.agent_nm " +
											" FROM ro_td_req_gate_pass_rake a,ro_th_rake_generation b,ro_td_wagon_detail c, " +
											" vs_m_cargotype cargotype,vs_m_cargomst cargo,po_mh_agent cons,po_mh_agent consig "+
											" WHERE  a.rake_no=b.rake_no "+
											" AND b.rake_no=c.rake_no "+
											" AND c.cargo_type=cargoType.cargo_type_cd (+) "+
											" AND c.cargo_cd=cargo.cargo_cd (+) "+
											" AND c.cons_cd=cons.party_cd (+) "+
											" AND c.consig_cd=consig.party_cd (+) "+
											" AND b.rake_no=?1 "+
										 	" AND instr(?2,c.wagon_no) = 0 ");
			
			query.setParameter(1, rakeNo);							
			query.setParameter(2, wagon);
			@SuppressWarnings("unchecked")
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			ArrayList<WagonDetailEBean> newHolder=new ArrayList<WagonDetailEBean>();
			for(int i=0;i<holder.size();i++)
			{
				Object[] ob=(Object[]) holder.get(i);
				WagonDetailEBean wagonDtl=new WagonDetailEBean();
				
					if(ob[0] != null)
						wagonDtl.setRake_no(ob[0].toString());
					
					if(ob[1] != null)
						wagonDtl.setWagon_no(ob[1].toString());
					
					if(ob[2] != null)
						wagonDtl.setLoad_emp_flag(ob[2].toString());
					
					if(ob[3] != null)
						wagonDtl.setCargo_cont_flag(ob[3].toString());
					
					if(ob[4] != null)
						wagonDtl.setCont_no1(ob[4].toString());
					
					if(ob[5] != null)
						wagonDtl.setCont_no2(ob[5].toString());
					
					if(ob[6] != null)
						wagonDtl.setCont_size1(ob[6].toString());
					
					if(ob[7] != null)
						wagonDtl.setCont_size2(ob[7].toString());
					
					if(ob[8] != null)
						wagonDtl.setCont1_load_empty_flag(ob[8].toString());;
					
					if(ob[9] != null)
						wagonDtl.setCont2_load_empty_flag(ob[9].toString());
					
					if(ob[10] != null)
						wagonDtl.setCons_cd(ob[10].toString());
					
					if(ob[11] != null)
						wagonDtl.setConsig_cd(ob[11].toString());
					
					if(ob[12] != null)
						wagonDtl.setCargo_type(ob[12].toString());
					
					if(ob[13] != null)
						wagonDtl.setCargo_cd(ob[13].toString());
					
					if(ob[14] != null)
						wagonDtl.setCargoTypeDesc(ob[14].toString());
					
					if(ob[15] != null)
						wagonDtl.setCargoDesc(ob[15].toString());
					
					if(ob[16] != null)
						wagonDtl.setConsignorNm(ob[16].toString());
					
					if(ob[17] != null)
						wagonDtl.setConsigneeNm(ob[17].toString());
			
				newHolder.add(wagonDtl);
			}
		
			return newHolder;

		}
		else
		{
			Query query = em.createNativeQuery(" SELECT c.rake_no, wagon_no,load_emp_flag,cargo_cont_flag,cont_no1, " +
										" cont_no2, cont_size1, cont_size2,cont1_load_empty_flag, cont2_load_empty_flag, cons_cd, consig_cd, " +
										" cargo_type, c.cargo_cd,cargotype.cargo_type_desc,cargo.cargo_cd_desc,cons.agent_nm,consig.agent_nm " +
										" FROM ro_td_req_gate_pass_rake a,ro_th_rake_generation b,ro_td_wagon_detail c, " +
										" vs_m_cargotype cargotype,vs_m_cargomst cargo,po_mh_agent cons,po_mh_agent consig "+
										" WHERE  a.rake_no=b.rake_no "+
										" AND b.rake_no=c.rake_no "+
										" AND c.cargo_type=cargoType.cargo_type_cd (+) "+
										" AND c.cargo_cd=cargo.cargo_cd (+) "+
										" AND c.cons_cd=cons.party_cd (+) "+
										" AND c.consig_cd=consig.party_cd (+) "+
										" AND b.rake_no=?1 "+
								 		" AND b.departure_flag='N' ");
			
			query.setParameter(1, rakeNo);
			@SuppressWarnings("unchecked")
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			ArrayList<WagonDetailEBean> newHolder=new ArrayList<WagonDetailEBean>();
			for(int i=0;i<holder.size();i++)
			{
				Object[] ob=(Object[]) holder.get(i);
				WagonDetailEBean wagonDtl=new WagonDetailEBean();
				
					if(ob[0] != null)
						wagonDtl.setRake_no(ob[0].toString());
					
					if(ob[1] != null)
						wagonDtl.setWagon_no(ob[1].toString());
					
					if(ob[2] != null)
						wagonDtl.setLoad_emp_flag(ob[2].toString());
					
					if(ob[3] != null)
						wagonDtl.setCargo_cont_flag(ob[3].toString());
					
					if(ob[4] != null)
						wagonDtl.setCont_no1(ob[4].toString());
					
					if(ob[5] != null)
						wagonDtl.setCont_no2(ob[5].toString());
					
					if(ob[6] != null)
						wagonDtl.setCont_size1(ob[6].toString());
					
					if(ob[7] != null)
						wagonDtl.setCont_size1(ob[7].toString());
					
					if(ob[8] != null)
						wagonDtl.setCont_size2(ob[8].toString());
					
					if(ob[9] != null)
						wagonDtl.setCont1_load_empty_flag(ob[9].toString());;
					
					if(ob[10] != null)
						wagonDtl.setCont2_load_empty_flag(ob[10].toString());
					
					if(ob[11] != null)
						wagonDtl.setCons_cd(ob[11].toString());
					
					if(ob[12] != null)
						wagonDtl.setConsig_cd(ob[12].toString());
					
					if(ob[13] != null)
						wagonDtl.setCargo_type(ob[13].toString());
					
					if(ob[14] != null)
						wagonDtl.setCargo_cd(ob[14].toString());
					
					if(ob[15] != null)
						wagonDtl.setCargoTypeDesc(ob[15].toString());
					
					if(ob[16] != null)
						wagonDtl.setCargoDesc(ob[16].toString());
					
					if(ob[17] != null)
						wagonDtl.setConsignorNm(ob[17].toString());
					
					if(ob[18] != null)
						wagonDtl.setConsigneeNm(ob[18].toString());
			
				newHolder.add(wagonDtl);
			}*/
		
		//	return newHolder;
		//}
		
	//	String params=obj.toString();
		String[] params=(String[])obj.toString().split("#");
		String wagon=null;
		String queryStr =null;
		String rakeNo=params[0];
		if(params.length >1 )
			wagon=params[1];
		
		if(wagon == null || wagon.equals("") || wagon.equals(" ") || wagon.equals("null")){
			 queryStr = "select a from WagonsReadyForDepartureViewEBean a where a.rake_no='"+rakeNo+"'";
		}else{
			 queryStr = "select a from WagonsReadyForDepartureViewEBean a where a.rake_no='"+rakeNo+"' and a.wagon_no NOT IN ("+wagon+")";
		}
	    
		
		Query query = em
				.createQuery(queryStr);
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;	
		
	 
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

	@Override
	public Object lookupAgent(Object obj) {
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a where a.del_flag='N' ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lokupConsignor
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lokupConsignor(Object obj) {
		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a where a.del_flag='N' ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupConsignee
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupConsignee(Object obj) {
		Query query = em.createQuery("SELECT consignee FROM AgentRegistrationEBean consignee where consignee.del_flag='N' ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupCargoType
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupCargoType(Object obj) {
		Query query = em.createQuery("SELECT c FROM POScargoTypeEBean c where c.del_flag='N' ");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/*********************************************************************
	*
	* Method Name:			lookupCargo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupCargo(Object obj) {
		String s="";
		
		if(obj.toString().equals(""))
		{
			s=("SELECT cargo FROM CargoEBean cargo ");
			Query query = em.createQuery(s);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s=("SELECT cargo FROM CargoEBean cargo  where cargo.cargo_type_cd=?1 ");
			Query query = em.createQuery(s);
			query.setParameter(1, obj.toString());
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
	}

	/*********************************************************************
	*
	* Method Name:			lookupVesselNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookupVesselNo(Object obj) {
		String params=obj.toString();
		if(params.length()>0)
		{
			Query query = em.createQuery("SELECT view FROM VesselInfoViewEBean view WHERE instr(?1,view.vessel_no) = 0 ");
			query.setParameter(1, params);
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			return holder;
		}
		else
		{
			Query query = em.createQuery("SELECT view FROM VesselInfoViewEBean view ");
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			return holder;
		}
	}

	/*********************************************************************
	*
	* Method Name:			deleteRakeDeparture
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete from database
	*
	********************************************************************/	
	
	@Override
	public Object deleteRakeDeparture(Object obj) {
		try {
			String[] pk=(String[]) obj;
			RakeDepartureDetailEBean detail=(RakeDepartureDetailEBean) em.find(RakeDepartureDetailEBean.class,new RakeDepartureDetailPK(pk[0],pk[1]));
			em.remove(detail);
			return new String[] { "success",detail.getDeparture_rake_no()};
		}  catch (Exception e) {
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
