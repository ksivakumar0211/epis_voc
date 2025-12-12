package model.cargoOperation.transaction.unclaimedCargoAuctionDetails;

import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


/**
 * Session Bean implementation class UnclaimedCargoAuctionDetailsSBean
 */
@Stateless
public class UnclaimedCargoAuctionDetailsSBean implements UnclaimedCargoAuctionDetailsSBeanRemote, UnclaimedCargoAuctionDetailsSBeanLocal {
	
	@PersistenceContext 	
	EntityManager em;
    /**
     * Default constructor. 
     */
    public UnclaimedCargoAuctionDetailsSBean() {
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
		
		String unclaim_no="%"+param[0]+"%";
		String allotment_no="%"+param[1]+"%";
		String cargo_code="%"+param[2]+"%";
		String auction_date="%"+param[3]+"%";
				
		String zone=param[5];
		
//		String s=" SELECT p.unclaim_no,p.allotment_no,a.cargo_desc,p.auction_date " +
//		" FROM UnclaimedCargoAuctionDetailsEBean p,AuctionUnclaimVwEBean a " +
		String s=" SELECT p " +
					" FROM UnclaimedCargoAuctionDetailsEBean p "+
					" LEFT JOIN p.auctionUnclaimVwEBean a " +
					" WHERE NVL(UPPER(p.unclaim_no),' ') LIKE ?1 " +
					" AND NVL(UPPER(p.allotment_no),' ') LIKE ?2 " +
					" AND NVL(UPPER(a.cargo_desc),' ') LIKE ?3 " +
					" AND NVL(UPPER(TO_CHAR(p.auction_date,'dd-MM-yyyy')),' ') LIKE ?4 " +
					" AND p.zone_id = ?5 "+
					" AND a.cargo_cd=p.cargo_code "+
					" ORDER BY p.created_on DESC ";
		
		Query query = em.createQuery(s);
		query.setParameter(1, unclaim_no);
		query.setParameter(2, allotment_no);
		query.setParameter(3, cargo_code);
		query.setParameter(4, auction_date);
		query.setParameter(5, zone);
				
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//		ArrayList<Object> newList=new ArrayList<Object>();
//		for(int i=0;i<resultList.size();i++)
//		{
//			Object[] result=(Object[]) resultList.get(i);
//			UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuction=new UnclaimedCargoAuctionDetailsEBean();
//			unclaimedCargoAuction.setUnclaim_no(result[0].toString());
//			unclaimedCargoAuction.setAllotment_no(result[1].toString());
//			unclaimedCargoAuction.setCargoDesc(result[2].toString());
//			unclaimedCargoAuction.setAuction_date_s(ModelUtil.dateYYYYToString((Date)result[3]));
//			unclaimedCargoAuction.setAuction_date((Date)result[3]);
//			
//			newList.add(unclaimedCargoAuction);
//		}
//		return newList;
		
		return resultList;
    	
    	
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
		UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuctionDetailsEBean = (UnclaimedCargoAuctionDetailsEBean) obj;
		
		try {
			
			em.persist(unclaimedCargoAuctionDetailsEBean);
			em.flush();
					
			return new String[] { "success",unclaimedCargoAuctionDetailsEBean.getUnclaim_no() };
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

			UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuctionDetailsEBean = (UnclaimedCargoAuctionDetailsEBean) obj;
			
			try {
				em.merge(unclaimedCargoAuctionDetailsEBean);
				em.flush();
				return new String[] { "success",unclaimedCargoAuctionDetailsEBean.getUnclaim_no()};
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
			UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuctionDetailsEBean = new UnclaimedCargoAuctionDetailsEBean();
			unclaimedCargoAuctionDetailsEBean = em.find(UnclaimedCargoAuctionDetailsEBean.class,(String) obj);

			
			return unclaimedCargoAuctionDetailsEBean;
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
			UnclaimedCargoAuctionDetailsEBean unclaimedCargoAuctionDetailsEBean=em.find(UnclaimedCargoAuctionDetailsEBean.class, pk);
			em.remove(unclaimedCargoAuctionDetailsEBean);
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
				.createQuery(" SELECT p" +
						 " FROM UnclaimedCargoAuctionDetailsEBean p" +
						" WHERE p.created_by = ?1 " + 
						" AND p.created_on >= ?2 "); 
						
		
		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
//		ArrayList<Object> newList=new ArrayList<Object>();
//		for(int i=0;i<resultList.size();i++)
//		{
//			Object[] result=(Object[]) resultList.get(i);
//			CargoMovementEBean cargoMovementEBean=new CargoMovementEBean();
//			cargoMovementEBean.setChit_no(result[0].toString());
//			cargoMovementEBean.setMovement_date_s(ModelUtil.dateYYYYToString((Date)result[1]));
//			cargoMovementEBean.setMovement_date((Date)result[1]);
//			cargoMovementEBean.setLocationName(result[2].toString());
//			cargoMovementEBean.setToLocationName(result[3].toString());
//			cargoMovementEBean.setIa_ea_no(result[4].toString());
//			cargoMovementEBean.setCargoCdDesc(result[5].toString());
//			cargoMovementEBean.setCargo_move_id(result[6].toString());
//			newList.add(cargoMovementEBean);
//		}
		return resultList;
	}// End of Method.
	
	@Override
	public Object lookupUnclaimNo(Object ob) {
		Query query = em
				.createQuery(" SELECT p" +
						 " FROM AuctionUnclaimVwEBean p" +
						 " WHERE p.unclaim_no NOT IN ( " +
						 " SELECT c.unclaim_no FROM UnclaimedCargoAuctionDetailsEBean c )" ); 
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
}
