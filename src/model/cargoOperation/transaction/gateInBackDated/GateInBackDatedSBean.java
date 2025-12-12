package model.cargoOperation.transaction.gateInBackDated;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.gateInMovement.GateInMovementEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class GateInBackDatedSBean
 */
@Stateless
public class GateInBackDatedSBean implements GateInBackDatedSBeanRemote, GateInBackDatedSBeanLocal {
	
	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public GateInBackDatedSBean() {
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
   	* Date of Creation:		31-MAR-2013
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
			String gateMoveId = getGateMoveId();
			gateInMovementEBean.setUom("U/1");
			gateInMovementEBean.setIn_out_flag("I");
			Date year=new Date();
			gateInMovementEBean.setMovement_date(year);	
			String entryDate = ModelUtil.dateTimeYYYYToString(year);
			gateInMovementEBean.setEntry_datetime(entryDate);
			
			gateInMovementEBean.setGate_move_id(gateMoveId);
			gateInMovementEBean.setChit_no(gateMoveId);
			em.persist(gateInMovementEBean);
			em.flush();
					
			return new String[] { "success",gateInMovementEBean.getGate_move_id() };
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
	
	/*********************************************************************
	*
	* Method Name:			getAutoGenPK
	* Date of Creation:		31-MAR-2013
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
		* Date of Creation:		31-MAR-2013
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
				Date year=new Date();
				gateInMovementEBean.setMovement_date(year);
				String gateIn=gateInMovementEBean.getGate_move_id();
				gateInMovementEBean.setChit_no(gateIn);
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
			
			return gateInMovementEBean;
		}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		31-MAR-2013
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
	* Date of Creation:		31-MAR-2013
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
	* Date of Creation:		31-MAR-2013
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
				.createQuery(" SELECT p.chit_no,p.entry_datetime,upper(f.gate_name),upper(t.location_name),p.ia_ea_no,upper(i.cargo_cd_desc),p.gate_move_id,p.qty,p.vehicle_no,p.number_of_bags " +
						 " FROM GateInMovementEBean p,ImportApplicationViewEBean i,GateIdVWEBean f,CargoMoveLocVwEBean t" +
						 " WHERE f.gate_id=p.gate_id "+
						 " AND t.location_cd=p.to_location "+
						 " AND i.cargo_cd=p.cargo "+
						 " AND i.ia_ea_no=p.ia_ea_no "+
						 " AND p.created_by = ?1 " + 
						 " AND p.created_on >= ?2 "+ 
						 " ORDER BY p.created_on DESC ");
		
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
		
		String s="SELECT i FROM ImportApplicationViewEBean i where i.balance_quantity>0 ORDER BY i.ia_ea_no";
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public String lookupIaEaNumnber(String[] params) {
		
		String s="SELECT ia_ea_no,cargo_cd_desc,balance_quantity,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,balance_quantity,entered_quantity,cargo_cd,party_cd,item_no FROM ImportApplicationViewEBean i where i.ia_ea_no like :ia_ea_no and i.balance_quantity>0 ORDER BY i.ia_ea_no";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	
	@Override
	public Object lookUpLocation(Object ob) {
		Query query = em.createQuery("SELECT s FROM CargoMoveLocVwEBean s "
				+"WHERE  s.loc_cat_desc !=?1 "
				+" order by s.location_name ");
		query.setParameter(1, "VESSEL");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	

	@Override
	public String lookupLocation(String[] params) {
		String s="SELECT location_name,location_cd,loc_cat_desc FROM CargoMoveLocVwEBean s WHERE UPPER(s.location_name) like UPPER(:location_name) and  s.loc_cat_desc !='VESSEL' order by s.location_name";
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
	public String lookupGateId(String[] params) {
		
		String s="SELECT gate_name,gate_id FROM GateIdVWEBean i where UPPER(i.gate_name) like UPPER(:gate_name) ORDER BY i.gate_id";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
}
