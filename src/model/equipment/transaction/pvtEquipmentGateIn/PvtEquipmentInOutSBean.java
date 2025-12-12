package model.equipment.transaction.pvtEquipmentGateIn;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import org.objectweb.asm.xwork.Type;

import model.cargoOperation.transaction.gatepassLicense.GatepassLicenseEBean;
import model.equipment.application.equipmentRequisition.ResourceIndentEquipmentDetailEBean;
import model.equipment.transaction.pvtEquipLicenseAssmt.PvtEqLicenseAssessmentEBean;
import model.equipment.transaction.pvtEquipLicenseGeneration.PvtEquipmentLicenseEBean;
import model.util.ModelUtil;

/**
 * Session Bean implementation class PvtEquipmentInOutSBean
 */
@Stateless
public class PvtEquipmentInOutSBean implements PvtEquipmentInOutSBeanRemote, PvtEquipmentInOutSBeanLocal {
	
	@PersistenceContext
	EntityManager em;
	
	DateFormat  formatterYear = new SimpleDateFormat("yyyy");
    DateFormat  formatterMonth = new SimpleDateFormat("MM");
    DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
//    DateFormat ddMMyyyyHHMMSS = new SimpleDateFormat("ddMMyyyyHHMMSS");
    String year = formatterYear.format(new Date());
    String month = formatterMonth.format(new Date());
    private static DateFormat formatterHHMMSSYYYY = new SimpleDateFormat(
    		"ddMMyyyyHHmmss");	
    /**
     * Default constructor. 
     */
    public PvtEquipmentInOutSBean() {
        // TODO Auto-generated constructor stub
    }
    
    /*********************************************************************
   	*
   	* Method Name:			add
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To add a record in DataBase.
   	*
   	********************************************************************/
   	
