package model.portOperation.transaction.cargoMovement;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoMovementSBean
 */
@Stateless
public class CargoMovementSBean implements CargoMovementSBeanRemote, CargoMovementSBeanLocal {
	
	@PersistenceContext 	
	EntityManager em;
	
    /**
     * Default constructor. 
     */
    public CargoMovementSBean() {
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
		
		String zone=param[9];
		
		String s=" SELECT upper(p.chit_no),p.entry_datetime,upper(f.location_name),upper(t.location_name),p.ia_ea_no,upper(i.cargo_cd_desc),p.qty,p.cargo_move_id,p.vehicle_no " +
				 " FROM CargoMovementEBean p,ImportExportApplicationViewEBean i,CargoMoveLocVwEBean f,CargoMoveLocVwEBean t" +
				 " WHERE NVL(UPPER(p.chit_no),' ') LIKE ?1 " +
				 " AND NVL(UPPER(p.entry_datetime),' ') LIKE ?2 " +
				 " AND NVL(UPPER(f.location_name),' ') LIKE ?3 " +
				 " AND NVL(UPPER(t.location_name),' ') LIKE ?4 " +
				 " AND NVL(UPPER(p.ia_ea_no),' ') LIKE ?5 " +
				 " AND NVL(UPPER(i.cargo_cd),' ') LIKE ?6 "+
				 " AND NVL(UPPER(p.qty),' ') LIKE ?7 "+
				 " AND NVL(UPPER(p.vehicle_no),' ') LIKE ?8 " +
				 " AND f.location_cd=p.from_location "+
				 " AND t.location_cd=p.to_location "+
				 " AND i.cargo_cd=p.cargo "+
				 " AND i.ia_ea_no=p.ia_ea_no "+
				 " AND p.zone_id = ?9 "+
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
		query.setParameter(9, zone);
		
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CargoMovementEBean cargoMovementEBean=new CargoMovementEBean();
			cargoMovementEBean.setChit_no(result[0].toString());
			cargoMovementEBean.setEntry_datetime(result[1].toString());
			cargoMovementEBean.setLocationName(result[2].toString());
			cargoMovementEBean.setToLocationName(result[3].toString());
			cargoMovementEBean.setIa_ea_no(result[4].toString());
			cargoMovementEBean.setCargoCdDesc(result[5].toString());
			if(result[6]!=null)
				cargoMovementEBean.setQty(result[6].toString());
			cargoMovementEBean.setCargo_move_id(result[7].toString());
			if(result[8]!=null)
			cargoMovementEBean.setVehicle_no(result[8].toString());
			newList.add(cargoMovementEBean);
		}
		return newList;
    	
	}
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		14-JAN-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
	/* (non-Javadoc)
	 * @see model.util.IGenericSBean#add(java.lang.Object)
	 */
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		CargoMovementEBean cargoMovementEBean = (CargoMovementEBean) obj;
		
		try {
			String cargoMoveId = ModelUtil.getMaxValPK("PO_T_CARGO_MOVEMENT_CR","CARGO_MOVE_ID","CM/",10);
			cargoMovementEBean.setUom("U/1");
			Date year=new Date();
			String entryDate = ModelUtil.dateTimeYYYYToString(year);
			cargoMovementEBean.setEntry_datetime(entryDate);
			cargoMovementEBean.setMovement_date(year);			
			cargoMovementEBean.setCargo_move_id(cargoMoveId);
			cargoMovementEBean.setChit_no(cargoMoveId);
			em.persist(cargoMovementEBean);
			em.flush();
					
			return new String[] { "success",cargoMovementEBean.getCargo_move_id(),cargoMovementEBean.getIa_ea_no(),cargoMovementEBean.getChit_no() };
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
		
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		14-JAN-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To update/edit a record in DataBase.
		*
		********************************************************************/
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub

			CargoMovementEBean cargoMovementEBean = (CargoMovementEBean) obj;
			
			try {
				cargoMovementEBean.setUom("U/1");
				Date year=new Date();
				cargoMovementEBean.setMovement_date(year);
				String chitNo=cargoMovementEBean.getCargo_move_id();
				cargoMovementEBean.setChit_no(chitNo);
				em.merge(cargoMovementEBean);
				em.flush();
				return new String[] { "success",cargoMovementEBean.getCargo_move_id(),cargoMovementEBean.getIa_ea_no(),cargoMovementEBean.getChit_no()};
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
			CargoMovementEBean cargoMovementEBean = new CargoMovementEBean();
			cargoMovementEBean = em.find(CargoMovementEBean.class,(String) obj);

			Query query = em
					.createQuery(" SELECT s.cargo_cd,s.cargo_cd_desc,s.agent_name,s.vessel_name " 
							+ " FROM ImportExportApplicationViewEBean s "
							+ " WHERE s.ia_ea_no = ?1 " );
			query.setParameter(1, cargoMovementEBean.getIa_ea_no());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			Object[] result=(Object[]) resultList.get(0);
			cargoMovementEBean.setCargoCdDesc(result[1].toString());
			cargoMovementEBean.setAgentName(result[2].toString());
			cargoMovementEBean.setVesselName(result[3].toString());
			
			Query query1 = em
					.createQuery(" SELECT s.location_name " 
							+ " FROM CargoMoveLocVwEBean s "
							+ " WHERE s.location_cd = ?1 " );
			query1.setParameter(1, cargoMovementEBean.getFrom_location());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
//			Object[] result1=(Object[]) resultList1.get(0);
			cargoMovementEBean.setLocationName(resultList1.get(0).toString());
			
			Query query2 = em
					.createQuery(" SELECT s.location_name " 
							+ " FROM CargoMoveLocVwEBean s "
							+ " WHERE s.location_cd = ?1 " );
			query2.setParameter(1, cargoMovementEBean.getTo_location());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
//			Object[] result2=(Object[]) resultList2.get(0);
			cargoMovementEBean.setToLocationName(resultList2.get(0).toString());
			
			
			return cargoMovementEBean;
		}
		
	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		14-JAN-2013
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
			CargoMovementEBean header=em.find(CargoMovementEBean.class, pk);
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
	* Date of Creation:		14-JAN-2013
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
	* Date of Creation:		14-JAN-2013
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
				.createQuery(" SELECT p.chit_no,p.entry_datetime,f.location_name,t.location_name,p.ia_ea_no,i.cargo_cd_desc,p.qty,p.cargo_move_id,p.vehicle_no " +
						 " FROM CargoMovementEBean p,ImportExportApplicationViewEBean i,CargoMoveLocVwEBean f,CargoMoveLocVwEBean t " +
						" WHERE p.created_by = ?1 " + 
						" AND p.created_on >= ?2 "+ 
						" AND f.location_cd=p.from_location "+
						 " AND t.location_cd=p.to_location "+
						 " AND i.cargo_cd=p.cargo "+
						 " AND i.ia_ea_no=p.ia_ea_no "+
						 " ORDER BY p.created_on DESC ");
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			CargoMovementEBean cargoMovementEBean=new CargoMovementEBean();
			cargoMovementEBean.setChit_no(result[0].toString());
			cargoMovementEBean.setEntry_datetime(result[1].toString());
			cargoMovementEBean.setLocationName(result[2].toString());
			cargoMovementEBean.setToLocationName(result[3].toString());
			cargoMovementEBean.setIa_ea_no(result[4].toString());
			cargoMovementEBean.setCargoCdDesc(result[5].toString());
			if(result[6]!=null)
				cargoMovementEBean.setQty(result[6].toString());
			cargoMovementEBean.setCargo_move_id(result[7].toString());
			if(result[8]!=null)
			cargoMovementEBean.setVehicle_no(result[8].toString());
			newList.add(cargoMovementEBean);
		}
		return newList;
