package model.portOperation.application.bermanApplicationApproval;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.bermanApplication.AccidentDetailsDtlEBean;
import model.portOperation.application.bermanApplication.BermanApplicationDODEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrPK;
import model.portOperation.application.bermanApplication.BerthDetailsDtlEBean;
import model.portOperation.application.bermanApplication.CargoSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ConsigneeDetailsDtlEBean;
import model.portOperation.application.bermanApplication.ContainerSummeryDetailsDtlEBean;
import model.portOperation.application.bermanApplication.GrabDetailsDtlEBean;
import model.portOperation.application.bermanApplication.VesselRouteDetailsDtlEBean;
import model.util.ModelUtil;
import model.vessel.transaction.berthPlanning.BerthPlanningHdrEBean;


/**
 * Session Bean implementation class BermanApplicationApprovalSBean
 */
@Stateless
public class BermanApplicationApprovalSBean implements BermanApplicationApprovalSBeanRemote, BermanApplicationApprovalSBeanLocal {

    /**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
    public BermanApplicationApprovalSBean() {
        // TODO Auto-generated constructor stub
    }

    /*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 08-MAY-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/

    @Override
	public Object edit(Object obj) {
		BermanApplicationHdrEBean bermanHdrEBean = (BermanApplicationHdrEBean) obj;
		try {
			bermanHdrEBean.setApproved_reject_on(new Date());
			bermanHdrEBean.setApproved_reject_by(bermanHdrEBean.getModified_by());

			em.merge(bermanHdrEBean);
			em.flush();
            //Vessel Number Generate : START -----------------------
			/*String vcn=bermanHdrEBean.getCalinv_vcn();*/		/// this get method has been commented on 9.10.2012.
			String vcn=bermanHdrEBean.getBerman_vcn();
			String approvalflag=bermanHdrEBean.getStatus_flag();
			String voyageNo = bermanHdrEBean.getVoyage_no();
			String createdBy = bermanHdrEBean.getModified_by();
			Date dt = bermanHdrEBean.getModified_on();
			String partyCd = bermanHdrEBean.getShip_agent_cd();
			
			if(approvalflag.equalsIgnoreCase("A")){
				String sql = "Select count(*) from VS_T_VESSEL_NUMBER where CALINV_VCN = ?1 ";
				
				
				Query query = em.createNativeQuery(sql);
				query.setParameter(1, vcn);
				ArrayList<BigDecimal> hdrResultList = (ArrayList<BigDecimal>) query.getResultList();
				//String ss = "xx";
				int countResult =hdrResultList.get(0).intValue();
				if(countResult==0){
					//----- Vessel No. Format : start ------
					Date sysDate = new Date();
					DateFormat formatter = new SimpleDateFormat("dd-MM-yy");
					String systemDate = formatter.format(sysDate);
					/*String createOn = dt.toString();
					if(createOn.length()>10){
						createOn = createOn.substring(0, 10);
					}*/

					String vesselnosql = "select FIN_YEAR_DESC from FA_M_FIN_YEAR where to_char(START_DATE,'dd-MM-yy')<= '"+systemDate+"' and to_char(END_DATE,'dd-MM-yy')>= '"+systemDate+"' "+
					             "and NVL(DEL_FLAG, 'N') != 'Y'"; 
					String finDesc = null;
					Query qery1 = em.createNativeQuery(vesselnosql);
					ArrayList<Object> result = (ArrayList<Object>)qery1.getResultList();
					if(result==null ||result.size()==0 || result.get(0).toString().trim().equals("") || result.get(0)==null)
						finDesc = "";				
					else
						finDesc =result.get(0).toString();			
					
				String vesselNumber = ModelUtil.getMaxValPK("VS_T_VESSEL_NUMBER","VESSEL_NO",finDesc+"/",10);
				
				//------ Vessel No. Format : end -------	
					
					String insertQuery="INSERT INTO  VS_T_VESSEL_NUMBER(CALINV_VCN, VESSEL_NO, VOYAGE_NUMBER, DEL_FLAG, CREATED_BY, CREATED_ON,PARTY_CD ) "+
				                       " VALUES('"+vcn+"','"+vesselNumber+"','"+voyageNo+"','N','"+createdBy+"',to_date('"+systemDate+"','DD-MM-YY'),'"+partyCd+"' ) ";
					em.createNativeQuery(insertQuery).executeUpdate();
					em.flush();
				}
				
			}
			
            //Vessel Number Generate : END -----------------------
			return new String[] { "success",
					bermanHdrEBean.getBerman_document_number(),
					bermanHdrEBean.getBerman_ammendment_number() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	private int getMaxBerthItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.berth_number) "
				+ "FROM BerthDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}

