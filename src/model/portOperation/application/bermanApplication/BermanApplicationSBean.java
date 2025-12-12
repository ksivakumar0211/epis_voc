package model.portOperation.application.bermanApplication;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import model.portOperation.application.bermanApplication.BerthManagement.DocumentDetails;
import model.portOperation.application.bermanApplication.BerthManagement.DocumentDetails.BERMANHeader;
import model.portOperation.application.bermanOutgoingXml.BermanDocumentDetailsPojo;
import model.portOperation.application.bermanOutgoingXml.BermanDocumentExchangeDetailsPojo;
import model.portOperation.application.bermanOutgoingXml.BermanDocumentReferencePojo;
import model.portOperation.application.bermanOutgoingXml.BermanDocumentSummaryPojo;
import model.portOperation.application.bermanOutgoingXml.BermanHeaderPojo;
import model.portOperation.application.bermanOutgoingXml.BermanNotPartyDetailsPojo;
import model.portOperation.application.bermanOutgoingXml.BermanPojo;
import model.portOperation.application.bermanOutgoingXml.BerthAllotment;
import model.portOperation.application.bermanOutgoingXml.logTable.BermanApplicationHdrLTEBean;
import model.portOperation.application.bermanOutgoingXml.logTable.BerthDetailsLTEBean;
import model.util.EjbProperties;
import model.util.ModelUtil;
import model.util.parse.XmlParser;

import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.converters.basic.BooleanConverter;
import com.thoughtworks.xstream.converters.basic.ByteConverter;
import com.thoughtworks.xstream.converters.basic.DateConverter;
import com.thoughtworks.xstream.converters.basic.DoubleConverter;
import com.thoughtworks.xstream.converters.basic.FloatConverter;
import com.thoughtworks.xstream.converters.basic.IntConverter;
import com.thoughtworks.xstream.converters.basic.LongConverter;
import com.thoughtworks.xstream.converters.basic.StringConverter;
import com.thoughtworks.xstream.io.xml.DomDriver;
import com.thoughtworks.xstream.io.xml.XmlFriendlyReplacer;

/**
 * Session Bean implementation class BermanSBean
 */
