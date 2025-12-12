package model.railwayOperation.transaction.rakeGeneration;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Timestamp;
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

import model.agent.master.registration.AgentRegistrationEBean;
import model.finance.transaction.billGeneration.BillGenEBean;
import model.railwayOperation.transaction.assesment.AssesmentHdrEBean;
import model.util.ModelUtil;



/**
 * Session Bean implementation class RakeGenerationSBean
 */
@Stateless
public class RakeGenerationSBean implements RakeGenerationSBeanRemote, RakeGenerationSBeanLocal {

    /**
     * Default constructor. 
     */
    public RakeGenerationSBean() {
        // TODO Auto-generated constructor stub
    }
    @PersistenceContext
	EntityManager em;
    private final DateFormat yyFormat = new SimpleDateFormat("yy");
    private final SimpleDateFormat sdf = new SimpleDateFormat("MM");
	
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
		Date finYr=new Date();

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
		Query query = em.createNativeQuery(" SELECT CAST(MAX(to_number(substr(r.rake_no,7))) AS VARCHAR2(5)) X FROM RO_TH_RAKE_GENERATION r WHERE SUBSTR(r.rake_no,1,5)='"+finYearFormat+"'");
		
		@SuppressWarnings("unchecked")
		ArrayList<String> resultList = (ArrayList<String>) query.getResultList();
		
