package model.equipment.transaction.demandNoteGenaration;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;

import java.util.ArrayList;


import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class DemandNoteSBean
 */
@Stateless
public class DemandNoteSBean implements DemandNoteSBeanRemote, DemandNoteSBeanLocal {
	
	@PersistenceContext
	EntityManager em;

	ModelUtil modelUtil = new ModelUtil();
	
    /**
     * Default constructor. 
     */
    public DemandNoteSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			generateDemanNoteOnBatch
   	* Date of Creation:		13-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				Process for generate demand note on batch mode through call procedure in DataBase.
   	*
   	********************************************************************/	
   	@Override
   	public Object generateDemanNoteOnBatch(String generationDate, String zoneId, String createdBy, String rentOrderNo) {
   		
   		Connection conn = null;
   		CallableStatement cs = null;
   	//	int processStatus = -1;
   		try {
   			 conn = ModelUtil.getDSConnection();
   			 cs = conn.prepareCall("{call EQ_DEMAND_NOTE_GEN_PR(?, ?, ?, ?)}");	
   			 cs.setString(1, generationDate);  
   			 cs.setString(2, zoneId);   			 
   			 cs.setString(3, createdBy);   			 
   			 cs.setString(4, rentOrderNo);
   			// cs.registerOutParameter(5, Types.INTEGER);
   			 cs.executeQuery();
   			 
   		    //  processStatus = cs.getInt(6);

//               if(processStatus == 1)
//   		      {
//   		        conn.rollback();
//   		      }

   		} catch (Exception e) {
   			// TODO: handle exception
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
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
   		return new String[] { "success", "" };		
   	}
   	
    /*********************************************************************
   	*
   	* Method Name:			populateRentOrderNoLookup
   	* Date of Creation:		13-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		
   	* Outputs:				Object
   	* Purpose:				To get LOV of from DataBase.
   	*
   	********************************************************************/
   	@Override
   	public Object populateRentOrderNoLookup() {
   		// TODO Auto-generated method stub
   		Query query = em.createQuery("SELECT r FROM RentOrderCloseViewEBean r WHERE r.rent_closing_flag IS NULL ");
   		   		
   		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
   		
   		return holder;
   	}
   	
   	

}
