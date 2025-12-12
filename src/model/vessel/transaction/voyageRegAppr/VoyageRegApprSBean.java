/*********************************************************************
*
* File Name:				VoyageRegApprSBean.java
* Date of Creation:		    29-MAY-2012
* Author Name:			    Data Core India Pvt. Ltd.
* Purpose:					To represent persistent data maintained in a database.  
* --------------------------------------------------------------------
* Data Core India Pvt. Ltd.
* Block DG 
* Sector II, Plot 4
* Salt Lake City
* Calcutta-091
* --------------------------------------------------------------------
* Amendment List:
*
* Date     Version      Author      CR/Bug        Change Description
* ----     -------      ------      ------        ------------------
*
*********************************************************************/
package model.vessel.transaction.voyageRegAppr;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;
import javax.ejb.Stateless;
import javax.ejb.TransactionManagement;
import javax.ejb.TransactionManagementType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.SystemException;
import javax.transaction.UserTransaction;

import model.agent.master.vesselProfile.InsurenceEBean;
import model.agent.master.vesselProfile.VesselProfileEBean;
import model.agent.master.vesselProfile.VesselProfilePK;
import model.portOperation.application.bermanApplication.BermanApplicationHdrEBean;
import model.portOperation.application.bermanApplication.BermanApplicationHdrPK;
import model.portOperation.application.bermanApplication.BerthDetailsDtlEBean;
import model.portOperation.application.bermanApplication.BerthDetailsDtlPK;
import model.portOperation.transaction.calinv.CALINVEBean;
import model.portOperation.transaction.calinv.CALINVPk;
import model.util.ModelUtil;
import model.vessel.common.VesselInfoViewEBean;
import model.vessel.master.vesselNo.VesselNoEBean;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class VoyageRegApprSBean  implements VoyageRegApprSBeanLocal,VoyageRegApprSBeanRemote{
	
	@PersistenceContext
	EntityManager em;
	@Resource private UserTransaction userTransaction;
	private String cargo_cd_desc;

	
	

	/*********************************************************************
	*
	* Method Name:			showForAdd
	* Date of Creation:		29-MAY-2012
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
			.createQuery(" SELECT poc FROM CALINVEBean poc "
					+ " WHERE poc.created_by=?1 and poc.created_on >=?2 "
					+ " ORDER BY poc.created_on DESC ");
	query.setParameter(1, user);
	query.setParameter(2, userLastLogindate);

	@SuppressWarnings("unchecked")
	ArrayList<Object> resultList = (ArrayList<Object>) query
			.getResultList();

	return resultList;
	}
    /*********************************************************************
	*
	* Method Name:			add
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To add a record in DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object add(Object obj) {
	
		VesselNoEBean  vesselNoEBean=new VesselNoEBean();
		CALINVEBean  voyageRegApprEBean = (CALINVEBean) obj;
		CALINVEBean calinveBean=(CALINVEBean) getByPK(new String[]{voyageRegApprEBean.getCalinv_vcn()	,"0"});
		try {
			userTransaction.begin();
			if(voyageRegApprEBean.getStatus_flag().equalsIgnoreCase("N"))
			{
				
			//***********START VS_T_VESSEL_NUMBER*****************
				String sql1 = "Select count(*) from VS_T_VESSEL_NUMBER where CALINV_VCN = ?1 ";
				
				
				Query query = em.createNativeQuery(sql1);
				query.setParameter(1, voyageRegApprEBean.getCalinv_vcn());
				ArrayList<BigDecimal> hdrResultList = (ArrayList<BigDecimal>) query.getResultList();
				//String ss = "xx";
				int countResult =hdrResultList.get(0).intValue();
				if(countResult==0){
					
	//========================================== OLD WAY OF GENERATING VESEL NO ============================================================================================================================================================================================				
					
//					//----- Vessel No. Format : start ------
//					Date sysDate = new Date();
//					DateFormat formatter = new SimpleDateFormat("dd-MM-yy");
//					String systemDate = formatter.format(sysDate);
//					
//
//					String sql = "select FIN_YEAR_DESC from FA_M_FIN_YEAR where to_date(START_DATE,'dd-MM-rr')<= to_date('"+systemDate+"','dd-mm-rr') and to_date(END_DATE,'dd-MM-rr')>= to_date('"+systemDate+"','dd-mm-rr') "+
//					             " and NVL(DEL_FLAG, 'N') != 'Y'"; 
//					String finDesc = null;
//					Query qery1 = em.createNativeQuery(sql);
//					ArrayList<Object> result = (ArrayList<Object>)qery1.getResultList();
//					if(result==null ||result.size()==0 || result.get(0).toString().trim().equals("") || result.get(0)==null)
//						finDesc = "";				
//					else
//						finDesc =result.get(0).toString();
//			
//					
//				String vesselNumber = ModelUtil.getMaxValPK("VS_T_VESSEL_NUMBER","VESSEL_NO",finDesc+"/",10);
//				//------ Vessel No. Format : end -------	
//				String vesselNumber = ModelUtil.getMaxValPK("VS_T_VESSEL_NUMBER","VESSEL_NO","VSNO/",10);
					
	//==========================================================================================================================================================================================================================================
					
					//========================================== NEW WAY OF GENERATING VESEL NO ============================================================================================================================================================================================				
					Date sysDate = new Date();
		            String zoneID= voyageRegApprEBean.getZone_id();
		            DateFormat datetime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss"); 
		            String currentdate = datetime.format(sysDate);
		            System.out.println("currentdate : "+currentdate);
		        	try {
		        		sysDate=(Date) datetime.parse(currentdate);
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
		        	
				 //   System.out.println("systemDate :"+systemDate);
				    System.out.println("zoneID :" +zoneID);
					Query queryVesselNo = em.createNativeQuery("Select EPISVOC.VS_VESSEL_NO_GEN_FN(?1,?2) from dual");	
					queryVesselNo.setParameter(1,(Date) sysDate);
					queryVesselNo.setParameter(2, zoneID);
					ArrayList<Object> resultList =(ArrayList<Object>) queryVesselNo.getResultList();
					String vesselNumber=" ";
					if(resultList.size()!=0)
					{
							if(resultList.get(0)==null)
							{
								vesselNumber=" ";
								
							}else
								vesselNumber= resultList.get(0).toString();
						
					}
				vesselNoEBean.setVessel_no(vesselNumber);
				vesselNoEBean.setCalinv_vcn(voyageRegApprEBean.getCalinv_vcn());
				vesselNoEBean.setVoyage_number(voyageRegApprEBean.getVoyage_number());
				vesselNoEBean.setParty_cd(voyageRegApprEBean.getAgent_code());
				vesselNoEBean.setCreated_by(voyageRegApprEBean.getVessel_created_by());
				vesselNoEBean.setCreated_on(voyageRegApprEBean.getVessel_no_created_on());
				vesselNoEBean.setDel_flag("N");
				vesselNoEBean.setZone_id(voyageRegApprEBean.getZone_id()); // Priyanka added as per instruction of suvashis da @ 19.04.2013 :insert data for zone B //
				em.persist(vesselNoEBean);
				
				//***********END VS_T_VESSEL_NUMBER*****************
				em.flush();
				// Priyanka added as per instruction of suvashis da @ 19.04.2013 : starts :insert data for zone B //
				if(vesselNoEBean.getZone_id().equalsIgnoreCase("ZONE/2"))
				{
					String meetingDt=ModelUtil.dateYYYYToString(vesselNoEBean.getCreated_on());
					String crtdOn=ModelUtil.dateTimeYYYYToString(vesselNoEBean.getCreated_on());
					String crtdBy=vesselNoEBean.getCreated_by();
					String vslNo=vesselNoEBean.getVessel_no();
							
					String insertQuery = " Insert into EPISVOC.VS_T_ZB_BERTH_PROGRAM "+
							" (meeting_date, meeting_amd_no, vessel_no, plan_sl_no, loa_meter, movement_type, loc_cd_from, loc_cd_to, air_fwd_draft_flag, "+ 
							" movement_purpose_flag, berth_type_flag, movement_type_flag, star_board_portside_flag, del_flag, created_by, created_on) "+
							" Values "+
							" (to_date('"+meetingDt+"','DD-MM-RRRR'), '0', '"+vslNo+"', '1', '0', 'I', 'LOC/65', "+ 
							" 'LOC/69', 'A', 'A', 'N', 'N', 'P', 'N', '"+crtdBy+"', to_date('"+crtdOn+"','DD-MM-RRRR hh24:mi')) " ;
					
					em.createNativeQuery(insertQuery).executeUpdate();
					em.flush();
				}
				// Priyanka added as per instruction of suvashis da @ 19.04.2013 : ends :insert data for zone B //
				}
				
				
				
					//*************To update GRT into Vessel Profile***********************************
					VesselProfileEBean profile=new VesselProfileEBean();
					profile=em.find(VesselProfileEBean.class, new VesselProfilePK(voyageRegApprEBean.getVespro_document_number(),voyageRegApprEBean.getVespro_amendment_number()));
					profile.setGrt_mt(voyageRegApprEBean.getGrt_mt());
					profile.setReduced_grt_mt(voyageRegApprEBean.getReduce_grt());
					profile.setVessel_type_code(voyageRegApprEBean.getVessel_type());
					em.merge(profile);
					em.flush();
					//**********************************************************************************
					
					//*************To update Name Of Master and Status Flag into Vessel Profile***********************************
					
					if(voyageRegApprEBean.getZone_id().equalsIgnoreCase("ZONE/1")) //Priyanka added for resolving bug @ 18.04.2013
					{
						BermanApplicationHdrEBean berman=new BermanApplicationHdrEBean();
						berman=em.find(BermanApplicationHdrEBean.class, new BermanApplicationHdrPK(voyageRegApprEBean.getBerman_document_number(),voyageRegApprEBean.getBerman_ammendment_number()));
						
						if (berman!=null) //Priyanka added for resolving bug @ 18.04.2013
						{
							if (!voyageRegApprEBean.getName_of_master().equalsIgnoreCase("")) //Priyanka added for resolving bug @ 18.04.2013
								{
									berman.setName_of_master(voyageRegApprEBean.getName_of_master());
								}
								if (!voyageRegApprEBean.getNext_port_of_call().equalsIgnoreCase("")) //Priyanka added for resolving bug @ 18.04.2013
								{
									berman.setNext_port_of_call(voyageRegApprEBean.getNext_port_of_call());
								}
								berman.setStatus_flag("A");
						}
						em.merge(berman);
						em.flush();
					}
					//**********************************************************************************
			
			voyageRegApprEBean.setCalinv_amendment_number("1");
			voyageRegApprEBean.setStatus_flag("S");
			em.merge(voyageRegApprEBean);
			em.flush();
			userTransaction.commit();
			/*em.merge(calinveBean);
			em.flush();*/
			return new String[] { "success",vesselNoEBean.getVessel_no()};
			}
			else
				if(voyageRegApprEBean.getStatus_flag().equalsIgnoreCase("Y"))
				{
					voyageRegApprEBean.setStatus_flag("S");
					voyageRegApprEBean.setReject_flag("Y");
					em.merge(voyageRegApprEBean);
					em.flush();
					userTransaction.commit();
					return new String[] { "success",calinveBean.getCalinv_vcn()};
				}
			
			return "";
			
		} catch (Exception e) {
			
			
			// TODO Auto-generated catch block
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
			return new String[] { "err", e.getMessage() };
		}//end of try-catch block.
	}
	/*********************************************************************
	*
	* Method Name:			edit
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To update/edit a record in DataBase.
	*
	********************************************************************/
	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		CALINVEBean voyageRegApprEBean = (CALINVEBean) obj;
		
				try {
					
					userTransaction.begin();
					//*************To update GRT into Vessel Profile***********************************
					VesselProfileEBean profile=new VesselProfileEBean();
					profile=em.find(VesselProfileEBean.class, new VesselProfilePK(voyageRegApprEBean.getVespro_document_number(),voyageRegApprEBean.getVespro_amendment_number()));
					profile.setGrt_mt(voyageRegApprEBean.getGrt_mt());
					profile.setReduced_grt_mt(voyageRegApprEBean.getReduce_grt());
					profile.setVessel_name(voyageRegApprEBean.getVslName());
					profile.setCall_sign(voyageRegApprEBean.getCall_sign());
					
					profile.setAgency_code(voyageRegApprEBean.getAgency_code());
					profile.setAgency_name(voyageRegApprEBean.getStevedores_agent_name());
					
					em.merge(profile);
					em.flush();
					//**********************************************************************************
					
					//*************To update Name Of Master and Status Flag into Vessel Profile***********************************
					if(voyageRegApprEBean.getZone_id().equalsIgnoreCase("ZONE/1")) //Priyanka added for resolving bug @ 16.05.2013
					{
						BermanApplicationHdrEBean berman=new BermanApplicationHdrEBean();
						berman=em.find(BermanApplicationHdrEBean.class, new BermanApplicationHdrPK(voyageRegApprEBean.getBerman_document_number(),voyageRegApprEBean.getBerman_ammendment_number()));
						berman.setName_of_master(voyageRegApprEBean.getName_of_master());
						berman.setNext_port_of_call(voyageRegApprEBean.getNext_port_of_call());
						berman.setStatus_flag("A");
						/* Added By Soumita - 07-04-2017 */
						berman.setExpected_date_of_departure_s(voyageRegApprEBean.getExpected_departure_date_s());
						
						em.merge(berman);
						em.flush();
						
						BerthDetailsDtlEBean bermanDtlBerth=new BerthDetailsDtlEBean();
						bermanDtlBerth=em.find(BerthDetailsDtlEBean.class, new BerthDetailsDtlPK("1",voyageRegApprEBean.getBerman_document_number(),voyageRegApprEBean.getBerman_ammendment_number()));
					
						bermanDtlBerth.setLocation_cd(voyageRegApprEBean.getSpecfic_berth());
						bermanDtlBerth.setLocation_name(voyageRegApprEBean.getSpecficBerthName());
						
						em.merge(bermanDtlBerth);
						em.flush();
					
					}
					
					//**********************************************************************************
					
					
				//	em.merge(vesselNoEBean);
					//************* to display the vessel no on page (Nivedita)
					Query query1=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
					query1.setParameter(1, voyageRegApprEBean.getCalinv_vcn());
			    	@SuppressWarnings("unchecked")
					ArrayList<String> VsNum_List=(ArrayList<String>) query1.getResultList();
			    	if(VsNum_List.size() != 0){
			    		voyageRegApprEBean.setVessel_no(VsNum_List.get(0));
			    	}
			    	
			    	//*************to display the vessel no on page (Nivedita)
					em.merge(voyageRegApprEBean);
					em.flush();
					userTransaction.commit();
					return new String[] { "success",voyageRegApprEBean.getCalinv_vcn(),voyageRegApprEBean.getVessel_no()};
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
				}//end of try-catch block.

		}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	/*********************************************************************
	*
	* Method Name:			show
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To show  a record from DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object show(Object obj) {
		
		Query query = em
				.createQuery("SELECT max(c.calinv_amendment_number) "
						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
		Query queryRec = em
				.createQuery("SELECT c "
						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 and c.calinv_amendment_number=?2");
		
		ArrayList<Object> resultList = new ArrayList<Object>();
		Query query2=em.createQuery("select a.vessel_no from VesselNoEBean a");
		ArrayList<String> vesselNumberList=(ArrayList<String>) query2.getResultList();
		for(String vesselNumber:vesselNumberList)
		{
			Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.vessel_no=?1");
			query1.setParameter(1,vesselNumber);
			ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
			
			
			//Query query3=em.createQuery("select a from CALINVEBean a,VesselNoEBean b where a.calinv_vcn=b.calinv_vcn and a.voyage_number=b.voyage_number and a.agent_code=b.party_cd and b.vessel_no=?1");
			Query query3=em.createQuery("select a from CALINVEBean a,VesselNoEBean b where a.calinv_vcn=b.calinv_vcn  and b.vessel_no=?1");
			query3.setParameter(1,vesselNumber);
			ArrayList<CALINVEBean> voyageRegApprEBean=(ArrayList<CALINVEBean>) query3.getResultList();
			if(voyageRegApprEBean.size()>0)
			{
				String vcn=voyageRegApprEBean.get(0).getCalinv_vcn();
				query.setParameter(1, vcn);
				List<Integer>  rec=query.getResultList();
				
				queryRec.setParameter(1, vcn);
				queryRec.setParameter(2, rec);
				ArrayList<CALINVEBean> res=(ArrayList<CALINVEBean>)queryRec.getResultList();
			CALINVEBean voyageRegApprEBeanTemp= res.get(0);
			if(vesselName.size()==0)
			voyageRegApprEBeanTemp.setVessel_name("NA");
			else
			voyageRegApprEBeanTemp.setVessel_name(vesselName.get(0));
			
			voyageRegApprEBeanTemp.setVessel_number(vesselNumber);
			
			resultList.add(voyageRegApprEBeanTemp);
			}
		}
		

		return resultList;
	}

	/*********************************************************************
	*
	* Method Name:			getAllVCN
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		NA
	* Outputs:				Object
	* Purpose:				To Retrieve All VCN  from DataBase.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override   
	public Object getAllVCN(Object ob) {
		String zoneID=(String) ob;
		ArrayList<Object> list=null;
		ArrayList<Object> listFinal=new ArrayList<Object>();
		Query query1 = em.createQuery("SELECT v FROM VesselInfoViewEBean v where v.calinv_vcn=?1 order by v.calinv_vcn asc");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
		Query query5=em.createQuery("SELECT a "
				+"FROM VesselProfileEBean a, InsurenceEBean b "
				+"Where  a.vespro_document_number =  b.vespro_document_number "
				+"And a.vespro_amendment_number = b.vespro_amendment_number "
				+"and a.imo_number=?1");//Added by Soumita on 18-05-2018
		
		
		
		Query query6=em.createQuery("SELECT v FROM VesselProfileEBean v WHERE v.imo_number=?1");
// Priyanka commented as per instruction of suvashis Da @ 25.06.2013 :starts //			
//		Query query7=em.createQuery("SELECT b "
//				+"FROM VesselProfileEBean a, InsurenceEBean b "
//				+"Where  a.vespro_document_number =  b. vespro_document_number "
//				+"And a. vespro_amendment_number = b. vespro_amendment_number");
// Priyanka commented as per instruction of suvashis Da @ 25.06.2013 :ends //
// Priyanka commented as per instruction of suvashis Da @ 07.06.2013 //				
//		Query query8=em.createNativeQuery("SELECT b.BERTH FROM vs_td_berman_berth_pcs b where b.BERMAN_DOCUMENT_NUMBER=?1 AND b.BERMAN_AMMENDMENT_NUMBER=?2");
// Priyanka added as per instruction of suvashis Da @ 07.06.2013 :starts //	
		Query query8=em.createNativeQuery("SELECT b.LOCATION_CD FROM vs_td_berman_berth_pcs b where b.BERMAN_DOCUMENT_NUMBER=?1 AND b.BERMAN_AMMENDMENT_NUMBER=?2");
		Query queryForBerth=em.createNativeQuery("SELECT b.MAN_LOC_CD FROM VS_MH_LOCMASTER b where b.LOCATION_CD =?1 ");
// Priyanka added as per instruction of suvashis Da @ 07.06.2013 :ends //			
		Query query9 = em.createQuery("SELECT p.port_nm "
							+"FROM  PortEBean p "
							+"WHERE p.port_cd=?1");
				
				
				
		
		try{
		Query query = em.createQuery("select v from CALINVEBean v where v.status_flag=?1 AND v.zone_id=NVL('"+zoneID+"','ZONE/1') and v.calinv_amendment_number=?2 and UPPER(NVL( v.reject_flag,'0'))!=?3");
		
		query.setParameter(1, "S");
		query.setParameter(2, "0");
		query.setParameter(3, "Y");
			list=(ArrayList<Object>) query.getResultList();
			System.out.println("list size : "+list.size());
		    for(Object obj:list)
		    {
		    	CALINVEBean bean=(CALINVEBean)obj;
		    	//System.out.println("vcn : "+bean.getCalinv_vcn());
		    	String cargoDesc=bean.getCargo_desc();
		    	Query qry= em.createQuery("select c.cargo_cd_desc from CargoEBean c where c.pcs_cargo_cd=?1");
		    	qry.setParameter(1, cargoDesc);
		    	ArrayList<Object> cargoDescList=(ArrayList<Object>) qry.getResultList();
		    	if(cargoDescList.size()>0)
		    	{
		    		String cargo_cd_desc = cargoDescList.get(0).toString();
		    		bean.setCargo_cd_desc(cargo_cd_desc);
		    	}
		    	
		    	query1.setParameter(1,bean.getCalinv_vcn());
		    	query2.setParameter(1, bean.getPurpose_of_visit());
		    	query3.setParameter(1, "4037");
		    	query3.setParameter(2, bean.getBerthing());
		    	query5.setParameter(1,bean.getImo_number());//Added by Soumita on 18-05-2018
		    	
		    	
		    	query6.setParameter(1, bean.getImo_number());
		    	ArrayList<VesselProfileEBean> vesselProfileList=(ArrayList<VesselProfileEBean>) query6.getResultList();
		    	VesselProfileEBean vesselProfile=new VesselProfileEBean();
		    	if(vesselProfileList.size()>0)
		    	{
		    		vesselProfile=	vesselProfileList.get(0);
		    		bean.setLoa_meter(vesselProfile.getLoa_meter());
		    		bean.setGrt_mt(vesselProfile.getGrt_mt());
		    		bean.setNrt_mt(vesselProfile.getNrt_mt());
		    		bean.setDwt_mt(vesselProfile.getDwt_mt());
		    		bean.setBeam_meter(vesselProfile.getBeam_meter());
		    		bean.setAgency_code(vesselProfile.getAgency_code());
		    		bean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
		    		bean.setVespro_document_number(vesselProfile.getVespro_document_number());
		    		bean.setVslName(vesselProfile.getVessel_name());
		    		bean.setReduce_grt(vesselProfile.getReduced_grt_mt());
		    		bean.setMtMv(vesselProfile.getMt_mv());
		    	}
//		    	Query query11 = em.createQuery("SELECT v.mt_mv FROM VesselProfileEBean v where v.calinv_vcn=?1");	//priyanka added
//		    	// Priyanka Added
//		    	ArrayList<String> mvMt=(ArrayList<String>) query11.getResultList();
//		    	if(mvMt.size()>0)
//		    	bean.setMtMv(mvMt.get(0));
		    	
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
				Query query7=em.createQuery("SELECT b.pi_insurance_valid_upto "
						+"FROM InsurenceEBean b "
						+"Where  b.vespro_document_number =  ?1 "
						+"And b. vespro_amendment_number = ?2");
				query7.setParameter(1, vesselProfile.getVespro_document_number());	
				query7.setParameter(2, vesselProfile.getVespro_amendment_number());	
				
//				ArrayList<InsurenceEBean> insuranceValidUptoList=(ArrayList<InsurenceEBean>)query7.getResultList();
		    	ArrayList<Object> insuranceValidUptoList=(ArrayList<Object>)query7.getResultList();
		    	if(insuranceValidUptoList.size()>0)
		    		bean.setPi_insurance_valid_upto(ModelUtil.dateTimeYYYYToString((Date)insuranceValidUptoList.get(0)));
				
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //
		    	
		    	
		    	String eta=null;
		    	String etd=null;
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
		    	Query query4=null;
		    	Query query4ForZoneB=null;		
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //	
						query4 = em.createQuery("SELECT b FROM  BermanApplicationHdrEBean b,CALINVEBean c WHERE b.berman_vcn=c.calinv_vcn"
								+" AND b.status_flag='S' AND c.calinv_vcn=?1 AND c.zone_id=NVL('"+zoneID+"','ZONE/1') AND (b.berman_vcn,b.berman_ammendment_number) IN (SELECT b1.berman_vcn,MAX(b1.berman_ammendment_number) FROM BermanApplicationHdrEBean b1 "
								+"GROUP BY b1.berman_vcn) order by b.berman_vcn desc");	
						
						query4.setParameter(1,bean.getCalinv_vcn());
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
					if(zoneID!=null)
					{
						if(zoneID.equalsIgnoreCase("ZONE/2"))
						{
							query4ForZoneB = em.createQuery("SELECT c FROM CALINVEBean c WHERE c.calinv_vcn=?1 AND c.zone_id=NVL('"+zoneID+"','ZONE/1') ");
						
							query4ForZoneB.setParameter(1,bean.getCalinv_vcn());
					
					    	ArrayList<CALINVEBean> calinvList=(ArrayList<CALINVEBean>) query4ForZoneB.getResultList();
					    	if(calinvList.size()>0)
					    	{
					    		CALINVEBean calinv=calinvList.get(0);
					    		eta=calinv.getExpected_arrival_date_s();
					    		etd=calinv.getExpected_departure_date_s();
					    		if(eta!=null&&etd!=null)
					    		{
					    			bean.setExpected_arrival_date_s(eta);
					    			bean.setExpected_departure_date_s(etd);
					    			
					    		}
					    	}
						}
					}
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //			    		
		    		
		    	ArrayList<BermanApplicationHdrEBean> bermanList=(ArrayList<BermanApplicationHdrEBean>) query4.getResultList();
		    	if(bermanList.size()>0)
		    	{
		    		BermanApplicationHdrEBean berman=bermanList.get(0);
		    		eta=berman.getExpected_date_of_arrival_s();
		    		etd=berman.getExpected_date_of_departure_s();
		    		if(eta!=null&&etd!=null)
		    		{
		    			bean.setExpected_arrival_date_s(eta);
		    			bean.setExpected_departure_date_s(etd);
		    			
		    		}
		    		bean.setName_of_master(berman.getName_of_master());
		    		bean.setNext_port_of_call(berman.getNext_port_of_call());
		    		
		    		
		    		query9.setParameter(1, berman.getNext_port_of_call());
					ArrayList<String> portNameList = (ArrayList<String>) query9.getResultList();
		    		if(portNameList.size()>0)
		    			bean.setNext_port_of_call_name(portNameList.get(0));
 		
		    		query8.setParameter(1, berman.getBerman_document_number());
		    		query8.setParameter(2, berman.getBerman_ammendment_number());
		    		ArrayList<String> berthList=(ArrayList<String>) query8.getResultList();
		    		if(berthList.size()>0)
		    			bean.setSpecfic_berth(berthList.get(0));

// Priyanka added as per instruction of suvashis da @ 07.06.2013 : starts //		    		
		    		queryForBerth.setParameter(1, bean.getSpecfic_berth());
		    		ArrayList<String> berthName=(ArrayList<String>) queryForBerth.getResultList();
		    		if(berthName.size()>0)
		    			bean.setSpecficBerthName(berthName.get(0));
		    		
		    		Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
			    	queryShAg.setParameter(1,bean.getAgent_code());
			    	ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
		    		if(shAg.size()>0)
		    		{
		    			bean.setShippingAgNm(shAg.get(0));
		    		}
		    		
		    		Query queryLineAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
		    		queryLineAg.setParameter(1,bean.getLine_mlo_code());
			    	ArrayList<String> LnAg=(ArrayList<String>) queryLineAg.getResultList();
		    		if(LnAg.size()>0)
		    		{
		    			bean.setAgentName2(LnAg.get(0));
		    		}
		    		
// Priyanka added as per instruction of suvashis Da @ 07.06.2013 : ends //
		  		
		    		bean.setDraft_fwd_meter(berman.getDraft_fwd_meter());
		    		bean.setDraft_aft_meter(berman.getDraft_aft_meter());
		    		bean.setSailing_draft_aft(berman.getSailing_draft_aft());
		    		bean.setSailing_draft_fwd(berman.getSailing_draft_fwd());
		    		bean.setBerman_document_number(berman.getBerman_document_number());
		    		bean.setBerman_ammendment_number(berman.getBerman_ammendment_number());
		    	}
				ArrayList<VesselProfileEBean> certificateList=(ArrayList<VesselProfileEBean>)query5.getResultList();
		    	if(certificateList.size()>0)
		    	{
		    		VesselProfileEBean profile=	certificateList.get(0);
		    		bean.setShip_registry_cert_number(profile.getShip_registry_cert_number());
		    		if(profile.getShip_registry_validity_date_s()!=null && profile.getShip_registry_validity_date_s().trim().length()>0)
		    		bean.setShip_registry_validity_date(profile.getShip_registry_validity_date_s());
		    		bean.setSafety_mgmt_certificate(profile.getSafety_mgmt_certificate());
		    		bean.setSafety_mgmt_cert_validity_date(profile.getSafety_mgmt_cert_validity_date_s());
		    		
		    	}

		    	ArrayList<VesselInfoViewEBean> ReduceGrtList=(ArrayList<VesselInfoViewEBean>) query1.getResultList();
		    	if(ReduceGrtList.size()>0)
		    	{
		    		VesselInfoViewEBean vw = ReduceGrtList.get(0);
		    		bean.setReduce_grt(vw.getReduced_grt_mt());
	    		
		    	//bean.setExpected_arrival_date_s(ReduceGrtList.get(0).getExpected_arrival_date_s());
		    	}
		    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
		    	if(descript.size()!=0)
		    	bean.setDescript(descript.get(0));
		    	else
		    		bean.setDescript(" ");
		    	
		    	ArrayList<String> priority=(ArrayList<String>) query3.getResultList();
		    	if(priority.size()!=0)
		    	bean.setBerthingPriority(priority.get(0));
		    	else
		    		bean.setBerthingPriority(" ");
		    	
		    	//aDDING code for Country Flag , Stevedores Agent  , Required From Date //Nivedita
		    	//Query query10=em.createNativeQuery("SELECT b.NATIONALITY_OF_THE_VESSEL FROM VS_TH_VESPRO_VESSEL_DETAILS b where b.IMO_NUMBER =?1");
		    	Query query10=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
		    	query10.setParameter(1, bean.getImo_number());
		    	//ArrayList<String> country_flag_List=(ArrayList<String>) query10.getResultList();
		    	ArrayList<Object> country_flag_List=(ArrayList<Object>) query10.getResultList();
		    	if(country_flag_List.size() != 0){
		    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) country_flag_List.get(0);
		    		bean.setNationality_of_the_vessel(vesselProfileEBean.getNationality_of_the_vessel());
		    		bean.setNationality_of_the_vessel_name(vesselProfileEBean.getNationality_of_the_vessel_name());
		    		
		    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
		    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
		    	}
		    	
		    			    	
		    	Query query12=em.createQuery("SELECT b FROM BermanApplicationHdrEBean b where b.berman_vcn =?1");
		    	query12.setParameter(1, bean.getCalinv_vcn());
		    	ArrayList<Object> expDt_List=(ArrayList<Object>) query12.getResultList();

		    	if(expDt_List.size() != 0){
			    	BermanApplicationHdrEBean bermanApplicationHdrObj  = (BermanApplicationHdrEBean) expDt_List.get(0);
		    		System.out.println("Berthing Date str: "+bermanApplicationHdrObj.getExpected_date_of_berthing_s());
		    		System.out.println("Berthing Date : "+bermanApplicationHdrObj.getExpected_date_of_berthing());
		    		String expected_date_of_berthing = String.valueOf(expDt_List.get(0));
		    		bean.setExpected_date_of_berthing(bermanApplicationHdrObj.getExpected_date_of_berthing());
		    		bean.setExpected_date_of_berthing_s(bermanApplicationHdrObj.getExpected_date_of_berthing_s());
		    	}
		    	
		    	//aDDING code for Country Flag , Stevedores Agent  , Required From Date //Nivedita
		    	
		    	bean.setStatus_foreign_coastal(bean.getStatus_foreign_coastal().substring(0, 1));
		    	listFinal.add(bean);
		    	
		    }
	}catch(Exception e)
	{
		e.printStackTrace();
	}
return listFinal;
		
		
	}
	/*********************************************************************
	*
	* Method Name:			getEditRecordByPK
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Object
	* Purpose:				To Retrieve record for edit by vessel number.
	*
	********************************************************************/
	@SuppressWarnings("unchecked")
	@Override
	public Object getEditRecordByPK(String vesselNumber) {
		ArrayList<CALINVEBean> resultList = new ArrayList<CALINVEBean>();

		Query query1 = em.createQuery("select a.vessel_name from VesselProfileEBean a,"
				+" VesselNoEBean c,"
				+" CALINVEBean e,"
				+" CALINFHeaderEBean f"
				+" where  c.calinv_vcn =e.calinv_vcn" 
				+" and e.calinf_document_number=f.calinf_document_number"
				+" and e.calinf_amendment_number=f.calinf_amendment_number"
				+" and f.imo_number= a.imo_number"
				+" and c.vessel_no=?1");
				query1.setParameter(1,vesselNumber);
				
		ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
		
		//Query query3=em.createQuery("select a from CALINVEBean a,VesselNoEBean b where a.calinv_vcn=b.calinv_vcn and a.voyage_number=b.voyage_number and a.agent_code=b.party_cd and b.vessel_no=?1");
		Query query3=em.createQuery("select a from CALINVEBean a,VesselNoEBean b where a.calinv_vcn=b.calinv_vcn  and b.vessel_no=?1");
		query3.setParameter(1,vesselNumber);
		ArrayList<CALINVEBean> voyageRegApprEBean=(ArrayList<CALINVEBean>) query3.getResultList();
		if(voyageRegApprEBean.size()>0)
		{
			CALINVEBean voyageRegApprEBeanTemp= voyageRegApprEBean.get(0);
		if(vesselName.size()==0)
		voyageRegApprEBeanTemp.setVessel_name("NA");
		else
		voyageRegApprEBeanTemp.setVessel_name(vesselName.get(0));
		
		voyageRegApprEBeanTemp.setVessel_number(vesselNumber);
		
		resultList.add(voyageRegApprEBeanTemp);
		}
		
		
		
		return resultList.get(0);
	}

    
  
	
	/*********************************************************************
	*
	* Method Name:			populateIMONumberLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIMONumberLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT v "	
					 +"FROM  VesselProfileEBean v ");
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateVesselTypeLookup
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVesselTypeLookup(Object obj) {
		
		Query query = em
				.createQuery("SELECT a "
						+"FROM  VesselTypeEBean a "
						+"WHERE a.del_flag=?1 "
						+"order by a.cmb_srl_no");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
		
		return resultList;		
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateAgentCodeLookUp(Object obj) {
		
		Query query = em
				.createQuery("SELECT a "
					+"FROM  AgentRegistrationEBean a "
                    +"WHERE a.del_flag=?1 "
					+"order by a.cmb_srl_no");
		
		query.setParameter(1, "N");	
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();	
		
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateMLOCodeLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateMLOCodeLookUp(Object obj) {
		
		Query query = em
				.createQuery("SELECT a "
						+"FROM  AgentRegistrationEBean a "
	                    +"WHERE a.del_flag=?1 "
						+"order by a.cmb_srl_no");
			
			query.setParameter(1, "N");	
				
			@SuppressWarnings("unchecked")
			ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();			
		
			return resultList;
		
	}
	
	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 order by p.port_nm");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
				
		return resultList;
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
		public String populateAutoPortLookUp(String[] params){
		
		String s="SELECT port_nm,man_port_cd,port_cd FROM PortEBean i where ( UPPER(i.port_nm) like UPPER(:port_nm) OR UPPER(i.man_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : ends//

	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortDeptLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 order by p.cmb_srl_no");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
				
		return resultList;
		
	}

	/*********************************************************************
	*
	* Method Name:			populatePortLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortLastLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT p "
					+"FROM  PortEBean p "
					+"WHERE p.del_flag=?1 "
					+"order by p.port_nm asc");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
		
		return resultList;
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
		public String populateAutoPortLastLookUp(String[] params){
		
		String s="SELECT port_nm,man_port_cd,port_cd FROM PortEBean i where UPPER(i.port_nm) like ( UPPER(:port_nm) OR UPPER(i.man_port_cd) like UPPER(:port_nm)  ) ORDER BY i.port_nm";
		return ModelUtil.getAutoCompleteLOV(em,s,params);
		
	}
	// Priyanka Starts as per instruction of suvashis da @ 09.04.2013 : starts//
	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateVisitPurposeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT t " +
						"FROM  TabDetPCSEBean t "+
                      	//"WHERE t.tabtype='8025' order by t.short_name,t.field_code ");	
						"WHERE t.tabtype=?1 order by t.short_name,t.field_code ");
		
		query.setParameter(1, "8025");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();		
						
		return resultList;
	}
    
	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateBerthingTypeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT t " +
					"FROM  TabDetPCSEBean t "+
                     "WHERE t.tabtype=?1 order by t.short_name,t.field_code ");	
		
		query.setParameter(1, "4037");		
					
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
				
		return resultList;
	}	
	
	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populatePortOilCessLookUp(Object obj) {
		
		Query query = em
				.createQuery("SELECT p " +
						"FROM PortEBean p "+
                      	"WHERE p.del_flag = ?1 "+
						"order by p.cmb_srl_no ");
		
		query.setParameter(1, "N");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();
				
		return resultList;
	}	

	/*********************************************************************
	*
	* Method Name:			populateVoyageLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateCargoTypeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT t  " +
						"FROM  TabDetPCSEBean t "+
                      	"WHERE t.tabtype=?1 "+
						"order by t.short_name,t.field_code ");

		query.setParameter(1, "7085");		
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
		//ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();		
				
		return resultList;
	}
	
	/*********************************************************************
	*
	* Method Name:			populateAgentCodeLookUp
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To populate the lookup
	*
	********************************************************************/
	@Override
	public Object populateIETypeLookUp(Object obj) {
		
		Query query = em
		.createQuery("SELECT a "
					+"FROM  AgentRegistrationEBean a "
                    +"WHERE a.del_flag=?1 "
					+"order by a.cmb_srl_no");
		
		query.setParameter(1, "N");	
			
		@SuppressWarnings("unchecked")
		ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
		
//		ArrayList<CALINFHeaderEBean> list = new ArrayList<CALINFHeaderEBean>();	
		
		return resultList;
		//return list;
	}

	/*********************************************************************
	*
	* Method Name:			getByPK
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		Object
	* Outputs:				Object
	* Purpose:				To retrieve a particular record by primary key
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getByPK(Object obj) {
		
		
		CALINVEBean bean = new CALINVEBean();
		String[] pkValArry=(String[])obj;
		bean = em.find(CALINVEBean.class,new CALINVPk(pkValArry[0],pkValArry[1]));
		
		
		
		Query query1 = em.createQuery("SELECT v.vessel_name FROM VesselInfoViewEBean v where v.imo_number=?1");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
		
	
	    	
	    	query1.setParameter(1,bean.getImo_number());
	    	query2.setParameter(1, bean.getPurpose_of_visit());
	    	query3.setParameter(1, "4037");
	    	query3.setParameter(2, bean.getBerthing());
	    	
	    	ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
	    	if(vesselName.size()!=0)
	    	bean.setVslName(vesselName.get(0));
	    	else
	    		bean.setVslName("NA");
	    	
	    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
	    	if(descript.size()!=0)
	    	bean.setDescript(descript.get(0));
	    	else
	    		bean.setDescript(" ");
	    	
	    	ArrayList<String> priority=(ArrayList<String>) query3.getResultList();
	    	if(priority.size()!=0)
	    	bean.setBerthingPriority(priority.get(0));
	    	else
	    		bean.setBerthingPriority(" ");
		return bean;
	}
	

	/*********************************************************************
	*
	* Method Name:			getPreviousRecordByVcnAndAmendment
	* Date of Creation:		29-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Object
	* Purpose:				To retrieve record before update
	*
	********************************************************************/	
	@SuppressWarnings("unchecked")
	@Override
	public Object getPreviousRecordByVcnAndAmendment(String vcnNo, String amn) {	
		 Query query = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number BETWEEN ?2 AND ?3  ORDER BY c.calinv_amendment_number DESC");
		 Query query1 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");

		 	query.setParameter(1, vcnNo);
			query.setParameter(2, "1");
			query.setParameter(3, amn);
			ArrayList<Object> resultList=new ArrayList<Object>();
			List<CALINVEBean> calinvLists=(ArrayList<CALINVEBean>)query.getResultList();
			
			for(CALINVEBean bean:calinvLists)
			{
				if(Integer.parseInt(bean.getCalinf_amendment_number())>0)
				{
					bean.setApprovalStatus("Approve");
				}
				else
					bean.setApprovalStatus("Reject");
				
				//Priyanka starts for showing agent name in grid //		
				Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
		    	
			 	queryShAg.setParameter(1,bean.getAgent_code());
		    	ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
		 		if(shAg.size()>0)
		 		{
		 			bean.setShippingAgNm(shAg.get(0));
		 		}
		 		
		 		Query queryStAg=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
		 		queryStAg.setParameter(1, bean.getImo_number());
		    	ArrayList<Object> StAgList=(ArrayList<Object>) queryStAg.getResultList();
		    	if(StAgList.size() != 0){
		    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) StAgList.get(0);
		    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
		    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
		    	}
		 		
		 		//Priyanka ends for showing agent name in grid //	
		 		
				query1.setParameter(1, bean.getVessel_type());
				ArrayList<String> vslTypeNameList=(ArrayList<String>) query1.getResultList();
		    	if(vslTypeNameList.size()>0)
		    		bean.setVessel_type_name(vslTypeNameList.get(0));
				
		    	//************* to display the vessel no on page (Nivedita)
				Query query10=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
				query10.setParameter(1, bean.getCalinv_vcn());
		    	@SuppressWarnings("unchecked")
				ArrayList<String> VsNum_List=(ArrayList<String>) query10.getResultList();
		    	if(VsNum_List.size() != 0){
		    		bean.setVessel_no(VsNum_List.get(0));
		    	}
		    	
		    	
		    	//aDDING code for Country Flag , Stevedores Agent  , Required From Date //Nivedita
		    	//Query query10=em.createNativeQuery("SELECT b.NATIONALITY_OF_THE_VESSEL FROM VS_TH_VESPRO_VESSEL_DETAILS b where b.IMO_NUMBER =?1");
		    	Query query13=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
		    	query13.setParameter(1, bean.getImo_number());
		    	//ArrayList<String> country_flag_List=(ArrayList<String>) query10.getResultList();
		    	ArrayList<Object> country_flag_List=(ArrayList<Object>) query13.getResultList();
		    	if(country_flag_List.size() != 0){
		    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) country_flag_List.get(0);
		    		bean.setNationality_of_the_vessel(vesselProfileEBean.getNationality_of_the_vessel());
		    		bean.setNationality_of_the_vessel_name(vesselProfileEBean.getNationality_of_the_vessel_name());
		    	}
		    	
		    	//Query query11=em.createNativeQuery("SELECT b.AGENCY_CODE FROM VS_TH_VESPRO_VESSEL_DETAILS b where b.IMO_NUMBER =?1");
		    	Query query11=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
		    	query11.setParameter(1, bean.getImo_number());
		    	ArrayList<Object> agency_code_List=(ArrayList<Object>) query11.getResultList();
		    	if(agency_code_List.size() != 0){
		    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) agency_code_List.get(0);
		    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
		    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
		    	}
		    	
		    	Query query12=em.createQuery("SELECT b FROM BermanApplicationHdrEBean b where b.berman_vcn =?1");
		    	query12.setParameter(1, bean.getCalinv_vcn());
		    	ArrayList<Object> expDt_List=(ArrayList<Object>) query12.getResultList();

		    	if(expDt_List.size() != 0){
			    	BermanApplicationHdrEBean bermanApplicationHdrObj  = (BermanApplicationHdrEBean) expDt_List.get(0);
		    		System.out.println("Berthing Date str: "+bermanApplicationHdrObj.getExpected_date_of_berthing_s());
		    		System.out.println("Berthing Date : "+bermanApplicationHdrObj.getExpected_date_of_berthing());
		    		String expected_date_of_berthing = String.valueOf(expDt_List.get(0));
		    		bean.setExpected_date_of_berthing(bermanApplicationHdrObj.getExpected_date_of_berthing());
		    		bean.setExpected_date_of_berthing_s(bermanApplicationHdrObj.getExpected_date_of_berthing_s());
		    	}
		    	
		    	//aDDING code for Country Flag , Stevedores Agent  , Required From Date //Nivedita
		    	//*************to display the vessel no on page (Nivedita)
		    	
				resultList.add(bean);
				
			}
			return resultList;
	/*Session session = (Session)em.getDelegate();
    Criteria criteria = session.createCriteria(CALINVEBean.class);
   criteria.add(Restrictions.and(Restrictions.eq("calinv_vcn", vcnNo), Restrictions.lt("calinv_amendment_number",amn)));
   return (ArrayList<Object>) criteria.list();*/
	}
	/*********************************************************************
	*
	* Method Name:			getPreviousRecordByVcnForShowGrid
	* Date of Creation:		30-MAY-2012
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		java.lang.String
	* Outputs:				Object
	* Purpose:				To retrieve record before update for data grid
	*
	********************************************************************/	
	
	@SuppressWarnings("unchecked")
	@Override
	public Object getPreviousRecordByVcnForShowGrid(String vcn) {
		Query query = em  
			.createQuery("SELECT max(c.calinv_amendment_number) "
					+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
	
			query.setParameter(1, vcn);
			List<Integer>  rec=query.getResultList();
			
			
			 Query query1 = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number BETWEEN ?2 AND ?3   ORDER BY c.calinv_amendment_number DESC");		
				query1.setParameter(1, vcn);
				query1.setParameter(2, "1");
				query1.setParameter(3, rec.get(0));	
					
					 
			 ArrayList<Object> resultList=new ArrayList<Object>();
				List<CALINVEBean> calinvLists=(ArrayList<CALINVEBean>)query1.getResultList();
				
				for(CALINVEBean bean:calinvLists)
				{
							if(Integer.parseInt(bean.getCalinf_amendment_number())>0)
							{
								bean.setApprovalStatus("Approve");
							}
							else
								bean.setApprovalStatus("Reject");
							
							resultList.add(bean);
							
						
						Query queryForVslType = em.createQuery(" select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
						queryForVslType.setParameter(1, bean.getVessel_type()); 
									@SuppressWarnings("unchecked")
									ArrayList<String> vslTypeNameList=(ArrayList<String>) queryForVslType.getResultList();
						 		    	if(vslTypeNameList.size()>0)
						 		    		bean.setVessel_type_name(vslTypeNameList.get(0));
						                     

						 Query queryForVslNo=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
		 			     queryForVslNo.setParameter(1, bean.getCalinv_vcn());
					 		    	@SuppressWarnings("unchecked")
					 				ArrayList<String> VsNoList=(ArrayList<String>) queryForVslNo.getResultList();
						 		    	if(VsNoList.size() != 0){
						 		    		bean.setVessel_no(VsNoList.get(0));
						 		    	}

						 Query queryForAgNm=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
						 queryForAgNm.setParameter(1, bean.getImo_number());
									 @SuppressWarnings("unchecked")
									 ArrayList<Object> agencyList=(ArrayList<Object>) queryForAgNm.getResultList();
						 		    	if(agencyList.size() != 0){
						 		    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) agencyList.get(0);
						 		    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
						 		    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
						 		    	}
						 		    	
		 		    	 Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
				    	 queryShAg.setParameter(1,bean.getAgent_code());
						    	 @SuppressWarnings("unchecked")
						    	 ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
						 		 if(shAg.size()>0)
						 		 {
						 		 	bean.setShippingAgNm(shAg.get(0));
						 		 }
					}
						
							 return resultList;
							 
			/*Session session = (Session)em.getDelegate();
		    Criteria criteria = session.createCriteria(CALINVEBean.class);
		   criteria.add(Restrictions.and(Restrictions.eq("calinv_vcn", vcn), Restrictions.lt("calinv_amendment_number",rec.get(0))));
		   return (ArrayList<Object>) criteria.list();*/
			
	}

	/*********************************************************************
   	*
   	* Method Name:			filteredShow
   	* Date of Creation:		16-JULY-2012
   	* Author Name:			Data Core India Pvt. Ltd.
   	* Inputs Params:		Object
   	* Outputs:				Object
   	* Purpose:				To display records based on query
   	*
   	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object filteredShow(Object obj)
	{
		
	String[] ob = (String[])obj;
	
	String vesselNo= (String)ob[0];
	String allotedDt= (String)ob[1];
	String vesselNm= (String)ob[2];
	String calinvVcn= (String)ob[3];
	String vesselTypeNm= (String)ob[4];
	String imo= (String)ob[5];
	String agentNm = (String)ob[6];
	String ead=(String)ob[7];
	String edd=(String)ob[8];
	String approvalStatus=(String)ob[9];
	String zoneID=ob[11].toString();
	
	Query query = null;
	Query query1 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
	  
	    String 	q = (" Select v.vessel_no,v.reg_dt,v.vessel_name,v.calinv_vcn,v.vessel_type,v.imo_number,v.expected_arrival_date,v.expected_departure_date,a.agent_nm,v.max_calinv_amd_number,calEbean.status_flag "+
	    " FROM VesselInfoViewEBean v ,AgentRegistrationEBean a,CALINVEBean calEbean"+
	    " WHERE UPPER(v.vessel_no)LIKE ?1 " +
	    " AND UPPER(TO_CHAR(v.reg_dt,'dd-MM-yyyy HH24:mi'))LIKE ?2 " +
	    " AND UPPER(v.vessel_name)LIKE ?3 " +
	    " AND UPPER(v.calinv_vcn)LIKE ?4 " +
	    " AND UPPER(v.vessel_type)LIKE ?5 " +
	    " AND UPPER(v.imo_number)LIKE ?6 " +
	    " AND UPPER(TO_CHAR(v.expected_arrival_date,'dd-MM-yyyy HH24:mi'))LIKE ?7 " +
	    " AND UPPER(TO_CHAR(v.expected_departure_date,'dd-MM-yyyy HH24:mi'))LIKE ?8 " +
	    " AND UPPER(a.agent_nm)LIKE ?9 " +
	    " AND UPPER(calEbean.status_flag)LIKE ?10 " +
	    " AND v.party_cd = a.party_cd "+
	    " AND v.calinv_vcn = calEbean.calinv_vcn "+
	    " AND v.max_calinv_amd_number = calEbean.calinv_amendment_number "+
	    " AND calEbean.zone_id ='"+zoneID+"' "+
	    " ORDER BY v.vessel_no desc ");
	    
	
	
		query = em.createQuery(q);	
		
		query.setParameter(1, vesselNo);
		query.setParameter(2, allotedDt);
		query.setParameter(3, vesselNm);
		query.setParameter(4, calinvVcn);
		query.setParameter(5, vesselTypeNm);
		query.setParameter(6, imo);
		query.setParameter(7, ead);
		query.setParameter(8, edd);
		query.setParameter(9, agentNm);
		query.setParameter(10, approvalStatus);
		
		

	
	ArrayList<Object> resultList = (ArrayList<Object>) query.getResultList();
	
	ArrayList<Object> newList=new ArrayList<Object>();
	
	for(int i=0;i<resultList.size();i++)
	{
		Object[] result=(Object[]) resultList.get(i);
		CALINVEBean calinvEBean=new CALINVEBean();
		
		calinvEBean.setVessel_number(result[0].toString());
		calinvEBean.setAllotedDt_s(ModelUtil.dateYYYYToString((Date)result[1]));
		calinvEBean.setAllotedDt((Date)result[1]);
		calinvEBean.setVessel_name(result[2].toString());
		calinvEBean.setCalinv_vcn(result[3].toString());
		calinvEBean.setVessel_type(result[4].toString());
		calinvEBean.setImo_number(result[5].toString());
		calinvEBean.setExpected_arrival_date_s(ModelUtil.dateYYYYToString((Date)result[6]));
		calinvEBean.setExpected_arrival_date((Date)result[6]);
		calinvEBean.setExpected_departure_date_s(ModelUtil.dateYYYYToString((Date)result[7]));
		calinvEBean.setExpected_departure_date((Date)result[7]);
		calinvEBean.setShippingAgNm(result[8].toString());
		
		/* Achintya Start - 09102013 
		 * Type of Change: Set Agent Name, so that Agent Name should display on Show Page Grig.
		 * Reason for Change: To resolve the issue. 
		 * Ref. Issue ID: VS09OCT13_0039 */
		calinvEBean.setAgentName(result[8].toString());
		/* Achintya End - 09102013 */
		
		calinvEBean.setCalinv_amendment_number(result[9].toString());
		calinvEBean.setStatus_flag(result[10].toString());
		
		int amtNo=Integer.parseInt(result[9].toString());
		if(amtNo>0)
		{
			calinvEBean.setApprovalStatus("Approve");
		}
		else
		{
			calinvEBean.setApprovalStatus("Reject");
		}
		
		
		query1.setParameter(1, calinvEBean.getVessel_type());
		ArrayList<String> vslTypeNameList=(ArrayList<String>) query1.getResultList();
    	if(vslTypeNameList.size()>0)
    	calinvEBean.setVessel_type_name(vslTypeNameList.get(0));
		
		
		newList.add(calinvEBean);
		
	}
	
	return newList;
	
}
	@SuppressWarnings("unchecked")
	@Override
	public Object getCombineRecordsByPk(Object obj) {
		CALINVEBean bean = new CALINVEBean();
		String[] pkValArry=(String[])obj;
		bean = em.find(CALINVEBean.class,new CALINVPk(pkValArry[0],pkValArry[1]));
		String cargoDesc=bean.getCargo_desc();
		
    	Query qry= em.createQuery("select c.cargo_cd_desc from CargoEBean c where c.pcs_cargo_cd=?1");
    	qry.setParameter(1, cargoDesc);
    	ArrayList<Object> cargoDescList=(ArrayList<Object>) qry.getResultList();
    	if(cargoDescList.size()>0)
    	{
    		String cargo_cd_desc = cargoDescList.get(0).toString();
    		bean.setCargo_cd_desc(cargo_cd_desc);
    	}
		
		Query query1 = em.createQuery("SELECT v  FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
		Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
		Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
//		Query query4 = em.createQuery("SELECT b FROM  BermanApplicationHdrEBean b,CALINVEBean c WHERE b.berman_vcn=c.calinv_vcn "
//				+" AND b.status_flag='A' AND c.calinv_vcn=?1 AND (c.calinv_vcn,c.calinv_amendment_number) IN (select b1.calinv_vcn,max(b1.calinv_amendment_number) FROM CALINVEBean b1 "
//				+"GROUP BY b1.calinv_vcn)");
		
		
		Query query5=em.createQuery("SELECT a "
				+"FROM VesselProfileEBean a, InsurenceEBean b "
				+"Where  a.vespro_document_number =  b.vespro_document_number "
				+"And a.vespro_amendment_number = b.vespro_amendment_number");
		
		
		
		Query query6=em.createQuery("SELECT v FROM VesselProfileEBean v WHERE v.imo_number=?1");
		
//		Query query7=em.createQuery("SELECT b "
//				+"FROM VesselProfileEBean a, InsurenceEBean b "
//				+"Where  a.vespro_document_number =  b. vespro_document_number "
//				+"And a. vespro_amendment_number = b. vespro_amendment_number");
		
		
// Priyanka commented as per instruction of suvashis Da @ 07.06.2013 //				
//		Query query8=em.createNativeQuery("SELECT b.BERTH FROM vs_td_berman_berth_pcs b where b.BERMAN_DOCUMENT_NUMBER=?1 AND b.BERMAN_AMMENDMENT_NUMBER=?2");
// Priyanka added as per instruction of suvashis Da @ 07.06.2013 :starts //	
		Query query8=em.createNativeQuery("SELECT b.LOCATION_CD FROM vs_td_berman_berth_pcs b where b.BERMAN_DOCUMENT_NUMBER=?1 AND b.BERMAN_AMMENDMENT_NUMBER=?2");
		Query queryForBerth=em.createNativeQuery("SELECT b.MAN_LOC_CD FROM VS_MH_LOCMASTER b where b.LOCATION_CD =?1 ");
// Priyanka added as per instruction of suvashis Da @ 07.06.2013 :ends //	
		
		Query query9 = em.createQuery("SELECT p.port_nm "
							+"FROM  PortEBean p "
							+"WHERE p.port_cd=?1");
				
//		Query query11 = em.createQuery("SELECT v.mt_mv FROM VesselProfileEBean v where v.calinv_vcn=?1");	//priyanka added
				
		
		try{
			
		    	
		    	query1.setParameter(1,bean.getCalinv_vcn());
		    	query2.setParameter(1, bean.getPurpose_of_visit());
		    	query3.setParameter(1, "4037");
		    	query3.setParameter(2, bean.getBerthing());
		    	
//		    	query11.setParameter(1,bean.getCalinv_vcn());//priyanka added
		    	
		    	query6.setParameter(1, bean.getImo_number());
		    	ArrayList<VesselProfileEBean> vesselProfileList=(ArrayList<VesselProfileEBean>) query6.getResultList();
		    	VesselProfileEBean vesselProfile=new VesselProfileEBean();
		    	if(vesselProfileList.size()>0)
		    	{
		    		vesselProfile=	vesselProfileList.get(0);
		    		bean.setLoa_meter(vesselProfile.getLoa_meter());
		    		bean.setGrt_mt(vesselProfile.getGrt_mt());
		    		bean.setNrt_mt(vesselProfile.getNrt_mt());
		    		bean.setDwt_mt(vesselProfile.getDwt_mt());
		    		bean.setBeam_meter(vesselProfile.getBeam_meter());
		    		bean.setAgency_code(vesselProfile.getAgency_code());
		    		bean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
		    		bean.setVespro_document_number(vesselProfile.getVespro_document_number());
		    		bean.setReduce_grt(vesselProfile.getReduced_grt_mt());
		    		bean.setStevedores_agent_name(vesselProfile.getAgency_name());// added by priyanka as per instruction of suvashis da
//		    		bean.setShippingAgNm(vesselProfile.getAgency_name()); // added by priyanka as per instruction of suvashis da
		    		bean.setNationality_of_the_vessel_name(vesselProfile.getNationality_of_the_vessel_name()); // added by priyanka as per instruction of suvashis da
		    		bean.setNationality_of_the_vessel(vesselProfile.getNationality_of_the_vessel()); // added by priyanka as per instruction of suvashis da
		    		bean.setMtMv(vesselProfile.getMt_mv());
		    	}
		    	
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
				Query query7=em.createQuery("SELECT b.pi_insurance_valid_upto "
						+"FROM InsurenceEBean b "
						+"Where  b.vespro_document_number =  ?1 "
						+"And b. vespro_amendment_number = ?2");
				query7.setParameter(1, vesselProfile.getVespro_document_number());	
				query7.setParameter(2, vesselProfile.getVespro_amendment_number());	
				
//				ArrayList<InsurenceEBean> insuranceValidUptoList=(ArrayList<InsurenceEBean>)query7.getResultList();
		    	ArrayList<Object> insuranceValidUptoList=(ArrayList<Object>)query7.getResultList();
		    	if(insuranceValidUptoList.size()>0)
		    		bean.setPi_insurance_valid_upto(ModelUtil.dateTimeYYYYToString((Date)insuranceValidUptoList.get(0)));
				
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //
		    	
		    	
		    	String eta=null;
		    	String etd=null;
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
		    	Query query4=null;
		    	Query query4ForZoneB=null;		
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //	
		    	query4 = em.createQuery("SELECT b FROM  BermanApplicationHdrEBean b,CALINVEBean c WHERE b.berman_vcn=c.calinv_vcn "
						+" AND b.status_flag='A' AND c.calinv_vcn=?1 AND (c.calinv_vcn,c.calinv_amendment_number) IN (select b1.calinv_vcn,max(b1.calinv_amendment_number) FROM CALINVEBean b1 "
						+"GROUP BY b1.calinv_vcn)");
						
				query4.setParameter(1,bean.getCalinv_vcn());
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
					if(bean.getZone_id()!=null)
					{
						if(bean.getZone_id().equalsIgnoreCase("ZONE/2"))
						{
							query4ForZoneB = em.createQuery("SELECT c FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
						
							query4ForZoneB.setParameter(1,bean.getCalinv_vcn());
								    	
					    	ArrayList<CALINVEBean> calinvList=(ArrayList<CALINVEBean>) query4ForZoneB.getResultList();
					    	if(calinvList.size()>0)
					    	{
					    		CALINVEBean calinv=calinvList.get(0);
					    		eta=calinv.getExpected_arrival_date_s();
					    		etd=calinv.getExpected_departure_date_s();
					    		if(eta!=null&&etd!=null)
					    		{
					    			bean.setExpected_arrival_date_s(eta);
					    			bean.setExpected_departure_date_s(etd);
					    			
					    		}
					    	}
						}
					}
// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //	
		    	query4.setParameter(1,bean.getCalinv_vcn());
		    	ArrayList<BermanApplicationHdrEBean> bermanList=(ArrayList<BermanApplicationHdrEBean>) query4.getResultList();
		    	if(bermanList.size()>0)
		    	{
		    		BermanApplicationHdrEBean berman=bermanList.get(0);
		    		eta=berman.getExpected_date_of_arrival_s();
		    		etd=berman.getExpected_date_of_departure_s();
		    		if(eta!=null&&etd!=null)
		    		{
		    			bean.setExpected_arrival_date_s(eta);
		    			bean.setExpected_departure_date_s(etd);
		    			
		    		}
		    		bean.setName_of_master(berman.getName_of_master());
		    		bean.setNext_port_of_call(berman.getNext_port_of_call());
		    		query9.setParameter(1, berman.getNext_port_of_call());
					ArrayList<String> portNameList = (ArrayList<String>) query9.getResultList();
		    		if(portNameList.size()>0)
		    			bean.setNext_port_of_call_name(portNameList.get(0));
		    		
		    		
		    		query8.setParameter(1, berman.getBerman_document_number());
		    		query8.setParameter(2, berman.getBerman_ammendment_number());
		    		ArrayList<String> berthList=(ArrayList<String>) query8.getResultList();
		    		if(berthList.size()>0)
		    			bean.setSpecfic_berth(berthList.get(0));
		    		
// Priyanka added as per instruction of suvashis da @ 07.06.2013 : starts //		    		
		    		queryForBerth.setParameter(1, bean.getSpecfic_berth());
		    		ArrayList<String> berthName=(ArrayList<String>) queryForBerth.getResultList();
		    		if(berthName.size()>0)
		    			bean.setSpecficBerthName(berthName.get(0));
// Priyanka added as per instruction of suvashis Da @ 07.06.2013 : ends //
		    		
		    		bean.setDraft_fwd_meter(berman.getDraft_fwd_meter());
		    		bean.setDraft_aft_meter(berman.getDraft_aft_meter());
		    		bean.setSailing_draft_aft(berman.getSailing_draft_aft());
		    		bean.setSailing_draft_fwd(berman.getSailing_draft_fwd());
		    		bean.setBerman_document_number(berman.getBerman_document_number());
		    		bean.setBerman_ammendment_number(berman.getBerman_ammendment_number());
		    	}
				ArrayList<VesselProfileEBean> certificateList=(ArrayList<VesselProfileEBean>)query5.getResultList();
		    	if(certificateList.size()>0)
		    	{
		    		VesselProfileEBean profile=	certificateList.get(0);
		    		bean.setShip_registry_cert_number(profile.getShip_registry_cert_number());
		    		if(profile.getShip_registry_validity_date_s()!=null && profile.getShip_registry_validity_date_s().trim().length()>0)
		    		bean.setShip_registry_validity_date(profile.getShip_registry_validity_date_s());
		    		bean.setSafety_mgmt_certificate(profile.getSafety_mgmt_certificate());
		    		bean.setSafety_mgmt_cert_validity_date(profile.getSafety_mgmt_cert_validity_date_s());
		    		
		    	}    	
		    	
//		    	ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
		    	
		    	ArrayList<VesselInfoViewEBean> vslVw=(ArrayList<VesselInfoViewEBean>) query1.getResultList();
		    	if(vslVw.size()>0)
		    	{
		    		VesselInfoViewEBean vw=	vslVw.get(0);
			    	
		    		bean.setAgency_code(vw.getParty_cd()); // added by priyanka as per instruction of suvashis da
		    		bean.setShippingAgNm(vw.getAgent_name()); // added by priyanka as per instruction of suvashis da
		    		
		    		bean.setLine_mlo_code(vw.getLine_code()); // added by priyanka as per instruction of suvashis da
		    		bean.setAgentName2(vw.getLine_agent_nm()); // added by priyanka as per instruction of suvashis da
			    	
		    		bean.setVslName(vw.getVessel_name());
		    		
		    		bean.setAllotedDt(vw.getReg_dt());
		    		bean.setAllotedDt_s(vw.getReg_dt_s());
		    		
//		    	else
//		    		bean.setVslName("NA");
		    	}
		    	
		    	
		    	Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
		    	queryShAg.setParameter(1,bean.getAgent_code());
		    	ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
	    		if(shAg.size()>0)
	    		{
	    			bean.setShippingAgNm(shAg.get(0));
	    			
	    			/* Achintya Start - 09102013 
	    			 * Type of Change: Set Agent Name, so that Agent Name should display on Edit Page.
	    			 * Reason for Change: To resolve the issue. 
	    			 * Ref. Issue ID: VS09OCT13_0039 */
	    			bean.setAgentName(shAg.get(0));
	    			/* Achintya Start - 09102013 */
	    		}
	    		
	    		Query queryLineAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
	    		queryLineAg.setParameter(1,bean.getLine_mlo_code());
		    	ArrayList<String> LnAg=(ArrayList<String>) queryLineAg.getResultList();
	    		if(LnAg.size()>0)
	    		{
	    			bean.setAgentName2(LnAg.get(0));
	    		}
	    		
		    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
		    	if(descript.size()!=0)
		    	bean.setDescript(descript.get(0));
		    	else
		    		bean.setDescript(" ");
		    	
		    	ArrayList<String> priority=(ArrayList<String>) query3.getResultList();
		    	if(priority.size()!=0)
		    	bean.setBerthingPriority(priority.get(0));
//		    	else
//		    		bean.setBerthingPriority(" ");
		    	
		    	// Priyanka Added
//		    	ArrayList<String> mvMt=(ArrayList<String>) query11.getResultList();
//		    	if(mvMt.size()>0)
//		    	bean.setMtMv(mvMt.get(0));
//		    	else
//		    		bean.setMtMv("MV");
		    	
		    //	bean.setStatus_flag("N");
		    	
		    	//listFinal.add(bean);
		    	
		    	//************* to display the vessel no on page (Nivedita)
				Query query10=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
				query10.setParameter(1, bean.getCalinv_vcn());
		    	@SuppressWarnings("unchecked")
				ArrayList<String> VsNum_List=(ArrayList<String>) query10.getResultList();
		    	if(VsNum_List.size() != 0){
		    		bean.setVessel_no(VsNum_List.get(0));
		    	}
		    	//*************to display the vessel no on page (Nivedita)
		    	
		   // }
	}catch(Exception e)
	{
		e.printStackTrace();
	}
return bean;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object populateCargoDtl(Object ob)
	{
		String param=(String) ob;
		String qc= " Select a.SV_AGENT,a.IMP_EXP,a.CARGO_DESC,a.TOT_CAR_TONN  from VS_BERMAN_CAR_RPTVW a "+
	               "  where a.vcn=?1 ";
		System.out.println("sql01--"+qc);
		Query queryc = em.createNativeQuery(qc);
		queryc.setParameter(1, param);
		ArrayList<Object> cargoList= (ArrayList<Object>) queryc.getResultList();
		ArrayList<CALINVEBean> list = new ArrayList<CALINVEBean>();
		
		for(int i=0;i<cargoList.size();i++){
			
			CALINVEBean cargolistEBean = new CALINVEBean();
			cargolistEBean=(CALINVEBean)ModelUtil.getObjectFromObjecArrayOfString((Object[])cargoList.get(i),new String[]{"svagent","imp_exp","cargodesc","ton"},CALINVEBean.class.getName());

		    list.add(cargolistEBean);
		}
		
		return list;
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
	
	
	
	// Priyanka added @ 26-06-2014 for voyage registration approval page :starts //
	
		@SuppressWarnings("unchecked")
		@Override
		public Object getCombineRecordsByPkForVoyageApproval(Object obj) {
			CALINVEBean bean = new CALINVEBean();
			String[] pkValArry=(String[])obj;
			bean = em.find(CALINVEBean.class,new CALINVPk(pkValArry[0],pkValArry[1]));
			String cargoDesc=bean.getCargo_desc();
			
	    	Query qry= em.createQuery("select c.cargo_cd_desc from CargoEBean c where c.pcs_cargo_cd=?1");
	    	qry.setParameter(1, cargoDesc);
	    	ArrayList<Object> cargoDescList=(ArrayList<Object>) qry.getResultList();
	    	if(cargoDescList.size()>0)
	    	{
	    		String cargo_cd_desc = cargoDescList.get(0).toString();
	    		bean.setCargo_cd_desc(cargo_cd_desc);
	    	}

	    	Query qforstatusForeignCoastalFlg= em.createNativeQuery("select decode(prev_status,'C', 'Coastal','F','Foreign') from VS_VOYAGE_CONVT_VW where calinv_vcn=?1");
	    	qforstatusForeignCoastalFlg.setParameter(1, pkValArry[0]);
	    	ArrayList<Object> statusForeignCoastalFlgList=(ArrayList<Object>) qforstatusForeignCoastalFlg.getResultList();
	    	if(statusForeignCoastalFlgList.size()>0)
	    	{
	    		String statusForeignCoastalFlg = statusForeignCoastalFlgList.get(0).toString();
	    		bean.setStatus_foreign_coastal(statusForeignCoastalFlg);
	    	}

	    	
			Query query1 = em.createQuery("SELECT v  FROM VesselInfoViewEBean v where v.calinv_vcn=?1");
			Query query2 = em.createQuery("SELECT v.descript FROM PortOprTabDetails8025ViewEBean v where v.field_code=?1");
			Query query3 = em.createQuery("	select t.descript FROM  TabDetPCSEBean t where t.tabtype=?1 and t.field_code=?2");
//			Query query4 = em.createQuery("SELECT b FROM  BermanApplicationHdrEBean b,CALINVEBean c WHERE b.berman_vcn=c.calinv_vcn "
//					+" AND b.status_flag='A' AND c.calinv_vcn=?1 AND (c.calinv_vcn,c.calinv_amendment_number) IN (select b1.calinv_vcn,max(b1.calinv_amendment_number) FROM CALINVEBean b1 "
//					+"GROUP BY b1.calinv_vcn)");
			
			
			Query query5=em.createQuery("SELECT a "
					+"FROM VesselProfileEBean a, InsurenceEBean b "
					+"Where  a.vespro_document_number =  b.vespro_document_number "
					+"And a.vespro_amendment_number = b.vespro_amendment_number "
					+"and a.imo_number=?1");//Added by Soumita on 26-06-2018;
			
			
			
			Query query6=em.createQuery("SELECT v FROM VesselProfileEBean v WHERE v.imo_number=?1");
			
//			Query query7=em.createQuery("SELECT b "
//					+"FROM VesselProfileEBean a, InsurenceEBean b "
//					+"Where  a.vespro_document_number =  b. vespro_document_number "
//					+"And a. vespro_amendment_number = b. vespro_amendment_number");
			
			
	// Priyanka commented as per instruction of suvashis Da @ 07.06.2013 //				
//			Query query8=em.createNativeQuery("SELECT b.BERTH FROM vs_td_berman_berth_pcs b where b.BERMAN_DOCUMENT_NUMBER=?1 AND b.BERMAN_AMMENDMENT_NUMBER=?2");
	// Priyanka added as per instruction of suvashis Da @ 07.06.2013 :starts //	
			Query query8=em.createNativeQuery("SELECT b.LOCATION_CD FROM vs_td_berman_berth_pcs b where b.BERMAN_DOCUMENT_NUMBER=?1 AND b.BERMAN_AMMENDMENT_NUMBER=?2");
			Query queryForBerth=em.createNativeQuery("SELECT b.MAN_LOC_CD FROM VS_MH_LOCMASTER b where b.LOCATION_CD =?1 ");
	// Priyanka added as per instruction of suvashis Da @ 07.06.2013 :ends //	
			
			Query query9 = em.createQuery("SELECT p.port_nm "
								+"FROM  PortEBean p "
								+"WHERE p.port_cd=?1");
					
//			Query query11 = em.createQuery("SELECT v.mt_mv FROM VesselProfileEBean v where v.calinv_vcn=?1");	//priyanka added
					
			
			try{
				
			    	
			    	query1.setParameter(1,bean.getCalinv_vcn());
			    	query2.setParameter(1, bean.getPurpose_of_visit());
			    	query3.setParameter(1, "4037");
			    	query3.setParameter(2, bean.getBerthing());
			    	
//			    	query11.setParameter(1,bean.getCalinv_vcn());//priyanka added
			    	query5.setParameter(1, bean.getImo_number());//Added by Soumita on 26-06-2018;
			    	query6.setParameter(1, bean.getImo_number());
			    	ArrayList<VesselProfileEBean> vesselProfileList=(ArrayList<VesselProfileEBean>) query6.getResultList();
			    	VesselProfileEBean vesselProfile=new VesselProfileEBean();
			    	if(vesselProfileList.size()>0)
			    	{
			    		vesselProfile=	vesselProfileList.get(0);
			    		bean.setLoa_meter(vesselProfile.getLoa_meter());
			    		bean.setGrt_mt(vesselProfile.getGrt_mt());
			    		bean.setNrt_mt(vesselProfile.getNrt_mt());
			    		bean.setDwt_mt(vesselProfile.getDwt_mt());
			    		bean.setBeam_meter(vesselProfile.getBeam_meter());
			    		bean.setAgency_code(vesselProfile.getAgency_code());
			    		bean.setVespro_amendment_number(vesselProfile.getVespro_amendment_number());
			    		bean.setVespro_document_number(vesselProfile.getVespro_document_number());
			    		bean.setReduce_grt(vesselProfile.getReduced_grt_mt());
			    		bean.setStevedores_agent_name(vesselProfile.getAgency_name());// added by priyanka as per instruction of suvashis da
//			    		bean.setShippingAgNm(vesselProfile.getAgency_name()); // added by priyanka as per instruction of suvashis da
			    		bean.setNationality_of_the_vessel_name(vesselProfile.getNationality_of_the_vessel_name()); // added by priyanka as per instruction of suvashis da
			    		bean.setNationality_of_the_vessel(vesselProfile.getNationality_of_the_vessel()); // added by priyanka as per instruction of suvashis da
			    		bean.setMtMv(vesselProfile.getMt_mv());
			    	}
			    	
	// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
					Query query7=em.createQuery("SELECT b.pi_insurance_valid_upto "
							+"FROM InsurenceEBean b "
							+"Where  b.vespro_document_number =  ?1 "
							+"And b. vespro_amendment_number = ?2");
					query7.setParameter(1, vesselProfile.getVespro_document_number());	
					query7.setParameter(2, vesselProfile.getVespro_amendment_number());	
					
//					ArrayList<InsurenceEBean> insuranceValidUptoList=(ArrayList<InsurenceEBean>)query7.getResultList();
			    	ArrayList<Object> insuranceValidUptoList=(ArrayList<Object>)query7.getResultList();
			    	if(insuranceValidUptoList.size()>0)
			    		bean.setPi_insurance_valid_upto(ModelUtil.dateTimeYYYYToString((Date)insuranceValidUptoList.get(0)));
					
	// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //
			    	
			    	
			    	String eta=null;
			    	String etd=null;
	// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
			    	Query query4=null;
			    	Query query4ForZoneB=null;		
	// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //	
			    	query4 = em.createQuery("SELECT b FROM  BermanApplicationHdrEBean b,CALINVEBean c WHERE b.berman_vcn=c.calinv_vcn "
							+" AND b.status_flag='A' AND c.calinv_vcn=?1 AND (c.calinv_vcn,c.calinv_amendment_number) IN (select b1.calinv_vcn,max(b1.calinv_amendment_number) FROM CALINVEBean b1 "
							+"GROUP BY b1.calinv_vcn)");
							
					query4.setParameter(1,bean.getCalinv_vcn());
	// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :starts //	
						if(bean.getZone_id()!=null)
						{
							if(bean.getZone_id().equalsIgnoreCase("ZONE/2"))
							{
								query4ForZoneB = em.createQuery("SELECT c FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
							
								query4ForZoneB.setParameter(1,bean.getCalinv_vcn());
									    	
						    	ArrayList<CALINVEBean> calinvList=(ArrayList<CALINVEBean>) query4ForZoneB.getResultList();
						    	if(calinvList.size()>0)
						    	{
						    		CALINVEBean calinv=calinvList.get(0);
						    		eta=calinv.getExpected_arrival_date_s();
						    		etd=calinv.getExpected_departure_date_s();
						    		if(eta!=null&&etd!=null)
						    		{
						    			bean.setExpected_arrival_date_s(eta);
						    			bean.setExpected_departure_date_s(etd);
						    			
						    		}
						    	}
							}
						}
	// Priyanka added as per instruction of suvashis Da @ 25.06.2013 :ends //	
			    	query4.setParameter(1,bean.getCalinv_vcn());
			    	ArrayList<BermanApplicationHdrEBean> bermanList=(ArrayList<BermanApplicationHdrEBean>) query4.getResultList();
			    	if(bermanList.size()>0)
			    	{
			    		BermanApplicationHdrEBean berman=bermanList.get(0);
			    		eta=berman.getExpected_date_of_arrival_s();
			    		etd=berman.getExpected_date_of_departure_s();
			    		if(eta!=null&&etd!=null)
			    		{
			    			bean.setExpected_arrival_date_s(eta);
			    			bean.setExpected_departure_date_s(etd);
			    			
			    		}
			    		bean.setName_of_master(berman.getName_of_master());
			    		bean.setNext_port_of_call(berman.getNext_port_of_call());
			    		query9.setParameter(1, berman.getNext_port_of_call());
						ArrayList<String> portNameList = (ArrayList<String>) query9.getResultList();
			    		if(portNameList.size()>0)
			    			bean.setNext_port_of_call_name(portNameList.get(0));
			    		
			    		
			    		query8.setParameter(1, berman.getBerman_document_number());
			    		query8.setParameter(2, berman.getBerman_ammendment_number());
			    		ArrayList<String> berthList=(ArrayList<String>) query8.getResultList();
			    		if(berthList.size()>0)
			    			bean.setSpecfic_berth(berthList.get(0));
			    		
	// Priyanka added as per instruction of suvashis da @ 07.06.2013 : starts //		    		
			    		queryForBerth.setParameter(1, bean.getSpecfic_berth());
			    		ArrayList<String> berthName=(ArrayList<String>) queryForBerth.getResultList();
			    		if(berthName.size()>0)
			    			bean.setSpecficBerthName(berthName.get(0));
	// Priyanka added as per instruction of suvashis Da @ 07.06.2013 : ends //
			    		
			    		bean.setDraft_fwd_meter(berman.getDraft_fwd_meter());
			    		bean.setDraft_aft_meter(berman.getDraft_aft_meter());
			    		bean.setSailing_draft_aft(berman.getSailing_draft_aft());
			    		bean.setSailing_draft_fwd(berman.getSailing_draft_fwd());
			    		bean.setBerman_document_number(berman.getBerman_document_number());
			    		bean.setBerman_ammendment_number(berman.getBerman_ammendment_number());
			    	}
					ArrayList<VesselProfileEBean> certificateList=(ArrayList<VesselProfileEBean>)query5.getResultList();
			    	if(certificateList.size()>0)
			    	{
			    		VesselProfileEBean profile=	certificateList.get(0);
			    		bean.setShip_registry_cert_number(profile.getShip_registry_cert_number());
			    		if(profile.getShip_registry_validity_date_s()!=null && profile.getShip_registry_validity_date_s().trim().length()>0)
			    		bean.setShip_registry_validity_date(profile.getShip_registry_validity_date_s());
			    		bean.setSafety_mgmt_certificate(profile.getSafety_mgmt_certificate());
			    		bean.setSafety_mgmt_cert_validity_date(profile.getSafety_mgmt_cert_validity_date_s());
			    		
			    	}    	
			    	
//			    	ArrayList<String> vesselName=(ArrayList<String>) query1.getResultList();
			    	
			    	ArrayList<VesselInfoViewEBean> vslVw=(ArrayList<VesselInfoViewEBean>) query1.getResultList();
			    	if(vslVw.size()>0)
			    	{
			    		VesselInfoViewEBean vw=	vslVw.get(0);
				    	
			    		bean.setAgency_code(vw.getParty_cd()); // added by priyanka as per instruction of suvashis da
			    		bean.setShippingAgNm(vw.getAgent_name()); // added by priyanka as per instruction of suvashis da
			    		
			    		bean.setLine_mlo_code(vw.getLine_code()); // added by priyanka as per instruction of suvashis da
			    		bean.setAgentName2(vw.getLine_agent_nm()); // added by priyanka as per instruction of suvashis da
				    	
			    		bean.setVslName(vw.getVessel_name());
			    		
			    		bean.setAllotedDt(vw.getReg_dt());
			    		bean.setAllotedDt_s(vw.getReg_dt_s());
			    		
//			    	else
//			    		bean.setVslName("NA");
			    	}
			    	
			    	
			    	Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
			    	queryShAg.setParameter(1,bean.getAgent_code());
			    	ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
		    		if(shAg.size()>0)
		    		{
		    			bean.setShippingAgNm(shAg.get(0));
		    			
		    			/* Achintya Start - 09102013 
		    			 * Type of Change: Set Agent Name, so that Agent Name should display on Edit Page.
		    			 * Reason for Change: To resolve the issue. 
		    			 * Ref. Issue ID: VS09OCT13_0039 */
		    			bean.setAgentName(shAg.get(0));
		    			/* Achintya Start - 09102013 */
		    		}
		    		
		    		Query queryLineAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
		    		queryLineAg.setParameter(1,bean.getLine_mlo_code());
			    	ArrayList<String> LnAg=(ArrayList<String>) queryLineAg.getResultList();
		    		if(LnAg.size()>0)
		    		{
		    			bean.setAgentName2(LnAg.get(0));
		    		}
		    		
			    	ArrayList<String> descript=(ArrayList<String>) query2.getResultList();
			    	if(descript.size()!=0)
			    	bean.setDescript(descript.get(0));
			    	else
			    		bean.setDescript(" ");
			    	
			    	ArrayList<String> priority=(ArrayList<String>) query3.getResultList();
			    	if(priority.size()!=0)
			    	bean.setBerthingPriority(priority.get(0));
//			    	else
//			    		bean.setBerthingPriority(" ");
			    	
			    	// Priyanka Added
//			    	ArrayList<String> mvMt=(ArrayList<String>) query11.getResultList();
//			    	if(mvMt.size()>0)
//			    	bean.setMtMv(mvMt.get(0));
//			    	else
//			    		bean.setMtMv("MV");
			    	
			    //	bean.setStatus_flag("N");
			    	
			    	//listFinal.add(bean);
			    	
			    	//************* to display the vessel no on page (Nivedita)
					Query query10=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
					query10.setParameter(1, bean.getCalinv_vcn());
			    	@SuppressWarnings("unchecked")
					ArrayList<String> VsNum_List=(ArrayList<String>) query10.getResultList();
			    	if(VsNum_List.size() != 0){
			    		bean.setVessel_no(VsNum_List.get(0));
			    	}
			    	//*************to display the vessel no on page (Nivedita)
			    	
			   // }
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	return bean;
		}
		
		
		@SuppressWarnings("unchecked")
		@Override
		public Object getPreviousRecordByVcnAndAmendmentForVoyageApproval(String vcnNo, String amn) {	
			 Query query = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number BETWEEN ?2 AND ?3  ORDER BY c.calinv_amendment_number DESC");
			 Query query1 = em.createQuery("	select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");

			 	query.setParameter(1, vcnNo);
				query.setParameter(2, "1");
				query.setParameter(3, amn);
				ArrayList<Object> resultList=new ArrayList<Object>();
				List<CALINVEBean> calinvLists=(ArrayList<CALINVEBean>)query.getResultList();
				
				for(CALINVEBean bean:calinvLists)
				{
					if(Integer.parseInt(bean.getCalinf_amendment_number())>0)
					{
						bean.setApprovalStatus("Approve");
					}
					else
						bean.setApprovalStatus("Reject");
					
					//Priyanka starts for showing agent name in grid //		
					Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
			    	
				 	queryShAg.setParameter(1,bean.getAgent_code());
			    	ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
			 		if(shAg.size()>0)
			 		{
			 			bean.setShippingAgNm(shAg.get(0));
			 		}
			 		
			 		Query queryStAg=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
			 		queryStAg.setParameter(1, bean.getImo_number());
			    	ArrayList<Object> StAgList=(ArrayList<Object>) queryStAg.getResultList();
			    	if(StAgList.size() != 0){
			    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) StAgList.get(0);
			    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
			    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
			    	}
			 		
			 		//Priyanka ends for showing agent name in grid //	
			 		
					query1.setParameter(1, bean.getVessel_type());
					ArrayList<String> vslTypeNameList=(ArrayList<String>) query1.getResultList();
			    	if(vslTypeNameList.size()>0)
			    		bean.setVessel_type_name(vslTypeNameList.get(0));
					
			    	//************* to display the vessel no on page (Nivedita)
					Query query10=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
					query10.setParameter(1, bean.getCalinv_vcn());
			    	@SuppressWarnings("unchecked")
					ArrayList<String> VsNum_List=(ArrayList<String>) query10.getResultList();
			    	if(VsNum_List.size() != 0){
			    		bean.setVessel_no(VsNum_List.get(0));
			    	}
			    	
			    	
			    	//aDDING code for Country Flag , Stevedores Agent  , Required From Date //Nivedita
			    	//Query query10=em.createNativeQuery("SELECT b.NATIONALITY_OF_THE_VESSEL FROM VS_TH_VESPRO_VESSEL_DETAILS b where b.IMO_NUMBER =?1");
			    	Query query13=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
			    	query13.setParameter(1, bean.getImo_number());
			    	//ArrayList<String> country_flag_List=(ArrayList<String>) query10.getResultList();
			    	ArrayList<Object> country_flag_List=(ArrayList<Object>) query13.getResultList();
			    	if(country_flag_List.size() != 0){
			    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) country_flag_List.get(0);
			    		bean.setNationality_of_the_vessel(vesselProfileEBean.getNationality_of_the_vessel());
			    		bean.setNationality_of_the_vessel_name(vesselProfileEBean.getNationality_of_the_vessel_name());
			    	}
			    	
			    	//Query query11=em.createNativeQuery("SELECT b.AGENCY_CODE FROM VS_TH_VESPRO_VESSEL_DETAILS b where b.IMO_NUMBER =?1");
			    	Query query11=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
			    	query11.setParameter(1, bean.getImo_number());
			    	ArrayList<Object> agency_code_List=(ArrayList<Object>) query11.getResultList();
			    	if(agency_code_List.size() != 0){
			    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) agency_code_List.get(0);
			    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
			    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
			    	}
			    	
			    	Query query12=em.createQuery("SELECT b FROM BermanApplicationHdrEBean b where b.berman_vcn =?1");
			    	query12.setParameter(1, bean.getCalinv_vcn());
			    	ArrayList<Object> expDt_List=(ArrayList<Object>) query12.getResultList();

			    	if(expDt_List.size() != 0){
				    	BermanApplicationHdrEBean bermanApplicationHdrObj  = (BermanApplicationHdrEBean) expDt_List.get(0);
			    		System.out.println("Berthing Date str: "+bermanApplicationHdrObj.getExpected_date_of_berthing_s());
			    		System.out.println("Berthing Date : "+bermanApplicationHdrObj.getExpected_date_of_berthing());
			    		String expected_date_of_berthing = String.valueOf(expDt_List.get(0));
			    		bean.setExpected_date_of_berthing(bermanApplicationHdrObj.getExpected_date_of_berthing());
			    		bean.setExpected_date_of_berthing_s(bermanApplicationHdrObj.getExpected_date_of_berthing_s());
			    	}
			    	
			    	//aDDING code for Country Flag , Stevedores Agent  , Required From Date //Nivedita
			    	//*************to display the vessel no on page (Nivedita)
			    	
					resultList.add(bean);
					
				}
				return resultList;
		/*Session session = (Session)em.getDelegate();
	    Criteria criteria = session.createCriteria(CALINVEBean.class);
	   criteria.add(Restrictions.and(Restrictions.eq("calinv_vcn", vcnNo), Restrictions.lt("calinv_amendment_number",amn)));
	   return (ArrayList<Object>) criteria.list();*/
		}
		
		
		@SuppressWarnings("unchecked")
		@Override
		public Object getPreviousRecordByVcnForShowGridForVoyageApproval(String vcn) {
			Query query = em  
				.createQuery("SELECT max(c.calinv_amendment_number) "
						+ " FROM CALINVEBean c WHERE c.calinv_vcn=?1 ");
		
				query.setParameter(1, vcn);
				List<Integer>  rec=query.getResultList();
				
				
				 Query query1 = em.createQuery("select c  from CALINVEBean c where c.calinv_vcn=?1 and c.calinv_amendment_number BETWEEN ?2 AND ?3   ORDER BY c.calinv_amendment_number DESC");		
					query1.setParameter(1, vcn);
					query1.setParameter(2, "1");
					query1.setParameter(3, rec.get(0));	
						
						 
				 ArrayList<Object> resultList=new ArrayList<Object>();
					List<CALINVEBean> calinvLists=(ArrayList<CALINVEBean>)query1.getResultList();
					
					for(CALINVEBean bean:calinvLists)
					{
								if(Integer.parseInt(bean.getCalinf_amendment_number())>0)
								{
									bean.setApprovalStatus("Approve");
								}
								else
									bean.setApprovalStatus("Reject");
								
								resultList.add(bean);
								
							
							Query queryForVslType = em.createQuery(" select t.vsl_type_name FROM  VesselTypeEBean t where t.vsl_type_cd=?1");
							queryForVslType.setParameter(1, bean.getVessel_type()); 
										@SuppressWarnings("unchecked")
										ArrayList<String> vslTypeNameList=(ArrayList<String>) queryForVslType.getResultList();
							 		    	if(vslTypeNameList.size()>0)
							 		    		bean.setVessel_type_name(vslTypeNameList.get(0));
							                     

							 Query queryForVslNo=em.createQuery("SELECT b.vessel_no FROM VesselInfoViewEBean b where b.calinv_vcn =?1");
			 			     queryForVslNo.setParameter(1, bean.getCalinv_vcn());
						 		    	@SuppressWarnings("unchecked")
						 				ArrayList<String> VsNoList=(ArrayList<String>) queryForVslNo.getResultList();
							 		    	if(VsNoList.size() != 0){
							 		    		bean.setVessel_no(VsNoList.get(0));
							 		    	}

							 Query queryForAgNm=em.createQuery("SELECT b FROM VesselProfileEBean b where b.imo_number =?1");
							 queryForAgNm.setParameter(1, bean.getImo_number());
										 @SuppressWarnings("unchecked")
										 ArrayList<Object> agencyList=(ArrayList<Object>) queryForAgNm.getResultList();
							 		    	if(agencyList.size() != 0){
							 		    		VesselProfileEBean vesselProfileEBean = (VesselProfileEBean) agencyList.get(0);
							 		    		bean.setStevedores_agent(vesselProfileEBean.getAgency_code());
							 		    		bean.setStevedores_agent_name(vesselProfileEBean.getAgency_name());
							 		    	}
							 		    	
			 		    	 Query queryShAg = em.createQuery("SELECT a.agent_nm FROM AgentRegistrationEBean a where a.party_cd=?1");
					    	 queryShAg.setParameter(1,bean.getAgent_code());
							    	 @SuppressWarnings("unchecked")
							    	 ArrayList<String> shAg=(ArrayList<String>) queryShAg.getResultList();
							 		 if(shAg.size()>0)
							 		 {
							 		 	bean.setShippingAgNm(shAg.get(0));
							 		 }
						}
							
								 return resultList;
								 
				/*Session session = (Session)em.getDelegate();
			    Criteria criteria = session.createCriteria(CALINVEBean.class);
			   criteria.add(Restrictions.and(Restrictions.eq("calinv_vcn", vcn), Restrictions.lt("calinv_amendment_number",rec.get(0))));
			   return (ArrayList<Object>) criteria.list();*/
				
		}		
		
	// Priyanka added @ 26-06-2014 for voyage registration approval page : end //	
		
	}

