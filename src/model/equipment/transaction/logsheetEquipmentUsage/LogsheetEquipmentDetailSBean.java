package model.equipment.transaction.logsheetEquipmentUsage;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.transaction.cargologsheet.CargoLogSheetHdrEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class LogsheetEquipmentDetailSBean
 */
@Stateless
public class LogsheetEquipmentDetailSBean implements LogsheetEquipmentDetailSBeanRemote, LogsheetEquipmentDetailSBeanLocal {

	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public LogsheetEquipmentDetailSBean() {
        // TODO Auto-generated constructor stub
    }
      	
    @Override
   	public Object add(Object obj) {
   		// TODO Auto-generated method stub
   		
   		return new String[] { "err", "" };
   		
   	}

   	
   	  /*********************************************************************
   		*
   		* Method Name:			edit
   		* Date of Creation:		05-JUNE-2012
   		* Author Name:			Data Core India Pvt. Ltd.
   		* Inputs Params:		Object
   		* Outputs:				Object
   		* Purpose:				To edit a record in DataBase.
   		*
   		********************************************************************/	
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		
   		CargoLogSheetHdrEBean  cargoLogSheetHdrEBean = (CargoLogSheetHdrEBean) obj;
   		
   		try{			
   			String logSheetNo = cargoLogSheetHdrEBean.getLog_sheet_no();   			
   			int maxEquipLogSrlNo = getEquipLogSrlNo(logSheetNo);
   			maxEquipLogSrlNo--;
   			
   			//Details
   			ArrayList logsheetEquipmentDetailList = (ArrayList)cargoLogSheetHdrEBean.getLogsheetEquipmentDetailEBean();
   			if(logsheetEquipmentDetailList != null)
   			{	
   				for(int srl = 0;logsheetEquipmentDetailList !=null && srl < logsheetEquipmentDetailList.size();srl++)
   				{					
   					LogsheetEquipmentDetailEBean logsheetEquipmentDetailEBean = (LogsheetEquipmentDetailEBean)logsheetEquipmentDetailList.get(srl);
   					
   					if(logsheetEquipmentDetailEBean.getLog_sheet_no() == null || logsheetEquipmentDetailEBean.getLog_sheet_no().equals(""))
   					{	
   						logsheetEquipmentDetailEBean.setLog_sheet_no(logSheetNo);   						
   						logsheetEquipmentDetailEBean.setEquip_log_srlno(String.valueOf(++maxEquipLogSrlNo));
   						logsheetEquipmentDetailEBean.setCreated_by(cargoLogSheetHdrEBean.getCreated_by());
   						logsheetEquipmentDetailEBean.setCreated_on(new Date());		
   						logsheetEquipmentDetailEBean.setZone_id(cargoLogSheetHdrEBean.getZone_id());  // zone_id to be added
   					}
   				}// end of for loop.
   			}// end of if block.
   			
   			em.merge(cargoLogSheetHdrEBean);
   			em.flush();

   			return new String[] { "success", logSheetNo};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	}

   	   
   	
   	/*********************************************************************
	*
	* Method Name:			delete
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To delete a record from DataBase.
	*
	********************************************************************/
	
	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		
		try {			
			LogsheetEquipmentDetailEBean logsheetEquipmentDetailEBean = em.find(LogsheetEquipmentDetailEBean.class,new LogsheetEquipmentDetailPK(
	                        ((String[])obj)[0],((String[])obj)[1]));
				if(logsheetEquipmentDetailEBean != null)
				{
					em.remove(logsheetEquipmentDetailEBean);
				}
			
			return new String[] { "success"};
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block;		
	}


   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		05-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
   	
   	@Override
   	public Object show(Object obj) {
   		// TODO Auto-generated method stub
   		
        //   String ob = (String)obj;	

   		Query query = em.createQuery(" SELECT c FROM CargoLogSheetHdrEBean c ORDER BY c.created_on DESC" );
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;		
   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		
	//	String[] pkValArry=(String[])obj;
		
		CargoLogSheetHdrEBean  cargoLogSheetHdrEBean  = new CargoLogSheetHdrEBean();
		cargoLogSheetHdrEBean = em.find(CargoLogSheetHdrEBean.class, (String) obj);
		
		ModelUtil.loadData(cargoLogSheetHdrEBean.getLogsheetEquipmentDetailEBean());
	
		return cargoLogSheetHdrEBean;		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateEquipmentTypeLookup
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populateallocatedEquipmentLookup() {
		Query query = em.createQuery(" SELECT r FROM ResourceEquipmentAllocationDOFDEBean r ORDER BY r.created_on DESC " );
	  //  query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateUOMLookup
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To populate the UOM.
	*
	********************************************************************/
   	@Override
	public Object populateUOMLookup() {
		Query query = em.createQuery(" SELECT u FROM UOMEBean u WHERE u.del_flag = ?1 " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
   	
   	/*********************************************************************
	*
	* Method Name:			populateReasonDescLookup
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To populate the Reason Description.
	*
	********************************************************************/
   	@Override
	public Object populateReasonDescLookup() {
		Query query = em.createQuery(" SELECT r FROM ReasonMasterEBean r WHERE r.del_flag = ?1 " );
	    query.setParameter(1, "N");
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

	return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			getEquipLogSrlNo
	* Date of Creation:		05-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object
	* Outputs:				java.lang.String
	* Purpose:				To generate Equip Log Srl No 
	*
	********************************************************************/
	
	public int getEquipLogSrlNo(String logSheetNo) {

		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;
		int srl = 0;

		try {
			cs = conn.prepareCall("{? = call EQ_GENPROC_PKG.GENERATE_LOGSHEET_SRL_NO_FN(?)}");
			cs.registerOutParameter(1, Types.INTEGER);
			cs.setString(2, logSheetNo);			
			cs.execute();			
			srl = cs.getInt(1);
			return srl;
		} catch (Exception ex) {
			ex.printStackTrace();
		} finally {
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
		try {
			conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return srl;
	}
	
	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		07-JULY-2012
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
		Query query = null;
		
		String vcn = "%" + (String)ob[0].toUpperCase() + "%";	
		String logsheet_date_s = "%" + (String)ob[1]+ "%";
		String location = "%" + (String)ob[2].toUpperCase() + "%";
		String shift = "%" + (String)ob[3].toUpperCase() + "%";
	//	String userId = (String)ob[0];

			query = em.createQuery(" SELECT c " 
							+ " FROM CargoLogSheetHdrEBean c,LocationEBean l "	
							+ " WHERE UPPER(c.vcn) LIKE ?1 " 
							+ " AND TO_CHAR(c.logsheet_date, 'DD-MM-YYYY') LIKE ?2 "
							+ " AND UPPER(NVL(l.location_name,' ')) LIKE ?3 "
							+ " AND UPPER(NVL(c.shift,' ')) LIKE ?4 "
							+ " AND c.location = l.location_cd "
						//	+ " AND r.created_by='" + userId + "' "
							+ " ORDER BY c.log_sheet_no ");	
			
			query.setParameter(1, vcn);
			query.setParameter(2, logsheet_date_s);
			query.setParameter(3, location);
			query.setParameter(4, shift);			
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}	

}
