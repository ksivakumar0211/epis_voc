package model.cargoOperation.transaction.gateInMovement;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class GateInMovementSBean
 */
@Stateless
public class GateInMovementSBean implements GateInMovementSBeanRemote, GateInMovementSBeanLocal {
	
	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public GateInMovementSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
   	}
    
    @Override
	public Object filteredShow(Object ob) {
		// TODO Auto-generated method stub
		
		String[] param = (String[])ob;
		
		String chit_no="%"+param[0]+"%";
		String entry_datetime="%"+param[1]+"%";
		String from_location="%"+param[2]+"%";
		String to_location="%"+param[3]+"%";
		String ia_ea_no="%"+param[4]+"%";
		String cargo="%"+param[5]+"%";
		String qty="%"+param[6]+"%";
		String vehicle_no="%"+param[7]+"%";
		String number_of_bags="%"+param[8]+"%";
		
		String zone=param[10];
		
		String s=" SELECT p.chit_no,p.entry_datetime,upper(f.gate_name),upper(t.location_name),p.ia_ea_no,upper(i.cargo_cd_desc),p.qty,p.gate_move_id,p.vehicle_no,p.number_of_bags " +
				 " FROM GateInMovementEBean p,ImportExportApplicationViewEBean i,GateIdVWEBean f,CargoMoveLocVwEBean t" +
				 " WHERE NVL(UPPER(p.chit_no),' ') LIKE ?1 "+
				 " AND NVL(UPPER(p.entry_datetime),' ') LIKE ?2 " +
				 " AND NVL(UPPER(f.gate_name),' ') LIKE ?3 " +
				 " AND NVL(UPPER(t.location_name),' ') LIKE ?4 " +
				 " AND NVL(UPPER(p.ia_ea_no),' ') LIKE ?5 " +
				 " AND NVL(UPPER(i.cargo_cd),' ') LIKE ?6 "+
				 " AND NVL(UPPER(p.qty),' ') LIKE ?7 "+
				 " AND NVL(UPPER(p.vehicle_no),' ') LIKE ?8 "+
				 " AND NVL(UPPER(p.number_of_bags),' ') LIKE ?9 "+
				 " AND f.gate_id=p.gate_id "+
				 " AND t.location_cd=p.to_location "+
				 " AND i.cargo_cd=p.cargo "+
				 " AND i.ia_ea_no=p.ia_ea_no "+
				 " AND p.zone_id = ?10 "+
				 " ORDER BY p.created_on DESC ";
		
		Query query = em.createQuery(s);
		query.setParameter(1, chit_no);
		query.setParameter(2, entry_datetime);
		query.setParameter(3, from_location);
		query.setParameter(4, to_location); 
		query.setParameter(5, ia_ea_no);
		query.setParameter(6, cargo);
		query.setParameter(7, qty);
		query.setParameter(8, vehicle_no);
		query.setParameter(9, number_of_bags);
		query.setParameter(10, zone);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			GateInMovementEBean gateInMovementEBean=new GateInMovementEBean();
			if(result[0]!=null)
			gateInMovementEBean.setChit_no(result[0].toString());
			gateInMovementEBean.setEntry_datetime(result[1].toString());
			gateInMovementEBean.setGateName(result[2].toString());
			gateInMovementEBean.setToLocationName(result[3].toString());
			if(result[4]!=null)
			gateInMovementEBean.setIa_ea_no(result[4].toString());
			if(result[5]!=null)
			gateInMovementEBean.setCargoCdIaDesc(result[5].toString());
			if(result[6]!=null)
				gateInMovementEBean.setQty(result[6].toString());
			gateInMovementEBean.setGate_move_id(result[7].toString());
			gateInMovementEBean.setVehicle_no(result[8].toString());
			if(result[9]!=null)
			gateInMovementEBean.setNumber_of_bags(result[9].toString());
			newList.add(gateInMovementEBean);
		}
		return newList;
    	
	}
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		14-FEB-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		GateInMovementEBean gateInMovementEBean = (GateInMovementEBean) obj;
		
		try {
//			String gateMoveId = ModelUtil.getMaxValPK("PO_T_GATE_MOVEMENT_CR","GATE_MOVE_ID","GI/",10);
			//String gateMoveId = this.getAutoGenPK();
			String gateMoveId = getGateMoveId(); // function modified
			
			/** Gatepass Vehicle Banning Validation added on 07.02.2013,as instructed by Subhabrata da **/
			String entryDateTime = gateInMovementEBean.getEntry_datetime().substring(0,10);
			
			/* commented dated on 18.04.2014 */
			//String gatePassBan = getGatepassVehclePassValidity(entryDateTime,gateInMovementEBean.getVehicle_no());
			//if(gatePassBan==null||gatePassBan.trim()==""||gatePassBan.isEmpty()){
			//	return new String[] { "err", "The Vehicle Has No Valid Pass" };
			//}else{
							
				gateInMovementEBean.setUom("U/1");
				gateInMovementEBean.setIn_out_flag("I");
				Date year=new Date();
				gateInMovementEBean.setMovement_date(year);	
				String entryDate = ModelUtil.dateTimeYYYYToString(year);
				gateInMovementEBean.setEntry_datetime(entryDate);
				
				gateInMovementEBean.setGate_move_id(gateMoveId);
				gateInMovementEBean.setChit_no(gateMoveId);
				gateInMovementEBean.setItem_no("1");
				em.persist(gateInMovementEBean);
				em.flush();
						
				return new String[] { "success",gateInMovementEBean.getGate_move_id() };
			//}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
			String eMsg=getErrorOracle(e);
			if(eMsg==null)
			eMsg=e.getMessage();
			
			else
			{
				 int se = eMsg.indexOf(":");
		         int ee = eMsg.indexOf("\n");
		         eMsg = eMsg.substring(se,ee);
		         int c = eMsg.lastIndexOf(":");
		         eMsg = eMsg.substring(c);
		         eMsg = eMsg.replace(":", "");
			}
			
			return new String[] { "err", eMsg };
		}
	}
	
	private String getGateMoveId()
	{
		
		Query query = em
				.createNativeQuery("select PO_PROCESS_PKG.gate_chit_gen_fn('GI','PO_T_GATE_MOVEMENT_CR','GATE_MOVE_ID',4,sysdate) from dual");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String result = resultList.get(0).toString();
		return result;
	}
	
	private String getGatepassVehclePassValidity(String entry_date_s, String vehicle_no){
		
		/*String sql=" select count(*) from PO_T_BANDED_VEHICLES "+
				   " where TO_DATE('"+entry_date_s+"','DD-MM-RRRR') between TO_DATE(banded_from_on,'DD-MM-RRRR') and nvl(TO_DATE(band_to_revoke_on,'DD-MM-RRRR'),TO_DATE(add_months(sysdate,12),'DD-MM-RRRR'))"+
				   " and upper(vehicle_no) = upper('"+vehicle_no+"')" +
				   " and BAND_TO_REVOKE_ON is null "+
				   " and REVOKE_REMARK is null "+
				   " and BAND_REVOKE_BY is null ";*/
		
		String sql=" select GATEPASS_LICENSE_ID from PO_T_GATEPASS_LICENSE_CR "+
				   " where upper(VEHICLE_PVT_EQUIP) = upper('"+vehicle_no+"') "+
				   " and TO_DATE('"+entry_date_s+"','DD-MM-RRRR') between TO_DATE(VALID_FROM,'DD-MM-RRRR') and TO_DATE(VALID_TO,'DD-MM-RRRR')" ;
				   
		Query query = em.createNativeQuery(sql);
		
		@SuppressWarnings("rawtypes")
		ArrayList result=(ArrayList) query.getResultList();
		
		if(result.size()>0)
			return result.get(0).toString();
		else
			return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			getAutoGenPK
	* Date of Creation:		25-MAR-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a max primary key
	*
	********************************************************************/	
	
	private String getAutoGenPK()
	{
			
		Query query = em.createNativeQuery(" select lpad(MAX(to_number(substr(GATE_MOVE_ID,4)) + 1),7,'0') "+
										   " from PO_T_GATE_MOVEMENT_CR "+
										   " where substr(GATE_MOVE_ID,1,2)='GI' ") ;		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		String maxPk ="";  
		if(resultList.get(0) != null)
		{
			maxPk = "GI/"+resultList.get(0);
		}else{
			//Default value; when no data in the Table. 
			maxPk = "GI/0000001";
		}
		return maxPk;
	}
	
	@Override
	public String vehicleNoCheck(Object obj)
	{
		GateInMovementEBean gateInMovementEBean = (GateInMovementEBean) obj;
		Query query = em
				.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
		
		query.setParameter(1, gateInMovementEBean.getVehicle_no());
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String result = resultList.get(0).toString();
		return result;
	}
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		14-FEB-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To update/edit a record in DataBase.
		*
		********************************************************************/
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub

			GateInMovementEBean gateInMovementEBean = (GateInMovementEBean) obj;
			
			try {
				gateInMovementEBean.setUom("U/1");
				gateInMovementEBean.setIn_out_flag("I");
				//Date year=new Date();
				//gateInMovementEBean.setMovement_date(year);		/// modfied on 14.06.2013 by prosenjit,as instructed by Suman da.
				
				gateInMovementEBean.setMovement_date_s(gateInMovementEBean.getEntry_datetime());
				
				String gateIn=gateInMovementEBean.getGate_move_id();
				gateInMovementEBean.setChit_no(gateIn);
				gateInMovementEBean.setItem_no("1");
				em.merge(gateInMovementEBean);
				em.flush();
				return new String[] { "success",gateInMovementEBean.getGate_move_id()};
			} catch (Exception e) {

				String eMsg=getErrorOracle(e);
				if(eMsg==null)
					eMsg=e.getMessage();
				else
				{
					 int se = eMsg.indexOf(":");
			         int ee = eMsg.indexOf("\n");
			         eMsg = eMsg.substring(se,ee);
			         int c = eMsg.lastIndexOf(":");
			         eMsg = eMsg.substring(c);
			         eMsg = eMsg.replace(":", "");
				}
				return new String[] { "err", eMsg};
			}
		}
		
		@Override
		public Object getByPK(Object obj) {
			GateInMovementEBean gateInMovementEBean = new GateInMovementEBean();
			gateInMovementEBean = em.find(GateInMovementEBean.class,(String) obj);

			/*Query query = em
					.createQuery(" SELECT s.cargo_cd,s.cargo_cd_desc,s.agent_name " 
							+ " FROM ImportExportApplicationViewEBean s "
							+ " WHERE s.ia_ea_no = ?1 " );
			query.setParameter(1, gateInMovementEBean.getIa_ea_no());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			Object[] result=(Object[]) resultList.get(0);
			gateInMovementEBean.setCargoCdDesc(result[1].toString());
			gateInMovementEBean.setAgentName(result[2].toString());
			
			Query query1 = em
					.createQuery(" SELECT s.location_name " 
							+ " FROM CargoMoveLocVwEBean s "
							+ " WHERE s.location_cd = ?1 " );
			query1.setParameter(1, gateInMovementEBean.getFrom_location());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
//			Object[] result1=(Object[]) resultList1.get(0);
			gateInMovementEBean.setLocationName(resultList1.get(0).toString());
			
			Query query2 = em
					.createQuery(" SELECT s.location_name " 
							+ " FROM CargoMoveLocVwEBean s "
							+ " WHERE s.location_cd = ?1 " );
			query2.setParameter(1, gateInMovementEBean.getTo_location());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
//			Object[] result2=(Object[]) resultList2.get(0);
			gateInMovementEBean.setToLocationName(resultList2.get(0).toString());
			
			Query query3 = em
					.createQuery(" SELECT s.gate_name " 
							+ " FROM GateIdVWEBean s "
							+ " WHERE s.gate_id = ?1 " );
			query3.setParameter(1, gateInMovementEBean.getGate_id());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList3 = (ArrayList<Object>) query3.getResultList();
//			Object[] result2=(Object[]) resultList2.get(0);
			gateInMovementEBean.setGateName(resultList3.get(0).toString());
			*/
			
			return gateInMovementEBean;
		}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		14-FEB-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase .
	*
	********************************************************************/	
	@Override
	public Object delete(Object obj) {
		try{
			String pk=(String) obj;
			GateInMovementEBean header=em.find(GateInMovementEBean.class, pk);
			em.remove(header);
			return new String[] {"success", pk};
			}
			catch (Exception e) {
				e.printStackTrace();
				return new String[] { "err", e.getMessage() };
			}
	}

	
	/*********************************************************************
	*
	* Method Name:			getErrorOracle
	* Date of Creation:		14-FEB-2013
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
	* Method Name:			showForAdd
	* Date of Creation:		14-FEB-2013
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

		/* Query modified as per Issue solman id = 8000000816. */
		/*Query query = em
				.createQuery(" SELECT p.chit_no,p.entry_datetime,upper(f.gate_name),upper(t.location_name),p.ia_ea_no,upper(i.cargo_cd_desc),p.gate_move_id,p.qty,p.vehicle_no,p.number_of_bags " +
						 " FROM GateInMovementEBean p,ImportExportApplicationViewEBean i,GateIdVWEBean f,CargoMoveLocVwEBean t" +
						 " WHERE f.gate_id=p.gate_id "+
						 " AND t.location_cd=p.to_location "+
						 " AND i.cargo_cd=p.cargo "+
						 " AND i.ia_ea_no=p.ia_ea_no "+
						 " AND p.created_by = ?1 " + 
						 " AND p.created_on >= ?2 "+ 
						 " ORDER BY p.created_on DESC ");*/
		
		/*Query query = em
				.createQuery(" SELECT p.chit_no,p.entry_datetime,upper(f.gate_name),upper(t.location_name),p.ia_ea_no," +
						"upper(i.cargo_cd_desc)," +
						"p.gate_move_id,p.qty,p.vehicle_no,p.number_of_bags " +
						 " FROM GateInMovementEBean p, " +
						 "(select A.ia_ea_no, B.cargo_cd,  "+
						 "(SELECT cargo_cd_desc  "+
								 "FROM CargoEBean  "+
								 "WHERE cargo_cd = B.cargo_cd)  "+
								 "cargo_cd_desc "+
								 "FROM ImportExportApplicationHeaderEBean A, ImportExportApplicationConventionalDetailEBean B  "+
								 "WHERE A.ia_ea_no = B.ia_ea_no  "+
								 "and status_flag in('A','S') "+
								"order by application_date desc,item_no) i, "+
								"GateIdVWEBean f,CargoMoveLocVwEBean t" +
						 " WHERE f.gate_id=p.gate_id "+
						 " AND t.location_cd=p.to_location "+
						 " AND i.cargo_cd=p.cargo "+
						 " AND i.ia_ea_no=p.ia_ea_no "+
						 " AND p.created_by = ?1 " + 
						 " AND p.created_on >= ?2 "+ 
						 " ORDER BY p.created_on DESC ");*/
		
		Query query = em
				.createNativeQuery(" SELECT p.chit_no,p.entry_datetime,upper(f.gate_name),upper(t.location_name),p.ia_ea_no, "+
						"upper(i.cargo_cd_desc), "+
						"p.gate_move_id,p.qty,p.vehicle_no,p.number_of_bags  "+
						"FROM po_t_gate_movement_cr p, "+
						"(select A.ia_ea_no, B.cargo_cd,  (SELECT   cargo_cd_desc  "+
								"FROM   vs_m_cargomst  "+
								"WHERE   cargo_cd = B.cargo_cd)  cargo_cd_desc "+
								"FROM   po_th_ia_ea A, "+
								"po_td_ia_ea_conv_cargo B  "+
								"WHERE   A.ia_ea_no = B.ia_ea_no  and status_flag in('A','S') order by application_date desc,item_no) i, "+ 
								"po_gate_id_vw f, "+
								"po_cargo_move_loc_vw t "+
								"WHERE f.gate_id=p.gate_id  AND t.location_cd=p.to_location  "+
								"AND i.cargo_cd=p.cargo  "+
								"AND i.ia_ea_no=p.ia_ea_no  "+
								"and p.created_by = ?1 "+
								"AND p.created_on >= ?2 "+
								"ORDER BY p.created_on DESC "	);
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			GateInMovementEBean gateInMovementEBean=new GateInMovementEBean();
			if(result[0]!=null)
			gateInMovementEBean.setChit_no(result[0].toString());
			gateInMovementEBean.setEntry_datetime(result[1].toString());
			gateInMovementEBean.setGateName(result[2].toString());
			gateInMovementEBean.setToLocationName(result[3].toString());
			if(result[4]!=null)
			gateInMovementEBean.setIa_ea_no(result[4].toString());
			if(result[5]!=null)
			gateInMovementEBean.setCargoCdIaDesc(result[5].toString());
			gateInMovementEBean.setGate_move_id(result[6].toString());
			if(result[7]!=null)
				gateInMovementEBean.setQty(result[7].toString());
			gateInMovementEBean.setVehicle_no(result[8].toString());
			if(result[9]!=null)
			gateInMovementEBean.setNumber_of_bags(result[9].toString());
			newList.add(gateInMovementEBean);
		}
		return newList;
		//return resultList;
	}// End of Method.
	
	@Override
	public Object lookUpIaEaNumnber(Object ob) {
		
		Object[] param=(Object[]) ob;
		
		String s="SELECT i FROM ImportApplicationViewEBean i where i.balance_quantity>0 " +
				" And NVL(DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
				" ORDER BY i.ia_ea_no DESC" ;
		Query query = em.createQuery(s);
		query.setParameter(1, param[1].toString());  
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	/* new Light Weight method added on 15.10.2013 */
	@Override
	@SuppressWarnings("unchecked")
	public String lookUpIaEaNumnberLight(String[] param){
		
		String sql = 		
		" SELECT i.IA_EA_NO,i.CARGO_CD_DESC,i.NO_OF_PACKAGES,i.VESSEL_NO,i.VESSEL_NAME,i.AGENT_NAME,i.FILED_QUANTITY,i.BALANCE_QUANTITY,i.ENTERED_QUANTITY," +
		" i.CARGO_CD,i.PARTY_CD,i.ITEM_NO,i.MESSAGE_FIELD FROM PO_TH_IA_VW i " +
		" WHERE i.BALANCE_QUANTITY>0 " +
		" AND NVL(DECODE(SUBSTR(i.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE '"+param[0]+"'" +
		" ORDER BY i.IA_EA_NO DESC ";
		
		Query q = em.createNativeQuery(sql);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		
		String ret = "IA/EA No:50,,Cargo:80,,No of Packages:50,,Vessel No:80,,Vessel Name:80,,CHA Name:50,,Filed Qty:50,,Balance Qty:50,,Entered Qty:50,," +
				"Cargo_cd:0,,Party_cd:0,,Item_no:0,,Msg_fld:0####"+sb.substring(2);
		return ret;
	}
	
	
	@Override
	public String lookupIaEaNumnber(String[] params) {
		
		//String s="SELECT ia_ea_no,cargo_cd_desc,balance_quantity,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no FROM ImportExportApplicationViewEBean i where i.ia_ea_no like :ia_ea_no and i.balance_quantity>0 ORDER BY i.vessel_no desc,i.ia_ea_no asc";
		String s="SELECT ia_ea_no,cargo_cd_desc,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no,message_field " +
				"FROM ImportApplicationViewEBean i where UPPER(i.ia_ea_no) like UPPER(:ia_ea_no) " +
				"and i.balance_quantity>0 " +
				"AND DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1')=:zoneId " +
				"ORDER BY i.ia_ea_no DESC" ;
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	
	@Override
	public Object lookUpLocation(Object ob) {
		Query query = em.createQuery(" SELECT s FROM CargoMoveLocVwEBean s "
				+" WHERE  s.loc_cat_desc !=?1 "
				+" order by s.location_name ");
		query.setParameter(1, "VESSEL");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	

	@Override
	public String lookupLocation(String[] params) {
		String s="SELECT location_name,location_cd,loc_cat_desc FROM CargoMoveLocVwEBean s WHERE UPPER(s.location_name) like UPPER(:location_name) and  s.loc_cat_desc !='VESSEL' order by s.location_name ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	
	
	@Override
	public Object lookUpVesselNo(Object ob) {
		Query query = em.createQuery("SELECT s FROM PortInfoViewEBean s ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	
	@Override
	public Object lookUpGateId(Object ob) {
		
		String s="SELECT i FROM GateIdVWEBean i ORDER BY i.gate_id";
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}


	@Override
	public String lookupGateId(Map<?,?> params) {
		return ModelUtil.getAutoCompleteLOV(em,"SELECT gate_name,gate_id FROM GateIdVWEBean i where UPPER(i.gate_name) like UPPER(:gateName) ORDER BY i.gate_id",params);
	}


}