@Stateless
public class BermanApplicationSBean implements BermanApplicationSBeanRemote,
		BermanApplicationSBeanLocal {

	@PersistenceContext
	EntityManager em;
	

	/**
	 * Default constructor.
	 */
	public BermanApplicationSBean() {
		// TODO Auto-generated constructor stub
	}

	/*********************************************************************
	 * 
	 * Method Name: edit Date of Creation: 08-MAY-2012 Author Name: Ranjan Ghosh
	 * Inputs Params: Object Outputs: Object Purpose: To add a record in
	 * DataBase.
	 * 
	 ********************************************************************/

	@SuppressWarnings("rawtypes")
	@Override
	public Object edit(Object obj) {
		BermanApplicationHdrEBean bermanHdrEBean = (BermanApplicationHdrEBean) obj;
		try {

			// String bermanDocumentNumber = ModelUtil.getMaxValPK(
			// "VS_TH_BERMAN_VOYAGE_PCS", "BERMAN_DOCUMENT_NUMBER", "BER/", 10);
			//
			// bermanHdrEBean.setBerman_document_number(bermanDocumentNumber);
			// bermanHdrEBean.setBerman_ammendment_number("0");

			// BerthDetails
			if (bermanHdrEBean.getBerthDetails() != null) {
				int maxItemNo = this.getMaxBerthItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList berthDetails = (ArrayList) bermanHdrEBean
						.getBerthDetails();
				for (int i = 0; i < berthDetails.size(); i++) {
					BerthDetailsDtlEBean berthBean = (BerthDetailsDtlEBean) berthDetails
							.get(i);
					if (berthBean.getBerman_document_number() == null
							|| berthBean.getBerman_document_number().length() < 1) {
						berthBean.setBerman_document_number(bermanHdrEBean
								.getBerman_document_number());
						berthBean.setBerman_ammendment_number(bermanHdrEBean
								.getBerman_ammendment_number());
						maxItemNo = maxItemNo + 1;
						berthBean.setBerth_number(Integer.toString(maxItemNo));
					}
					berthBean.setCreated_by(bermanHdrEBean.getCreated_by());
					berthBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// GrabDetails
			if (bermanHdrEBean.getBerthDetails() != null) {
				int maxItemNo = this.getMaxGrabItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList grabDetails = (ArrayList) bermanHdrEBean
						.getGrabDetails();
				for (int i = 0; i < grabDetails.size(); i++) {
					GrabDetailsDtlEBean grabBean = (GrabDetailsDtlEBean) grabDetails
							.get(i);
					
					if(grabBean.getRecord_type() == null) {
						grabBean.setRecord_type("F");
					}
					
					if (grabBean.getBerman_document_number() == null
							|| grabBean.getBerman_document_number().length() < 1) {
						grabBean.setBerman_document_number(bermanHdrEBean
								.getBerman_document_number());
						grabBean.setRecord_type("F");
						grabBean.setBerman_ammendment_number(bermanHdrEBean
								.getBerman_ammendment_number());
						maxItemNo = maxItemNo + 1;
						grabBean.setGrab_number(Integer.toString(maxItemNo));
					}
					grabBean.setCreated_by(bermanHdrEBean.getCreated_by());
					grabBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// ConsigneeDetails
			if (bermanHdrEBean.getConsigneeDetails() != null) {
				int maxItemNo = this.getMaxConsigneeItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList consigneeDetails = (ArrayList) bermanHdrEBean
						.getConsigneeDetails();
				for (int i = 0; i < consigneeDetails.size(); i++) {
					ConsigneeDetailsDtlEBean consigneeBean = (ConsigneeDetailsDtlEBean) consigneeDetails
							.get(i);
					
					if(consigneeBean.getRecord_type() == null) {
						consigneeBean.setRecord_type("F");
					}
					
					if (consigneeBean.getBerman_document_number() == null
							|| consigneeBean.getBerman_document_number()
									.length() < 1) {

						consigneeBean.setBerman_document_number(bermanHdrEBean
								.getBerman_document_number());
						consigneeBean.setRecord_type("F");
						consigneeBean
								.setBerman_ammendment_number(bermanHdrEBean
										.getBerman_ammendment_number());
						maxItemNo = maxItemNo + 1;
						consigneeBean.setConsignee_number(Integer
								.toString(maxItemNo));
					}
					consigneeBean.setCreated_by(bermanHdrEBean.getCreated_by());
					consigneeBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// AccidentDetails
			if (bermanHdrEBean.getAccidentDetails() != null) {
				int maxItemNo = this.getMaxAccidentItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList accidentDetails = (ArrayList) bermanHdrEBean
						.getAccidentDetails();
				for (int i = 0; i < accidentDetails.size(); i++) {
					AccidentDetailsDtlEBean accidentBean = (AccidentDetailsDtlEBean) accidentDetails
							.get(i);
					
					if(accidentBean.getRecord_type() == null) {
						accidentBean.setRecord_type("F");
					}
					
					if (accidentBean.getBerman_document_number() == null
							|| accidentBean.getBerman_document_number()
									.length() < 1) {
						accidentBean.setBerman_document_number(bermanHdrEBean
								.getBerman_document_number());
						accidentBean.setRecord_type("F");
						accidentBean.setBerman_ammendment_number(bermanHdrEBean
								.getBerman_ammendment_number());
						maxItemNo = maxItemNo + 1;
						accidentBean.setAcc_number(Integer.toString(maxItemNo));
					}
					accidentBean.setCreated_by(bermanHdrEBean.getCreated_by());
					accidentBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// VesselRouteDetails
			if (bermanHdrEBean.getAccidentDetails() != null) {
				int maxItemNo = this.getMaxVesselRouteItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList vesselRouteDetails = (ArrayList) bermanHdrEBean
						.getVesselRouteDetails();
				for (int i = 0; i < vesselRouteDetails.size(); i++) {
					VesselRouteDetailsDtlEBean vesselRouteBean = (VesselRouteDetailsDtlEBean) vesselRouteDetails
							.get(i);
				
				if(vesselRouteBean.getRecord_type() == null || vesselRouteBean.getVcn() == null) {
					vesselRouteBean.setRecord_type("F");
					vesselRouteBean.setVcn(bermanHdrEBean.getBerman_vcn());
				}
					
				 /*if((vesselRouteBean.getBerman_document_number() == null || vesselRouteBean.getBerman_document_number().equals("")) &&
						 (vesselRouteBean.getBerman_ammendment_number() == null ||vesselRouteBean.getBerman_ammendment_number().equals(""))) {*/
					if (vesselRouteBean.getBerman_document_number() == null	|| vesselRouteBean.getBerman_document_number().length() < 1) {
					   vesselRouteBean
								.setBerman_document_number(bermanHdrEBean
										.getBerman_document_number());
						vesselRouteBean.setRecord_type("F");
						vesselRouteBean
								.setBerman_ammendment_number(bermanHdrEBean
										.getBerman_ammendment_number());
						maxItemNo = maxItemNo + 1;
						vesselRouteBean.setRoute_number(Integer
								.toString(maxItemNo));
						vesselRouteBean.setVcn(bermanHdrEBean.getBerman_vcn());
					}
					vesselRouteBean.setCreated_by(bermanHdrEBean
							.getCreated_by());
					vesselRouteBean.setCreated_on(bermanHdrEBean
							.getCreated_on());
				}
			}

			// CargoSummeryDetails

			if (bermanHdrEBean.getCargoSummeryDetails() != null) {
				int maxItemNo = this.getMaxCargoSummeryItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList cargoSummeryDetails = (ArrayList) bermanHdrEBean
						.getCargoSummeryDetails();
				for (int i = 0; i < cargoSummeryDetails.size(); i++) {
					CargoSummeryDetailsDtlEBean cargoSummeryBean = (CargoSummeryDetailsDtlEBean) cargoSummeryDetails
							.get(i);
					if(cargoSummeryBean.getCall_sign() == null || cargoSummeryBean.getVcn() == null ||
							 cargoSummeryBean.getVoyage_no()== null || cargoSummeryBean.getImo_no() == null || cargoSummeryBean.getRecord_type() == null) {
						cargoSummeryBean.setRecord_type("F");
						cargoSummeryBean.setCall_sign(bermanHdrEBean.getCall_sign());
						cargoSummeryBean.setVcn(bermanHdrEBean.getBerman_vcn());
						cargoSummeryBean.setVoyage_no(bermanHdrEBean.getVoyage_no());
						cargoSummeryBean.setImo_no(bermanHdrEBean.getImo_no());
						
					}
					if (cargoSummeryBean.getBerman_document_number() == null || cargoSummeryBean.getBerman_document_number().length() < 1) {
						cargoSummeryBean
								.setBerman_document_number(bermanHdrEBean
										.getBerman_document_number());
						cargoSummeryBean
								.setBerman_ammendment_number(bermanHdrEBean
										.getBerman_ammendment_number());
						/*cargoSummeryBean.setRecord_type("F");
						cargoSummeryBean.setCall_sign(bermanHdrEBean.getCall_sign());
						cargoSummeryBean.setVcn(bermanHdrEBean.getBerman_vcn());
						cargoSummeryBean.setVoyage_no(bermanHdrEBean.getVoyage_no());
						cargoSummeryBean.setImo_no(bermanHdrEBean.getImo_no());*/
						
						maxItemNo = maxItemNo + 1;
						cargoSummeryBean.setCar_sum_number(Integer
								.toString(maxItemNo));
					}
					cargoSummeryBean.setCreated_by(bermanHdrEBean
							.getCreated_by());
					cargoSummeryBean.setCreated_on(bermanHdrEBean
							.getCreated_on());
					// Cargo Details DOD
					if (cargoSummeryBean.getCargoDOD() != null) {
						int maxDODItemNo = this.getMaxCargoDODItemNo(
								bermanHdrEBean.getBerman_document_number(),
								bermanHdrEBean.getBerman_ammendment_number(),
								cargoSummeryBean.getCar_sum_number());
						ArrayList cargoDOD = (ArrayList) cargoSummeryBean
								.getCargoDOD();
						for (int j = 0; j < cargoDOD.size(); j++) {
							BermanApplicationDODEBean cargoDODBean = (BermanApplicationDODEBean) cargoDOD
									.get(j);
							
							if(cargoDODBean.getRecord_type() == null) {
								cargoDODBean.setRecord_type("F");
							}
							
							if (cargoDODBean.getBerman_document_number() == null
									|| cargoDODBean.getBerman_document_number()
											.length() < 1) {
								cargoDODBean
										.setBerman_ammendment_number(cargoSummeryBean
												.getBerman_ammendment_number());
								cargoDODBean
										.setBerman_document_number(cargoSummeryBean
												.getBerman_document_number());
								maxDODItemNo = maxDODItemNo + 1;
								cargoDODBean.setCar_dtl_number(Integer
										.toString(maxDODItemNo));
								cargoDODBean.setCar_sum_number(cargoSummeryBean
										.getCar_sum_number());
								cargoDODBean.setRecord_type("F");
							}
							cargoDODBean.setCreated_by(bermanHdrEBean
									.getCreated_by());
							cargoDODBean.setCreated_on(bermanHdrEBean
									.getCreated_on());
						}
					}

				}
			}

			// ContainerSummeryDetails

			if (bermanHdrEBean.getContainerSummeryDetails() != null) {
				int maxItemNo = this.getMaxContainerSummeryItemNo(
						bermanHdrEBean.getBerman_document_number(),
						bermanHdrEBean.getBerman_ammendment_number());
				ArrayList containerSummeryDetails = (ArrayList) bermanHdrEBean
						.getContainerSummeryDetails();
				for (int i = 0; i < containerSummeryDetails.size(); i++) {
					ContainerSummeryDetailsDtlEBean containerSummeryBean = (ContainerSummeryDetailsDtlEBean) containerSummeryDetails
							.get(i);
					
					if(containerSummeryBean.getCall_sign() == null || containerSummeryBean.getVcn() == null ||
							containerSummeryBean.getVoyage_no()== null || containerSummeryBean.getImo_no() == null || containerSummeryBean.getRecord_type() == null) {
						containerSummeryBean.setRecord_type("F");
						containerSummeryBean.setCall_sign(bermanHdrEBean.getCall_sign());
						containerSummeryBean.setVcn(bermanHdrEBean.getBerman_vcn());
						containerSummeryBean.setVoyage_no(bermanHdrEBean.getVoyage_no());
						containerSummeryBean.setImo_no(bermanHdrEBean.getImo_no());
						
					}
					
					
					if (containerSummeryBean.getBerman_document_number() == null
							|| containerSummeryBean.getBerman_document_number()
									.length() < 1) {
						containerSummeryBean
								.setBerman_document_number(bermanHdrEBean
										.getBerman_document_number());
						containerSummeryBean
								.setBerman_ammendment_number(bermanHdrEBean
										.getBerman_ammendment_number());
						containerSummeryBean.setRecord_type("F");
						containerSummeryBean.setCall_sign(bermanHdrEBean.getCall_sign());
						containerSummeryBean.setVcn(bermanHdrEBean.getBerman_vcn());
						containerSummeryBean.setVoyage_no(bermanHdrEBean.getVoyage_no());
						containerSummeryBean.setImo_no(bermanHdrEBean.getImo_no());
						maxItemNo = maxItemNo + 1;
						containerSummeryBean.setCont_number(Integer
								.toString(maxItemNo));
					}
					containerSummeryBean.setCreated_by(bermanHdrEBean
							.getCreated_by());
					containerSummeryBean.setCreated_on(bermanHdrEBean
							.getCreated_on());
				}
			}

			em.merge(bermanHdrEBean);
			em.flush();
			
			/* commented on 29.11.2012. */
//			if(bermanHdrEBean.getStatus_flag().equals("S"))
//				this.generateXml(bermanHdrEBean); // Added By Prosenjit on 28.11.2012.
						
			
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

		@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
		ArrayList<Object> max = (ArrayList<Object>) query.getResultList();
		int maxItemNo = 0;

		if (max.get(0) != null) {
			maxItemNo = Integer.parseInt(max.get(0).toString());
		}
		return maxItemNo;
	}

	@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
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

		@SuppressWarnings("unchecked")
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

	@SuppressWarnings("rawtypes")
	@Override
	public Object add(Object obj) {
		BermanApplicationHdrEBean bermanHdrEBean = (BermanApplicationHdrEBean) obj;
		if(bermanHdrEBean.getDestination_port()==null || bermanHdrEBean.getDestination_port().equals(""))
		{
			bermanHdrEBean.setDestination_port("PORT/00001");
		}
		
		if(bermanHdrEBean.getPresent_displacement()==null || bermanHdrEBean.getPresent_displacement().equals(""))
		{
			bermanHdrEBean.setPresent_displacement("0");
		}


		try {
			/*String bermanDocumentNumber = ModelUtil.getMaxValPK(
					"VS_TH_BERMAN_VOYAGE_PCS", "BERMAN_DOCUMENT_NUMBER",
					"BER/", 10);*/
			String bermanDocumentNumber = ModelUtil.getKeyGenXML("BERMAN","10","0");
			
			bermanHdrEBean.setBerman_document_number(bermanDocumentNumber);
			bermanHdrEBean.setBerman_ammendment_number("0");
			bermanHdrEBean.setRec_type("F");

			// BerthDetails
			if (bermanHdrEBean.getBerthDetails() != null) {
				ArrayList berthDetails = (ArrayList) bermanHdrEBean
						.getBerthDetails();
				for (int i = 0; i < berthDetails.size(); i++) {
					BerthDetailsDtlEBean berthBean = (BerthDetailsDtlEBean) berthDetails
							.get(i);
					berthBean.setBerman_document_number(bermanHdrEBean
							.getBerman_document_number());
					berthBean.setBerman_ammendment_number(bermanHdrEBean
							.getBerman_ammendment_number());
					berthBean.setRecord_type("F");
					String itemNo = Integer.toString(i + 1);
					berthBean.setBerth_number(itemNo);
					berthBean.setCreated_by(bermanHdrEBean.getCreated_by());
					berthBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// GrabDetails
			if (bermanHdrEBean.getBerthDetails() != null) {
				ArrayList grabDetails = (ArrayList) bermanHdrEBean
						.getGrabDetails();
				for (int i = 0; i < grabDetails.size(); i++) {
					GrabDetailsDtlEBean grabBean = (GrabDetailsDtlEBean) grabDetails
							.get(i);
					grabBean.setBerman_document_number(bermanHdrEBean
							.getBerman_document_number());
					grabBean.setRecord_type("F");
					grabBean.setBerman_ammendment_number(bermanHdrEBean
							.getBerman_ammendment_number());
					String itemNo = Integer.toString(i + 1);
					grabBean.setGrab_number(itemNo);
					grabBean.setCreated_by(bermanHdrEBean.getCreated_by());
					grabBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// ConsigneeDetails
			if (bermanHdrEBean.getConsigneeDetails() != null) {
				ArrayList consigneeDetails = (ArrayList) bermanHdrEBean
						.getConsigneeDetails();
				for (int i = 0; i < consigneeDetails.size(); i++) {
					ConsigneeDetailsDtlEBean consigneeBean = (ConsigneeDetailsDtlEBean) consigneeDetails
							.get(i);
					consigneeBean.setBerman_document_number(bermanHdrEBean
							.getBerman_document_number());
					consigneeBean.setBerman_ammendment_number(bermanHdrEBean
							.getBerman_ammendment_number());
					String itemNo = Integer.toString(i + 1);
					consigneeBean.setRecord_type("F");
					consigneeBean.setConsignee_number(itemNo);
					consigneeBean.setCreated_by(bermanHdrEBean.getCreated_by());
					consigneeBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// AccidentDetails
			if (bermanHdrEBean.getAccidentDetails() != null) {
				ArrayList accidentDetails = (ArrayList) bermanHdrEBean
						.getAccidentDetails();
				for (int i = 0; i < accidentDetails.size(); i++) {
					AccidentDetailsDtlEBean accidentBean = (AccidentDetailsDtlEBean) accidentDetails
							.get(i);
					accidentBean.setBerman_document_number(bermanHdrEBean
							.getBerman_document_number());
					accidentBean.setBerman_ammendment_number(bermanHdrEBean
							.getBerman_ammendment_number());
					String itemNo = Integer.toString(i + 1);					
					accidentBean.setAcc_number(itemNo);
					accidentBean.setRecord_type("F");
					accidentBean.setCreated_by(bermanHdrEBean.getCreated_by());
					accidentBean.setCreated_on(bermanHdrEBean.getCreated_on());
				}
			}

			// VesselRouteDetails
			if (bermanHdrEBean.getAccidentDetails() != null) {
				ArrayList vesselRouteDetails = (ArrayList) bermanHdrEBean
						.getVesselRouteDetails();
				for (int i = 0; i < vesselRouteDetails.size(); i++) {
					VesselRouteDetailsDtlEBean vesselRouteBean = (VesselRouteDetailsDtlEBean) vesselRouteDetails
							.get(i);
					vesselRouteBean.setBerman_document_number(bermanHdrEBean
							.getBerman_document_number());
					vesselRouteBean.setBerman_ammendment_number(bermanHdrEBean
							.getBerman_ammendment_number());
					String itemNo = Integer.toString(i + 1);
					vesselRouteBean.setVcn(bermanHdrEBean.getBerman_vcn());
					vesselRouteBean.setRoute_number(itemNo);
					vesselRouteBean.setRecord_type("F");
					vesselRouteBean.setCreated_by(bermanHdrEBean
							.getCreated_by());
					vesselRouteBean.setCreated_on(bermanHdrEBean
							.getCreated_on());
				}
			}

			// CargoSummeryDetails

			if (bermanHdrEBean.getCargoSummeryDetails() != null) {
				ArrayList cargoSummeryDetails = (ArrayList) bermanHdrEBean
						.getCargoSummeryDetails();
				for (int i = 0; i < cargoSummeryDetails.size(); i++) {
					CargoSummeryDetailsDtlEBean cargoSummeryBean = (CargoSummeryDetailsDtlEBean) cargoSummeryDetails
							.get(i);
					cargoSummeryBean.setBerman_document_number(bermanHdrEBean
							.getBerman_document_number());
					cargoSummeryBean.setBerman_ammendment_number(bermanHdrEBean
							.getBerman_ammendment_number());
					String itemNo = Integer.toString(i + 1);
					cargoSummeryBean.setCar_sum_number(itemNo);
					cargoSummeryBean.setRecord_type("F");
					cargoSummeryBean.setCall_sign(bermanHdrEBean.getCall_sign());
					cargoSummeryBean.setVcn(bermanHdrEBean.getBerman_vcn());
					cargoSummeryBean.setVoyage_no(bermanHdrEBean.getVoyage_no());
					cargoSummeryBean.setImo_no(bermanHdrEBean.getImo_no());
					cargoSummeryBean.setCreated_by(bermanHdrEBean
							.getCreated_by());
					cargoSummeryBean.setCreated_on(bermanHdrEBean
							.getCreated_on());
					// Cargo Details DOD
					if (cargoSummeryBean.getCargoDOD() != null) {
						ArrayList cargoDOD = (ArrayList) cargoSummeryBean
								.getCargoDOD();
						for (int j = 0; j < cargoDOD.size(); j++) {
							BermanApplicationDODEBean cargoDODBean = (BermanApplicationDODEBean) cargoDOD
									.get(j);
							cargoDODBean
									.setBerman_ammendment_number(cargoSummeryBean
											.getBerman_ammendment_number());
							cargoDODBean
									.setBerman_document_number(cargoSummeryBean
											.getBerman_document_number());
							cargoDODBean.setCar_dtl_number(Integer
									.toString(j + 1));
							cargoDODBean.setCar_sum_number(cargoSummeryBean
									.getCar_sum_number());
							cargoDODBean.setCreated_by(bermanHdrEBean
									.getCreated_by());
							cargoDODBean.setCreated_on(bermanHdrEBean
									.getCreated_on());
							cargoDODBean.setRecord_type("F");
						}
					}

				}
			}

			// ContainerSummeryDetails

			if (bermanHdrEBean.getContainerSummeryDetails() != null) {
				ArrayList containerSummeryDetails = (ArrayList) bermanHdrEBean
						.getContainerSummeryDetails();
				for (int i = 0; i < containerSummeryDetails.size(); i++) {
					ContainerSummeryDetailsDtlEBean containerSummeryBean = (ContainerSummeryDetailsDtlEBean) containerSummeryDetails
							.get(i);
					containerSummeryBean
							.setBerman_document_number(bermanHdrEBean
									.getBerman_document_number());
					containerSummeryBean
							.setBerman_ammendment_number(bermanHdrEBean
									.getBerman_ammendment_number());
					containerSummeryBean.setRecord_type("F");
					containerSummeryBean
							.setCont_number(Integer.toString(i + 1));
					containerSummeryBean.setCall_sign(bermanHdrEBean.getCall_sign());
					containerSummeryBean.setVcn(bermanHdrEBean.getBerman_vcn());
					containerSummeryBean.setVoyage_no(bermanHdrEBean.getVoyage_no());
					containerSummeryBean.setImo_no(bermanHdrEBean.getImo_no());
					containerSummeryBean.setCreated_by(bermanHdrEBean
							.getCreated_by());
					containerSummeryBean.setCreated_on(bermanHdrEBean
							.getCreated_on());
				}
			}

			em.persist(bermanHdrEBean);
			em.flush();
			
			/* commented on 29.11.2012. */
//			if(bermanHdrEBean.getStatus_flag().equals("S"))
//				this.generateXml(bermanHdrEBean); // Added By Prosenjit on 28.11.2012.
			
			
			return new String[] { "success",
					bermanHdrEBean.getBerman_document_number(),
					bermanHdrEBean.getBerman_ammendment_number() };
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}// end of try-catch block.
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
		try {
			String[] pk = (String[]) obj;
			BermanApplicationHdrEBean bermanApplication = (BermanApplicationHdrEBean) em
					.find(BermanApplicationHdrEBean.class,
							new BermanApplicationHdrPK(pk[0], pk[1]));
			em.remove(bermanApplication);
			return new String[] { "success", pk[0], pk[1] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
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
		String s = "SELECT i FROM BermanApplicationHdrEBean i ";
		Query query = em.createQuery(s);
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query
				.getResultList();

		return resultList;
	}

	/********************************************************************
	*
	* Method Name:			filteredShow
	* Date of Creation:		18-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To display records based on query
	*
	********************************************************************/	
	// filteredShow() method has been modified on 16.10.2012 by Prosenjit,as instructed by Suvashis da. 
	@Override
	public Object filteredShow(Object obj) {
		// TODO Auto-generated method stub 
		
		String[] ob = (String[])obj;
		
		String bermanVcn = "%" + (String)ob[0].toUpperCase() + "%";
		String vslName = "%" + (String)ob[1] + "%";		
		String eta = "%" + (String)ob[2] + "%";		
		String etd = "%" + (String)ob[3].toUpperCase() + "%";	
		String descriptPurpose = "%" + (String)ob[4].toUpperCase() + "%";
		String statusFlag = "%" + (String)ob[5] + "%";
		
		
		// Query has been modified on 12.10.2012 by Prosenjit,as instructed by Suvashis da. 
		String queryStr = " SELECT br.berman_vcn,v.vessel_name,br.expected_date_of_arrival,br.expected_date_of_departure, " +
				" v.purpose_of_visit_desc,br.status_flag,br.berman_document_number,br.berman_ammendment_number " +
				" FROM BermanApplicationHdrEBean br, BermanVCNViewEBean v "
				+ " WHERE br.berman_vcn = v.calinv_vcn "
				//+ " AND br.vessel_type = v.vessel_type_code "
				//+ " AND br.purpose_of_visit_docking = v.purpose_of_visit "
				+ " AND NVL(UPPER(br.berman_vcn),' ') LIKE ?1 "
				+ " AND NVL(UPPER(v.vessel_name),' ') LIKE ?2 "
				+ " AND NVL(TO_CHAR(br.expected_date_of_arrival,'DD-MM-YYYY HH24:MI'),' ') LIKE ?3 "
				+ " AND NVL(TO_CHAR(br.expected_date_of_departure,'DD-MM-YYYY HH24:MI'),' ') LIKE ?4 "
				+ " AND UPPER(NVL(v.purpose_of_visit_desc,' ')) LIKE ?5  "
				+ " AND UPPER(DECODE(br.status_flag,'D','Draft','S','Submit','A','Approved','N','Reject')) LIKE ?6 "
				+ " ORDER BY br.created_on DESC ";
		
		Query query = em.createQuery(queryStr);
			
		query.setParameter(1, bermanVcn);
		query.setParameter(2, vslName);
		query.setParameter(3, eta);
		query.setParameter(4, etd);
		query.setParameter(5, descriptPurpose);
		query.setParameter(6, statusFlag.toUpperCase());
		
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();

		ArrayList<Object> newList=new ArrayList<Object>();
		for(int i=0;i<resultList.size();i++)
		{
			Object[] result=(Object[]) resultList.get(i);
			
			BermanApplicationHdrEBean bermanHdr = new BermanApplicationHdrEBean();
			if(result[0]==null)
			{
				result[0]="";
			}
			if(result[1]==null)
			{
				result[1]="";
			}
			if(result[2]==null)
			{
				result[2]="";
			}
			if(result[3]==null)
			{
				result[3]="";
			}
			if(result[4]==null)
			{
				result[4]="";
			}
			if(result[5]==null)
			{
				result[5]="";
			}
			
			bermanHdr.setBerman_vcn(result[0].toString());
			bermanHdr.setVesselName(result[1].toString());
			bermanHdr.setExpected_date_of_arrival_s(ModelUtil.dateTimeToString((Date)result[2]));
			bermanHdr.setExpected_date_of_departure_s(ModelUtil.dateTimeToString((Date)result[3]));
			bermanHdr.setDescriptPurpose(result[4].toString());						
			bermanHdr.setStatus_flag(result[5].toString());
			
			bermanHdr.setBerman_document_number(result[6].toString());			// Pk field.
			bermanHdr.setBerman_ammendment_number(result[7].toString());
			
			if(bermanHdr.getStatus_flag().equalsIgnoreCase("D"))
				bermanHdr.setStatusFlagDesc("Draft");
			else if(bermanHdr.getStatus_flag().equalsIgnoreCase("S"))
				bermanHdr.setStatusFlagDesc("Submit");
			else if(bermanHdr.getStatus_flag().equalsIgnoreCase("A"))
				bermanHdr.setStatusFlagDesc("Approved");
			else if(bermanHdr.getStatus_flag().equalsIgnoreCase("N"))
				bermanHdr.setStatusFlagDesc("Rejected");
				
			newList.add(bermanHdr);
			
		}
		
		//return resultList;
		return newList;
		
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

	@Override
	public Object deleteBerth(Object ob) {
		try {
			String[] pk = (String[]) ob;
			BerthDetailsDtlEBean bermanApplicationBerth = (BerthDetailsDtlEBean) em
					.find(BerthDetailsDtlEBean.class, new BerthDetailsDtlPK(
							pk[0], pk[1], pk[2]));
			em.remove(bermanApplicationBerth);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteGrab(Object ob) {
		try {
			String[] pk = (String[]) ob;
			GrabDetailsDtlEBean bermanApplicationGrab = (GrabDetailsDtlEBean) em
					.find(GrabDetailsDtlEBean.class, new GrabDetailsDtlPK(
							pk[0], pk[1], pk[2]));
			em.remove(bermanApplicationGrab);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteConsignee(Object ob) {
		try {
			String[] pk = (String[]) ob;
			ConsigneeDetailsDtlEBean bermanApplicationConsignee = (ConsigneeDetailsDtlEBean) em
					.find(ConsigneeDetailsDtlEBean.class,
							new ConsigneeDetailsDtlPK(pk[0], pk[1], pk[2]));
			em.remove(bermanApplicationConsignee);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteAccident(Object ob) {
		try {
			String[] pk = (String[]) ob;
			AccidentDetailsDtlEBean bermanApplicationAccident = (AccidentDetailsDtlEBean) em
					.find(AccidentDetailsDtlEBean.class,
							new AccidentDetailsDtlPK(pk[0], pk[1], pk[2]));
			em.remove(bermanApplicationAccident);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteVessel(Object ob) {
		try {
			String[] pk = (String[]) ob;
			VesselRouteDetailsDtlEBean bermanApplicationVessel = (VesselRouteDetailsDtlEBean) em
					.find(VesselRouteDetailsDtlEBean.class,
							new VesselRouteDetailsDtlPK(pk[0], pk[1], pk[2]));
			em.remove(bermanApplicationVessel);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteCargoSummery(Object ob) {
		try {
			String[] pk = (String[]) ob;
			CargoSummeryDetailsDtlEBean bermanApplicationCargoSummery = (CargoSummeryDetailsDtlEBean) em
					.find(CargoSummeryDetailsDtlEBean.class,
							new CargoSummeryDetailsDtlPK(pk[0], pk[1], pk[2]));
			em.remove(bermanApplicationCargoSummery);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteContainerSummery(Object ob) {
		try {
			String[] pk = (String[]) ob;
			ContainerSummeryDetailsDtlEBean bermanApplicationContainerSummery = (ContainerSummeryDetailsDtlEBean) em
					.find(ContainerSummeryDetailsDtlEBean.class,
							new ContainerSummeryDetailsDtlPK(pk[0], pk[1],
									pk[2]));
			em.remove(bermanApplicationContainerSummery);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@Override
	public Object deleteCargoDOD(Object ob) {
		try {
			String[] pk = (String[]) ob;
			BermanApplicationDODEBean cargoDod = (BermanApplicationDODEBean) em
					.find(BermanApplicationDODEBean.class,
							new BermanApplicationDODPK(pk[0], pk[1], pk[2],
									pk[3]));
			em.remove(cargoDod);
			return new String[] { "success", pk[0] };
		} catch (Exception e) {
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}
	}

	@SuppressWarnings("rawtypes")
	@Override
	public ArrayList showForAdd(Object[] user) {
		// TODO Auto-generated method stub
		return null;
	}

	
	
	///// LookUp Methods modified by Prosenjit on 8.10.2012,as instructed by Suvashis da/Subhabrata da.

	 @Override public Object lookupBermanVcn(Object obj) {
		
		 
		Query query = em.createQuery("SELECT vcn FROM BermanVCNViewEBean vcn where vcn not in (select ber.berman_vcn from BermanApplicationHdrEBean ber )" +
				" and NVL(vcn.zone_id,'ZONE/1')='"+obj.toString()+"' ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();
		return holder;
	}

	 /*** Query has been commented on 8.10.2012 by Prosenjit,as instructed by Suvashis da/Subhabrata da. ***/
	/*@Override
	public Object lookupShipAgentCd(Object obj) {
		Query query = em
				.createQuery( "SELECT c FROM CALINFHeaderEBean c " );
						
						//"SELECT agent FROM AgentRegistrationEBean agent " +
						//"WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}*/

	/*** Query has been commented on 8.10.2012 by Prosenjit,as instructed by Suvashis da/Subhabrata da. ***/
	/*@Override
	public Object lookupLineMloCd(Object obj) {
		Query query = em
				.createQuery("SELECT c FROM CALINFHeaderEBean c " );
						
				//"SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}*/

	@Override
	public Object lookupOwnerProtectingAgent(Object obj) {
		Query query = em
				.createQuery("SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupVesselType(Object obj) {
		Query query = em
				.createQuery("SELECT vesselType FROM VesselTypeEBean vesselType WHERE vesselType.del_flag='N' ORDER BY vesselType.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	 @Override public Object lookupPurposeOfVisitDocking(Object obj) {
		 Query query = em
					.createQuery("SELECT view FROM PoTabDet8025ViewEbean view");

			@SuppressWarnings("unchecked")
			ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

			return holder;
	 }
	 
	 // query modified on 11.10.2012 by Prosenjit,as instructed by Suvashis da.
	@Override
	public Object lookupNextPortOfCall(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.port_nm asc, port.cmb_srl_no ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String lookupAutoNextPortOfCall(String[] params){
		
		String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	// query modified on 11.10.2012 by Prosenjit,as instructed by Suvashis da.
	@Override
	public Object lookupDestinationPort(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.port_nm asc, port.cmb_srl_no ");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	public String lookupAutoDestinationPort(String[] params){
		
		String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);	
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//
	 @Override 
	 public Object lookupReasonOfReEnter(Object obj) {
		 Query query = em
				 .createQuery("SELECT view FROM PoTabDet8025ViewEbean view");

			@SuppressWarnings("unchecked")
			ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

			return holder;
	  }
	 
	 /// Lookup query modified by Prosenjit on 8.10.2012/17.10.2012, as instructed by Suvashis da.
	/// Lookup query modified by Prosenjit on 18.10.2012, as instructed by Suvashis da.
	@Override
	public Object lookupLocationCd(Object obj) {
		
		Query query = em
				.createQuery("SELECT locationCd FROM LocationEBean locationCd "+
								" WHERE locationCd.berth_flag='Y' AND locationCd.del_flag='N' "+
								" Order By locationCd.berth_order "	);

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupChaCode(Object obj) {
		Query query = em
				.createQuery("SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupIeCode(Object obj) {
		Query query = em
				.createQuery("SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupPartyNmResForWreckageRemo(Object obj) {
		Query query = em
				.createQuery("SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupPortCodeVesselLastInspect(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupPortCode(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupAgentCd(Object obj) {
		Query query = em
				.createQuery("SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupOriginCountryCd(Object obj) {
		Query query = em
				.createQuery("SELECT country FROM CountryEBean country WHERE country.del_flag='N' ORDER BY country.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupTransPortCd(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : starts//
			public String lookupAutoTransPortCd(String[] params){
				
				String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
				return ModelUtil.getAutoCompleteLOV(em,s,params);	
			}
   // Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : ends//

	@Override
	public Object lookupCargoDest(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}
	
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : starts//
		public String lookupAutoCargoDest(String[] params){
			
			String s="SELECT port_nm,pcs_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.pcs_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
			return ModelUtil.getAutoCompleteLOV(em,s,params);	
		}
	// Priyanka Starts as per instruction of suvashis da @ 07.05.2013 : ends//

	@Override public Object lookupCargoType(Object obj) {
		Query query = em
				 .createQuery("SELECT view FROM PoTabDet7085ViewEbean view");

			@SuppressWarnings("unchecked")
			ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

			return holder;
	  }
	 
	@Override
	public Object lookupContAgentCd(Object obj) {
		Query query = em
				.createQuery("SELECT agent FROM AgentRegistrationEBean agent WHERE agent.del_flag='N' ORDER BY agent.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupCountryOfOrigin(Object obj) {
		Query query = em
				.createQuery("SELECT country FROM CountryEBean country WHERE country.del_flag='N' ORDER BY country.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;

	}

	@Override
	public Object lookupTranshipmentPort(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}

	@Override
	public Object lookupContDestination(Object obj) {
		Query query = em
				.createQuery("SELECT port FROM PortEBean port WHERE port.del_flag='N' ORDER BY port.cmb_srl_no");

		@SuppressWarnings("unchecked")
		ArrayList<Object> holder = (ArrayList<Object>) query.getResultList();

		return holder;
	}
	
	@Override
	public Object upload(Object ob) {		 
		try {
			
			/** deleting value from STEBean if any exists,by Prosenjit on 17.12.2012. **/
			String delQuery="SELECT b FROM BermanApplicationHdrSTEBean b";
			
			Query query = em.createQuery(delQuery);
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
			for(int i=0;i<resultList.size();i++)
			{
				BermanApplicationHdrSTEBean header=(BermanApplicationHdrSTEBean)resultList.get(i);
				String docNumber = header.getBerman_document_number();
				String amendNumber=header.getBerman_ammendment_number();
				
				BermanApplicationHdrSTEBean bermanST=(BermanApplicationHdrSTEBean) 
						em.find(BermanApplicationHdrSTEBean.class,new BermanApplicationHdrPK(docNumber,amendNumber));
				
				em.remove(bermanST);
								
			}	
			/** End **/
			
			BermanApplicationHdrEBean header=(BermanApplicationHdrEBean) ob; 
			Date d=new Date();
			String key=Long.toString(d.getTime());
			
			
			if(header.getXmlPathFileName()!=null){
				try {
					
					//ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","#");
					ModelUtil.storeUploadedFile(header.getXmlPathFileName(),header.getXmlPath(),key,"proj.server.xmlPath","_");
					
				} catch (Exception e) {
					e.printStackTrace();
					return "error";
				}
				header.setXmlPath_file(header.getXmlPathFileName());
				
				// Added/modified on 16.10.2012/28.11.2012 by Prosenjit.
				if( !header.getXmlPath_file().endsWith(".xml") && !header.getXmlPath_file().endsWith(".XML") ){
					return new String[] { "err"," Please upload appropriate XML file"};
				}
				
			}
			//String fileName=key+"#"+header.getXmlPathFileName();
			String fileName=key+"_"+header.getXmlPathFileName();
			String path = EjbProperties.getProperty("proj.server.xmlPath");
			String xmlFilePath=path+fileName;
			//String xmlFilePath=path+"BERMAN.xml";
			//String xsdPath = EjbProperties.getProperty("proj.server.xsdPath");
			//String xsdFilePath=xsdPath+"BERMAN-BerthManagement.xsd";
			
			XmlParser parser = new XmlParser();
			BerthManagement berthManagement = (BerthManagement) parser.parse(xmlFilePath,BerthManagement.class);
			
			
			
			
			BerthManagement.DocumentHeader docHr = (BerthManagement.DocumentHeader)berthManagement.getDocumentHeader();
			BerthManagement.DocumentDetails docDetails=(BerthManagement.DocumentDetails)berthManagement.getDocumentDetails();
			BerthManagement.DocumentSummary docSummery=(BerthManagement.DocumentSummary)berthManagement.getDocumentSummary();
			BerthManagement.DocumentHeader.DocumentReference docRef=(BerthManagement.DocumentHeader.DocumentReference)berthManagement.documentHeader.getDocumentReference();
			
			BermanApplicationHdrSTEBean headerSt=new BermanApplicationHdrSTEBean();
			
			/** addition of new objects for xml upload on 27.11.2012 by Prosenjit. **/
			BERMANHeader.AccidentDetails accDetail = (BERMANHeader.AccidentDetails)docDetails.bermanHeader.getAccidentDetails();
			BERMANHeader.ConsigneeList consignDetail = (BERMANHeader.ConsigneeList)docDetails.bermanHeader.getConsigneeList();
			BERMANHeader.GrabCapacitySummary grabDetail = (BERMANHeader.GrabCapacitySummary)docDetails.bermanHeader.getGrabCapacitySummary();
			BERMANHeader.SpecificBerthDetails spBerthDetail = (BERMANHeader.SpecificBerthDetails)docDetails.bermanHeader.getSpecificBerthDetails();
			
			
			//List<BerthManagement.DocumentDetails.BERMANHeader.AccidentDetails.Accident> accidentList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.AccidentDetails.Accident>)berthManagement.documentDetails.bermanHeader.accidentDetails.getAccident();
			
			//List<BerthManagement.DocumentDetails.BERMANHeader.ConsigneeList.Consignee> consigneeList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.ConsigneeList.Consignee>)berthManagement.documentDetails.bermanHeader.consigneeList.getConsignee();
			//List<BerthManagement.DocumentDetails.BERMANHeader.GrabCapacitySummary.GrabCapacityDetails> grabList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.GrabCapacitySummary.GrabCapacityDetails>)berthManagement.documentDetails.bermanHeader.grabCapacitySummary.getGrabCapacityDetails();
			//List<BerthManagement.DocumentDetails.BERMANHeader.SpecificBerthDetails.BerthDetails> berthList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.SpecificBerthDetails.BerthDetails>)berthManagement.documentDetails.bermanHeader.specificBerthDetails.getBerthDetails();
			//List<BerthManagement.DocumentDetails.CargoSummary.CargoDetails> cargoList = (ArrayList<BerthManagement.DocumentDetails.CargoSummary.CargoDetails>)berthManagement.documentDetails.cargoSummary.getCargoDetails();
						
			DocumentDetails.CargoSummary cargoSumDtl = (DocumentDetails.CargoSummary)docDetails.getCargoSummary();
			DocumentDetails.ContainersSummary containDetail = (DocumentDetails.ContainersSummary)docDetails.getContainersSummary();
			
			//List<BerthManagement.DocumentDetails.ContainersSummary.ContainerDetails> containerList = (ArrayList<BerthManagement.DocumentDetails.ContainersSummary.ContainerDetails>)berthManagement.documentDetails.containersSummary.getContainerDetails();
			DocumentDetails.VesselRouteDetails vslRoutDetail = (DocumentDetails.VesselRouteDetails)docDetails.getVesselRouteDetails();
			
			//List<BerthManagement.DocumentDetails.VesselRouteDetails.Route> routeList = (ArrayList<BerthManagement.DocumentDetails.VesselRouteDetails.Route>)berthManagement.documentDetails.vesselRouteDetails.getRoute();
			/** end of addition of new objects for xml upload on 27.11.2012 by Prosenjit. **/
			
			//BerthManagement.DocumentDetails.BERMANHeader bermanHeader=new BerthManagement.DocumentDetails.BERMANHeader();
			
//			//BEApplicationHdrSTEBean headerSt=new BEApplicationHdrSTEBean();
//			List<BEcontDetailSTEBean> contDtlList = new ArrayList<BEcontDetailSTEBean>();
//			List<BEitemsDetailSTEBean> itemDtlList = new ArrayList<BEitemsDetailSTEBean>();
//			
//			//String pk = ModelUtil.getMaxValPK("PO_TH_CHPOI09_BE_SUB_PCS_ST","CHPOI09_DOCUMENT_NUMBER", "BE", 10);
			headerSt.setBerman_document_number("PCS");
			headerSt.setBerman_ammendment_number("0");
			
			
			headerSt.setStatus_flag("S");
			
			
			List<BerthDetailsSTEBean> berthDtlList = new ArrayList<BerthDetailsSTEBean>();
			List<GrabDetailsSTEBean> grabDtlList = new ArrayList<GrabDetailsSTEBean>();
			List<ConsigneeDetailsSTEBean> consigneeDtlList = new ArrayList<ConsigneeDetailsSTEBean>();
			List<AccidentDetailsSTEBean> accidentDtlList = new ArrayList<AccidentDetailsSTEBean>();
			List<VesselRouteDetailsSTEBean> vesselDtlList = new ArrayList<VesselRouteDetailsSTEBean>();
			List<CargoSummeryDetailsSTEBean> cargoDtlList = new ArrayList<CargoSummeryDetailsSTEBean>();
			List<ContainerSummeryDetailsSTEBean> containerDtlList = new ArrayList<ContainerSummeryDetailsSTEBean>();
			
			headerSt.setBerman_document_name(docRef.getDocumentName());
			headerSt.setBerman_document_type(docRef.getDocumentType());
			headerSt.setBerman_common_ref_number(docRef.getCommonRefNumber());//Added By Ayan
			headerSt.setSender_id(docRef.getSenderID());//Added By Ayan
			headerSt.setAis_operational(berthManagement.documentDetails.bermanHeader.getAISOperational());
			headerSt.setAnchor_seaworthy(berthManagement.documentDetails.bermanHeader.getAnchorSeaWorthy());
			headerSt.setAnchorage_berth(berthManagement.documentDetails.bermanHeader.getAnchorage());
			headerSt.setCall_sign(berthManagement.documentDetails.bermanHeader.getCallSign());
			
			headerSt.setCombination_laddar(berthManagement.documentDetails.bermanHeader.getCombinationLaddar());
			headerSt.setDestination_port(berthManagement.documentDetails.bermanHeader.getDestinationPortl());
			headerSt.setDouble_banking_required(berthManagement.documentDetails.bermanHeader.getDoubleBankingRequired());			
			headerSt.setExpected_date_of_berthing_s(berthManagement.documentDetails.bermanHeader.getEDB());
			
			headerSt.setExpected_date_of_arrival_s(berthManagement.documentDetails.bermanHeader.getEDTA());
			headerSt.setExpected_date_of_departure_s(berthManagement.documentDetails.bermanHeader.getEDTD());
			headerSt.setExport_cargo_ready(berthManagement.documentDetails.bermanHeader.getExportCargoReady());
			headerSt.setFloating_crane_required(berthManagement.documentDetails.bermanHeader.getFloatingCraneRequired());
			headerSt.setFresh_water_required(berthManagement.documentDetails.bermanHeader.getFreshWaterRequired());
			headerSt.setGas_free_cert_attached(berthManagement.documentDetails.bermanHeader.getGasFreeCertAttached());
			headerSt.setGyro_operational(berthManagement.documentDetails.bermanHeader.getGYROOperational());
			headerSt.setHazardous_cargo_on_board(berthManagement.documentDetails.bermanHeader.getHazCargoOnBoard());
			headerSt.setHealth_clearance(berthManagement.documentDetails.bermanHeader.getHealthClearance());
			headerSt.setImo_no(berthManagement.documentDetails.bermanHeader.getIMONumber());
			headerSt.setIgm_dt_s(String.valueOf(berthManagement.documentDetails.bermanHeader.getIGMDate()));
			headerSt.setIgm_no(String.valueOf(berthManagement.documentDetails.bermanHeader.getIGMNumber()));
			headerSt.setIndian_crew_on_board(String.valueOf(berthManagement.documentDetails.bermanHeader.getIndCrewOnBoard()));
			headerSt.setIsps_level(String.valueOf(berthManagement.documentDetails.bermanHeader.getISPSLevel()));
			headerSt.setLighterage_operation_required(berthManagement.documentDetails.bermanHeader.getLighterAgeOperRequired());
			headerSt.setLine_mlo_cd(berthManagement.documentDetails.bermanHeader.getLineCode());
			headerSt.setName_of_master(berthManagement.documentDetails.bermanHeader.getMasterName());
			headerSt.setMode_of_payment(berthManagement.documentDetails.bermanHeader.getModeOfPayment());
			headerSt.setNext_port_of_call(berthManagement.documentDetails.bermanHeader.getNextPortOfCall());
			headerSt.setOwner_protecting_agent(berthManagement.documentDetails.bermanHeader.getOwnerProtectAgent());
			headerSt.setType_of_propeller(berthManagement.documentDetails.bermanHeader.getPropellerType());
			headerSt.setPurpose_of_visit_docking(berthManagement.documentDetails.bermanHeader.getPurposeOfvisit());
			headerSt.setRadar_operational(berthManagement.documentDetails.bermanHeader.getRadarOperational());
			headerSt.setRec_type(berthManagement.documentDetails.bermanHeader.getRecordType());
			headerSt.setReason_of_re_enter(berthManagement.documentDetails.bermanHeader.getReEnterReason());
			headerSt.setRemark_special_requirement(berthManagement.documentDetails.bermanHeader.getRemarks());
			headerSt.setShip_agent_cd(berthManagement.documentDetails.bermanHeader.getSACode());
			headerSt.setShore_crane_required(berthManagement.documentDetails.bermanHeader.getShoreCraneRequired());
			headerSt.setSludge_disposal(berthManagement.documentDetails.bermanHeader.getSludgeDisposal());
			headerSt.setStowaway_on_board(berthManagement.documentDetails.bermanHeader.getStowayOnBoard());
			headerSt.setPort_charges_after_sailing(berthManagement.documentDetails.bermanHeader.getUndertakingOfServiceChrgs());
			headerSt.setBerman_vcn(berthManagement.documentDetails.bermanHeader.getVCN());
			headerSt.setVessel_met_with_acc(berthManagement.documentDetails.bermanHeader.getVesselMetWithAnAccident());
			headerSt.setVessel_type(berthManagement.documentDetails.bermanHeader.getVesselType());
			headerSt.setVoyage_no(berthManagement.documentDetails.bermanHeader.getVoyageNumber());
			headerSt.setComing_from_yellow_fever_area(berthManagement.documentDetails.bermanHeader.getYellowFeverArea());
			headerSt.setAir_draft(String.valueOf(berthManagement.documentDetails.bermanHeader.getAirDraft()));
			headerSt.setBank_account_number(String.valueOf(berthManagement.documentDetails.bermanHeader.getBankAccountNumber()));
			headerSt.setBank_micr_code(String.valueOf(berthManagement.documentDetails.bermanHeader.getBankMICRCode()));
			headerSt.setCargo_rescued_from_sea(String.valueOf(berthManagement.documentDetails.bermanHeader.getCargoRescuedFrmSeaOnBoard()));
			headerSt.setDraft_aft_meter(String.valueOf(berthManagement.documentDetails.bermanHeader.getDraftAft()));
			//headerSt.setDraft_aft_meter(berthManagement.documentDetails.bermanHeader.getDraftAft());
			headerSt.setDraft_fwd_meter(String.valueOf(berthManagement.documentDetails.bermanHeader.getDraftFwd()));
			//headerSt.setDraft_fwd_meter(berthManagement.documentDetails.bermanHeader.getDraftFwd());
			headerSt.setFree_board_aft(String.valueOf(berthManagement.documentDetails.bermanHeader.getFreeBoardAFTAtThisDraft()));
			headerSt.setFree_board_fw(String.valueOf(berthManagement.documentDetails.bermanHeader.getFreeBoardFWDAtThisDraft()));
			
			headerSt.setFree_board_at(String.valueOf(berthManagement.documentDetails.bermanHeader.getFreeBoardAtPilotEmbarkationPoint()));
			
			headerSt.setNon_indian_crew_on_board(String.valueOf(berthManagement.documentDetails.bermanHeader.getNonIndCrewOnBoard()));
			headerSt.setNo_of_manifold(String.valueOf(berthManagement.documentDetails.bermanHeader.getNoOfManifold()));
			headerSt.setNo_of_radars(String.valueOf(berthManagement.documentDetails.bermanHeader.getNoOfRadars()));
			headerSt.setNumber_of_fenders(String.valueOf(berthManagement.documentDetails.bermanHeader.getNumberOfFenders()));
			headerSt.setNumber_of_grabs(String.valueOf(berthManagement.documentDetails.bermanHeader.getNumberOfGrabs()));
			headerSt.setPerson_rescued_from_sea(String.valueOf(berthManagement.documentDetails.bermanHeader.getPersonRescuedFrmSeaOnBoard()));
			//headerSt.set(String.valueOf(berthManagement.documentDetails.bermanHeader.getPortSideAnchorChain()));
			headerSt.setPresent_displacement(String.valueOf(berthManagement.documentDetails.bermanHeader.getPresentDisplacement()));
			headerSt.setPrevious_port_isps_level(String.valueOf(berthManagement.documentDetails.bermanHeader.getPreviousPortISPSLevel()));
			headerSt.setQty_of_do(String.valueOf(berthManagement.documentDetails.bermanHeader.getQtyDO()));
			headerSt.setQty_ho(String.valueOf(berthManagement.documentDetails.bermanHeader.getQtyHO()));
			headerSt.setRot_no(String.valueOf(berthManagement.documentDetails.bermanHeader.getRotationNumber()));
			headerSt.setQty_of_sludge_dirty_oil(String.valueOf(berthManagement.documentDetails.bermanHeader.getQtyOfSludge()));
			headerSt.setRot_dt_s(String.valueOf(berthManagement.documentDetails.bermanHeader.getRotationNumberDate()));
			headerSt.setSailing_draft_aft(String.valueOf(berthManagement.documentDetails.bermanHeader.getSailingDraftAft()));
			headerSt.setSailing_draft_fwd(String.valueOf(berthManagement.documentDetails.bermanHeader.getSailingDraftFwd()));
			headerSt.setSize_of_manifold(String.valueOf(berthManagement.documentDetails.bermanHeader.getSizeOfManifold()));
			headerSt.setNo_of_shacklers_starboard(String.valueOf(berthManagement.documentDetails.bermanHeader.getStarboardSideAnchorChain()));
			
			int i=1;
			if(spBerthDetail!=null){
				List<BerthManagement.DocumentDetails.BERMANHeader.SpecificBerthDetails.BerthDetails> berthList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.SpecificBerthDetails.BerthDetails>)berthManagement.documentDetails.bermanHeader.specificBerthDetails.getBerthDetails();

				for(BerthManagement.DocumentDetails.BERMANHeader.SpecificBerthDetails.BerthDetails berthDetails:berthList)
			{
				BerthDetailsSTEBean berth=new BerthDetailsSTEBean();
				
				berth.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				berth.setBerman_document_number(headerSt.getBerman_document_number());
				berth.setBerth_number(Integer.toString(i));
				berth.setSide(berthDetails.getSide());
				berth.setRecord_type(berthDetails.getRecordType());
				berth.setBerth(berthDetails.getSpecificBerthOrBerth());	
				berth.setCreated_by(header.getCreated_by());
				berth.setCreated_on(header.getCreated_on());
				berthDtlList.add(berth);
				
				i++;
			}
			}
			i=1;
			if(grabDetail!=null){
				List<BerthManagement.DocumentDetails.BERMANHeader.GrabCapacitySummary.GrabCapacityDetails> grabList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.GrabCapacitySummary.GrabCapacityDetails>)berthManagement.documentDetails.bermanHeader.grabCapacitySummary.getGrabCapacityDetails();
			for(BerthManagement.DocumentDetails.BERMANHeader.GrabCapacitySummary.GrabCapacityDetails grabCapacityDetails:grabList)
			{
				GrabDetailsSTEBean grab=new GrabDetailsSTEBean();
				
				grab.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				grab.setBerman_document_number(headerSt.getBerman_document_number());
				grab.setGrab_number(Integer.toString(i));
				grab.setGrab_capacity(String.valueOf(grabCapacityDetails.getGrabCapacity()));
				grab.setRecord_number(String.valueOf(grabCapacityDetails.getRecordNumber()));	
				grab.setRecord_type(String.valueOf(grabCapacityDetails.getRecordType()));
				grab.setCreated_by(header.getCreated_by());
				grab.setCreated_on(header.getCreated_on());
				grabDtlList.add(grab);
				i++;
			}
			}
			i=1;
			if(accDetail!=null){
				
				List<BerthManagement.DocumentDetails.BERMANHeader.AccidentDetails.Accident> accidentList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.AccidentDetails.Accident>)berthManagement.documentDetails.bermanHeader.accidentDetails.getAccident();
				for(BerthManagement.DocumentDetails.BERMANHeader.AccidentDetails.Accident accidentDetails:accidentList)
			{			
				AccidentDetailsSTEBean accident=new AccidentDetailsSTEBean();				
				
				accident.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				accident.setBerman_document_number(headerSt.getBerman_document_number());
				accident.setAcc_number(Integer.toString(i));
				accident.setDetails_of_accident(accidentDetails.getAccidentDetails());		
				//Date d1=ModelUtil.stringToDateTimeYYYY(accidentDetails.getDateandTimeAccident());
				accident.setDate_and_time_of_accident_s(accidentDetails.getDateandTimeAccident());
				//accident.setDate_and_time_of_accident(accidentDetails.getDateandTimeAccident());
				accident.setPort_code_vessel_last_inspect(accidentDetails.getLastInspectedVesselPortCode());
				accident.setRecord_type(accidentDetails.getRecordType());
				accident.setParty_nm_res_for_wreckage_remo(accidentDetails.getWreckageRemovalPartyName());
				accident.setCreated_by(header.getCreated_by());
				accident.setCreated_on(header.getCreated_on());
				accidentDtlList.add(accident);
				i++;
			}
			}
			i=1;
			if(consignDetail!=null){
				List<BerthManagement.DocumentDetails.BERMANHeader.ConsigneeList.Consignee> consigneeList = (ArrayList<BerthManagement.DocumentDetails.BERMANHeader.ConsigneeList.Consignee>)berthManagement.documentDetails.bermanHeader.consigneeList.getConsignee();			
				for(BerthManagement.DocumentDetails.BERMANHeader.ConsigneeList.Consignee consignee:consigneeList)
			{
				ConsigneeDetailsSTEBean cons=new ConsigneeDetailsSTEBean();
				
				cons.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				cons.setBerman_document_number(headerSt.getBerman_document_number());
				cons.setConsignee_number(Integer.toString(i));
				cons.setAdv_charges_amt(String.valueOf(consignee.getAdvanceChargesAmount()));
				cons.setReceipt_date_s(String.valueOf(consignee.getDateOfReceipt()));
				cons.setCha_code(consignee.getHandlingAgentCode());
				cons.setIe_code(consignee.getIECode());
				cons.setReceipt_no(consignee.getReceiptNumber());
				cons.setRecord_type(consignee.getRecordType());	
				cons.setCreated_by(header.getCreated_by());
				cons.setCreated_on(header.getCreated_on());
				consigneeDtlList.add(cons);
				i++;
			}
			}
			i=1;	
			if(cargoSumDtl!=null){
				List<BerthManagement.DocumentDetails.CargoSummary.CargoDetails> cargoList = (ArrayList<BerthManagement.DocumentDetails.CargoSummary.CargoDetails>)berthManagement.documentDetails.cargoSummary.getCargoDetails();
			for(BerthManagement.DocumentDetails.CargoSummary.CargoDetails cargoDetails:cargoList)
			{
				CargoSummeryDetailsSTEBean cargo=new CargoSummeryDetailsSTEBean();
				
				cargo.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				cargo.setBerman_document_number(headerSt.getBerman_document_number());
				cargo.setCar_sum_number(Integer.toString(i));
				
				cargo.setRecord_type(cargoDetails.getRecordType());		
				cargo.setAgent_cd(cargoDetails.getAgentCode());		
				cargo.setCall_sign(cargoDetails.getCallSign());		
				cargo.setCargo_desc(cargoDetails.getCargoDescription());	
				cargo.setOrigin_country_cd(cargoDetails.getCargoOriginCountry());		
				cargo.setCargo_dest(cargoDetails.getDestinationOfCargo());	
				cargo.setImp_exp_trns_flg(cargoDetails.getEquipmentStatus());
				cargo.setImo_no(cargoDetails.getIMONumber());	
				cargo.setTrans_port_cd(cargoDetails.getTranshipmentPort());		
				cargo.setCargo_type(cargoDetails.getTypeOfCargo());		
				cargo.setVcn(cargoDetails.getVCN());
				cargo.setVoyage_no(cargoDetails.getVoyageNumber());		
				
				cargo.setTot_car_tonn(String.valueOf(cargoDetails.getTotalCargoTonnage()));	
				
				
				List<BermanApplicationDODSTEBean> dodDtlList = new ArrayList<BermanApplicationDODSTEBean>();
				List<BerthManagement.DocumentDetails.CargoSummary.CargoDetails.CargoItems.Item> DODList = (ArrayList<BerthManagement.DocumentDetails.CargoSummary.CargoDetails.CargoItems.Item>)berthManagement.documentDetails.cargoSummary.cargoDetails.get(i-1).cargoItems.getItem();
				int j=1;
				for(BerthManagement.DocumentDetails.CargoSummary.CargoDetails.CargoItems.Item item:DODList)
				{
					BermanApplicationDODSTEBean dod=new BermanApplicationDODSTEBean();
					
					dod.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
					dod.setBerman_document_number(headerSt.getBerman_document_number());					
					dod.setCar_sum_number(Integer.toString(i));
					dod.setCar_dtl_number(Integer.toString(j));
					dod.setHs_code(item.getHSCode());
					dod.setCargo_desc(item.getITHSCargoDescription());
					dod.setRecord_type(item.getRecordType());
					dod.setCargo_tonnage(String.valueOf(item.getCargoTonnage()));	
					dod.setCreated_by(header.getCreated_by());
					dod.setCreated_on(header.getCreated_on());
					dodDtlList.add(dod);
					j++;
				}
				cargo.setCargoDOD(dodDtlList);
				cargo.setCreated_by(header.getCreated_by());
				cargo.setCreated_on(header.getCreated_on());
				cargoDtlList.add(cargo);
				i++;
			}
			}
			i=1;
			if(containDetail!=null){
				List<BerthManagement.DocumentDetails.ContainersSummary.ContainerDetails> containerList = (ArrayList<BerthManagement.DocumentDetails.ContainersSummary.ContainerDetails>)berthManagement.documentDetails.containersSummary.getContainerDetails();
			for(BerthManagement.DocumentDetails.ContainersSummary.ContainerDetails containerDetails:containerList)
			{
				ContainerSummeryDetailsSTEBean cont=new ContainerSummeryDetailsSTEBean();
				
				cont.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				cont.setBerman_document_number(headerSt.getBerman_document_number());
				cont.setCont_number(Integer.toString(i));
				
				cont.setCall_sign(containerDetails.getCallSign());	
				cont.setCont_agent_cd(containerDetails.getContainerAgentCode());			
				cont.setCountry_of_origin(containerDetails.getContainerOriginCountry());						
				cont.setCont_destination(containerDetails.getDestinationContainer());
				cont.setRecord_type(containerDetails.getRecordType());	
				cont.setImo_no(containerDetails.getIMONumber());	
				cont.setTranshipment_port(containerDetails.getTranshipmentPort());	
				cont.setCargo_type(containerDetails.getTypeOfCargo());	
				cont.setVcn(containerDetails.getVCN());	
				cont.setVoyage_no(containerDetails.getVoyageNumber());	
				cont.setNo_of_20ft_load(String.valueOf(containerDetails.getNoOf20FtCont()));	
				cont.setNo_of_20ft_emt(String.valueOf(containerDetails.getNoOf20FtEmptyCont()));	
				cont.setNo_of_40ft_load(String.valueOf(containerDetails.getNoOf40FtCont()));	
				cont.setNo_of_40ft_emt(String.valueOf(containerDetails.getNoOf40FtEmptyCont()));
				cont.setNo_of_oth_load_cont(String.valueOf(containerDetails.getNoOfOthCont()));	
				cont.setNo_of_oth_emt_cont(String.valueOf(containerDetails.getNoOfOthEmptyCont()));	
				cont.setNo_of_tues(String.valueOf(containerDetails.getNoOfTEUs()));	
				cont.setTot_cont_tonn(String.valueOf(containerDetails.getTotalContTonnage()));	
				cont.setImp_exp_trns_flg((containerDetails.getEquipmentStatus()));
				cont.setCreated_by(header.getCreated_by());
				cont.setCreated_on(header.getCreated_on());
				containerDtlList.add(cont);
				i++;
			}
			}
			i=1;
			if(vslRoutDetail!=null){
				List<BerthManagement.DocumentDetails.VesselRouteDetails.Route> routeList = (ArrayList<BerthManagement.DocumentDetails.VesselRouteDetails.Route>)berthManagement.documentDetails.vesselRouteDetails.getRoute();

				for(BerthManagement.DocumentDetails.VesselRouteDetails.Route route:routeList)
			{
				VesselRouteDetailsSTEBean vessel=new VesselRouteDetailsSTEBean();
				
				vessel.setBerman_ammendment_number(headerSt.getBerman_ammendment_number());
				vessel.setBerman_document_number(headerSt.getBerman_document_number());
				vessel.setRoute_number(Integer.toString(i));
				vessel.setPort_code(route.getPortcode());
				vessel.setRecord_type(route.getRecordType());
				vessel.setVcn(route.getVCN());
				vessel.setAct_visit_seq_no(String.valueOf(route.getVisitSeqNumber()));
				vessel.setCreated_by(header.getCreated_by());
				vessel.setCreated_on(header.getCreated_on());
				vesselDtlList.add(vessel);									
				i++;
			}	
			}
			headerSt.setCreated_by(header.getCreated_by());
			headerSt.setCreated_on(header.getCreated_on());	
			
			headerSt.setBerthDetail(berthDtlList);
			headerSt.setConsigneeDetail(consigneeDtlList);
			headerSt.setAccidentDetail(accidentDtlList);
			headerSt.setCargoDetail(cargoDtlList);
			headerSt.setContainerDetail(containerDtlList);
			headerSt.setVesselDetail(vesselDtlList);
			headerSt.setGrabDetail(grabDtlList);
			
//			EntityTransaction trans =  em.getTransaction();
//			trans.begin();
			em.persist(headerSt);
			em.flush();
//			trans.commit();
			
			// Added By Prosenjit on 29.11.2012.
				//callProcedure("BERMAN");
			String documentNumber=callProcedure("BERMAN").toString();		
				BermanApplicationHdrEBean bermanHeaderEBean = new BermanApplicationHdrEBean();
						
				bermanHeaderEBean = em.find(BermanApplicationHdrEBean.class,new BermanApplicationHdrPK(documentNumber,"0"));
						
				if(bermanHeaderEBean.getStatus_flag().equals("S"))
						this.generateXml(bermanHeaderEBean); 	
			// Added By Ayan on 29.11.2012.
			
			return new String[] {"success", headerSt.getBerman_document_number()};
			//return new String[] {"success", "PCS"};
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
			return new String[] { "err", e.getMessage() };
		}			
	}
	
	
	private Object callProcedure(String messageName)
	{
		Connection conn = ModelUtil.getDSConnection();
		CallableStatement cs = null;

		try {
			cs = conn.prepareCall("{call XML_PROCESS_DATA.FIND_XML_WISE_TAB_PROC(?,?)}");
			//cs = conn.prepareCall("{call xml_process_data.find_xml_wise_tab_proc('BERMAN')}");
			cs.setString(1, messageName);
			cs.registerOutParameter(2, Types.VARCHAR);
			cs.execute();
			//conn.close();
			String documentNumber = cs.getString(2);
			
			return documentNumber;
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
		return null;
	}
	
	
	@SuppressWarnings("unchecked")
	private void generateXml(BermanApplicationHdrEBean bermanHeader)
   	{
   		DateFormat ddMMyyyy = new SimpleDateFormat("ddMMyyyy");
   		DateFormat ddMMyyyyHHmmss = new SimpleDateFormat("ddMMyyyyHHmmss");
   		DateFormat ddMMyyyyHHmm = new SimpleDateFormat("ddMMyyyy:HH:mm");
   		String s="SELECT distinct b FROM BermanApplicationHdrLTEBean b WHERE b.berman_document_number=?1 AND b.berman_ammendment_number=?2";
   		
   		Query query = em.createQuery(s);
   		
   		query.setParameter(1, bermanHeader.getBerman_document_number());
   		query.setParameter(2, bermanHeader.getBerman_ammendment_number());
   		
   		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
   		
		if(resultList != null || !resultList.isEmpty())
		{
			BermanApplicationHdrLTEBean c = (BermanApplicationHdrLTEBean) resultList.get(0);
			//BerthDetailsDtlEBean br = (BerthDetailsDtlEBean)c.getBerthDetails().get(0);
			BerthDetailsLTEBean br = (BerthDetailsLTEBean)c.getBerthDetail().get(0);
			
			BermanPojo berman = new BermanPojo();
			
			berman.setRecordType("N");	
			berman.setVCN(c.getBerman_vcn());
			berman.setIMONumber(c.getImo_no());
			berman.setCallSign(c.getCall_sign());
			berman.setVoyageNumber(c.getVoyage_no());
			berman.setVesselType(c.getVessel_type());
			berman.setSACode(c.getShip_agent_cd());
			berman.setLineCode(c.getLine_mlo_cd());
			berman.setDockORTOCode("INTUT1TPT");		
			berman.setSide("S");
			
			@SuppressWarnings("rawtypes")
			ArrayList berthCd = new ArrayList();
				berthCd.add(new StringBuffer(br.getBerth()));
				//berthCd.add("BERTH2");
				
			berman.setBerthCodes(berthCd);			
			berman.setReasonforChangeofBerth(null);
			//berman.setTentativeorFinal("F");
			
			//berman.setAllotmentDateTime("23112012");
			try {
				berman.setAllotmentDateTime(ddMMyyyyHHmm.format(new Date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
						
			//
			BerthAllotment main = new BerthAllotment();
			// Document Header
			BermanHeaderPojo docHead=new BermanHeaderPojo();
			// Document Reference 
			BermanDocumentReferencePojo docRef = new BermanDocumentReferencePojo();
			docRef.setDocumentType("BERALT");
			docRef.setDocumentName("Berth Allocation");
			if(c.getBerman_common_ref_number()==null){
				docRef.setDocumentNumber(bermanHeader.getBerman_common_ref_number());
				docRef.setCommonRefNumber(bermanHeader.getBerman_common_ref_number());
			}
			else{
				docRef.setDocumentNumber(c.getBerman_common_ref_number());  ////field modified on 30.11.2012. as instructed by suman da.
				docRef.setCommonRefNumber(c.getBerman_common_ref_number()); //field modified on 30.11.2012. as instructed by suman da.			
			}
			docRef.setMessageType("9");
			docRef.setSenderID("tutpt001");
			// Document Reference
			
			// Document Exchange Details
			BermanDocumentExchangeDetailsPojo docEx = new BermanDocumentExchangeDetailsPojo();
			
			@SuppressWarnings("rawtypes")
			ArrayList recPartyList=new ArrayList();	////field modified on 30.11.2012. as instructed by suman da.
			if(c.getSender_id()==null){
				recPartyList.add("");
			}
			else
				recPartyList.add(c.getSender_id());	
				//recPartyList.add("TEST1");
				//recPartyList.add("TEST2");
//			recPartyList.add("stjfs001");		
//			recPartyList.add(new BermanRecPartyDetailsPojo("TEST1"));
//			recPartyList.add(new CALINVRecPartyDetailsPojo("TEST2"));
			
			ArrayList nocPartyList=new ArrayList();
			StringBuilder np = new StringBuilder();
			np.append("pcst006");
			nocPartyList.add(np);
			///nocPartyList.add((Object)("TEST1"));
			//nocPartyList.add(char[]("TEST2"));
			
//			nocPartyList.add(new CALINVNotPartyDetailsPojo("TEST1"));
//			nocPartyList.add(new CALINVNotPartyDetailsPojo("TEST2"));
			
			docEx.setReceivingPartyDetails(recPartyList);
			docEx.setNotifyPartyDetails(nocPartyList);		//NotifyingPartyDetails added on 30.11.2012.
			
			
//			docEx.setReceivingPartyDetails(recParty);
//			docEx.setNotifyParty(nocParty);
			// Document Exchange Details
			docHead.setDocumentExchangeDetails(docEx);
			docHead.setDocumentReference(docRef);
			// Document Header
			
			//headerPojo.setCargoDetailPojoList(cargoDetailList);
			BermanDocumentDetailsPojo docDetail=new BermanDocumentDetailsPojo();
			docDetail.setBerthAllotmentDetails(berman);
			
			BermanDocumentSummaryPojo docSummary = new BermanDocumentSummaryPojo();
			try {
				docSummary.setIssuedDateTime(ddMMyyyyHHmmss.format(new Date()));
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			
			main.setDocumentHeader(docHead);
			main.setDocumentDetails(docDetail);
			main.setDocumentSummary(docSummary);
			
			//
			@SuppressWarnings("static-access")
			XStream xstream = this.getXstreamObject();

			xstream.alias("BerthAllotment", BerthAllotment.class);
			xstream.alias("DocumentHeader", BermanHeaderPojo.class);
			xstream.alias("DocumentReference", BermanDocumentReferencePojo.class);			
			xstream.alias("ReceivingParty", String.class);			
			xstream.alias("NotifyParty", StringBuilder.class);
			
//			xstream.addImplicitCollection(CALINVDocumentExchangeDetailsPojo.class, "ReceivingPartyDetails");
//			xstream.alias("ReceivingPartyDetails", CALINVRecPartyDetailsPojo.class);
//			xstream.addImplicitCollection(CALINVDocumentExchangeDetailsPojo.class, "NotifyPartyDetails");
		
			//xstream.alias("NotifyPartyDetails", CALINVNotPartyDetailsPojo.class);

			xstream.alias("BerthAllotmentDetails", BermanPojo.class);
			xstream.alias("Berthcode", StringBuffer.class);
			//xstream.alias("Berthcode", StringBuffer.class);
			
			
			String createdXML = xstream.toXML(main);
			StringBuffer wrapper = new StringBuffer(
					"<?xml version-\"1.0\" encoding-\"UTF-8\" standalone-\"yes\" ?>\n");
			wrapper.append(createdXML);		
			String strxml = wrapper.toString();
			System.out.println(wrapper);
			
			DateFormat ts = new SimpleDateFormat("mmssSSS");
			String timeStamp=ts.format(new Date());
			
			String fileName = "BERALT_"+timeStamp+".XML";
			
			String dirName = EjbProperties
					.getProperty(EjbProperties.PROJ_SERVER_PCSMESSAGE_OUTBOX_DIR);
			
			File dir = new File(dirName);
			if (dir.exists()) {
				System.out.println("Directory already exists");

			} else {
				System.out.println("New Directory creation");
				dir.mkdirs();
			}
			File actualFile = new File(dir, fileName);
			
			try {
			if (actualFile.createNewFile())
				System.out.println("File is created");
			
				BufferedWriter out = new BufferedWriter(new FileWriter(
						actualFile));
				
				out.write(strxml);
				out.close();
			} catch (IOException e) {
				e.printStackTrace();
				
			}
			
			
		}
   	}
	
	public static XStream getXstreamObject(){
		XmlFriendlyReplacer replacer = new XmlFriendlyReplacer("ddd", "_");
		XStream xstream = new XStream(new DomDriver("UTF-8", replacer));
		
		xstream.registerConverter(new FloatConverter());
		xstream.registerConverter(new StringConverter());
		
		xstream.registerConverter(new DoubleConverter());

		xstream.registerConverter(new IntConverter());
		
		xstream.registerConverter(new DateConverter());
		xstream.registerConverter(new BooleanConverter());
		xstream.registerConverter(new ByteConverter());
		
		xstream.registerConverter(new LongConverter());
		
		return xstream;

	}

	@Override
	@SuppressWarnings("unchecked")
	public String lookupPort(String[] param){
		String sql = 
		"SELECT T.MAN_PORT_CD,T.PORT_NM,C.COUNTRY_NAME,T.PORT_CD,T.PCS_PORT_CD FROM VS_M_PORT T, VS_M_COUNTRY C WHERE T.COUNTRY_CD=C.COUNTRY_CD ORDER BY T.PORT_NM";
		Query q = em.createNativeQuery(sql);
		List<Object[]> list = q.getResultList();
		StringBuffer sb = new StringBuffer(); 
		for(Object[] oba:list){
			for(Object ob:oba){
				sb.append(",,");
				if(ob!=null)sb.append(ob);
			}
		}
		String ret = "Port Code:80,,Port Name:200,,Country Name:200,,PCD:0,,PCSCD:0####"+sb.substring(2);
		return ret;
	}
}