//		return resultList;
	}// End of Method.
	
	@Override
	public Object lookUpIaEaNumnber(Object ob) {

		Object[] param=(Object[]) ob;
		
		String s="SELECT i FROM ImportExportApplicationViewEBean i " +
				" Where NVL(DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
				" ORDER BY i.vessel_no desc,i.ia_ea_no asc ";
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
		" SELECT i.IA_EA_NO,i.CARGO_CD_DESC,i.QUANTITY_WEIGHT,i.NO_OF_PACKAGES,i.VESSEL_NO,i.VESSEL_NAME,i.AGENT_NAME,i.FILED_QUANTITY," +
		" i.CARGO_CD,i.PARTY_CD FROM PO_TH_IA_EA_VW i " +
		" WHERE i.BALANCE_QUANTITY>0 " +
		" AND NVL(DECODE(SUBSTR(i.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE '"+param[0]+"'" +
		" ORDER BY i.VESSEL_NO DESC,i.IA_EA_NO ASC ";
		
		Query q = em.createNativeQuery(sql);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		
		String ret = "IA/EA No:50,,Cargo:80,,Quantity in Tons:50,,No of Packages:50,,Vessel No:100,,Vessel Name:80,,CHA Name:50,,Filed Qty:50,," +
				"Cargo_cd:0,,Party_cd:0####"+sb.substring(2);
		return ret;
	}
	
	@Override
	public String lookupIaEaNumnber(String[] params) {
		
		String s="SELECT ia_ea_no,cargo_cd_desc,quantity_weight,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,cargo_cd " +
				" FROM ImportExportApplicationViewEBean i where UPPER(i.ia_ea_no) like UPPER(:ia_ea_no) " +
				" AND DECODE(SUBSTR(i.vessel_no,1,2),'ZB','ZONE/2','ZONE/1')=:zoneId "+
				" ORDER BY i.vessel_no desc,i.ia_ea_no asc ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	@Override
	public Object lookUpLocation(Object ob) {
		Query query = em.createQuery("SELECT s FROM CargoMoveLocVwEBean s "
				+"WHERE  s.loc_cat_desc !=?1 "
				+" order by s.location_cd ");
		query.setParameter(1, "VESSEL");
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	
	@Override
	public String lookupLocation(String[] params) {
		String s="SELECT location_name,location_cd,loc_cat_desc FROM CargoMoveLocVwEBean s WHERE UPPER(s.location_name) like UPPER(:location_name) and  s.loc_cat_desc !='VESSEL' order by s.location_cd ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
	
	@Override
	public Object lookUpUOM(Object ob) {
		Query query = em.createQuery("SELECT s FROM UOMEBean s "
									+"WHERE  s.uom_class_cd =?1 "
									+"OR s.uom_class_cd =?2 ");
		
		query.setParameter(1, "UT/2");
		query.setParameter(2, "UT/5");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	
	@Override
	public Object lookUpVesselNo(Object ob) {
		Query query = em.createQuery("SELECT s FROM PortInfoViewEBean s ");
				
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
	
		return holder;
		}
	
	/*@Override
	public Object lookUpGateId(Object ob) {
		
		String s="SELECT i FROM GateIdVWEBean i ORDER BY i.gate_id";
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}*/


	@Override
	public String vehicleNoCheck(Object obj)
	{
		CargoMovementEBean cargoMovementEBean = (CargoMovementEBean) obj;
		Query query = em
				.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
		
		query.setParameter(1, cargoMovementEBean.getVehicle_no());
	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		String result = resultList.get(0).toString();
		return result;
	}



}
