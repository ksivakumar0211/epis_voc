package model.portOperation.transaction.cargoChargeAssessmentEntry;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.util.ModelUtil;

/**
 * Session Bean implementation class CargoChargeAssessmentEntrySBean
 */
@Stateless
public class CargoChargeAssessmentEntrySBean implements CargoChargeAssessmentEntrySBeanRemote, CargoChargeAssessmentEntrySBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext 	
	EntityManager em;
	
    public CargoChargeAssessmentEntrySBean() {
        // TODO Auto-generated constructor stub
    }

	@Override
	public Object getByPK(Object obj) 
	{
		String[] pk=(String[]) obj;
		CargoChargeAssessmentEntryHeaderEBean cargoChargeAssesment= new CargoChargeAssessmentEntryHeaderEBean();
		cargoChargeAssesment = em.find(CargoChargeAssessmentEntryHeaderEBean.class, new AssessHdrPK(pk[0],pk[1],pk[2]));
		
		ModelUtil.loadData(cargoChargeAssesment.getCargoChargeAssEntDetail());
		
		for(int ctr = 0;cargoChargeAssesment.getCargoChargeAssEntDetail() !=null && ctr < cargoChargeAssesment.getCargoChargeAssEntDetail().size();ctr++)
		{
			CargoChargeAssessmentEntryDetailEBean detailObj = cargoChargeAssesment.getCargoChargeAssEntDetail().get(ctr);
			List<CargoChargeAssessmentEntryDODEBean> dodList = detailObj.getDodList();
			ModelUtil.loadData(dodList);
			
		}
		
		return cargoChargeAssesment;
	}

	@Override
	public Object show(Object obj) {
		String s = this.getQuery("22", "EQL");
		
		Query query = em.createQuery(s);
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}
		
	
			
    /*********************************************************************
	*
	* Method Name:			getQuery
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To get EQL through procedure.
	*
	********************************************************************/
	private String getQuery(String queryId,String queryType)
	{
		Connection conn = ModelUtil.getDSConnection();
		PreparedStatement pstmt = null;
		String sql="SELECT PO_COMMON_UTILITY_PKG.PO_GET_QUERY_STR("+queryId+",'"+queryType+"') FROM DUAL";
		String query="";
		try 
		{
			pstmt = conn.prepareStatement(sql);
		} 
		catch (SQLException e1) 
		{
			e1.printStackTrace();
		}
		try 
		{
			Statement stmt1 = conn.createStatement();

			ResultSet rs1 = pstmt.executeQuery(sql);
			while(rs1!=null && rs1.next()){
				query = rs1.getString(1);
			}
			rs1.close();
			stmt1.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		try 
		{
			conn.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		return query;
	}
	
	@Override
	public Object lookUpParty(Object ob) {
		Query query = em.createQuery("SELECT u FROM PartyViewEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		09-MAY-2011
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To edit a record in DataBase.
	*
	********************************************************************/	
	
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		
		CargoChargeAssessmentEntryHeaderEBean headerEBean = (CargoChargeAssessmentEntryHeaderEBean) obj;
		try {
         // Details
			if(headerEBean.getCargoChargeAssEntDetail() != null)
			{								
				ArrayList<CargoChargeAssessmentEntryDetailEBean> detailList = (ArrayList<CargoChargeAssessmentEntryDetailEBean>)headerEBean.getCargoChargeAssEntDetail();
				for(int ctr = 0;detailList != null && ctr < detailList.size();ctr++)
				{
					int srl_no = ctr +1;
					CargoChargeAssessmentEntryDetailEBean detailBean = (CargoChargeAssessmentEntryDetailEBean)detailList.get(ctr);
					if(detailBean.getReqcoc_document_number() == null || detailBean.getReqcoc_amendment_number() == null || detailBean.getAssess_document_number() == null || detailBean.getReqcoc_document_number().length() == 0 || detailBean.getReqcoc_amendment_number().length() == 0 || detailBean.getAssess_document_number().length() == 0){
						detailBean.setReqcoc_document_number(headerEBean.getReqcoc_document_number());
						detailBean.setReqcoc_amendment_number(headerEBean.getReqcoc_amendment_number());
						detailBean.setAssess_document_number(headerEBean.getAssess_document_number());
						detailBean.setAssess_dtl_serial(String.valueOf(srl_no));
					}
					detailBean.setCreated_by(headerEBean.getCreated_by());
					detailBean.setCreated_on(headerEBean.getCreated_on());
					detailBean.setModified_by(headerEBean.getModified_by());
					detailBean.setModified_on(headerEBean.getModified_on());
					
					//For DOD starts
					//ArrayList<CargoChargeAssessmentEntryDODEBean> dodList = (ArrayList<CargoChargeAssessmentEntryDODEBean>)detailBean.getDodList();
					if(detailBean.getDodList() != null){
						for(int i = 0;i<detailBean.getDodList().size();i++){
							CargoChargeAssessmentEntryDODEBean dodEBean = detailBean.getDodList().get(i);
							
							if(dodEBean.getReqcoc_document_number() == null || dodEBean.getReqcoc_amendment_number() == null || dodEBean.getAssess_document_number() == null || dodEBean.getAssess_dtl_serial() == null || dodEBean.getReqcoc_document_number().length() == 0 || dodEBean.getReqcoc_amendment_number().length() == 0 || dodEBean.getAssess_document_number().length() == 0 || dodEBean.getAssess_dtl_serial().length() == 0){
								dodEBean.setReqcoc_document_number(headerEBean.getReqcoc_document_number());
								dodEBean.setReqcoc_amendment_number(headerEBean.getReqcoc_amendment_number());
								dodEBean.setAssess_document_number(detailBean.getAssess_document_number());
								dodEBean.setAssess_dtl_serial(detailBean.getAssess_dtl_serial());
								dodEBean.setChrge_serial_no(Integer.toString(i+1));
							}
							
							dodEBean.setCreated_by(headerEBean.getCreated_by());
							dodEBean.setCreated_on(headerEBean.getCreated_on());
							dodEBean.setModified_by(headerEBean.getModified_by());
							dodEBean.setModified_on(headerEBean.getModified_on());
							
						}
						
					}
					//detailBean.setDodList(dodList);
					//For DOD Ends
				}
				headerEBean.setCargoChargeAssEntDetail(detailList);
			}
			em.merge(headerEBean);
			em.flush();
			
			return new String[] { "success",headerEBean.getReqcoc_document_number()};	
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.

	}

	@Override
	public Object lookUpCargo(Object ob) {
		Query query = em.createQuery("SELECT u FROM CargoViewEBean u");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}
	
	@Override
	public Object lookUpService(Object ob) {
		Query query = em.createQuery("SELECT u FROM ServiceTypeEBean u WHERE u.del_flag!='Y'");
		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
		return resultList;
	}

	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateZoneLookup
	* Date of Creation:		27-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	// Zone_id LOV has been added by PROSENJIT on 27.08.2012, as instructed by Subhabrata da.
	@Override
	public Object populateZoneLookup(Object obj) {
		
		Query query = em.createQuery(" SELECT z FROM ZoneEBean z " +
				   " WHERE z.active_flag LIKE ?1");
		
		query.setParameter(1, "Y");

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		return resultList;
	}
	// End of LOV Addition by PROSENJIT.
	
	// Priyanka Starts
	
	/*********************************************************************
	*
	* Method Name:			lookupWareHouseType
	* Date of Creation:		27-August-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object lookupWareHouseType(Object ob) {
		String s=this.getQuery("111", "EQL");
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder= (ArrayList<Object>) query.getResultList();
		return holder;
	}
	
	// Priyanka Ends
}
