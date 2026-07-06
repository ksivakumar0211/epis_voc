package model.cargoOperation.transaction.manualEntryReqcac;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.PersistenceException;
import javax.persistence.Query;
import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.NotSupportedException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentCommDODEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentDetailEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentEBean;
import model.portOperation.application.cargoChargeAssesment.CargoChargeAssesmentPK;
import model.util.ModelUtil;

/**
 * Session Bean implementation class ManEntryReqcacSBean
 */
@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class ManEntryReqcacSBean implements ManEntryReqcacSBeanRemote,
		ManEntryReqcacSBeanLocal {

	@PersistenceContext
	EntityManager em;
	@Resource
	private UserTransaction userTransaction;

	/**
	 * Default constructor.
	 */
	public ManEntryReqcacSBean() {
		// TODO Auto-generated constructor stub
	}

	/*********************************************************************
	 * 
	 * Method Name: add Date of Creation: 27-APR-2012 Author Name: Prosenjit
	 * Dutta Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/
	@Override
	public Object add(Object obj) {
		try {
			userTransaction.begin();
			ManEntryReqcacEBean manReqcacEBean = (ManEntryReqcacEBean) obj;
			String reqcac_id = ModelUtil.getKeyGenXML("REQCOC", "10", "0");

			manReqcacEBean.setReqcoc_document_number(reqcac_id);
			// exemptionEBean.setActive_flag("Y");
			// Duplicate Checking has been added by Prosenjit on 05.12.2012,as
			// instructed by Subhabrata da.

			manReqcacEBean.setService_category("G");
			manReqcacEBean.setCurrency_code("INR");
			manReqcacEBean.setAgency_type_qualifier("COE");
			manReqcacEBean.setBill_to_party(manReqcacEBean.getAgency_code());
			manReqcacEBean.setTds_deducted("N");
			manReqcacEBean.setPayment_mode("E");
			manReqcacEBean.setRecord_type("N");
			manReqcacEBean.setRecord_number("1");
			manReqcacEBean.setService_type("WH");
			manReqcacEBean.setSub_service_type("1");
			manReqcacEBean.setIs_charitable("N");
			manReqcacEBean.setDestination_nepal_bhutan("N");

			String key = reqcac_id;
			if (key != null) {
				key = key.replace("-", "").replace("/", "");
			} else {
				key = "";
			}
			if (manReqcacEBean.getIgmsbdDocFileName() != null) {
				try {
					ModelUtil.storeUploadedFile(
							manReqcacEBean.getIgmsbdDocFileName(),
							manReqcacEBean.getIgmsbdDoc(), key,
							"proj.server.fileupload.dir", "#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				manReqcacEBean.setIgmsbd(manReqcacEBean.getIgmsbdDocFileName());
			}

			if (manReqcacEBean.getBoeleodDocFileName() != null) {
				try {
					ModelUtil.storeUploadedFile(
							manReqcacEBean.getBoeleodDocFileName(),
							manReqcacEBean.getBoeleodDoc(), key,
							"proj.server.fileupload.dir", "#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				manReqcacEBean.setBoeleod(manReqcacEBean
						.getBoeleodDocFileName());
			}

			if (manReqcacEBean.getInvodDocFileName() != null) {
				try {
					ModelUtil.storeUploadedFile(
							manReqcacEBean.getInvodDocFileName(),
							manReqcacEBean.getInvodDoc(), key,
							"proj.server.fileupload.dir", "#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				manReqcacEBean.setInvod(manReqcacEBean.getInvodDocFileName());
			}

			if (manReqcacEBean.getPldDocFileName() != null) {
				try {
					ModelUtil.storeUploadedFile(
							manReqcacEBean.getPldDocFileName(),
							manReqcacEBean.getPldDoc(), key,
							"proj.server.fileupload.dir", "#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				manReqcacEBean.setPld(manReqcacEBean.getPldDocFileName());
			}

			if (manReqcacEBean.getAodDocFileName() != null) {
				try {
					ModelUtil.storeUploadedFile(
							manReqcacEBean.getAodDocFileName(),
							manReqcacEBean.getAodDoc(), key,
							"proj.server.fileupload.dir", "#");
				} catch (Exception e) {
					e.printStackTrace();
					throw e;
				}
				manReqcacEBean.setAod(manReqcacEBean.getAodDocFileName());
			}

			System.out.println("Before commit db");
			em.persist(manReqcacEBean);
			em.flush();

			String sHdr = oldReqcacTableHdrInsert(manReqcacEBean);
			String sDtl = oldReqcacTableDtlInsert(manReqcacEBean);
			String sCommDod = oldReqcacTableDODInsert(manReqcacEBean);

			System.out.println("After commit code");
			// -- Transaction commit.
			userTransaction.commit();

			if (sHdr.equals("success") && sDtl.equals("success")
					&& sCommDod.equals("success"))
				return new String[] { "success", reqcac_id };
			else
				return new String[] { "err", "" };

		} catch (Exception e) {
			// TODO Auto-generated catch block
			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
	}

	public String oldReqcacTableHdrInsert(Object ob) {

		ManEntryReqcacEBean manReqcacEBean = (ManEntryReqcacEBean) ob;
		CargoChargeAssesmentEBean oldReqcacEBean = new CargoChargeAssesmentEBean();
		try {
			oldReqcacEBean.setReqcoc_document_number(manReqcacEBean
					.getReqcoc_document_number());
			oldReqcacEBean.setReqcoc_amendment_number("0");
			oldReqcacEBean.setRecord_type(manReqcacEBean.getRecord_type());
			oldReqcacEBean.setVcn(manReqcacEBean.getVcn());
			oldReqcacEBean.setIgm_no(manReqcacEBean.getIgm_no());
			oldReqcacEBean.setIgm_date(manReqcacEBean.getIgm_date());
			oldReqcacEBean.setLine_no(manReqcacEBean.getLine_no());
			oldReqcacEBean.setSub_line_no(manReqcacEBean.getSub_line_no());
			oldReqcacEBean.setBl_no(manReqcacEBean.getBl_no());
			oldReqcacEBean.setBl_date(manReqcacEBean.getBl_date());
			oldReqcacEBean.setSb_number(manReqcacEBean.getSb_number());
			oldReqcacEBean.setSb_date(manReqcacEBean.getSb_date());
			oldReqcacEBean
					.setAppl_type_flag(manReqcacEBean.getAppl_type_flag());
			oldReqcacEBean.setService_category(manReqcacEBean
					.getService_category());
			oldReqcacEBean.setAgency_qualifier_code(manReqcacEBean
					.getAgency_type_qualifier());
			oldReqcacEBean.setAgency_code(manReqcacEBean.getAgency_code());
			oldReqcacEBean
					.setBill_party_code(manReqcacEBean.getBill_to_party());
			oldReqcacEBean.setCargo_trade(manReqcacEBean.getCargo_trade());
			oldReqcacEBean.setTds_to_deducted(manReqcacEBean.getTds_deducted());
			oldReqcacEBean.setPayment_mode(manReqcacEBean.getPayment_mode());
			oldReqcacEBean.setStatus_flag("S");
			oldReqcacEBean.setReqcoc_closure("N");
			oldReqcacEBean.setCreated_by(manReqcacEBean.getCreated_by());
			oldReqcacEBean.setCreated_on(manReqcacEBean.getCreated_on());
			oldReqcacEBean.setZone_id(manReqcacEBean.getZone_id());

			// added on 26.04.2013.
			oldReqcacEBean.setShut_out(manReqcacEBean.getShut_out());
			oldReqcacEBean.setOld_ia_ea_no(manReqcacEBean.getOld_ia_ea_no());
			// end of addition on 26.04.2013.

			em.persist(oldReqcacEBean);
			em.flush();

			return "success";
		} catch (Exception e) {

			e.printStackTrace();
			return "err";

		}// end of try-catch block.

	}

	public String oldReqcacTableDtlInsert(Object ob) {

		ManEntryReqcacEBean manReqcacEBean = (ManEntryReqcacEBean) ob;
		CargoChargeAssesmentDetailEBean oldReqcacDtlEBean = new CargoChargeAssesmentDetailEBean();
		try {
			oldReqcacDtlEBean.setReqcoc_document_number(manReqcacEBean
					.getReqcoc_document_number());
			oldReqcacDtlEBean.setReqcoc_amendment_number("0");
			oldReqcacDtlEBean.setReqcoc_cargo_number("1");
			oldReqcacDtlEBean.setRecord_type(manReqcacEBean.getRecord_type());
			// oldReqcacDtlEBean.setCargo_type(manReqcacEBean.getConventional());
			// Field modified on 11.03.2013.
			oldReqcacDtlEBean.setCargo_type(manReqcacEBean.getCargo_type());
			oldReqcacDtlEBean.setQuantity_weight1(manReqcacEBean
					.getQuantity_1());
			oldReqcacDtlEBean.setQuantity_weight2(manReqcacEBean
					.getQuantity_2());
			oldReqcacDtlEBean.setUom2(manReqcacEBean.getUom_2());
			oldReqcacDtlEBean.setCargo_value_cif(manReqcacEBean
					.getCargo_value_cif());
			oldReqcacDtlEBean.setCargo_value_fob(manReqcacEBean
					.getCargo_value_fob());
			oldReqcacDtlEBean.setRecord_number(manReqcacEBean
					.getRecord_number());
			oldReqcacDtlEBean.setService_type(manReqcacEBean.getService_type());
			oldReqcacDtlEBean.setSub_service_type(manReqcacEBean
					.getSub_service_type());
			oldReqcacDtlEBean.setIs_charitable(manReqcacEBean
					.getIs_charitable());
			oldReqcacDtlEBean.setDestination(manReqcacEBean
					.getDestination_nepal_bhutan());
			oldReqcacDtlEBean.setCreated_by(manReqcacEBean.getCreated_by());
			oldReqcacDtlEBean.setCreated_on(manReqcacEBean.getCreated_on());
			oldReqcacDtlEBean.setNo_of_package(manReqcacEBean.getNo_of_pkg());// Added
																				// By
																				// Ayan
			em.persist(oldReqcacDtlEBean);
			em.flush();

			return "success";
		} catch (Exception e) {

			e.printStackTrace();
			return "err";

		}// end of try-catch block.

	}

	public String oldReqcacTableDODInsert(Object ob) {

		ManEntryReqcacEBean manReqcacEBean = (ManEntryReqcacEBean) ob;
		CargoChargeAssesmentCommDODEBean oldReqcacDODEBean = new CargoChargeAssesmentCommDODEBean();
		try {
			oldReqcacDODEBean.setReqcoc_document_number(manReqcacEBean
					.getReqcoc_document_number());
			oldReqcacDODEBean.setReqcoc_amendment_number("0");
			oldReqcacDODEBean.setReqcoc_cargo_number("1");
			oldReqcacDODEBean.setReqcoc_comm_no("1");
			oldReqcacDODEBean.setRecord_type(manReqcacEBean.getRecord_type());
			oldReqcacDODEBean.setComm_code(manReqcacEBean.getComm_code());
			oldReqcacDODEBean.setRecord_number(manReqcacEBean
					.getRecord_number());
			oldReqcacDODEBean.setCreated_by(manReqcacEBean.getCreated_by());
			oldReqcacDODEBean.setCreated_on(manReqcacEBean.getCreated_on());

			em.persist(oldReqcacDODEBean);
			em.flush();

			return "success";
		} catch (Exception e) {

			e.printStackTrace();
			return "err";

		}// end of try-catch block.

	}

	/*
	 * public String oldReqcacTableInsert(Object ob) { // TODO Auto-generated
	 * method stub ManEntryReqcacEBean manReqcacEBean = (ManEntryReqcacEBean)
	 * ob;
	 * 
	 * //String remittance_for_date_s =
	 * ModelUtil.dateYYYYToString(remittance_for_date); Connection conn =
	 * ModelUtil.getDSConnection(); PreparedStatement pstmt = null; Statement
	 * stmt1 = null; ResultSet rs1 = null;
	 * 
	 * String sql="INSERT INTO PO_TH_REQCOC_PCS "+
	 * "(REQCOC_DOCUMENT_NUMBER,REQCOC_AMENDMENT_NUMBER,RECORD_TYPE,VCN,IGM_NO,IGM_DATE,LINE_NO,SUB_LINE_NO, "
	 * + " SB_NUMBER,SB_DATE,APPL_TYPE_FLAG,SERVICE_CATEGORY, "+
	 * " AGENCY_QUALIFIER_CODE,AGENCY_CODE,BILL_PARTY_CODE,CARGO_TRADE,TDS_TO_DEDUCTED,PAYMENT_MODE,CREATED_BY,CREATED_ON) "
	 * + " VALUES('"+manReqcacEBean.getReqcoc_document_number()+"','0',  ";
	 * 
	 * String query=""; try { pstmt = conn.prepareStatement(sql); } catch
	 * (SQLException e1) { e1.printStackTrace(); } try { stmt1 =
	 * conn.createStatement(); rs1 = pstmt.executeQuery(sql);
	 * 
	 * while(rs1!=null && rs1.next()){ query = rs1.getString(1); }
	 * 
	 * rs1.close(); stmt1.close();
	 * 
	 * } catch (SQLException e) { e.printStackTrace(); } try { conn.close(); }
	 * catch (SQLException e) { e.printStackTrace(); }
	 * 
	 * return query; }
	 */

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 27-APR-2012 Author Name: Prosenjit
	 * Dutta Inputs Params: Object Outputs: Object Purpose: To update/edit a
	 * record in DataBase.
	 * 
	 ********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub

		ManEntryReqcacEBean manReqcacEBean = (ManEntryReqcacEBean) obj;

		try {
			userTransaction.begin();
			em.merge(manReqcacEBean);
			em.flush();
			userTransaction.commit();
			return new String[] { "success",
					manReqcacEBean.getReqcoc_document_number() };

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.

	}

	/*********************************************************************
	 * 
	 * Method Name: delete Date of Creation: 30-APR-2012 Author Name: Prosenjit
	 * Dutta Inputs Params: Object Outputs: Object Purpose: To update/edit a
	 * record in DataBase.
	 * 
	 ********************************************************************/
	@Override
	public Object delete(Object obj) {

		// String[] arr = (String[]) obj;
		ManEntryReqcacEBean reqcacEBean = new ManEntryReqcacEBean();
		try {
			userTransaction.begin();

			reqcacEBean = em.find(ManEntryReqcacEBean.class, (String) obj);

			/**
			 * New condition added on 09.03.2013, as instructed by Subhabrata
			 * da.
			 **/
			String q = "select count(*) from " + "PO_T_WHARFAGE_CHARGE_CR "
					+ "where REQCOC_DOCUMENT_NUMBER='"
					+ reqcacEBean.getReqcoc_document_number() + "' ";

			Query query = em.createNativeQuery(q);
			@SuppressWarnings("rawtypes")
			ArrayList result = (ArrayList) query.getResultList();
			if (result.size() > 0) {

				String s = oldReqcacTableHdrDelete(reqcacEBean
						.getReqcoc_document_number());
				if (s.equals("success")) {
					em.remove(reqcacEBean);
					em.flush();
					userTransaction.commit();

					return null;
				} else {
					userTransaction.rollback();
					return new String[] { "ERR", "Cannot Delete Record" };
				}

			} else {

				return new String[] { "ERR", "Cannot Delete Record" };
			}

		} catch (Exception e) {
			e.printStackTrace();

			try {
				userTransaction.rollback();
			} catch (IllegalStateException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SecurityException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			} catch (SystemException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

			return new String[] { "ERR", e.getMessage() };
		}
		// return null;

	}

	public String oldReqcacTableHdrDelete(Object ob) {
		CargoChargeAssesmentEBean oldReqcacEBean = new CargoChargeAssesmentEBean();
		try {
			oldReqcacEBean = em.find(CargoChargeAssesmentEBean.class,
					new CargoChargeAssesmentPK((String) ob, "0"));
			em.remove(oldReqcacEBean);
			em.flush();
			return "success";
		} catch (Exception e) {

			e.printStackTrace();
			return "err";

		}// end of try-catch block.
	}

	/*********************************************************************
	 * 
	 * Method Name: show Date of Creation: 27-APR-2012 Author Name: Prosenjit
	 * Dutta Inputs Params: Object Outputs: Object Purpose: To display records
	 * based on query
	 * 
	 ********************************************************************/
	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub

		/** show() not needed as filteredSearch() has been used. **/
		/*
		 * String[] ob = (String[])obj; //String ob = (String)obj;
		 * 
		 * String user = (String)ob[0];
		 * 
		 * Query query = em
		 * .createQuery(" SELECT c FROM VesselCargoCompletionEBean c " //+
		 * " WHERE c.del_flag =?1 " + " WHERE c.created_by=?2 " +
		 * " ORDER BY c.created_on DESC ");
		 * 
		 * 
		 * // query.setParameter(1, "N"); query.setParameter(2, user);
		 * 
		 * @SuppressWarnings("unchecked") ArrayList<Object> resultList =
		 * (ArrayList<Object>) query.getResultList();
		 * 
		 * return resultList;
		 */
		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: getByPK Date of Creation: 27-APR-2012 Author Name: Prosenjit
	 * Dutta Inputs Params: Object Outputs: Object Purpose: To retrieve a
	 * particular record by primary key for Edit
	 * 
	 ********************************************************************/

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		try {
			userTransaction.begin();

			ManEntryReqcacEBean reqcacEBean = new ManEntryReqcacEBean();
			reqcacEBean = em.find(ManEntryReqcacEBean.class, (String) obj);

			// used lookUpVCN query.
			/*
			 * Query subQuery = em.createQuery(
			 * " SELECT DISTINCT c.calinv_vcn,v.vessel_name,x.vessel_no "+
			 * "FROM CALINVEBean c,VesselProfileEBean v,VesselInfoEndorsementViewEBean x "
			 * +
			 * "WHERE c.calinv_vcn=x.calinv_vcn AND c.calinv_vcn = ?1 AND c.imo_number=v.imo_number "
			 * ); "order by x.vessel_no desc ");
			 */

			// ***For Vessel Name and Vessel No. modified on 14.03.2013.
			Query subQuery1 = em.createQuery(" SELECT DISTINCT v.vessel_name "
					+ "FROM CALINVEBean c,VesselProfileEBean v "
					+ "WHERE c.calinv_vcn = ?1 AND c.imo_number=v.imo_number ");

			subQuery1.setParameter(1, reqcacEBean.getVcn());
			subQuery1.setMaxResults(10);
			@SuppressWarnings("unchecked")
			ArrayList<Object> subQryResultList1 = (ArrayList<Object>) subQuery1
					.getResultList();
			if (subQryResultList1.size() > 0) {
				reqcacEBean.setVessel_name(subQryResultList1.get(0).toString());
			}

			Query subQuery2 = em
					.createQuery(" SELECT DISTINCT x.vessel_no "
							+ "FROM CALINVEBean c,VesselProfileEBean v,VesselInfoEndorsementViewEBean x "
							+ "WHERE c.calinv_vcn=x.calinv_vcn AND c.calinv_vcn = ?1 AND c.imo_number=v.imo_number ");

			subQuery2.setParameter(1, reqcacEBean.getVcn());
			subQuery2.setMaxResults(10);
			@SuppressWarnings("unchecked")
			ArrayList<Object> subQryResultList2 = (ArrayList<Object>) subQuery2
					.getResultList();
			if (subQryResultList2.size() > 0) {
				reqcacEBean.setVessel_number(subQryResultList2.get(0)
						.toString());
			}
			// --------------------------------------------------------------------------------------------------
			String igmsbd = reqcacEBean.getIgmsbd();
			String key = reqcacEBean.getReqcoc_document_number();
			if (key != null) {
				key = key.replace("-", "").replace("/", "");
			} else {
				key = "";
			}
			if (igmsbd != null) {
				try {
					reqcacEBean.setIgmsbdDoc(ModelUtil.getUploadFile(igmsbd,
							key, "proj.server.fileupload.dir", "#"));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// --------------------------------------------------------------------------------------------------
			String boeleod = reqcacEBean.getBoeleod();
			if (boeleod != null) {
				try {
					reqcacEBean.setBoeleodDoc(ModelUtil.getUploadFile(boeleod,
							key, "proj.server.fileupload.dir", "#"));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// --------------------------------------------------------------------------------------------------
			String invod = reqcacEBean.getInvod();
			if (invod != null) {
				try {
					reqcacEBean.setInvodDoc(ModelUtil.getUploadFile(invod, key,
							"proj.server.fileupload.dir", "#"));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// --------------------------------------------------------------------------------------------------
			String pld = reqcacEBean.getPld();
			if (pld != null) {
				try {
					reqcacEBean.setPldDoc(ModelUtil.getUploadFile(pld, key,
							"proj.server.fileupload.dir", "#"));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// --------------------------------------------------------------------------------------------------
			String aod = reqcacEBean.getAod();
			if (aod != null) {
				try {
					reqcacEBean.setAodDoc(ModelUtil.getUploadFile(pld, key,
							"proj.server.fileupload.dir", "#"));
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// ***End of Vessel Name and Vessel No. modified on 14.03.2013.

			/**
			 * below code has been commented as requirement is needed for Vessel
			 * No. and Vessel Name.
			 **/
			// ***To Vessel Name
			/*
			 * Query subQuery = em.createQuery(" SELECT v " +
			 * " FROM VesselProfileEBean v,CALINVEBean c" +
			 * " WHERE v.imo_number = c.imo_number " +
			 * " AND c.calinv_vcn = ?1 "); subQuery.setParameter(1,
			 * reqcacEBean.getVcn());
			 * 
			 * @SuppressWarnings("unchecked") ArrayList<Object> subQryResultList
			 * = (ArrayList<Object>) subQuery.getResultList();
			 * if(subQryResultList.size()>0){
			 * reqcacEBean.setVessel_name(((VesselProfileEBean
			 * )subQryResultList.get(0)).getVessel_name());
			 * //reqcacEBean.setVessel_number
			 * (((VesselInfoEndorsementViewEBean)subQryResultList
			 * .get(0)).getVessel_number()); }
			 */

			// @SuppressWarnings("rawtypes")
			// ArrayList subQryResultList= (ArrayList) subQuery.getResultList();
			// if(subQryResultList.size()>0){
			// reqcacEBean.setVessel_name(subQryResultList.get(0).toString());
			// reqcacEBean.setVessel_number(subQryResultList.get(0).toString());
			// }

			// *** Vessel Name Old.
			/*
			 * Query query1 = em .createQuery("SELECT v.vessel_name "
			 * +"FROM  VesselInfoViewEBean v " +"WHERE v.vessel_no = ?1 ");
			 * 
			 * query1.setParameter(1, vccEBean.getVessel_no());
			 * 
			 * @SuppressWarnings("unchecked") ArrayList<Object> hl=
			 * (ArrayList<Object>) query1.getResultList();
			 * 
			 * if(hl != null && !hl.isEmpty())
			 * vccEBean.setVesselNameDesc(hl.get(0).toString());
			 */

			userTransaction.commit();
			return reqcacEBean;
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalStateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NotSupportedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SystemException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (RollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicMixedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (HeuristicRollbackException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;
	}

	/*********************************************************************
	 * 
	 * Method Name: showForAdd Date of Creation: 27-APR-2012 Author Name:
	 * Prosenjit Dutta. Inputs Params: Object Outputs: Object Purpose: To
	 * display records based on query for Add
	 * 
	 ********************************************************************/
	@Override
	public Object showForAdd(Object obj) {

		Object[] ob1 = (Object[]) obj;
		String user = (String) ob1[0];
		Date userLastLogindate = (Date) ob1[1];
		String zone = (String) ob1[2];

		/** query modified on 04.04.2013,as instructed by Suman da. **/

		/*
		 * Query query = em .createQuery(
		 * " SELECT v.vessel_name,m.igm_no,m.igm_date,m.appl_type_flag,m.reqcoc_document_number"
		 * +
		 * " FROM ManEntryReqcacEBean m,VesselProfileEBean v,VesselInfoEndorsementViewEBean c "
		 * + " WHERE m.vcn = c.calinv_vcn AND c.imo_number = v.imo_number" +
		 * " AND m.created_by=?1 and m.created_on >=?2 "+
		 * " ORDER BY m.created_on DESC ");
		 */
		String sql = "SELECT m.reqcoc_document_number,m.created_on,f.ref_cfs_no,f.ref_assessment_date, "
				+ " c.vessel_no,v.vessel_name,a.agent_nm,w.cargo_desc,m.quantity_2,m.cargo_value_fob,m.cargo_value_cif,m.total_amount "
				+ " FROM VS_TH_VESPRO_VESSEL_DETAILS v, VS_VSINFO_ENDR_VW c, PO_MH_AGENT a, PO_M_WHARFAGE_SOR w , "
				+ " PO_T_REQCOC_CR m "
				+ " LEFT JOIN "
				+ " PO_T_WHARFAGE_CHARGE_CR f "
				+ " ON m.reqcoc_document_number=f.reqcoc_document_number "
				+ " WHERE c.calinv_vcn=m.vcn AND c.imo_number = v.imo_number AND m.agency_code=a.party_cd "
				+ " AND m.comm_code = w.cargo_cd "
				+ " AND w.sor_slab_id IN "
				+ " ( SELECT MIN(h.sor_slab_id) FROM PO_M_WHARFAGE_SOR h GROUP BY h.cargo_cd ) "
				+ " AND m.created_by=?1 and m.created_on >=?2 "
				+ " AND m.zone_id = ?3 " + " ORDER BY m.created_on DESC ";
		Query query = em.createNativeQuery(sql);

		query.setParameter(1, user);
		query.setParameter(2, userLastLogindate);
		query.setParameter(3, zone);

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		ArrayList<Object> newList = new ArrayList<Object>();
		for (int i = 0; i < resultList.size(); i++) {
			Object[] result = (Object[]) resultList.get(i);
			ManEntryReqcacEBean manEBean = new ManEntryReqcacEBean();

			manEBean.setReqcoc_document_number(result[0].toString()); // Pk
																		// field

			manEBean.setCreated_on_s(ModelUtil
					.dateYYYYToString((Date) result[1]));

			if (result[2] != null)
				manEBean.setRef_cfs_no(result[2].toString());

			if (result[3] != null)
				manEBean.setRef_assessment_date_s(ModelUtil
						.dateYYYYToString((Date) result[3]));

			manEBean.setVessel_number(result[4].toString());
			manEBean.setVessel_name(result[5].toString());
			manEBean.setAgentNameDesc(result[6].toString());
			manEBean.setHsCommDesc(result[7].toString());

			if (result[8] != null)
				manEBean.setQuantity_2(result[8].toString());

			if (result[9] != null)
				manEBean.setCargo_fob_cif(result[9].toString());
			else if (result[10] != null)
				manEBean.setCargo_fob_cif(result[10].toString());

			if (result[11] != null)
				manEBean.setTotal_amount(result[11].toString());

			newList.add(manEBean);
		}

		return newList;

	}

	/*********************************************************************
	 * 
	 * Method Name: filteredShow Date of Creation: 21-MAY-2012 Author Name: Data
	 * Core India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose: To
	 * display records based on query
	 * 
	 ********************************************************************/

	@Override
	public Object filteredShow(Object ob) {
		// TODO Auto-generated method stub

		/*
		 * String[] ob = (String[])obj;
		 * 
		 * String vessel = (String)ob[0]; String igm = (String)ob[1]; String
		 * igmDt = (String)ob[2]; String impExp = (String)ob[3]; String agent =
		 * (String)ob[4];
		 * 
		 * vessel = "%" + (String)ob[0].toUpperCase() + "%"; igm = "%" +
		 * (String)ob[1].toUpperCase() + "%"; igmDt = "%" +
		 * (String)ob[2].toUpperCase() + "%"; impExp = "%" +
		 * (String)ob[3].toUpperCase() + "%"; agent = "%" +
		 * (String)ob[4].toUpperCase() + "%";
		 */
		/** above condition not required. **/

		// Commenting old code for pagination
		// Object[] ob2=(Object[]) ob;
		// Object[] obj=(Object[]) ob2[0];

		Object[] obj = (Object[]) ob;

		Query query = null;

		/** query modified on 30.03.2013,as instructed by Suman da. **/
		/*
		 * query = em.createQuery(
		 * " SELECT m.reqcoc_document_number,m.created_on,c.vessel_no,v.vessel_name,a.agent_nm,w.cargo_desc,m.quantity_2,m.cargo_value_fob,m.cargo_value_cif,m.total_amount "
		 * + //,m.assessed_amount
		 * " FROM ManEntryReqcacEBean m,VesselProfileEBean v,VesselInfoEndorsementViewEBean c, AgentRegistrationEBean a, WharfageRateMasterEBean w "
		 * +
		 * " WHERE c.calinv_vcn=m.vcn AND c.imo_number = v.imo_number AND m.agency_code=a.party_cd "
		 * + " AND m.comm_code = w.cargo_cd AND w.sor_slab_id IN "+
		 * " ( SELECT MIN(h.sor_slab_id) FROM WharfageRateMasterEBean h GROUP BY h.cargo_cd ) "
		 * + " AND UPPER(NVL(m.reqcoc_document_number,' ')) LIKE ?1 " +
		 * " AND UPPER(NVL(TO_CHAR(m.created_on,'DD-MM-YYYY HH24:MI'),' ')) LIKE ?2 "
		 * + " AND UPPER(NVL(c.vessel_no,' ')) LIKE ?3 "+
		 * " AND UPPER(NVL(v.vessel_name,' ')) LIKE ?4 "+
		 * " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?5 "+
		 * " AND UPPER(NVL(w.cargo_desc,' ')) LIKE ?6 "+
		 * " AND UPPER(NVL(m.quantity_2,'-99999')) LIKE ?7 "+
		 * " AND UPPER(NVL(m.cargo_value_fob,'-99999')) LIKE ?8 "+
		 * " AND UPPER(NVL(m.cargo_value_cif,'-99999')) LIKE ?8 " +
		 * " AND NVL(m.total_amount,'-99999') LIKE ?9 " +
		 * //" AND UPPER(NVL(TO_CHAR(m.igm_date,'DD-MM-YYYY'),' ')) LIKE ?3 "+
		 * //
		 * " AND UPPER(NVL(DECODE(m.appl_type_flag,'I','Import','E','Export'),' ')) LIKE ?4 "
		 * + ////" AND UPPER(NVL(m.assessed_amount,'-99999')) LIKE ?9 "+
		 * " ORDER BY m.created_on DESC ");
		 */

		// Eql has been converted to Sql on 04.04.2013 as Cfs No,Cfs Date needed
		// to be shown,as instructed by Suman da.
		String sql = "SELECT m.reqcoc_document_number,m.created_on,f.ref_cfs_no,f.ref_assessment_date, "
				+ " c.vessel_no,v.vessel_name,a.agent_nm,w.cargo_desc,m.quantity_2,m.cargo_value_fob,m.cargo_value_cif,m.total_amount "
				+ " FROM VS_TH_VESPRO_VESSEL_DETAILS v, VS_VSINFO_ENDR_VW c, PO_MH_AGENT a, PO_M_WHARFAGE_SOR w , "
				+ " PO_T_REQCOC_CR m "
				+ " LEFT JOIN "
				+ " PO_T_WHARFAGE_CHARGE_CR f "
				+ " ON m.reqcoc_document_number=f.reqcoc_document_number "
				+ " WHERE c.calinv_vcn=m.vcn AND c.imo_number = v.imo_number AND m.agency_code=a.party_cd "
				+ " AND m.comm_code = w.cargo_cd "
				+ " AND w.sor_slab_id IN "
				+ " ( SELECT MIN(h.sor_slab_id) FROM PO_M_WHARFAGE_SOR h GROUP BY h.cargo_cd ) "
				+ " AND UPPER(NVL(m.reqcoc_document_number,' ')) LIKE ?1 "
				+ " AND UPPER(NVL(TO_CHAR(m.created_on,'dd-MM-yyyy HH24:mi'),' ')) LIKE ?2 "
				+ " AND UPPER(NVL(f.ref_cfs_no,' ')) LIKE ?3 "
				+ " AND UPPER(NVL(TO_CHAR(f.ref_assessment_date,'DD-MM-YYYY'),' ')) LIKE ?4 "
				+ " AND UPPER(NVL(c.vessel_no,' ')) LIKE ?5 "
				+ " AND UPPER(NVL(v.vessel_name,' ')) LIKE ?6 "
				+ " AND UPPER(NVL(a.agent_nm,' ')) LIKE ?7 "
				+ " AND UPPER(NVL(w.cargo_desc,' ')) LIKE ?8 "
				+ " AND UPPER(NVL(m.quantity_2,'-99999')) LIKE ?9 "
				+ " AND UPPER(NVL(m.cargo_value_fob,'-99999')) LIKE ?10 "
				+ " AND UPPER(NVL(m.cargo_value_cif,'-99999')) LIKE ?10 "
				+ " AND NVL(m.total_amount,'-99999') LIKE ?11 "
				+ " AND m.zone_id = ?12 " + // zone filteration added on
											// 06.05.2013.
				" ORDER BY m.created_on DESC ";
		query = em.createNativeQuery(sql);

		query.setParameter(1, obj[0]);
		query.setParameter(2, obj[1]);
		query.setParameter(3, obj[2]);
		query.setParameter(4, obj[3]);
		query.setParameter(5, obj[4]);
		query.setParameter(6, obj[5]);
		query.setParameter(7, obj[6]);
		query.setParameter(8, obj[7]);
		query.setParameter(9, obj[8]);
		query.setParameter(10, obj[9]);
		query.setParameter(11, obj[10]);
		query.setParameter(12, obj[11]);
		// query.setParameter(12, ob2[1]); //zone filteration added on
		// 06.05.2013.Now Commenting for pagination

		Object[] ret = ModelUtil.getNativeRangeQuery(em, sql, obj);
		ArrayList<Object> resultList = (ArrayList<Object>) ret[0];

		// Commenting for pagination
		// @SuppressWarnings("unchecked")
		// ArrayList<Object> resultList = (ArrayList<Object>)
		// query.getResultList();

		ArrayList<Object> newList = new ArrayList<Object>();
		for (int i = 0; i < resultList.size(); i++) {
			Object[] result = (Object[]) resultList.get(i);
			ManEntryReqcacEBean manEBean = new ManEntryReqcacEBean();

			manEBean.setReqcoc_document_number(result[0].toString()); // Pk
																		// field
			// manEBean.setCreated_on((Date)result[1]);
			manEBean.setCreated_on_s(ModelUtil
					.dateYYYYToString((Date) result[1]));

			if (result[2] != null)
				manEBean.setRef_cfs_no(result[2].toString());

			if (result[3] != null)
				manEBean.setRef_assessment_date_s(ModelUtil
						.dateYYYYToString((Date) result[3]));

			manEBean.setVessel_number(result[4].toString());
			manEBean.setVessel_name(result[5].toString());
			manEBean.setAgentNameDesc(result[6].toString());
			manEBean.setHsCommDesc(result[7].toString());

			if (result[8] != null)
				manEBean.setQuantity_2(result[8].toString());

			if (result[9] != null)
				manEBean.setCargo_fob_cif(result[9].toString());
			else if (result[10] != null)
				manEBean.setCargo_fob_cif(result[10].toString());

			if (result[11] != null)
				manEBean.setTotal_amount(result[11].toString());

			// if(result[8]!=null)
			// manEBean.setAssessed_amount(result[8].toString());

			/*
			 * if(result[1]!=null) manEBean.setIgm_no(result[1].toString());
			 * if(result[2]!=null)
			 * manEBean.setIgm_date_s(ModelUtil.dateYYYYToString
			 * ((Date)result[2]));
			 */

			/*
			 * manEBean.setAppl_type_flag(result[3].toString());
			 * 
			 * manEBean.setAgentNameDesc(result[4].toString());
			 * 
			 * 
			 * if(manEBean.getAppl_type_flag().equalsIgnoreCase("I"))
			 * manEBean.setApplTypeFlagDesc("Import"); else
			 * if(manEBean.getAppl_type_flag().equalsIgnoreCase("E"))
			 * manEBean.setApplTypeFlagDesc("Export"); else
			 * if(manEBean.getAppl_type_flag().equalsIgnoreCase("T"))
			 * manEBean.setApplTypeFlagDesc("Transhipment");
			 */

			newList.add(manEBean);
		}

		newList.add(ret[1]);
		return newList;

	}

	@Override
	public Object lookUpAgentCd(Object obj) {

		Query query = em.createQuery("SELECT a FROM AgentRegistrationEBean a ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();
		return holder;
	}

	@Override
	public Object lookUpRateCd(Object obj) {

		Query query = em.createQuery("SELECT a FROM GatepassRateViewEBean a ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();
		return holder;
	}

	// Query has been modified on 11.03.2013 as instructed by Suman da.
	@Override
	public Object lookUpVCN(Object ob) {
		// Old query [Vessel No added]
		// Query query =
		// em.createQuery("SELECT DISTINCT c.calinv_vcn,v.vessel_name FROM CALINVEBean c,VesselProfileEBean v WHERE c.calinf_closure!='Y' AND c.imo_number = v.imo_number");

		/*
		 * Query query = em.createQuery(
		 * " SELECT DISTINCT c.calinv_vcn, v.vessel_name, x.vessel_no "+
		 * "FROM CALINVEBean c, VesselProfileEBean v, VesselInfoEndorsementViewEBean x "
		 * +
		 * "WHERE c.calinv_vcn=x.calinv_vcn AND c.calinf_closure!='Y' AND c.imo_number=v.imo_number "
		 * +
		 * "AND decode(substr(x.vessel_no,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select zone_id from GN_ACTIVE_SESSION),decode(substr(x.vessel_no,1,2),'ZB','ZONE/2','ZONE/1')) "
		 * + "order by x.vessel_no desc ");
		 */

		/** query modified on 30.04.2013 as instructed by Subhabrata da. **/

		Object[] param = (Object[]) ob;

		Query query = em
				.createNativeQuery(" SELECT DISTINCT c.calinv_vcn, v.vessel_name, x.vessel_no "
						+ "FROM PO_T_CALINV_PCS c, VS_TH_VESPRO_VESSEL_DETAILS  v,  VS_VSINFO_ENDR_VW  x "
						+ "WHERE c.calinv_vcn=x.calinv_vcn "
						+ "AND c.calinf_closure!='Y' "
						+
						// "and decode(substr(x.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')=nvl((select ZONE_ID from GN_ACTIVE_SESSION),decode(substr(x.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1')) "+
						" And NVL(DECODE(SUBSTR(x.vessel_no,1,2),'ZB','ZONE/2','ZONE/1'),'ZONE/1') LIKE ?1 "
						+ "AND c.imo_number=v.imo_number "
						+ "order by x.vessel_no desc ");
		query.setParameter(1, param[1].toString());

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		ArrayList<ManEntryReqcacEBean> newList = new ArrayList<ManEntryReqcacEBean>();

		for (int i = 0; i < resultList.size(); i++) {
			ManEntryReqcacEBean manualEntry = new ManEntryReqcacEBean();
			manualEntry = (ManEntryReqcacEBean) ModelUtil
					.getObjectFromObjecArrayOfString(
							(Object[]) resultList.get(i), new String[] { "vcn",
									"vessel_name", "vessel_number" },
							ManEntryReqcacEBean.class.getName());
			newList.add(manualEntry);
		}
		return newList;
	}

	@Override
	public Object lookUpAgencyTypeQualifier(Object ob) {
		Query query = em
				.createQuery("SELECT p FROM PartyFunctionCodeEBean p WHERE p.del_flag!='Y'");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

	@Override
	public Object lookUpAgency(Object ob) {
		Query query = em
				.createQuery("SELECT a FROM AgentValidViewEBean a WHERE a.del_flag!='Y' and a.agent_category IN('CH','OT') ORDER BY a.agent_nm ASC"); // added
																																						// by
																																						// Sumoy

		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

	@Override
	public Object lookUpBillPartyCode(Object ob) {
		Query query = em
				.createQuery("SELECT a FROM AgentRegistrationEBean a WHERE a.del_flag!='Y' ORDER BY a.cmb_srl_no DESC");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

	/*
	 * CargoType query has been commented on 09.03.2013,as instructed by Suman
	 * da.[used as Drop-down.]
	 */
	/* Query has been modified on 08.03.0213,as instructed by Subhabrata da. */
	/*
	 * @Override public Object lookUpCargoType(Object ob) { //Query query =
	 * em.createQuery(
	 * "SELECT c FROM POScargoTypeEBean c WHERE c.del_flag!='Y' ORDER BY c.cmb_srl_no DESC"
	 * );
	 * 
	 * Query query = em.createQuery("SELECT w " +
	 * "FROM WharfageRateMasterEBean w " + "WHERE w.sor_slab_id IN " + "(" +
	 * "SELECT MIN(h.sor_slab_id) " + "FROM WharfageRateMasterEBean h " +
	 * "GROUP BY h.cargo_cd " + ") " + "ORDER BY w.cargo_desc");
	 * 
	 * @SuppressWarnings("unchecked") ArrayList<Object> resultList=
	 * (ArrayList<Object>) query.getResultList(); return resultList; }
	 */

	/**
	 * UOM query has been commented on 08.03.2013,as instructed by Subhabrata
	 * da.
	 **/
	/*
	 * @Override public Object lookUpUOM2(Object ob) { Query query =
	 * em.createQuery
	 * ("SELECT u FROM UOMEBean u WHERE u.del_flag!='Y' ORDER BY u.uom_desc DESC"
	 * ); ArrayList<Object> resultList= (ArrayList<Object>)
	 * query.getResultList(); return resultList; }
	 */
	/*
	 * @SuppressWarnings("unchecked")
	 * 
	 * @Override public Object lookUpCommodityCode(Object ob) { Query query =
	 * em.createQuery("SELECT u FROM CargoEBean u WHERE u.del_flag!='Y'");
	 * ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
	 * return resultList; }
	 */

	@SuppressWarnings("unchecked")
	@Override
	public Object lookUpCommodityCode(Object ob) {
		// Query query =
		// em.createQuery("SELECT u FROM CargoEBean u WHERE u.del_flag!='Y'");
		Query query = em.createQuery("SELECT w "
				+ "FROM WharfageRateMasterEBean w " + "WHERE w.sor_slab_id IN "
				+ "(" + "SELECT MIN(h.sor_slab_id) "
				+ "FROM WharfageRateMasterEBean h " + "GROUP BY h.cargo_cd "
				+ ") " + "ORDER BY w.cargo_desc");
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();
		return resultList;
	}

	/** New LOV added on 14.03.2013, as instructed by Suman da. **/
	@Override
	public Object lookUpConsignee(Object ob) {

		Query query = em
				.createQuery("SELECT p FROM ConsigneeExporterMasterEBean p ORDER BY p.consign_name");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookUpPort(Object ob) {
		Query query = em
				.createQuery("SELECT p FROM PortEBean p ORDER BY p.port_nm");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	/* new Lookup method added on 26.04.2013. * */
	@Override
	public Object lookUpExportAppl(Object ob) {
		Query query = em.createQuery("SELECT ex FROM ExportApplViewEBean ex ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object calculateAmount(Object obj) {
		try {

			ManEntryReqcacEBean manEntry = (ManEntryReqcacEBean) obj;
			String currentDate = ModelUtil.dateYYYYToString(new Date());
			// if(manEntry.getCargo_cont_type().equals("CON"))
			// {
			// manEntry.setTrade_type(manEntry.getTrade_type_conv());
			// manEntry.setQuantity_in_tons(manEntry.getQuantity_1());
			//
			// if(manEntry.getFob().length() > 0)
			// manEntry.setFob_cif(wharfage.getFob());
			// else if(manEntry.getCif().length() > 0)
			// manEntry.setFob_cif(wharfage.getCif());
			// else
			// manEntry.setFob_cif("0");
			//
			// manEntry.setNo_of_e20ft("0");
			// manEntry.setNo_of_l20ft("0");
			// manEntry.setNo_of_e40ft("0");
			// manEntry.setNo_of_l40ft("0");
			//
			// if(manEntry.getQuantity_in_tons().equals(""))
			// manEntry.setQuantity_in_tons("0");
			//
			// }
			// else
			// {
			// manEntry.setTrade_type(manEntry.getTrade_type_cont());
			// int noOfContainer=Integer.parseInt(manEntry.getNo_of_e20ft())+
			// Integer.parseInt(manEntry.getNo_of_e40ft())+
			// Integer.parseInt(manEntry.getNo_of_l20ft())+
			// Integer.parseInt(manEntry.getNo_of_l40ft());
			//
			// manEntry.setQuantity_in_tons(Integer.toString(noOfContainer));
			// manEntry.setFob_cif("0");
			//
			// }

			String s = "0.0";
			if (!manEntry.getCargo_value_cif().isEmpty())
				s = manEntry.getCargo_value_cif();
			else if (!manEntry.getCargo_value_fob().isEmpty())
				s = manEntry.getCargo_value_fob();

			String quan = "0.0";
			if (!manEntry.getQuantity_2().isEmpty())
				quan = manEntry.getQuantity_2();// changed by Ayan

			String sql = "SELECT PO_PROCESS_PKG.PO_GET_WHARFAGE_CHARGE(?1,?2,?3,?4,?5,?6,?7,?8,?9,?10,?11,?12,?13,?14) FROM DUAL";
			Query query = em.createNativeQuery(sql);
			query.setParameter(1, manEntry.getComm_code());
			query.setParameter(2, manEntry.getUom_2());
			query.setParameter(3, manEntry.getCargo_trade());
			query.setParameter(4, manEntry.getZone_id());
			query.setParameter(5, Double.parseDouble(quan));
			query.setParameter(6, Double.parseDouble(s));
			query.setParameter(7, currentDate);
			query.setParameter(8, "CON");
			query.setParameter(9, Integer.parseInt("0"));
			query.setParameter(10, Integer.parseInt("0"));
			query.setParameter(11, Integer.parseInt("0"));
			query.setParameter(12, Integer.parseInt("0"));
			query.setParameter(13, manEntry.getShip_store_flg());
			query.setParameter(14, manEntry.getHazardous_flag());

			System.out
					.println("1----------------->>" + manEntry.getComm_code());
			System.out.println("2----------------->>" + manEntry.getUom_2());
			System.out.println("3----------------->>"
					+ manEntry.getCargo_trade());
			System.out
					.println("4----------------->>" + manEntry.getComm_code());
			System.out.println("5----------------->>" + manEntry.getZone_id());
			System.out.println("6----------------->>"
					+ Double.parseDouble(quan));
			System.out.println("7----------------->>" + Double.parseDouble(s));
			System.out.println("8----------------->>" + currentDate);
			System.out.println("9----------------->>" + "CON");
			System.out.println("10----------------->>" + Integer.parseInt("0"));
			System.out.println("11----------------->>" + Integer.parseInt("0"));
			System.out.println("12----------------->>" + Integer.parseInt("0"));
			System.out.println("13----------------->>"
					+ manEntry.getShip_store_flg());
			System.out.println("14----------------->>"
					+ manEntry.getHazardous_flag());

			@SuppressWarnings("rawtypes")
			ArrayList result = (ArrayList) query.getResultList();
			String output = "";
			System.out.println("Array Output----------->>>" + result);

			if (!result.isEmpty())
				output = result.get(0).toString();

			return output;
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();

			return null;
		}
	}

	// public Object checkFromDt(Object obj){
	//
	// IgmEgmClosureEBean vccEBean = (IgmEgmClosureEBean) obj;
	//
	// Query query = em
	// .createQuery(" SELECT e FROM IgmEgmClosureEBean e WHERE e.vessel_no = ?1 ");
	//
	// query.setParameter(1, vccEBean.getVessel_no());
	//
	// @SuppressWarnings("unchecked")
	// ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	//
	// if(resultList.size() > 0)
	// return "duplicate";
	// else
	// return null;
	// }

	@Override
	public Object getConvertedQuantity(Object ob) {
		Object[] obj = (Object[]) ob;
		String s = "SELECT PO_PROCESS_PKG.FUNC_GET_UNIT_CONV_FACTOR('U/1',?1,?2)FROM DUAL";
		Query query = em.createNativeQuery(s);
		query.setParameter(1, obj[0].toString());
		query.setParameter(2, obj[2].toString());

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		double converter = Double.parseDouble(holder.get(0).toString());
		double quantity = Double.parseDouble(obj[1].toString());

		double quantityInMt = quantity * converter;
		DecimalFormat df = new DecimalFormat("##############.###");

		System.out.println("Converter " + converter);
		System.out.println("quantityInMt " + quantityInMt);
		// sfdsdfs####hfghfghf
		return df.format(quantityInMt).toString() + "####"
				+ df.format(converter).toString();

	}

	@Override
	public Object calculateRate(Object ob) {
		ManEntryReqcacEBean manEntry = (ManEntryReqcacEBean) ob;
		Date current_date = new Date();

		String s = "SELECT PO_PROCESS_PKG.PO_GET_WHARFAGE_RATE (?1,?2,?3,?4,?5) RATE FROM DUAL";

		Query query = em.createNativeQuery(s);
		query.setParameter(1, manEntry.getComm_code());
		query.setParameter(2, manEntry.getCargo_trade());
		query.setParameter(3, manEntry.getZone_id());
		query.setParameter(4, current_date);
		query.setParameter(5, manEntry.getHazardous_flag());

		@SuppressWarnings("unchecked")
		ArrayList<Object> rate_val = (ArrayList<Object>) query.getResultList();

		double rate = Double.parseDouble(rate_val.get(0).toString());

		// DecimalFormat df = new DecimalFormat("##############.###");

		// return df.format(rate);
		return (rate);
	}

	@Override
	@SuppressWarnings("unchecked")
	public String lookupPortNm(String[] param) {
		String sql =
		// "SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
		// SELECT p FROM PortEBean p ORDER BY p.port_nm

		/*
		 * " SELECT T.PORT_CD, T.PORT_NM, T.COUNTRY_CD FROM VS_M_PORT T ORDER BY T.PORT_NM "
		 * ;
		 */// commented on 06.04.2013,as said by Suman da
		/*
		 * " SELECT T.PORT_NM, C.COUNTRY_NAME, T.PORT_CD, T.COUNTRY_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM "
		 * ;
		 */
		" SELECT T.PORT_NM,T.MAN_PORT_CD,C.COUNTRY_NAME,T.PORT_CD,T.COUNTRY_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM ";

		Query q = em.createNativeQuery(sql);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer();
		for (Object[] oba : list) {
			for (Object ob : oba) {
				sb.append(",,");
				if (ob != null)
					sb.append(ob);
			}
		}
		// String ret =
		// "Port Name:200,,Port Code:80,,Country Name:200,,PCD:0,,PCSCD:0####"+sb.substring(2);
		/*
		 * String ret =
		 * "Port Code:100,,Origin/Destination:200,,CONCD:0####"+sb.substring(2);
		 */// commented on 06.04.2013.
		/*
		 * String ret =
		 * "Origin/Destination:200,,Port & Country:200,,PCD:0,,CONCD:0####"
		 * +sb.substring(2);
		 */
		String ret = "Port:200,,Port Code:100,,Country:200,,Pcd:0,,CONCD:0####"
				+ sb.substring(2);
		return ret;
	}

	@Override
	public String lookUpAutoVCN(String[] params) {

		String s = " SELECT DISTINCT x.vessel_no, v.vessel_name,c.calinv_vcn  "
				+ " FROM CALINVEBean c, VesselProfileEBean  v,  VesselInfoEndorsementViewEBean  x "
				+ " WHERE c.calinv_vcn=x.calinv_vcn "
				+ " AND c.calinf_closure!='Y' "
				+ " AND DECODE(SUBSTR(x.vessel_no,1,2),'ZB','ZONE/2','ZONE/1')=:zoneId "
				+ // nvl((select ZONE_ID from
					// GN_ACTIVE_SESSION),decode(substr(x.VESSEL_NO,1,2),'ZB','ZONE/2','ZONE/1'))
					// "+
				" AND c.imo_number=v.imo_number "
				+ " AND UPPER(x.vessel_no) LIKE UPPER(:vesselNo) "
				+ " ORDER BY x.vessel_no DESC ";
		return ModelUtil.getAutoCompleteLOV(em, s, params);
	}

	// Added By Ayan @ 20-05-2013
	@Override
	public String lookUpAutoAgency(String[] params) {

		String[] paramList = new String[] { params[0], params[1] };
		String s = "";
		if (params[2].equals("N")) {
			s = " SELECT agent_nm,party_cd,agent_category,message_field AS msg,active_flag "
					+ " FROM AgentValidViewEBean a "
					+ " WHERE a.del_flag!='Y' "
					+ " and a.agent_category IN('CH','OT') "
					+ " AND UPPER(a.agent_nm) LIKE UPPER(:agent) "
					+ " ORDER BY a.agent_nm ASC";
		} else {
			s = " SELECT agent_nm,party_cd,agent_category,' ' AS msg,active_flag "
					+ " FROM AgentValidViewEBean a "
					+ " WHERE a.del_flag!='Y' "
					+ " and a.agent_category IN('CH','OT') "
					+ " AND UPPER(a.agent_nm) LIKE UPPER(:agent) "
					+ " ORDER BY a.agent_nm ASC";
		}
		/*
		 * " FROM AgentValidViewEBean a " + " WHERE a.del_flag!='Y' " +
		 * " AND a.agent_category IN ('CH','OT') " + " AND a.account_lock='U' "
		 * + " AND UPPER(a.agent_nm) LIKE UPPER(:agent) " +
		 * " ORDER BY a.agent_nm ASC";
		 */

		return ModelUtil.getAutoCompleteLOV(em, s, paramList);
	}

	// Query query =
	// em.createQuery("SELECT a FROM AgentValidViewEBean a WHERE a.del_flag!='Y' and a.agent_category IN('CH','OT') ORDER BY a.agent_nm ASC");

	@Override
	public String lookUpAutoConsignee(String[] params) {

		String s = " SELECT consign_name,consignee_code "
				+ " FROM ConsigneeExporterMasterEBean p "
				+ " WHERE UPPER(p.consign_name) LIKE UPPER(:consignee) "
				+ " ORDER BY p.consign_name";

		return ModelUtil.getAutoCompleteLOV(em, s, params);
	}

	@Override
	public String lookupAutoPortNm(String[] params) {

		String s = " SELECT t.port_nm,t.man_port_cd,c.country_name,t.port_cd,t.country_cd "
				+ " FROM PortEBean t, CountryEBean c "
				+ " WHERE t.country_cd=c.country_cd "
				+ " AND UPPER(t.port_nm) LIKE UPPER(:port) "
				+ " ORDER BY t.port_nm";

		return ModelUtil.getAutoCompleteLOV(em, s, params);
	}

	@Override
	public String lookUpAutoCommodityCode(String[] params) {
		String s = " SELECT cargo.cargo_cd_desc,uom.uom_desc,w.cargo_cd,w.uom_cd "
				+ " FROM WharfageRateMasterEBean w "
				+ " LEFT JOIN w.cargoBean cargo "
				+ " LEFT JOIN w.uomBean uom "
				+ " WHERE w.sor_slab_id IN "
				+ " ("
				+ " SELECT MIN(h.sor_slab_id) "
				+ " FROM WharfageRateMasterEBean h "
				+ " GROUP BY h.cargo_cd "
				+ " ) "
				+ " AND UPPER(cargo.cargo_cd_desc) LIKE UPPER(:commodity) "
				+ " ORDER BY w.cargo_desc";

		return ModelUtil.getAutoCompleteLOV(em, s, params);
	}

	@Override
	public String lookUpAutoExportAppl(String[] params) {

		String s = " SELECT ia_ea_no,vessel_name,cargo_desc "
				+ " FROM ExportApplViewEBean ex "
				+ " WHERE UPPER(ia_ea_no) LIKE UPPER(:exportNo)";

		return ModelUtil.getAutoCompleteLOV(em, s, params);
	}

	@Override
	public Object validateIgm(Object ob) {

		Object[] obj = (Object[]) ob;
		String qty = "0";
		String noOfPkg = "0";
		/* Commented by Soumita on 23-10-2018 */
		/*
		 * String q=
		 * " SELECT NVL(NVL(GROSS_WEIGHT,0)*PO_PROCESS_PKG.FUNC_GET_UNIT_CONV_FACTOR('U/1',NVL(UNIT_OF_WEIGHT,'U/1')),0) QUANTITY,"
		 * + " d.number_of_packages " + " FROM PO_TD_CHPOI03_IGM_CARGO_PCS d " +
		 * " WHERE d.igm_no=?1 " + " AND d.igm_date=TO_DATE(?2,'dd-MM-yyyy') " +
		 * " AND d.line_no=?3 " + " AND d.sub_line_no=?4 ";
		 */
		/* Commenting Ends : Soumita */

		/* Added by Soumita on 23-10-2018 */
		String q = " SELECT NVL(NVL(GROSS_WEIGHT,0)*PO_PROCESS_PKG.FUNC_GET_UNIT_CONV_FACTOR('U/1',NVL(UNIT_OF_WEIGHT,'U/1')),0) QUANTITY,"
				+ " nvl(d.number_of_packages,0) number_of_packages "
				+ " FROM PO_TD_CHPOI03_IGM_CARGO_PCS d "
				+ " WHERE d.igm_no=?1 "
				+ " AND d.igm_date=TO_DATE(?2,'dd-MM-yyyy') "
				+ " AND d.line_no=?3 " + " AND d.sub_line_no=?4 ";
		/* Adding Ends : Soumita */
		System.out.println("validateIgm-Query" + q);
		System.out.println("validateIgm-Data" + obj[1].toString());
		System.out.println("validateIgm-Data" + obj[2].toString());
		System.out.println("validateIgm-Data" + obj[3].toString());
		System.out.println("validateIgm-Data" + obj[4].toString());

		Query query = em.createNativeQuery(q);
		query.setParameter("1", obj[1].toString());
		query.setParameter("2", obj[2].toString());
		query.setParameter("3", obj[3].toString());
		query.setParameter("4", obj[4].toString());

		@SuppressWarnings("unchecked")
		ArrayList<Object> qList = (ArrayList<Object>) query.getResultList();

		if (qList != null && qList.size() > 0) {
			Object[] obk = (Object[]) qList.get(0);
			qty = obk[0].toString();
			noOfPkg = obk[1].toString();
		}

		double igmQuantity = 0;
		try {
			igmQuantity = Double.parseDouble(qty);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int igmPkg = 0;
		try {
			igmPkg = Integer.parseInt(noOfPkg);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return new Object[] { igmQuantity, igmPkg };
	}

	@Override
	public Object validateShippingBill(Object ob) {

		Object[] obj = (Object[]) ob;
		String qty = "0";
		String noOfPkg = "0";
		String fob = "0";

		String q = " SELECT NVL(NVL(GROSS_QUANTITY,0)*PO_PROCESS_PKG.FUNC_GET_UNIT_CONV_FACTOR('U/1',NVL(UNIT_OF_QUANTITY,'U/1')),0) QUANTITY,"
				+ " TOTAL_FOB_VALUE,NVL(TOTAL_NO_OF_PKGS,0) PKGS "
				+ " FROM PO_TH_CHPOE05_SB_PCS " + " WHERE SB_NO=?1";

		Query query = em.createNativeQuery(q);
		query.setParameter(1, obj[0].toString());

		System.out.println("validateShippingBill-Query" + q);
		System.out.println("validateShippingBill-Data" + obj[0].toString());

		@SuppressWarnings("unchecked")
		ArrayList<Object> qList = (ArrayList<Object>) query.getResultList();

		if (qList != null && qList.size() > 0) {
			Object[] obk = (Object[]) qList.get(0);
			qty = obk[0].toString();
			fob = obk[1].toString();
			noOfPkg = obk[2].toString();
		}

		double quantity = 0;
		try {
			quantity = Double.parseDouble(qty);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		double sbfob = 0;
		try {
			sbfob = Double.parseDouble(fob);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		int sbpkg = 0;
		try {
			sbpkg = Integer.parseInt(noOfPkg);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return new Object[] { quantity, sbfob, sbpkg };
	}

	/** Solman no is :8000001503. **/

	@Override
	public Object validateSbNoDtCheck(Object ob) {

		Object[] obj = (Object[]) ob;

		String fns = "";

		String q1 = " select PO_WHARF_CHG_ASS_SB_CHK_FN(?1 ,to_date(substr(?2,0,10),'DD/MM/RRRR'),'I') from dual";

		System.out.println("validateSbNoDtCheck-Query" + q1);
		System.out.println("validateSbNoDtCheck-Data" + obj[0].toString());
		System.out.println("validateSbNoDtCheck-Data" + obj[1].toString());
		Query query1 = em.createNativeQuery(q1);
		query1.setParameter("1", obj[0].toString());
		query1.setParameter("2", obj[1].toString());

		@SuppressWarnings("unchecked")
		ArrayList<Object> qList1 = (ArrayList<Object>) query1.getResultList();

		if (qList1 != null && qList1.size() > 0) {

			fns = (String) qList1.get(0).toString();

		}

		String funcVal = "";
		try {
			funcVal = String.valueOf(fns);
		} catch (NumberFormatException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return new Object[] { funcVal };
	}

	/** Solman no is :8000001503. **/

	@Override
	public String isLicenseOrBGDateAvailable(String party_cd,
			String agentCategory) {

		String isLicenseOrBGDateAvailable = null;
		try {
			Query query = em
					.createNativeQuery("select GN_AGENT_LICENSE_CHECK_FN (?1, ?2) from dual");
			query.setParameter(1, party_cd);
			query.setParameter(2, agentCategory);
			System.out.println("isLicenseOrBGDateAvailable-Query" + query);
			System.out.println("isLicenseOrBGDateAvailable-Data" + party_cd);
			System.out.println("isLicenseOrBGDateAvailable-Data"
					+ agentCategory);
			ArrayList<Object> resultlst = (ArrayList<Object>) query
					.getResultList();
			if (resultlst.size() != 0) {
				if (resultlst.get(0) == null
						|| resultlst.get(0).toString().trim().equals("")) {
					isLicenseOrBGDateAvailable = "";
				} else {
					isLicenseOrBGDateAvailable = resultlst.get(0).toString()
							.trim();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			// String eMsg="";
			if (e instanceof PersistenceException) {
				isLicenseOrBGDateAvailable = getErrorOracle(e);
				int se = isLicenseOrBGDateAvailable.indexOf(":");
				int ee = isLicenseOrBGDateAvailable.indexOf("\n");
				isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable
						.substring(se, ee);
				int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
				isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable
						.substring(c);
				isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable
						.replace(":", "");
			} else {
				isLicenseOrBGDateAvailable = e.getMessage();
				int se = isLicenseOrBGDateAvailable.indexOf(":");
				int ee = isLicenseOrBGDateAvailable.indexOf("\n");
				isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable
						.substring(se, ee);
				int c = isLicenseOrBGDateAvailable.lastIndexOf(":");
				isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable
						.substring(c);
				isLicenseOrBGDateAvailable = isLicenseOrBGDateAvailable
						.replace(":", "");

			}
		}
		return isLicenseOrBGDateAvailable;
	}

	/*********************************************************************
	 * 
	 * Method Name: getErrorOracle Date of Creation: 27-NOV-2018 Author Name:
	 * Data Core India Pvt. Ltd. Inputs Params: Object Outputs: Object Purpose:
	 * To get Oracle error
	 * 
	 ********************************************************************/

	private String getErrorOracle(Throwable e) {
		final String ORACLE = "ORA";

		if (e.getCause() != null && e.getCause().toString().contains(ORACLE)) {
			return e.getCause().toString();
		} else if (e.getCause() != null) {
			return getErrorOracle(e.getCause());
		} else {
			return null;
		}
	}
}