   	public Object add(Object obj) {

   		PvtEquipmentInOutEBean pvtEquipmentInOutEBean = (PvtEquipmentInOutEBean) obj;

   		try {
   		//	Off due to integrate with Cargo Gate Pass on 05/06/2013		
//   			Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p "
//						+ " WHERE p.license_id =?1 ");
//		       query.setParameter(1, pvtEquipmentInOutEBean.getLicense_id());		       
//
//				@SuppressWarnings("unchecked")
//				ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
//				
//				PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
//				pvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(0);
//				
//				if(pvtEquipmentLicenseEBean.getDoc_form_2_validity() == null || pvtEquipmentLicenseEBean.getDoc_form_2_validity().length()<=0)
//				{
//					pvtEquipmentLicenseEBean.setDoc_form_2_validity(pvtEquipmentInOutEBean.getDoc_form_2_validity());
//				}
//				
//				if(pvtEquipmentLicenseEBean.getInsurance_valid_s() == null || pvtEquipmentLicenseEBean.getInsurance_valid_s().length()<=0)
//				{
//					pvtEquipmentLicenseEBean.setInsurance_valid(ModelUtil.stringToDateTime(pvtEquipmentInOutEBean.getInsurance_valid_s()));
//				}
//				
//				if(pvtEquipmentLicenseEBean.getForm_3_validity_s() == null || pvtEquipmentLicenseEBean.getForm_3_validity_s().length()<=0)
//				{
//					pvtEquipmentLicenseEBean.setForm_3_validity(ModelUtil.stringToDateTime(pvtEquipmentInOutEBean.getForm_3_validity_s()));
//				}
//				
//				if(pvtEquipmentLicenseEBean.getForm_5_validity_s() == null || pvtEquipmentLicenseEBean.getForm_5_validity_s().length()<=0)
//				{
//					pvtEquipmentLicenseEBean.setForm_5_validity(ModelUtil.stringToDateTime(pvtEquipmentInOutEBean.getForm_5_validity_s()));
//				}
//				
//				if(pvtEquipmentLicenseEBean.getForm_6_validity_s() == null || pvtEquipmentLicenseEBean.getForm_6_validity_s().length()<=0)
//				{
//					pvtEquipmentLicenseEBean.setForm_6_validity(ModelUtil.stringToDateTime(pvtEquipmentInOutEBean.getForm_6_validity_s()));
//				}
				
		
   			String privEquipInOutId = ModelUtil.getMaxValPK("EQ_TH_EQUIP_IN_OUT","PRIV_EQUIP_IN_OUT_ID","PEIO/",12);
   			
   			pvtEquipmentInOutEBean.setPriv_equip_in_out_id(privEquipInOutId);	
   			
   			// em.merge(pvtEquipmentLicenseEBean);  Off due to integrate with Cargo Gate Pass on 05/06/2013
   			em.persist(pvtEquipmentInOutEBean);
   			em.flush();
   			return new String[] { "success", pvtEquipmentInOutEBean.getPriv_equip_in_out_id() };
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block.
   	}
   	

   	/*********************************************************************
   	*
   	* Method Name:			showForAdd
   	* Date of Creation:		20-JUNE-2012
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
   		
   		Query query = em.createQuery(" SELECT p FROM PvtEquipmentInOutEBean p "
   						+ " WHERE p.created_by=?1 and p.created_on >=?2 "
   						+ " ORDER BY p.created_on DESC ");
   		query.setParameter(1, user);
   		query.setParameter(2, userLastLogindate);

   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			show
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
   	@Override
   	public Object show(Object obj) {			
   		
   		Query query = em.createQuery(" SELECT p FROM PvtEquipmentInOutEBean p ORDER BY p.priv_equip_in_out_id ");
   			
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			delete
   	* Date of Creation:		20-JUNE-2012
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
   			PvtEquipmentInOutEBean  pvtEquipmentInOutEBean = em.find(PvtEquipmentInOutEBean.class, ((String[])obj)[0]);
   				
   				if(pvtEquipmentInOutEBean != null)
   				{
   				  em.remove(pvtEquipmentInOutEBean);
   				}
   			
   			return new String[] { "success"};
   		} catch (Exception e) {
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}// end of try-catch block;		
   	
   	}

   	
   	/*********************************************************************
   	*
   	* Method Name:			getByPK
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	@Override
   	public Object getByPK(Object obj) {
   		// TODO Auto-generated method stub

   		PvtEquipmentInOutEBean pvtEquipmentInOutEBean = new PvtEquipmentInOutEBean();
   		pvtEquipmentInOutEBean = em.find(PvtEquipmentInOutEBean.class, (String) obj);
   		
   		Query query = null;
   		if(pvtEquipmentInOutEBean.getLicense_id().endsWith("PEL"))
   		{
   		 query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p WHERE p.license_id = ?1 " );
   		}else{
   		 query = em.createQuery(" SELECT p FROM GatepassLicenseEBean p WHERE p.gatepass_license_id = ?1 " );
   		}
   		query.setParameter(1, pvtEquipmentInOutEBean.getLicense_id());
   	
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		if(pvtEquipmentInOutEBean.getLicense_id().endsWith("PEL"))
   		{
			PvtEquipmentLicenseEBean patepassLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(0);   		 
	   		
	   		pvtEquipmentInOutEBean.setLicense_valid_from_s(patepassLicenseEBean.getLicense_valid_from_s());
	   	
	   	// Priyanka Added @  11.09.2013 : starts //
	   		
	   		if(pvtEquipmentInOutEBean.getLicense_valid_to()==(null))
	   		{
	   			pvtEquipmentInOutEBean.setLicense_valid_to_s(patepassLicenseEBean.getLicense_valid_to_s());
	   		}
//	   		else
//	   		{
//	   			pvtEquipmentInOutEBean.setLicense_valid_to_s(pvtEquipmentInOutEBean.getLicense_valid_to_s_forEdit());	
//	   		}
	   		
	   	// Priyanka Added @  11.09.2013 : ends //
	   		
	   		pvtEquipmentInOutEBean.setInsurance_valid_s(patepassLicenseEBean.getInsurance_valid_s());
	   		pvtEquipmentInOutEBean.setDoc_form_2_validity(patepassLicenseEBean.getDoc_form_2_validity());	   		
	   		pvtEquipmentInOutEBean.setForm_3_validity_s(patepassLicenseEBean.getForm_3_validity_s());	   		
	   		pvtEquipmentInOutEBean.setForm_5_validity_s(patepassLicenseEBean.getForm_5_validity_s());	   		
	   		pvtEquipmentInOutEBean.setForm_6_validity_s(patepassLicenseEBean.getForm_6_validity_s());
   		}else{
   			GatepassLicenseEBean gatepassLicenseEBean = (GatepassLicenseEBean)resultList.get(0);   		
   			
   			pvtEquipmentInOutEBean.setLicense_valid_from_s(gatepassLicenseEBean.getValid_from_s());
   			
   		// Priyanka Added @  11.09.2013 : starts //
   			
   			if(pvtEquipmentInOutEBean.getLicense_valid_to()==(null))
	   		{
   				pvtEquipmentInOutEBean.setLicense_valid_to_s(gatepassLicenseEBean.getValid_to_s()); 
	   		}	
//   			else
//	   		{
//	   			pvtEquipmentInOutEBean.setLicense_valid_to_s(pvtEquipmentInOutEBean.getLicense_valid_to_s_forEdit());
//	   		}
   		} 
	
	   		return pvtEquipmentInOutEBean;
   	}
   	
   	/*********************************************************************
   	* @author 	:			Rittwika
   	* Method Name:			getByID
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To retrieve a particular record by primary key
   	*
   	********************************************************************/	
   	@SuppressWarnings("unused")
	@Override
   	public Object getByID(String Id) {
   		// TODO Auto-generated method stub
   		DecimalFormat dec = new DecimalFormat("###.##");
   		String ob = (String)Id;
   		Query query = null;
   		Query queryLicense = null;
   		String licenseAssId = " ";
   		Date licenseValidTo = null;
   		long noOfPeriod =0;
   		String period = null;
   		
   		Date currentDate = new Date();
   		
   		  		
   		query = em.createQuery(" select p " +
   							   " from PvtEquipmentLicenseEBean p " +
   							   " where p.license_id LIKE ?1 ");		
   		query.setParameter(1, ob);	
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
   		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(0);
		licenseAssId = pvtEquipmentLicenseEBean.getPriv_eq_lice_assm_id();
		licenseValidTo = pvtEquipmentLicenseEBean.getLicense_valid_to();
		period = pvtEquipmentLicenseEBean.getPeriod();
		
//   		for(int i=0;i<resultList.size();i++)
//   		{
//   			PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(i);
//   			licenseAssId = pvtEquipmentLicenseEBean.getPriv_eq_lice_assm_id();
//   			licenseValidTo = pvtEquipmentLicenseEBean.getLicense_valid_to();
//   			period = pvtEquipmentLicenseEBean.getPeriod();
//   			Connection con = ModelUtil.getDSConnection();
//		   	    CallableStatement cstmt = null;
//   			try{
//   		   		cstmt = con.prepareCall("{? = call EQ_PRIV_EQUIP_ADDL_CHG_FUNC(?,?)}");
//   		   		cstmt.registerOutParameter(1, Type.LONG);
//   		   		cstmt.setDate(2,new java.sql.Date(licenseValidTo.getTime()));
//   		   		cstmt.setString(3, period);
//   		   		cstmt.executeUpdate();
//   			    noOfPeriod = cstmt.getLong(1);
//   			   	cstmt.close();
//   			   	con.close();
//   			   	System.out.println(noOfPeriod);
//   	   		}catch(Exception e){
//   	   			System.out.println("Exception Occurered!" + e); 	   			
//   	   		}finally{
//   	   			try{
//   	   				cstmt.close();
//	   			   	con.close();
//   	   			}catch(Exception e){
//   	   				e.printStackTrace();
//   	   			}
//   	   		}
   			long currDt = currentDate.getTime();
   			long validTo = licenseValidTo.getTime();
   			long diff = currDt - validTo;
   			double difference = (double)diff/(24*60*60*1000);   			
   			noOfPeriod = (long)Math.ceil(difference);
//   		}
   			
   			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yy HH:mm");
   			long milliseconds = validTo + (noOfPeriod * (24*60*60*1000));
   			Date resultdate = new Date(milliseconds);
   			System.out.println(sdf.format(resultdate));  
   			
   			
   		//To get Service Tax from Database
   		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		double serviceTaxRate = 0.0;
		
		try{
			Statement stmt = con.createStatement();
			String sql = " select pval "+
				 " from TC_GN_M_SYSTEMPARAMS "+
				 " where pkey LIKE 'eq.ass.onlyservicetax' ";
			
			rst = stmt.executeQuery(sql);
			
			while(rst != null && rst.next())
			{
				serviceTaxRate = rst.getDouble(1);
			}
			rst.close();
			stmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		
		//To get TDS from Database 
		con = ModelUtil.getDSConnection();
		rst = null;
		double tdsRate = 0.0;
		
		try{
			Statement stmt = con.createStatement();
			String sql = " select pval "+
				 " from TC_GN_M_SYSTEMPARAMS "+
				 " where pkey LIKE 'eq.tdsVal' ";
			
			rst = stmt.executeQuery(sql);
			
			while(rst != null && rst.next())
			{
				tdsRate = rst.getDouble(1);
			}
			rst.close();
			stmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
   		queryLicense = em.createQuery(" select p " +
				   " from PvtEqLicenseAssessmentEBean p" +
				   " where p.priv_eq_lice_assm_id LIKE ?1 ");		
   		
   		queryLicense.setParameter(1, licenseAssId);	
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<PvtEqLicenseAssessmentEBean> resultList2 = (ArrayList<PvtEqLicenseAssessmentEBean>) queryLicense.getResultList();
   		
   		PvtEqLicenseAssessmentEBean assBean = (PvtEqLicenseAssessmentEBean)resultList2.get(0);
   		PvtEqLicenseAssessmentEBean newAssBean = new PvtEqLicenseAssessmentEBean();
   		
   		String insideWall = assBean.getInside_secur_wall();
   		
   		newAssBean.setAppl_id(assBean.getAppl_id());
   		newAssBean.setAgent_cd(assBean.getAgent_cd());
   		newAssBean.setAgentName(assBean.getAgentName());   		
   		newAssBean.setNo_of_period(String.valueOf(noOfPeriod));
   		newAssBean.setFresh_renewal_flag(assBean.getFresh_renewal_flag());
   		newAssBean.setFreshRenewalFlagDesc(assBean.getFreshRenewalFlagDesc());
   		newAssBean.setEquip_type_cd(assBean.getEquip_type_cd());
   		newAssBean.setEquipTypeDesc(assBean.getEquipTypeDesc());
   		newAssBean.setEquip_id_no(assBean.getEquip_id_no());
   		newAssBean.setCfs_no(assBean.getCfs_no());
   		newAssBean.setCfs_date(assBean.getCfs_date());
   		newAssBean.setCfs_date_s(assBean.getCfs_date_s());
   		newAssBean.setIncome_code(assBean.getIncome_code());
   		newAssBean.setRate_code(String.valueOf(getRateCode(insideWall)));
   		newAssBean.setRateDesc(assBean.getRateDesc());
   		newAssBean.setRate_value(String.valueOf(getRateValue(insideWall)));   		
   		newAssBean.setPeriod("D");
   		newAssBean.setPeriodDesc(assBean.getPeriodDesc());
   		newAssBean.setInside_secur_wall(assBean.getInside_secur_wall());
   		newAssBean.setInsideSecurWallDesc(assBean.getInsideSecurWallDesc());
   		newAssBean.setLicen_charg(assBean.getLicen_charg());
   		newAssBean.setLicenChargDesc(assBean.getLicenChargDesc());
   		newAssBean.setAmount(String.valueOf(Float.parseFloat(newAssBean.getRate_value()) * (noOfPeriod)));
   		
   		
   		Double amt = Math.ceil(Double.parseDouble(newAssBean.getAmount()));
		Double serviceTax = (double) Math.round((amt * serviceTaxRate)/100);		 
		Double eduCessTax = (double) Math.round(serviceTax * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.edu_cess_on_st"))/100);			
		Double higherEduCessTax = (double) Math.round(serviceTax * Float.parseFloat(ModelUtil.getDataFromSystemParam("eq.ass.higher_edu_cess_on_st"))/100);			
		serviceTax = serviceTax + eduCessTax + higherEduCessTax;
		
		
		newAssBean.setService_tax(String.valueOf(dec.format(serviceTax)));
		//Double amt = Double.parseDouble(newAssBean.getAmount());
		Double servTx = Double.parseDouble(newAssBean.getService_tax());
		Double tds = 0.00;//(amt+servTx)*(tdsRate/100);
		String tdsAmt = String.valueOf(dec.format(tds));
		newAssBean.setTds_amt(tdsAmt);
		String totAmt = String.valueOf(dec.format((amt+servTx)-tds));
		newAssBean.setTot_amount(totAmt);
		newAssBean.setFromDate_s(ModelUtil.dateTimeToString(licenseValidTo));
		newAssBean.setToDate_s(ModelUtil.dateTimeToString(resultdate));
		
   		return newAssBean;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			edit
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To update/edit a record in DataBase.
   	*
   	********************************************************************/
   	
   	@Override
   	public Object edit(Object obj) {
   		// TODO Auto-generated method stub
   		PvtEquipmentInOutEBean pvtEquipmentInOutEBean = (PvtEquipmentInOutEBean) obj;
   		
   		try {
//   			pvtEquipmentInOutEBean.setLicense_valid_to_s_forEdit(pvtEquipmentInOutEBean.getLicense_valid_to_s()); //Priyanka Added @ 11.09.2013
   			em.merge(pvtEquipmentInOutEBean);
   			em.flush();
   			return new String[] { "success",pvtEquipmentInOutEBean.getPriv_equip_in_out_id()};
   		} catch (Exception e) {
   			// TODO Auto-generated catch block
   			e.printStackTrace();
   			return new String[] { "err", e.getMessage() };
   		}//end of try-catch block.		
   	
   		}	
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateAgentLookup
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateAgentLookup() {
   		Query query = em.createQuery(" SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateEquipmentTypeLookup
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateEquipmentTypeLookup() {
   		Query query = em.createQuery(" SELECT e FROM EquipmentDetailsHeaderEBean e WHERE e.del_flag = ?1 " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
	/*********************************************************************
   	*
   	* Method Name:			populateLocationLookup
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
   	public Object populateLocationLookup() {
   		Query query = em.createQuery(" SELECT l FROM LocationEBean l WHERE l.del_flag = ?1 ORDER BY l.location_name " );
   	    query.setParameter(1, "N");
   	
   	@SuppressWarnings("unchecked")
   	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   	return resultList;
   	}
   	
   	@Override
	public String populateEqTypeLookupAuto(String[] params) {
		String s="SELECT equip_type_desc,equip_type_cd FROM EquipmentDetailsHeaderEBean e WHERE UPPER(e.equip_type_desc) like UPPER(:EqType_name) AND e.equip_type_cd IN ('C','FEL','FLT','O') ORDER BY e.equip_type_desc ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	   	
   	}
   	
   	/*********************************************************************
   	*
   	* Method Name:			populateLocationLookup
   	* Date of Creation:		20-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To populate the lookup
   	*
   	********************************************************************/
   	
   	@Override
	public String populateLocationLookupAuto(String[] params) {
		String s="SELECT location_name,location_cd FROM LocationEBean s WHERE UPPER(s.location_name) like UPPER(:location_name) AND s.del_flag = 'N' order by s.location_name ";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	   	
   	}
   	
   	
   	/*********************************************************************
	*
	* Method Name:			populatePvtEquipLicenseGentInfoLookup
	* Date of Creation:		20-JUNE-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populatePvtEquipLicenseGentInfoLookup() {
		Date date = new Date();

		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p " 
				+ " WHERE p.license_id NOT IN " 
				+ "(SELECT DISTINCT a.license_id from PvtEquipmentInOutEBean a WHERE a.out_date IS NULL) "
				+ " AND p.license_valid_to >= ?1 "
				+ " ORDER BY p.license_id " );
	  //  query.setParameter(1, "A");
		
		query.setParameter(1, date, TemporalType.TIMESTAMP);
		
		
		Query query1 = em.createQuery(" SELECT q FROM GatepassLicenseEBean q " 
				+ " WHERE q.gatepass_license_id NOT IN " 
				+ "(SELECT DISTINCT b.license_id from  PvtEquipmentInOutEBean b WHERE b.out_date IS NULL) "
				+ " AND q.valid_to >= ?1 "
				+ " AND q.category = 'E' "
				+ " ORDER BY q.gatepass_license_id " );
	  //  query.setParameter(1, "A");
		
		query1.setParameter(1, date, TemporalType.TIMESTAMP);

	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
	
	ArrayList <PvtEquipmentLicenseEBean> arrayList = new ArrayList <PvtEquipmentLicenseEBean>();
	
	
	for(int i=0; i<resultList1.size();i++)
	{
		GatepassLicenseEBean gatepassLicenseEBean = (GatepassLicenseEBean)resultList1.get(i);
		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
		pvtEquipmentLicenseEBean.setLicense_id(gatepassLicenseEBean.getGatepass_license_id());
		pvtEquipmentLicenseEBean.setAgentName(gatepassLicenseEBean.getAgentNameDesc());
		pvtEquipmentLicenseEBean.setInside_secur_wall(gatepassLicenseEBean.getIn_out().equals("I")?"Y":"N");
		pvtEquipmentLicenseEBean.setInsideSecurWallDesc(gatepassLicenseEBean.getInOutDesc());
		pvtEquipmentLicenseEBean.setEquip_no(gatepassLicenseEBean.getVehicle_pvt_equip());
		pvtEquipmentLicenseEBean.setPeriod(gatepassLicenseEBean.getPeriod().equals("A")?"Y":gatepassLicenseEBean.getPeriod());
		pvtEquipmentLicenseEBean.setPeriodDesc(gatepassLicenseEBean.getPeriodDesc());
		pvtEquipmentLicenseEBean.setAgent_cd(gatepassLicenseEBean.getAgent_cd());
		pvtEquipmentLicenseEBean.setLicense_valid_from(gatepassLicenseEBean.getValid_from());
		pvtEquipmentLicenseEBean.setLicense_valid_from_s(gatepassLicenseEBean.getValid_from_s());
		pvtEquipmentLicenseEBean.setLicense_valid_to(gatepassLicenseEBean.getValid_to());
		pvtEquipmentLicenseEBean.setLicense_valid_to_s(gatepassLicenseEBean.getValid_to_s());
		arrayList.add(pvtEquipmentLicenseEBean);
	}
	
	for(int j=0; j<resultList.size();j++)
	{
		PvtEquipmentLicenseEBean tempPatepassLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(j);
		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
		pvtEquipmentLicenseEBean.setLicense_id(tempPatepassLicenseEBean.getLicense_id());
		pvtEquipmentLicenseEBean.setAgentName(tempPatepassLicenseEBean.getAgentName());
		pvtEquipmentLicenseEBean.setInside_secur_wall(tempPatepassLicenseEBean.getInside_secur_wall());
		pvtEquipmentLicenseEBean.setInsideSecurWallDesc(tempPatepassLicenseEBean.getInsideSecurWallDesc());
		pvtEquipmentLicenseEBean.setEquip_no(tempPatepassLicenseEBean.getEquip_no());
		pvtEquipmentLicenseEBean.setPeriod(tempPatepassLicenseEBean.getPeriod());
		pvtEquipmentLicenseEBean.setPeriodDesc(tempPatepassLicenseEBean.getPeriodDesc());
		pvtEquipmentLicenseEBean.setAgent_cd(tempPatepassLicenseEBean.getAgent_cd());	
		pvtEquipmentLicenseEBean.setEquip_type_cd(tempPatepassLicenseEBean.getEquip_type_cd());
		pvtEquipmentLicenseEBean.setEquipTypeDesc(tempPatepassLicenseEBean.getEquipTypeDesc());
		pvtEquipmentLicenseEBean.setLicense_valid_from(tempPatepassLicenseEBean.getLicense_valid_from());
		pvtEquipmentLicenseEBean.setLicense_valid_from_s(tempPatepassLicenseEBean.getLicense_valid_from_s());
		pvtEquipmentLicenseEBean.setLicense_valid_to(tempPatepassLicenseEBean.getLicense_valid_to());
		pvtEquipmentLicenseEBean.setLicense_valid_to_s(tempPatepassLicenseEBean.getLicense_valid_to_s());
		pvtEquipmentLicenseEBean.setInsurance_valid(tempPatepassLicenseEBean.getInsurance_valid());
		pvtEquipmentLicenseEBean.setInsurance_valid_s(tempPatepassLicenseEBean.getInsurance_valid_s());
		pvtEquipmentLicenseEBean.setDoc_form_2_validity(tempPatepassLicenseEBean.getDoc_form_2_validity());
		pvtEquipmentLicenseEBean.setForm_3_validity(tempPatepassLicenseEBean.getForm_3_validity());
		pvtEquipmentLicenseEBean.setForm_3_validity_s(tempPatepassLicenseEBean.getForm_3_validity_s());
		pvtEquipmentLicenseEBean.setForm_5_validity(tempPatepassLicenseEBean.getForm_5_validity());
		pvtEquipmentLicenseEBean.setForm_5_validity_s(tempPatepassLicenseEBean.getForm_5_validity_s());
		pvtEquipmentLicenseEBean.setForm_6_validity(tempPatepassLicenseEBean.getForm_6_validity());
		pvtEquipmentLicenseEBean.setForm_6_validity_s(tempPatepassLicenseEBean.getForm_6_validity_s());
		arrayList.add(pvtEquipmentLicenseEBean);
	}
	

	return arrayList;
	}
	
	
	/*********************************************************************
	*
	* Method Name:			populatePvtEquipLicenseGentInfoBackDatedLookup
	* Date of Creation:		10-JUNE-2013
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	
	@Override
	public Object populatePvtEquipLicenseGentInfoBackDatedLookup(String inDate) {
		Date date = ModelUtil.stringToDateTime(inDate);

		Query query = em.createQuery(" SELECT p FROM PvtEquipmentLicenseEBean p " 
				+ " WHERE p.license_id NOT IN " 
				+ "(SELECT DISTINCT a.license_id from PvtEquipmentInOutEBean a WHERE a.out_date IS NULL) "
				+ " AND p.license_valid_to >= ?1 AND p.license_valid_from <= ?2 "
				+ " ORDER BY p.license_id " );
	  //  query.setParameter(1, "A");
		
		query.setParameter(1, date, TemporalType.TIMESTAMP);
		query.setParameter(2, date, TemporalType.TIMESTAMP);
		
		
		Query query1 = em.createQuery(" SELECT q FROM GatepassLicenseEBean q " 
				+ " WHERE q.gatepass_license_id NOT IN " 
				+ "(SELECT DISTINCT b.license_id from  PvtEquipmentInOutEBean b WHERE b.out_date IS NULL) "
				+ " AND q.valid_to >= ?1 AND q.valid_from <= ?2 "
				+ " AND q.category = 'E' "
				+ " ORDER BY q.gatepass_license_id " );
	  //  query.setParameter(1, "A");
		
		query1.setParameter(1, date, TemporalType.TIMESTAMP);
		query1.setParameter(2, date, TemporalType.TIMESTAMP);

	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList1 = (ArrayList<Object>) query1.getResultList();
	
	ArrayList <PvtEquipmentLicenseEBean> arrayList = new ArrayList <PvtEquipmentLicenseEBean>();
	
	
	for(int i=0; i<resultList1.size();i++)
	{
		GatepassLicenseEBean gatepassLicenseEBean = (GatepassLicenseEBean)resultList1.get(i);
		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
		pvtEquipmentLicenseEBean.setLicense_id(gatepassLicenseEBean.getGatepass_license_id());
		pvtEquipmentLicenseEBean.setAgentName(gatepassLicenseEBean.getAgentNameDesc());
		pvtEquipmentLicenseEBean.setInside_secur_wall(gatepassLicenseEBean.getIn_out().equals("I")?"Y":"N");
		pvtEquipmentLicenseEBean.setInsideSecurWallDesc(gatepassLicenseEBean.getInOutDesc());
		pvtEquipmentLicenseEBean.setEquip_no(gatepassLicenseEBean.getVehicle_pvt_equip());
		pvtEquipmentLicenseEBean.setPeriod(gatepassLicenseEBean.getPeriod().equals("A")?"Y":gatepassLicenseEBean.getPeriod());
		pvtEquipmentLicenseEBean.setPeriodDesc(gatepassLicenseEBean.getPeriodDesc());
		pvtEquipmentLicenseEBean.setAgent_cd(gatepassLicenseEBean.getAgent_cd());
		//pvtEquipmentLicenseEBean.setLicense_valid_from(gatepassLicenseEBean.getValid_from());
		pvtEquipmentLicenseEBean.setLicense_valid_from_s(gatepassLicenseEBean.getValid_from_s());
		//pvtEquipmentLicenseEBean.setLicense_valid_to(gatepassLicenseEBean.getValid_to());
		pvtEquipmentLicenseEBean.setLicense_valid_to_s(gatepassLicenseEBean.getValid_to_s());
		arrayList.add(pvtEquipmentLicenseEBean);
	}
	
	for(int j=0; j<resultList.size();j++)
	{
		PvtEquipmentLicenseEBean tempPatepassLicenseEBean = (PvtEquipmentLicenseEBean)resultList.get(j);
		PvtEquipmentLicenseEBean pvtEquipmentLicenseEBean = new PvtEquipmentLicenseEBean();
		pvtEquipmentLicenseEBean.setLicense_id(tempPatepassLicenseEBean.getLicense_id());
		pvtEquipmentLicenseEBean.setAgentName(tempPatepassLicenseEBean.getAgentName());
		pvtEquipmentLicenseEBean.setInside_secur_wall(tempPatepassLicenseEBean.getInside_secur_wall());
		pvtEquipmentLicenseEBean.setInsideSecurWallDesc(tempPatepassLicenseEBean.getInsideSecurWallDesc());
		pvtEquipmentLicenseEBean.setEquip_no(tempPatepassLicenseEBean.getEquip_no());
		pvtEquipmentLicenseEBean.setPeriod(tempPatepassLicenseEBean.getPeriod());
		pvtEquipmentLicenseEBean.setPeriodDesc(tempPatepassLicenseEBean.getPeriodDesc());
		pvtEquipmentLicenseEBean.setAgent_cd(tempPatepassLicenseEBean.getAgent_cd());	
		pvtEquipmentLicenseEBean.setEquip_type_cd(tempPatepassLicenseEBean.getEquip_type_cd());
		pvtEquipmentLicenseEBean.setEquipTypeDesc(tempPatepassLicenseEBean.getEquipTypeDesc());
		//pvtEquipmentLicenseEBean.setLicense_valid_from(tempPatepassLicenseEBean.getLicense_valid_from());
		pvtEquipmentLicenseEBean.setLicense_valid_from_s(tempPatepassLicenseEBean.getLicense_valid_from_s());
		//pvtEquipmentLicenseEBean.setLicense_valid_to(tempPatepassLicenseEBean.getLicense_valid_to());
		pvtEquipmentLicenseEBean.setLicense_valid_to_s(tempPatepassLicenseEBean.getLicense_valid_to_s());
		pvtEquipmentLicenseEBean.setInsurance_valid(tempPatepassLicenseEBean.getInsurance_valid());
		pvtEquipmentLicenseEBean.setInsurance_valid_s(tempPatepassLicenseEBean.getInsurance_valid_s());
		pvtEquipmentLicenseEBean.setDoc_form_2_validity(tempPatepassLicenseEBean.getDoc_form_2_validity());
		pvtEquipmentLicenseEBean.setForm_3_validity(tempPatepassLicenseEBean.getForm_3_validity());
		pvtEquipmentLicenseEBean.setForm_3_validity_s(tempPatepassLicenseEBean.getForm_3_validity_s());
		pvtEquipmentLicenseEBean.setForm_5_validity(tempPatepassLicenseEBean.getForm_5_validity());
		pvtEquipmentLicenseEBean.setForm_5_validity_s(tempPatepassLicenseEBean.getForm_5_validity_s());
		pvtEquipmentLicenseEBean.setForm_6_validity(tempPatepassLicenseEBean.getForm_6_validity());
		pvtEquipmentLicenseEBean.setForm_6_validity_s(tempPatepassLicenseEBean.getForm_6_validity_s());
		arrayList.add(pvtEquipmentLicenseEBean);
	}
	

	return arrayList;
	}
	
	
	@Override
	public String populatePvtEquipLicenseGentInfoLookupAuto(String[] params) {
		
		// String s="SELECT license_id,equip_no,period,decode(period,'Y','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc ,p.agent_cd agent_cd,AGENT_NM agentName,"
		   String s="SELECT equip_no,license_id,period,decode(period,'Y','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc ,p.agent_cd agent_cd,AGENT_NM agentName,"		
			   + " p.equip_type_cd equip_type_cd,e.EQUIP_TYPE_DESC equipDesc,inside_secur_wall,decode(inside_secur_wall,'Y','Yes','N','No') inside_secur_wallDesc,"
			   + " TO_CHAR(license_valid_from,'dd-mm-yyyy hh24:mi') license_valid_from,TO_CHAR(license_valid_to,'dd-mm-yyyy hh24:mi') license_valid_to,TO_CHAR(insurance_valid,'dd-mm-yyyy hh24:mi') insurance_valid,"
			   + " doc_form_2_validity,TO_CHAR(form_3_validity,'dd-mm-yyyy hh24:mi') form_3_validity,TO_CHAR(form_5_validity,'dd-mm-yyyy hh24:mi') form_5_validity,TO_CHAR(form_6_validity,'dd-mm-yyyy hh24:mi') form_6_validity"
		//	   + " FROM EQ_T_PRIV_EQUIP_LICENSE p,PO_MH_AGENT A,EQ_MH_EQUIP_TYPE E where p.license_id like :license_id" 
		       + " FROM EQ_T_PRIV_EQUIP_LICENSE p,PO_MH_AGENT A,EQ_MH_EQUIP_TYPE E where p.equip_no like :equip_no"  
			   + " and p.license_id NOT IN (SELECT DISTINCT a.license_id from EQ_TH_EQUIP_IN_OUT a WHERE a.out_date IS NULL) AND p.license_valid_to >= sysdate and p.AGENT_CD = a.PARTY_CD and p.EQUIP_TYPE_CD = e.EQUIP_TYPE_CD"  
		       + " UNION " 
			//   + " SELECT GATEPASS_LICENSE_ID license_id,VEHICLE_PVT_EQUIP equip_no,decode(period,'A','Y') period,decode(period,'A','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc,"
			   + " SELECT VEHICLE_PVT_EQUIP equip_no,GATEPASS_LICENSE_ID license_id,decode(period,'A','Y',period) period,decode(period,'A','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc,"
		       + " q.agent_cd,a.AGENT_NM agentName,'' equip_type_cd,'' equipDesc,decode(IN_OUT,'I','Y','N') inside_secur_wall,decode(IN_OUT,'I','Yes','O','No') inside_secur_wallDesc,TO_CHAR(VALID_FROM,'dd-mm-yyyy hh24:mi') license_valid_from,"
               + " TO_CHAR(VALID_TO,'dd-mm-yyyy hh24:mi') license_valid_to,'' insurance_valid,'' doc_form_2_validity,'' form_3_validity,'' form_5_validity,'' form_6_validity FROM PO_T_GATEPASS_LICENSE_CR q,PO_MH_AGENT A"
		//	   + " where q.GATEPASS_LICENSE_ID like :license_id and q.GATEPASS_LICENSE_ID NOT IN (SELECT DISTINCT b.license_id from EQ_TH_EQUIP_IN_OUT b WHERE b.out_date IS NULL)" 
		       + " where q.VEHICLE_PVT_EQUIP like :equip_no and q.GATEPASS_LICENSE_ID NOT IN (SELECT DISTINCT b.license_id from EQ_TH_EQUIP_IN_OUT b WHERE b.out_date IS NULL)" 
               + " AND q.VALID_TO >= sysdate AND q.category = 'E' and q.AGENT_CD = a.PARTY_CD";
				
		
		 return ModelUtil.getAutoCompleteLOVNative(em,s,params);	
		
		
	//	return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
	
 	/*********************************************************************
   	*
   	* Method Name:			populatePvtEquipLicenseGentInfoBackdatedAuto
   	* Date of Creation:		10-JUNE-2013
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
	
	@Override
	public String populatePvtEquipLicenseGentInfoBackdatedAuto(String[] params) {
		
		// String s="SELECT license_id,equip_no,period,decode(period,'Y','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc ,p.agent_cd agent_cd,AGENT_NM agentName,"
		   String s="SELECT equip_no,license_id,period,decode(period,'Y','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc ,p.agent_cd agent_cd,AGENT_NM agentName,"		
			   + " p.equip_type_cd equip_type_cd,e.EQUIP_TYPE_DESC equipDesc,inside_secur_wall,decode(inside_secur_wall,'Y','Yes','N','No') inside_secur_wallDesc,"
			   + " TO_CHAR(license_valid_from) license_valid_from,TO_CHAR(license_valid_to) license_valid_to,TO_CHAR(insurance_valid) insurance_valid,"
			   + " doc_form_2_validity,TO_CHAR(form_3_validity) form_3_validity,TO_CHAR(form_5_validity) form_5_validity,TO_CHAR(form_6_validity) form_6_validity"
		//	   + " FROM EQ_T_PRIV_EQUIP_LICENSE p,PO_MH_AGENT A,EQ_MH_EQUIP_TYPE E where p.license_id like :license_id" 
		       + " FROM EQ_T_PRIV_EQUIP_LICENSE p,PO_MH_AGENT A,EQ_MH_EQUIP_TYPE E where p.equip_no like :equip_no"  
			   + " and p.license_id NOT IN (SELECT DISTINCT a.license_id from EQ_TH_EQUIP_IN_OUT a WHERE a.out_date IS NULL) AND p.license_valid_to >= to_date(:inDate,'dd-MM-yyyy HH24:mi') AND p.license_valid_from <= to_date(:inDate,'dd-MM-yyyy HH24:mi') and p.AGENT_CD = a.PARTY_CD and p.EQUIP_TYPE_CD = e.EQUIP_TYPE_CD"  
		       + " UNION " 
			//   + " SELECT GATEPASS_LICENSE_ID license_id,VEHICLE_PVT_EQUIP equip_no,decode(period,'A','Y') period,decode(period,'A','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc,"
			   + " SELECT VEHICLE_PVT_EQUIP equip_no,GATEPASS_LICENSE_ID license_id,decode(period,'A','Y',period) period,decode(period,'A','Yearly','H','Half Yearly','M','Monthly','D','Daily') periodDesc,"
		       + " q.agent_cd,a.AGENT_NM agentName,'' equip_type_cd,'' equipDesc,decode(IN_OUT,'I','Y','N') inside_secur_wall,decode(IN_OUT,'I','Yes','O','No') inside_secur_wallDesc,TO_CHAR(VALID_FROM) license_valid_from,"
               + " TO_CHAR(VALID_TO) license_valid_to,'' insurance_valid,'' doc_form_2_validity,'' form_3_validity,'' form_5_validity,'' form_6_validity FROM PO_T_GATEPASS_LICENSE_CR q,PO_MH_AGENT A"
		//	   + " where q.GATEPASS_LICENSE_ID like :license_id and q.GATEPASS_LICENSE_ID NOT IN (SELECT DISTINCT b.license_id from EQ_TH_EQUIP_IN_OUT b WHERE b.out_date IS NULL)" 
		       + " where q.VEHICLE_PVT_EQUIP like :equip_no and q.GATEPASS_LICENSE_ID NOT IN (SELECT DISTINCT b.license_id from EQ_TH_EQUIP_IN_OUT b WHERE b.out_date IS NULL)" 
               + " AND q.VALID_TO >= to_date(:inDate,'dd-MM-yyyy HH24:mi')AND q.valid_from <= to_date(:inDate,'dd-MM-yyyy HH24:mi') AND q.category = 'E' and q.AGENT_CD = a.PARTY_CD";
				
		
		 return ModelUtil.getAutoCompleteLOVNative(em,s,params);	
		
		
	//	return ModelUtil.getAutoCompleteLOV(em,s,params);
	}
   	   
   	

   	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		22-JUNE-2012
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
   	/*	Query query = null;
   		
   		String license_id = "%" + (String)ob[0].toUpperCase() + "%";			
   		String equipIdNo = "%" + (String)ob[1].toUpperCase() + "%";
   		String equipTypeDesc = "%" + (String)ob[2].toUpperCase() + "%";
   		String agentName = "%" + (String)ob[3].toUpperCase() + "%";
   		String in_date_s = "%" + (String)ob[4].toUpperCase() + "%";
   		String out_date_s = "%" + (String)ob[5].toUpperCase() + "%";
   		

   		query = em.createQuery(" SELECT peio " 
   						//	+ " FROM PvtEquipmentInOutEBean peio,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
   							+ " FROM PvtEquipmentInOutEBean peio "
   							+ " LEFT JOIN peio.agentRegistrationEBean a " 
   							+ " LEFT JOIN peio.equipmentDetailsHeaderEBean e "  
   							+ " WHERE UPPER(peio.license_id) LIKE ?1 " 
   							+ " AND UPPER(NVL(peio.equip_id_no,' ')) LIKE ?2 "
   							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?3 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
   							+ " AND TO_CHAR(peio.in_date, 'DD-MM-YYYY') LIKE ?5 "
   						//	+ " AND NVL(TO_CHAR(peio.out_date, 'DD-MM-YYYY'),'') LIKE ?6 "
   							+ " AND (peio.out_date IS NULL OR TO_CHAR(peio.out_date,'DD-MM-YYYY') LIKE ?6) "
   						//	+ " AND peio.agent_cd = a.party_cd "
   						//	+ " AND peio.equip_type_cd = e.equip_type_cd "
   							+ " ORDER BY peio.priv_equip_in_out_id desc ");		
   			query.setParameter(1, license_id);			
   			query.setParameter(2, equipIdNo);
   			query.setParameter(3, equipTypeDesc);
   			query.setParameter(4, agentName);
   			query.setParameter(5, in_date_s);
   			query.setParameter(6, out_date_s);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();*/
   		
   		String queryStr = " SELECT peio "
						+ " FROM PvtEquipmentInOutEBean peio "
						+ " LEFT JOIN peio.agentRegistrationEBean a " 
						+ " LEFT JOIN peio.equipmentDetailsHeaderEBean e "  
						+ " WHERE UPPER(peio.license_id) LIKE ?1 " 
						+ " AND UPPER(NVL(peio.equip_id_no,' ')) LIKE ?2 "
						+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?3 "
						+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
						+ " AND TO_CHAR(peio.in_date, 'DD-MM-YYYY') LIKE ?5 "					
						+ " AND (peio.out_date IS NULL OR TO_CHAR(peio.out_date,'DD-MM-YYYY') LIKE ?6) "	
						+ " AND UPPER(NVL(peio.priv_equip_in_out_id,' ')) LIKE ?7 "
						+ " ORDER BY peio.priv_equip_in_out_id desc ";	
   		
        
   		for(int i=0;i<ob.length-2;i++)ob[i]="%"+ob[i]+"%";
   		
   		Object[] ret = ModelUtil.getEQLRangeQuery(em, queryStr, ob);		
		ArrayList<Object> resultList = (ArrayList<Object>)ret[0];
		resultList.add(ret[1]);

   		return resultList;
   	}
	

   	/*********************************************************************
   	* @author 	:			Rittwika
   	* Method Name:			getRateValue
   	* Date of Creation:		17-OCTOBER-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get Rate Value based on query
   	*
   	********************************************************************/	
	public Double getRateValue(String insideFlg)
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		double rateValue = 0.0;
		String insideSecurityWall = insideFlg;
		
		try{
			PreparedStatement pstmt = null;
			String sql = " select l.RATE_VALUE"+
				 " from EQ_M_LICENSE_RATE l "+
				 " where l.TIME_UOM = 'U/4' " +
				 " and l.INSIDE_SECURITY_WALL = ?1 " +
				 " and l.DUPLICATE_LIC_FLAG = 'N'";			
			
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, insideSecurityWall);
			rst = pstmt.executeQuery();
			
			while(rst != null && rst.next())
			{
				rateValue = rst.getDouble(1);
			}
			rst.close();
			pstmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return rateValue;
	}
	
	/*********************************************************************
   	* @author 	:			Rittwika
   	* Method Name:			getRateCode
   	* Date of Creation:		17-OCTOBER-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get Rate Value based on query
   	*
   	********************************************************************/	
	public String getRateCode(String insideFlg)
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		String rateCode = " ";
		String insideSecurityWall = insideFlg;
		
		try{
			PreparedStatement pstmt = null;
			String sql = " select l.RATE_CD "+
				 " from EQ_M_LICENSE_RATE l "+
				 " where l.TIME_UOM = 'U/4' " +
				 " and l.INSIDE_SECURITY_WALL = ?1 " +
				 " and l.DUPLICATE_LIC_FLAG = 'N'";			
			
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, insideSecurityWall);
			rst = pstmt.executeQuery();
			
			while(rst != null && rst.next())
			{
				rateCode = rst.getString(1);
			}
			rst.close();
			pstmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return rateCode;
	}
	
	/*********************************************************************
   	* @author 	:			Rittwika
   	* Method Name:			getNoOfPeriod
   	* Date of Creation:		19-OCTOBER-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To get Number of Period based on query
   	*
   	********************************************************************/	
	public long getNoOfPeriod(String licenseId)
	{
		Connection con = ModelUtil.getDSConnection();
		ResultSet rst = null;
		long noOfPeriod = 0;
		String licId = licenseId;
		
		try{
			PreparedStatement pstmt = null;
			String sql = "";
			
			if(licId.endsWith("PEL"))
	   		{
				sql = " Select a.NO_OF_PERIOD "+
					 " from EQ_T_PRIV_EQUIP_LIC_ASS a "+
					 " Where a.APPL_ID = (Select a.APPL_ID from EQ_T_PRIV_EQUIP_LIC_ASS a,EQ_T_PRIV_EQUIP_LICENSE b " +
					 " where a.PRIV_EQ_LICE_ASSM_ID = b.PRIV_EQ_LICE_ASSM_ID" +
					 " and b.LICENSE_ID = ?1)" +
					 " order by a.CREATED_ON desc ";
	   		}else{
	   			sql = " SELECT p.NO_OF_PERSON FROM PO_T_GATEPASS_LICENSE_CR p WHERE p.gatepass_license_id = ?1 ";				
	   		}
			pstmt = con.prepareStatement(sql);
			pstmt.setString(1, licId);
			rst = pstmt.executeQuery();
			
			if(rst != null)
			{
				rst.next();
				noOfPeriod = rst.getLong(1);
			}
			rst.close();
			pstmt.close();
			con.close();
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return noOfPeriod;
	}
	
	
	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		22-JUNE-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/	
	@Override
   	public Object filteredShowLicenseExpiry(Object obj) {
   		// TODO Auto-generated method stub
   		
   		String[] ob = (String[])obj;
   		Query query = null;
   		Date sysDate = new Date();
   		
   		String license_id = "%" + (String)ob[0].toUpperCase() + "%";			
   		String equipIdNo = "%" + (String)ob[1].toUpperCase() + "%";
   		String equipTypeDesc = "%" + (String)ob[2].toUpperCase() + "%";
   		String agentName = "%" + (String)ob[3].toUpperCase() + "%";
   		String in_date_s = "%" + (String)ob[4].toUpperCase() + "%";
   		String out_date_s = "%" + (String)ob[5].toUpperCase() + "%";
   		

   		query = em.createQuery(" SELECT peio " 
   						//	+ " FROM PvtEquipmentInOutEBean peio,AgentRegistrationEBean a,EquipmentDetailsHeaderEBean e "
   							+ " FROM PvtEquipmentInOutEBean peio,PvtEquipmentLicenseEBean f,PvtEqLicenseAssessmentEBean g,PvtEqOperationApplicationEBean h "
   							+ " LEFT JOIN peio.agentRegistrationEBean a " 
   							+ " LEFT JOIN peio.equipmentDetailsHeaderEBean e "  
   							+ " WHERE UPPER(peio.license_id) LIKE ?1 " 
   							+ " AND UPPER(NVL(peio.equip_id_no,' ')) LIKE ?2 "
   							+ " AND UPPER(NVL(e.equip_type_desc,' ')) LIKE ?3 "
   							+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?4 "
   							+ " AND TO_CHAR(peio.in_date, 'DD-MM-YYYY') LIKE ?5 "
   						//	+ " AND NVL(TO_CHAR(peio.out_date, 'DD-MM-YYYY'),'') LIKE ?6 "
   							+ " AND (peio.out_date IS NULL OR TO_CHAR(peio.out_date,'DD-MM-YYYY') LIKE ?6) "
   							+ " AND peio.license_id = f.license_id "
   							+ " AND peio.out_date IS NULL "
   							+ " AND f.license_valid_to < ?7 "
   							+ " AND g.appl_id = h.appl_id "
   							+ " AND f.priv_eq_lice_assm_id = g.priv_eq_lice_assm_id "
   							+ " AND (SELECT count(m.priv_eq_lice_assm_id)from PvtEqLicenseAssessmentEBean m,PvtEqOperationApplicationEBean n WHERE m.appl_id = n.appl_id AND n.appl_id = h.appl_id)<2 "
   						//	+ " AND peio.agent_cd = a.party_cd "
   						//	+ " AND peio.equip_type_cd = e.equip_type_cd "
   							+ " ORDER BY peio.priv_equip_in_out_id desc ");		
   			query.setParameter(1, license_id);			
   			query.setParameter(2, equipIdNo);
   			query.setParameter(3, equipTypeDesc);
   			query.setParameter(4, agentName);
   			query.setParameter(5, in_date_s);
   			query.setParameter(6, out_date_s);
   			query.setParameter(7, sysDate);
   		
   		@SuppressWarnings("unchecked")
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

   		return resultList;
   	}
}