		String maxPk ="";  
		if(resultList.get(0) != null)
		{
			maxPk = finYearFormat+"/"+ String.format("%05d",(Integer.parseInt(resultList.get(0)) + 1)); //Integer.parseInt((String)resultList.get(0)) ;
		}else{
			//Default value; when no data in the Table. 
			//maxPk = finYearFormat+"/A/1";
			maxPk = finYearFormat+"/"+String.format("%05d",1);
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
		// TODO Auto-generated method stub
    	
    	RakeGenerationHdrEBean rakeHdrEBean = (RakeGenerationHdrEBean) obj;
    	ArrayList<VesselDetailEBean> modifiedWithRakeNoList = new ArrayList<VesselDetailEBean>();

		try {
			
			String rakeNo = this.getAutoGenPKForRakeNo();
			
			rakeHdrEBean.setRake_no(rakeNo);
			rakeHdrEBean.setDeparture_flag("N");
						
			// Vessel Detail Starts
			
				
				if(rakeHdrEBean.getVessel() != null)
				{
					ArrayList vesselList = (ArrayList)rakeHdrEBean.getVessel();
						
					for(int srl = 0;vesselList != null && srl < vesselList.size();srl++)
					{
						VesselDetailEBean vesselEBean = (VesselDetailEBean)vesselList.get(srl);
						vesselEBean.setRake_no(rakeHdrEBean.getRake_no());
						vesselEBean.setSrl_no(getVslDtlSrlNo(rakeHdrEBean.getRake_no()));
						modifiedWithRakeNoList.add(vesselEBean);
					}
				}
		
			rakeHdrEBean.setVessel(modifiedWithRakeNoList);
			em.persist(rakeHdrEBean);
			em.flush();
			
			return new String[] { "success",rakeHdrEBean.getRake_no()};	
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
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		RakeGenerationHdrEBean rakeHdrEBean = (RakeGenerationHdrEBean) obj;
		ArrayList<VesselDetailEBean> modifiedWithRakeNoList = new ArrayList<VesselDetailEBean>();
		rakeHdrEBean.setDeparture_flag("N");
		try{			
			
			if(rakeHdrEBean.getVessel() != null)
			{
				ArrayList vesselList = (ArrayList)rakeHdrEBean.getVessel();
				for(int srl = 0;vesselList != null && srl < vesselList.size();srl++)
				{
					VesselDetailEBean vesselEBean = (VesselDetailEBean)vesselList.get(srl);
						if(vesselEBean.getSrl_no()==null || vesselEBean.getSrl_no().equals(""))
						{
							vesselEBean.setRake_no(rakeHdrEBean.getRake_no());
							vesselEBean.setSrl_no(getVslDtlSrlNo(rakeHdrEBean.getRake_no()));
						}
					modifiedWithRakeNoList.add(vesselEBean);
				}
			}
			
			rakeHdrEBean.setVessel(modifiedWithRakeNoList);
			em.merge(rakeHdrEBean);
			em.flush();

			return new String[] { "success",rakeHdrEBean.getRake_no()};	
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
		// TODO Auto-generated method stub
		
		try{
			RakeGenerationHdrEBean rakeHdrEBean=(RakeGenerationHdrEBean) em.find(RakeGenerationHdrEBean.class, obj.toString());
			boolean flag=true;
					
			if(!flag)
			{	
				em.remove(rakeHdrEBean);
				return new String[] {"success", obj.toString()};
			}
			else
				return new String[] { "err", obj.toString()};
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
	* Method Name:			deleteWagon
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object deleteWagon(Object ob) {
		try{
			String[] pk=(String[]) ob;
			WagonDetailEBean wagon=(WagonDetailEBean) em.find(WagonDetailEBean.class,new WagonDetailPK(pk[0],pk[1]));
			if(wagon.getLoad_unload_status_flag()==null)
				{
					em.remove(wagon);
					return new String[] {"success", pk[0]};
				}
			else
				{
					return new String[] {"Cannot Deleted Record,Load/Unload Flag is not null"};
				}
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}
	
	/*********************************************************************
	*
	* Method Name:			deleteVessel
	* Date of Creation:		26-JUL-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object deleteVessel(Object ob) {
		try{
			String[] pk=(String[]) ob;
			VesselDetailEBean vessel=(VesselDetailEBean) em.find(VesselDetailEBean.class,new VesselDetailPK(pk[0],pk[1]));
			
			em.remove(vessel);
					return new String[] {"success", pk[0]};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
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
		// TODO Auto-generated method stub

		return null;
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
		
		String rakeNo = "%" + (String)ob[0].toUpperCase() + "%";
		String arrivalDt_s = "%" + (String)ob[1].toUpperCase() + "%";
		String trainNm = "%" + (String)ob[2].toUpperCase() + "%";
		
		String agent_cd = "%" + (String)ob[3].toUpperCase() + "%";
		String agentNm = "%" + (String)ob[4].toUpperCase() + "%";
		String asst_bill_no = "%" + (String)ob[5].toUpperCase() + "%";
		
		Query query = null;
		
		String 	q = ("SELECT r from RakeGenerationHdrEBean r " +
					" WHERE NVL(UPPER(r.rake_no),' ') LIKE ?1 "+
				  	" AND UPPER(NVL(TO_CHAR(r.arrival_dt,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "+
				 	" AND NVL(UPPER(r.train_name),' ') LIKE ?3 "+
				  	" AND NVL(UPPER(r.agent_cd),' ') LIKE ?4"+
				 	" AND NVL(UPPER(r.agRegEBean.agent_nm),' ') LIKE ?5"+
				  	" AND NVL(UPPER(r.asst_bill_no),' ') LIKE ?6 ORDER BY r.rake_no desc " );
			
			query = em.createQuery(q);
		
		query.setParameter(1, rakeNo);
		query.setParameter(2, arrivalDt_s );
		query.setParameter(3, trainNm);
		query.setParameter(4, agent_cd);
		query.setParameter(5, agentNm );
		query.setParameter(6, asst_bill_no);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;			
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
		// TODO Auto-generated method stub

			String[] pk=(String[]) obj;
			RakeGenerationHdrEBean rakeHdrEBean=(RakeGenerationHdrEBean) em.find(RakeGenerationHdrEBean.class,pk[0].toString());
			ModelUtil.loadData(rakeHdrEBean.getVessel());
			return rakeHdrEBean;
		}
		
	/*********************************************************************
	*
	* Method Name:			lookUpConsignee
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpConsignee(Object ob) {

		Query query = em.createQuery("SELECT p FROM ConsigneeExporterMasterEBean p ORDER BY p.consign_name");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public String lookUPConsignee(String[] params) {
	
		String s ="SELECT p.consign_name,p.consignee_code FROM ConsigneeExporterMasterEBean p WHERE upper(p.consign_name) like upper(:rake_consignee_name) ORDER BY p.consign_name";
	
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	/*********************************************************************
	*
	* Method Name:			lookUpConsignor
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpConsignor(Object ob) {

		Query query = em.createQuery("SELECT consignor FROM AgentRegistrationEBean consignor where consignor.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpCargo(Object ob) {

		String s="";
		
		if(ob.toString().equals(""))
		{
			
			
			s=("SELECT cargo FROM CargoEBean cargo ");
			Query query = em.createQuery(s);
			
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		else
		{
			
			s=("SELECT cargo FROM CargoEBean cargo  where cargo.cargo_type_cd=?1 ");
			Query query = em.createQuery(s);
			query.setParameter(1, ob);
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();

			return holder;
		}
		
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpCargoType
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpCargoType(Object ob) {

		Query query = em.createQuery("SELECT cargoType FROM POScargoTypeEBean cargoType ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpOwingRailway
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpOwingRailway(Object ob) {

		Query query = em.createQuery("SELECT owingRailway FROM OwingRailwayEBean owingRailway ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpWagonType
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpWagonType(Object ob) {

		Query query = em.createQuery("SELECT wagonType FROM WagonTypeEBean wagonType where wagonType.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpLocoIndentNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpLocoIndentNo(Object ob) {

		Query query = em.createQuery("SELECT loco FROM LocoRequisitionEBean loco WHERE loco.agent_cd=?1");
		query.setParameter(1, ob);
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	/*********************************************************************
	*
	* Method Name:			lookUpSourceStation
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpSourceStation(Object ob) {

		Query query = em.createQuery("SELECT railWay FROM RailwayStationEBean railWay where railWay.del_flag='N' ");
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	@Override
	public String lookUPSourceStation(String[] params) {
	
		String s ="SELECT railWay.stn_name,railWay.stn_cd FROM RailwayStationEBean railWay where railWay.del_flag='N' and  upper(railWay.stn_name) like upper(:stn_name)";
	
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	/*********************************************************************
	*
	* Method Name:			lookUpAgent
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpAgent(Object ob) {

		
		String s ="select a.agent_nm,a.party_cd,b.agent_category "+
					" from AgentRegistrationEBean a,AgentBankDetailsEBean b  "+
					" where a.party_cd=b.party_cd  "+
					" and  a.del_flag ='N'  "+
					" order by a.agent_nm,b.agent_category ";
		
		Query query = em.createQuery(s);
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<AgentRegistrationEBean> newList = new ArrayList<AgentRegistrationEBean>();
		
		for(int i=0;i<holder.size();i++)
		{
			Object[] result=(Object[]) holder.get(i);
			AgentRegistrationEBean agentRegistrationEBean=new AgentRegistrationEBean();		
			
			agentRegistrationEBean.setAgent_category(result[2].toString());
			agentRegistrationEBean.setAgent_nm(result[0].toString());
			agentRegistrationEBean.setParty_cd(result[1].toString());
			newList.add(agentRegistrationEBean);			
		}
			
		return newList;
	}
	
	
	@Override
	public String lookUPAgent(String[] params) {
	
		String s ="select a.agent_nm,a.party_cd,b.agent_category "+
											" from AgentRegistrationEBean a,AgentBankDetailsEBean b  "+
											" where a.party_cd=b.party_cd  "+
											" and  a.del_flag ='N'  "+
											" and  upper(a.agent_nm) like upper(:agent)  "+
											" order by b.agent_category,a.agent_nm ";
	
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpForVslDtl
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpForVslDtl(Object ob) {

		Query query = em.createQuery("SELECT view FROM EquipmentVcnIndentVWEBean view Order By view.vessel_no DESC "); //EquipmentVcnIndentVWEBean
		
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	/*********************************************************************
	*
	* Method Name:			lookUpAsstBillNo
	* Date of Creation:		23-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup table
	*
	********************************************************************/	
	
	@Override
	public Object lookUpAsstBillNo(Object ob) {

		String s="";
		String s1= "";
		
		
		s1= " select a.CFS_NO,a.VESSEL_NO,a.PRIVATE_FLAG,a.LOCO_FLAG,a.LOCO_IND_NO,b.vessel_name,b.PARTY_CD SA_Code,b.AGENT_NM SA_Name,a.CARGO_QTY "+
				",a.agent_cd,a.AGENT_CATEGORY,c.AGENT_NM "+  
				" from RO_T_RAIL_CHARGE_ASS a,EQ_VCN_INDENT_VW b,PO_MH_AGENT c "+  
				" where  a.agent_cd = c.PARTY_CD  and a.VESSEL_NO = b.VESSEL_NO (+) "+
				" and a.cfs_no not in  (select ASST_BILL_NO from RO_TD_ENDORSE_RAIL) order by a.CFS_NO desc";
			//  " and a.cfs_no not in  (select ASST_BILL_NO from RO_TH_RAKE_GENERATION )" ;
		
	//	s=("SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo ");
	//	Query query = em.createQuery(s);
		Query query = em.createNativeQuery(s1);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		
		ArrayList<AssesmentHdrEBean> resultList =new ArrayList<AssesmentHdrEBean>();
		
		for(int i=0;i<holder.size();i++){
			
			AssesmentHdrEBean assesmentHdrEBean = new AssesmentHdrEBean();
			assesmentHdrEBean=(AssesmentHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),
					new String[]{"asst_bill_no","vessel_no","private_flag","loco_flag","loco_ind_no","vessel_name","shipping_agent_cd","shipping_agent_name","cargo_qty","agent_cd","agent_category","agent"},AssesmentHdrEBean.class.getName());
			resultList.add(assesmentHdrEBean);
		}
		return resultList;
		
		/*if(ob.equals("null"))
		{
			
			s1= " select a.CFS_NO,a.VESSEL_NO,a.PRIVATE_FLAG,a.LOCO_FLAG,a.LOCO_IND_NO,b.vessel_name,b.PARTY_CD SA_Code,b.AGENT_NM SA_Name,a.CARGO_QTY "+
					   " from RO_T_RAIL_CHARGE_ASS a,EQ_VCN_INDENT_VW b "+  
					   " where a.VESSEL_NO = b.VESSEL_NO (+) "+
					   " and a.cfs_no not in  (select ASST_BILL_NO from RO_TD_ENDORSE_RAIL)";
			
		//	s=("SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo ");
		//	Query query = em.createQuery(s);
			Query query = em.createNativeQuery(s1);
			
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			ArrayList<AssesmentHdrEBean> resultList =new ArrayList<AssesmentHdrEBean>();
			
			for(int i=0;i<holder.size();i++){
				
				AssesmentHdrEBean assesmentHdrEBean = new AssesmentHdrEBean();
				assesmentHdrEBean=(AssesmentHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),
						new String[]{"cfs_no","vessel_no","private_flag","loco_flag","loco_ind_no","vessel_name","shipping_agent_cd","shipping_agent_name","cargo_qty"},AssesmentHdrEBean.class.getName());
				resultList.add(assesmentHdrEBean);
			}
			return resultList;
		}
		else
		{
			s1= " select a.CFS_NO,a.VESSEL_NO,a.PRIVATE_FLAG,a.LOCO_FLAG,a.LOCO_IND_NO,b.vessel_name,b.PARTY_CD SA_Code,b.AGENT_NM SA_Name,a.CARGO_QTY "+
					   " from RO_T_RAIL_CHARGE_ASS a,EQ_VCN_INDENT_VW b "+  
					   " where a.agent_cd = '"+ob.toString()+"'"+
					   " and a.VESSEL_NO = b.VESSEL_NO (+) "+
					   " and a.cfs_no not in  (select ASST_BILL_NO from RO_TD_ENDORSE_RAIL)";
		
			//s=("SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo WHERE asstBillNo.loco_ind_no = ?1 ");
			s=("SELECT asstBillNo FROM AssesmentHdrEBean asstBillNo where asstBillNo.agent_cd = ?1 ");
			Query query = em.createQuery(s);
			query.setParameter(1, ob.toString());
			
			Query query = em.createNativeQuery(s1);
			@SuppressWarnings("unchecked")
			ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
			
			ArrayList<AssesmentHdrEBean> resultList =new ArrayList<AssesmentHdrEBean>();
           for(int i=0;i<holder.size();i++){
				
				AssesmentHdrEBean assesmentHdrEBean = new AssesmentHdrEBean();
				assesmentHdrEBean=(AssesmentHdrEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])holder.get(i),
						new String[]{"asst_bill_no","vessel_no","private_flag","loco_flag","loco_ind_no","vessel_name","shipping_agent_cd","shipping_agent_name","cargo_qty"},AssesmentHdrEBean.class.getName());
				resultList.add(assesmentHdrEBean);
			}
			return resultList;
		}*/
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
	* Method Name:			getVslDtlSrlNo
	* Date of Creation:		14-August-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		String Rake Number
	* Outputs:				Generated Serial Number (Part of PK)
	* Purpose:				To Generated Serial Number for Primary key in RO_TD_RAKE_VESSEL_DETAIL Table.
	*
	********************************************************************/	
	
	private String getVslDtlSrlNo(String rakeNo){
		
		Connection conn = null;
		CallableStatement cs = null;
		String rtnSrl_no = "";
		
		try{
			conn = ModelUtil.getDSConnection();										
			cs = conn.prepareCall("{? = call EPISVOC.RO_TD_RAKE_VS_DTL_SRL_NO_FN(?)}");
			cs.registerOutParameter(1,Types.VARCHAR);
			cs.setString(2,rakeNo);
			cs.execute();			
			rtnSrl_no = cs.getString(1);		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return rtnSrl_no;
		
        }
	
	
	
}
	
	
	