		return maxItemNo;
	}

	private int getMaxGrabItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.grab_number) "
				+ "FROM GrabDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}

		return maxItemNo;
	}

	private int getMaxConsigneeItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.consignee_number) "
				+ "FROM ConsigneeDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	private int getMaxAccidentItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.acc_number) "
				+ "FROM AccidentDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	private int getMaxVesselRouteItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.route_number) "
				+ "FROM VesselRouteDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	private int getMaxCargoSummeryItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.car_sum_number) "
				+ "FROM CargoSummeryDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	private int getMaxCargoDODItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber, String carSumNumber) {
		String s = "SELECT MAX(alias.car_sum_number) "
				+ "FROM BermanApplicationDODEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 "
				+ "AND alias.car_sum_number=?3 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);
		query.setParameter(3, carSumNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	private int getMaxContainerSummeryItemNo(String bermanDocumentNumber,
			String bermanAmmendmentNumber) {
		String s = "SELECT MAX(alias.cont_number) "
				+ "FROM ContainerSummeryDetailsDtlEBean alias "
				+ "WHERE alias.berman_document_number=?1 "
				+ "AND alias.berman_ammendment_number=?2 ";
		Query query = em.createQuery(s);

		query.setParameter(1, bermanDocumentNumber);
		query.setParameter(2, bermanAmmendmentNumber);

		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 08-MAY-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/

	@Override
	public Object add(Object obj) {
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: delete Date of Creation: 08-MAY-2012 Author Name: Ranjan
	 * Ghosh Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/

	@Override
	public Object delete(Object obj) {
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 08-MAY-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/

	@Override
	public Object show(Object obj) {
		String s = "SELECT i FROM BermanApplicationHdrEBean i where i.status_flag in('S','A') ";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/*********************************************************************
	 * 
	 * Method Name: getByPK Date of Creation: 08-MAY-2012 Author Name: Ranjan
	 * Ghosh Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/

	@Override
	public Object getByPK(Object obj) {
		String[] pk = (String[]) obj;
		BermanApplicationHdrEBean bermanApplication = (BermanApplicationHdrEBean) em
				.find(BermanApplicationHdrEBean.class,
						new BermanApplicationHdrPK(pk[0], pk[1]));
		ModelUtil.loadData(bermanApplication.getBerthDetails());
		ModelUtil.loadData(bermanApplication.getGrabDetails());
		ModelUtil.loadData(bermanApplication.getConsigneeDetails());
		ModelUtil.loadData(bermanApplication.getAccidentDetails());
		ModelUtil.loadData(bermanApplication.getVesselRouteDetails());
		ModelUtil.loadData(bermanApplication.getCargoSummeryDetails());
		ModelUtil.loadData(bermanApplication.getContainerSummeryDetails());

		for (int ctr = 0; bermanApplication.getCargoSummeryDetails() != null
				&& ctr < bermanApplication.getCargoSummeryDetails().size(); ctr++) {
			ModelUtil.loadData(((CargoSummeryDetailsDtlEBean) bermanApplication
					.getCargoSummeryDetails().get(ctr)).getCargoDOD());
		}// End of For loop

		return bermanApplication;
	}

	/*********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		3-May-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		javax.servlet.http.HttpServletRequest,javax.servlet.http.HttpServletResponse,Object,String
	* Outputs:				Object
	* Purpose:				To display the records based on Show Page Filtered Parameters.  
	*
	********************************************************************/
	
	@Override
	public Object filteredShow(Object ob) {
		
		String[] obj = (String[])ob;
	
		String vcn= (String)obj[0];
		String expectedDateOfArrival_s= (String)obj[1];
		String expectedDateOfDept_s= (String)obj[2];
		String descriptPurpose= (String)obj[3];
		String statusFlag = (String)obj[4];
		
		
		vcn  = "%" + (String)obj[0].toUpperCase() + "%";
		expectedDateOfArrival_s  = "%" + (String)obj[1].toUpperCase() + "%";
		expectedDateOfDept_s  = "%" + (String)obj[2].toUpperCase() + "%";
		descriptPurpose  = "%" + (String)obj[3].toUpperCase() + "%";
		statusFlag  = "%" + (String)obj[4].toUpperCase() + "%";
		
		
		// Query has been modified on 12.10.2012 by Prosenjit,as instructed by Suvashis da.
		
		Query query = null;
		String q="SELECT i "+	//i.berman_vcn,i.expected_date_of_arrival,i.expected_date_of_departure,p.descript,i.status_flag" +
								//" FROM BermanApplicationHdrEBean i, PoTabDet8025ViewEbean p " +
				" FROM BermanApplicationHdrEBean i, BermanVCNViewEBean v " +
				" WHERE i.status_flag in('S','A','N') "+
				//" AND i.purpose_of_visit_docking=p.field_code " +
				" AND i.berman_vcn = v.calinv_vcn "+
				" AND i.purpose_of_visit_docking = v.purpose_of_visit " +
				" AND UPPER(i.berman_vcn) LIKE ?1 " +
				" AND UPPER(TO_CHAR(i.expected_date_of_arrival,'dd-MM-yyyy HH24:mi')) LIKE ?2 " +
				" AND UPPER(TO_CHAR(i.expected_date_of_departure,'dd-MM-yyyy HH24:mi')) LIKE ?3 " +
				" AND UPPER(v.purpose_of_visit_desc) LIKE ?4 " +
				" AND UPPER(DECODE(i.status_flag,'S','Submit','A','Approved','N','Reject')) LIKE ?5 " +
				" ORDER BY i.created_on DESC ";
		
			query = em.createQuery(q);
			query.setParameter("1", vcn.toUpperCase());
			query.setParameter("2", expectedDateOfArrival_s.toUpperCase());
			query.setParameter("3", expectedDateOfDept_s.toUpperCase());
			query.setParameter("4", descriptPurpose.toUpperCase());
			query.setParameter("5", statusFlag.toUpperCase());

		
		@SuppressWarnings("unchecked")
		
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		ArrayList<Object> newList=new ArrayList<Object>();
//		for(int i=0;i<resultList.size();i++)
//		{
//			Object[] result=(Object[]) resultList.get(i);
//			
//			BermanApplicationHdrEBean bermanHdrEBean=new BermanApplicationHdrEBean();
//			
//			bermanHdrEBean.setBerman_vcn(result[0].toString());
//			bermanHdrEBean.setExpected_date_of_arrival_s(result[1].toString());
//			bermanHdrEBean.setExpected_date_of_departure_s(result[2].toString());
//			bermanHdrEBean.setDescript_purpose(result[3].toString());
//			bermanHdrEBean.setStatus_flag(result[4].toString());
//			
//			newList.add(bermanHdrEBean);
//		}
		
		return resultList;
		
	}
}

