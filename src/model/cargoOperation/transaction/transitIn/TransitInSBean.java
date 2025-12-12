package model.cargoOperation.transaction.transitIn;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.cargoOperation.transaction.gateInMovement.GateInMovementEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class TransitInSBean
 */
@Stateless
public class TransitInSBean implements TransitInSBeanRemote, TransitInSBeanLocal {

	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public TransitInSBean() {
        // TODO Auto-generated constructor stub
    }
    
    @Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		return null;
   	}

    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		04-MAR-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		TransitMovementEBean transitInMovement = (TransitMovementEBean) obj;
		
		try {
			//String transitId = ModelUtil.getMaxValPK("PO_T_TRANSIT_MOVEMENT_CR","TRANSIT_MOVE_ID","TI/",10);
			String transitId = this.getAutoGenPK();
			transitInMovement.setUom("U/1");
			transitInMovement.setIn_out_flag("I");
			transitInMovement.setVehicle_status("L");
			transitInMovement.setItem_no("1");
			//Date year=new Date();
			//transitInMovement.setMovement_date(year);	
			transitInMovement.setMovement_date(ModelUtil.stringToDateTimeYYYY(transitInMovement.getEntry_datetime()));
			transitInMovement.setTransit_move_id(transitId);
			transitInMovement.setChit_no(transitId);
			em.persist(transitInMovement);
			em.flush();
					
			return new String[] { "success",transitInMovement.getTransit_move_id() };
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
			
		Query query = em.createNativeQuery(" select lpad(MAX(to_number(substr(TRANSIT_MOVE_ID,4)) + 1),7,'0') "+
										   " from PO_T_TRANSIT_MOVEMENT_CR "+
										   " where substr(TRANSIT_MOVE_ID,1,2)='TI' ") ;		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		String maxPk ="";  
		if(resultList.get(0) != null)
		{
			maxPk = "TI/"+resultList.get(0);
		}else{
			//Default value; when no data in the Table. 
			maxPk = "TI/0000001";
		}
		return maxPk;
	}
	
		/*********************************************************************
		*
		* Method Name:			edit
		* Date of Creation:		04-MAR-2013
		* Author Name:			Data Core India Pvt. Ltd.
		* Inputs Params:		Object
		* Outputs:				Object
		* Purpose:				To update/edit a record in DataBase.
		*
		********************************************************************/
		@Override
		public Object edit(Object obj) {
			// TODO Auto-generated method stub

			TransitMovementEBean transitInMovement = (TransitMovementEBean) obj;
			
			try {
				transitInMovement.setUom("U/1");
				transitInMovement.setIn_out_flag("I");
				transitInMovement.setVehicle_status("L");
				transitInMovement.setItem_no("1");
				Date year=ModelUtil.stringToDateTimeYYYY(transitInMovement.getEntry_datetime());
				transitInMovement.setMovement_date(year);
				String transitId=transitInMovement.getTransit_move_id();
				transitInMovement.setChit_no(transitId);
				em.merge(transitInMovement);
				em.flush();
				return new String[] { "success",transitInMovement.getTransit_move_id()};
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
			TransitMovementEBean transitInMovement = new TransitMovementEBean();
			transitInMovement = em.find(TransitMovementEBean.class,(String) obj);
			
			Query query = em
					.createQuery(" SELECT s.cargo_cd,s.cargo_cd_desc,s.agent_name,s.vessel_name " 
							+ " FROM ImportExportApplicationViewEBean s "
							+ " WHERE s.ia_ea_no = ?1 " );
			query.setParameter(1, transitInMovement.getIa_ea_no());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			Object[] result=(Object[]) resultList.get(0);
			transitInMovement.setCargoCdDesc(result[1].toString());
			transitInMovement.setAgentName(result[2].toString());
			transitInMovement.setVesselName(result[3].toString());
			
			/*Query query1 = em
					.createQuery(" SELECT s.location_name " 
							+ " FROM CargoMoveLocVwEBean s "
							+ " WHERE s.location_cd = ?1 " );
			query1.setParameter(1, transitInMovement.getFrom_location());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
//			Object[] result1=(Object[]) resultList1.get(0);
			transitInMovement.setLocationName(resultList1.get(0).toString());
			
			Query query2 = em
					.createQuery(" SELECT s.location_name " 
							+ " FROM CargoMoveLocVwEBean s "
							+ " WHERE s.location_cd = ?1 " );
			query2.setParameter(1, cargoMovementEBean.getTo_location());
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList2 = (ArrayList<Object>) query2.getResultList();
//			Object[] result2=(Object[]) resultList2.get(0);
			cargoMovementEBean.setToLocationName(resultList2.get(0).toString());*/
			
			return transitInMovement;
		}
		
		@Override
		public String vehicleNoCheck(Object obj)
		{
			TransitMovementEBean transitMovementEBean = (TransitMovementEBean) obj;
			Query query = em
					.createNativeQuery(" select po_process_pkg.PO_VALIDATE_VEHICLE_NO(?1) from dual ");
			
			query.setParameter(1, transitMovementEBean.getVehicle_no());
		
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			String result = resultList.get(0).toString();
			return result;
		}
		
		/*********************************************************************
		*
		* Method Name:			delete
		* Date of Creation:		04-MAR-2013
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
				TransitMovementEBean header=em.find(TransitMovementEBean.class, pk);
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
		* Date of Creation:		04-MAR-2013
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
		* Date of Creation:		04-MAR-2013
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
					.createQuery(" SELECT p.chit_no,p.entry_datetime,f.location_name,t.location_name,i.ia_ea_no,i.cargo_cd_desc,p.transit_move_id,p.qty,p.vehicle_no " +
							 " FROM TransitMovementEBean p " +
							 " LEFT JOIN p.transitInIaEaNo i " +
							 " LEFT JOIN p.cargoMoveLocVwEBean f " +
							 " LEFT JOIN p.transitLocationsVwEBean t " +
							 " WHERE p.in_out_flag = 'I' "+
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
				TransitMovementEBean transitInMovement=new TransitMovementEBean();
				if(result[0] != null)
					transitInMovement.setChit_no(result[0].toString());
				if(result[1] != null)
					transitInMovement.setEntry_datetime(result[1].toString());
				if(result[2] != null)
					transitInMovement.setLocationName(result[2].toString());
				if(result[3] != null)
					transitInMovement.setToLocationName(result[3].toString());
				if(result[4]!=null)
					transitInMovement.setIa_ea_no(result[4].toString());
				if(result[5]!=null)
					transitInMovement.setCargoCdDesc(result[5].toString());
				transitInMovement.setTransit_move_id(result[6].toString());
				if(result[7]!=null)
					transitInMovement.setQty(result[7].toString());
				if(result[8]!=null)
					transitInMovement.setVehicle_no(result[8].toString());
				newList.add(transitInMovement);
			}
			return newList;
			//return resultList;
			
		}// End of Method.
		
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
				
				String s=" SELECT p.chit_no,p.entry_datetime,f.location_name,t.location_name,i.ia_ea_no,i.cargo_cd_desc,p.transit_move_id,p.qty,p.vehicle_no " +
						 " FROM TransitMovementEBean p" +
						 " LEFT JOIN p.transitInIaEaNo i" +
						 " LEFT JOIN p.cargoMoveLocVwEBean f" +
						 " LEFT JOIN p.transitLocationsVwEBean t" +
						 " WHERE NVL(UPPER(p.chit_no),' ') LIKE ?1 "+
						 " AND NVL(UPPER(p.entry_datetime),' ') LIKE ?2 " +
						 " AND NVL(UPPER(f.location_name),' ') LIKE ?3 " +
						 " AND NVL(UPPER(t.location_name),' ') LIKE ?4 " +
						 " AND NVL(UPPER(i.ia_ea_no),' ') LIKE ?5 " +
						 " AND NVL(UPPER(i.cargo_cd_desc),' ') LIKE ?6 "+
						 " AND NVL(UPPER(p.qty),' ') LIKE ?7 "+
						 " AND NVL(UPPER(p.vehicle_no),' ') LIKE ?8 "+
						 " AND p.in_out_flag = 'I' "+
						 " and i.ia_ea_no not in (select d.appl_no from DemurrageEndorsementHdrEBean d where d.status_flag ='S')"+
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
					TransitMovementEBean transitInMovement=new TransitMovementEBean();
					if(result[0] != null)
						transitInMovement.setChit_no(result[0].toString());
					if(result[1] != null)
						transitInMovement.setEntry_datetime(result[1].toString());
					if(result[2] != null)
						transitInMovement.setLocationName(result[2].toString());
					if(result[3] != null)
						transitInMovement.setToLocationName(result[3].toString());
					if(result[4]!=null)
						transitInMovement.setIa_ea_no(result[4].toString());
					if(result[5]!=null)
						transitInMovement.setCargoCdDesc(result[5].toString());
					transitInMovement.setTransit_move_id(result[6].toString());
					if(result[7]!=null)
						transitInMovement.setQty(result[7].toString());
					if(result[8]!=null)
						transitInMovement.setVehicle_no(result[8].toString());
					newList.add(transitInMovement);
				}
				return newList;
//				return resultList;
		 }
		 
		 @Override
			public Object lookUpIaEaNo(Object ob) {
				
				String s=" SELECT i " +
						 " FROM TransitInIaEaNoVwEBean i " +
						 " WHERE NVL(DECODE(SUBSTR(i.ia_ea_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 " +
						 " ORDER BY i.ia_ea_no DESC";
				Query query = em.createQuery(s);
				query.setParameter(1, ob.toString());
				@SuppressWarnings("unchecked")
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
				return holder;
			}
		 
		 @Override
			public Object lookUpFromLocation(Object ob) {
				
				String s="SELECT i FROM CargoMoveLocVwEBean i ORDER BY i.location_cd";
				Query query = em.createQuery(s);
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
				return holder;
			}
		 
		 @Override
			public Object lookUpToLocation(Object ob) {
				
				String s="SELECT i FROM TransitLocationsVwEBean i ORDER BY i.location_cd";
				Query query = em.createQuery(s);
				
				@SuppressWarnings("unchecked")
				ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
				return holder;
			}

		@Override
		public String lookUpAutoIaEaNo(String[] params) {
			String s=" SELECT ia_ea_no,cargo_cd_desc,quantity_weight,no_of_packages,vessel_no,vessel_name,agent_name,filed_quantity,cargo_cd " +
					 " FROM TransitInIaEaNoVwEBean i " +
					 " WHERE UPPER(i.ia_ea_no) LIKE UPPER(:iaEa) " +
					 " AND NVL(DECODE(SUBSTR(i.ia_ea_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE :zoneId " +
					 " ORDER BY i.ia_ea_no DESC";
			
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}

		@Override
		public String lookUpAutoFromLocation(String[] params) {
			String s=" SELECT location_name,man_loc_cd,loc_cat_desc,location_cd " +
					 " FROM CargoMoveLocVwEBean i " +
					 " WHERE UPPER(i.location_name) LIKE UPPER(:loc) " +
					 " ORDER BY i.location_cd ";
			
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}

		@Override
		public String lookUpAutoToLocation(String[] params) {
			String s=" SELECT location_name,man_loc_cd,loc_cat_desc,location_cd " +
					 " FROM TransitLocationsVwEBean i " +
					 " WHERE UPPER(i.location_name) LIKE UPPER(:loc) " +
					 " ORDER BY i.location_cd";
			
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}
}
