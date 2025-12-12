package model.vessel.transaction.berthPilotageMovementMod;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import model.util.ModelUtil;
import model.vessel.transaction.vesselEndorsement.VesselEndorsementEBean;


/**
 * Session Bean implementation class BerthPlanningSBean
 */
@Stateless
public class BerthPilotageMovementModSBean implements BerthPilotageMovementModSBeanRemote,BerthPilotageMovementModSBeanLocal{
	
	/**
     * Default constructor. 
     */
	
	@PersistenceContext
	EntityManager em;
	
	ModelUtil modelUtil = new ModelUtil();
   
	public BerthPilotageMovementModSBean() {
        // TODO Auto-generated constructor stub
    }

//	@Override
//	public Object lookUpVesselNumber(Object ob) {
//		// TODO Auto-generated method stub
//		
//		String zonefiltr=ob.toString();
//		
//		String s="Select vw.VESSEL_NO, " +" vw.IMO_NUMBER, to_char(vw.anchorage_dt,'dd-mm-rrrr hh24:mi'),to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') ,"+
//				 "to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, " +
//				 "(select decode(conv.PREV_STATUS,'C','Coastal','Foreign') from VS_VOYAGE_CONVT_VW conv where conv.VSL_NO = vw.VESSEL_NO) as STATUS, " +
//				 "vw.VOYAGE_NUMBER, " +
//				 "to_char(vw.ANCHORAGE_DT,'dd-mm-rrrr hh24:mi')," +
//				 "vw.GRT_MT, " +
//				 "vw.CARGO_DESC, " +
//				 "to_char(vw.BERTHING_DATE,'dd-mm-rrrr hh24:mi'), "+ 
//				 "(select to_char(sout.SAILED_DATE,'dd-mm-rrrr hh24:mi') from VS_T_SAIL_OUT sout where sout.VESSEL_NO = vw.VESSEL_NO) as SAIL_DATE, "+
//				 "(select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
//				 "(select to_char(CONV_DATE,'dd-mm-rrrr hh24:mi') from VS_VOYAGE_CONVT_VW conv where conv.VSL_NO = vw.VESSEL_NO) as VSL_CONVT_DATE , "+
//				 " (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
//				 " (Select decode(iw.DIRECT_BERTH_FLAG,'Y','Yes',' ') from VS_T_IW_PILOTAGE_CERTF iw where iw.VESSEL_NO = vw.VESSEL_NO and iw.DIRECT_BERTH_FLAG='Y') as DIRECT_BERTH, "+
//				 "(Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
//				 " select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/6','ST/24'))) as ANC_HOUR, "+
//				 " (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
//				 " select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/19'))) as LIGHTENING_HOUR, "+
////				 " (Select calc.ENTRY_SL_NO from VS_T_BILL_INTERNAL_CALC calc where calc.VESSEL_NO = vw.VESSEL_NO) as TRIP, "+
////				 " (Select calc.VESSEL_NO from VS_T_BILL_INTERNAL_CALC calc where calc.IMO_NUMBER = vw.IMO_NUMBER and calc.ENTRY_SL_NO = '1') as PREV_VESSEL_NO, "+
////				 " (Select calc.ANCHORAGE_DT from VS_T_BILL_INTERNAL_CALC calc where calc.IMO_NUMBER = vw.IMO_NUMBER and calc.ENTRY_SL_NO = '1') as PREV_ANCHORAGE_DT, "+
//				 " (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
//				 " (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE "+
//				 " from VS_VSINFO_VW vw where nvl(vw.ZONE_ID,'ZONE/1')='"+zonefiltr+"' order by vw.VESSEL_NO desc ";
//		
//					 
//		
//		Query query = em.createNativeQuery(s);
//		@SuppressWarnings("unchecked")
//		ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
//		ArrayList<BerthPilotageMovementModPOJO> list = new ArrayList<BerthPilotageMovementModPOJO>();
//		ArrayList<BerthPilotageMovementModPOJO> finalList = new ArrayList<BerthPilotageMovementModPOJO>();
//		for(int i=0;resultList!=null && i<resultList.size();i++)
//		{
//			BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
//			bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","imoNo","anchorageDt","berthingDt","vessel_name","status","voyageNo","ancDt","grt","cargo","berthDt","sailDt","agentConvDt","voyageConv","voyageCancelledonDate","directBerth","anchorageHours","lighteningHours","importTonnage","exportTonnage"},BerthPilotageMovementModPOJO.class.getName());
//			list.add(bean);	
//			for(int j=i;list!=null && j<list.size();j++)
//			{
//				BerthPilotageMovementModPOJO ebean = (BerthPilotageMovementModPOJO)list.get(i);
//				String imoNo=ebean.getImoNo();
//				String vesselNo=ebean.getVessel_no();
//				String anchoragedt_s=ebean.getAnchorageDt();
//				String berthDt=ebean.getBerthDt();
//				Date anchoragedt =null;
//				if((berthDt==null || berthDt.trim().equals("")) &&(anchoragedt_s==null || anchoragedt_s.trim().equals("")) )
//				{
//
//					 s="Select vw.VESSEL_NO, " +" vw.IMO_NUMBER, to_char(vw.anchorage_dt,'dd-mm-rrrr hh24:mi'),to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi'),"+
//							 "to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, " +
//							 "(select decode(conv.PREV_STATUS,'C','Coastal','Foreign') from VS_VOYAGE_CONVT_VW conv where conv.VSL_NO = vw.VESSEL_NO) as STATUS, " +
//							 "vw.VOYAGE_NUMBER, " +
//							 "to_char(vw.ANCHORAGE_DT,'dd-mm-rrrr hh24:mi')," +
//							 "vw.GRT_MT, " +
//							 "vw.CARGO_DESC, " +
//							 "to_char(vw.BERTHING_DATE,'dd-mm-rrrr hh24:mi'), "+ 
//							 "(select to_char(sout.SAILED_DATE,'dd-mm-rrrr hh24:mi') from VS_T_SAIL_OUT sout where sout.VESSEL_NO = vw.VESSEL_NO) as SAIL_DATE, "+
//							 "(select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
//							 "(select to_char(CONV_DATE,'dd-mm-rrrr hh24:mi') from VS_VOYAGE_CONVT_VW conv where conv.VSL_NO = vw.VESSEL_NO) as VSL_CONVT_DATE , "+
//							 " (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
//							 " (Select decode(iw.DIRECT_BERTH_FLAG,'Y','Yes',' ') from VS_T_IW_PILOTAGE_CERTF iw where iw.VESSEL_NO = vw.VESSEL_NO and iw.DIRECT_BERTH_FLAG='Y') as DIRECT_BERTH, "+
//							 "(Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
//							 " select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/6','ST/24'))) as ANC_HOUR, "+
//							 " (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
//							 " select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/19'))) as LIGHTENING_HOUR, "+
//							 " (Select nvl(calc.ENTRY_SL_NO,'1') from VS_T_BILL_INTERNAL_CALC calc where calc.VESSEL_NO = vw.VESSEL_NO) as TRIP, "+
//							 " (Select calc.VESSEL_NO from VS_T_BILL_INTERNAL_CALC calc where calc.IMO_NUMBER = vw.IMO_NUMBER and calc.ENTRY_SL_NO = '1') as PREV_VESSEL_NO, "+
//							 " (Select calc.ANCHORAGE_DT from VS_T_BILL_INTERNAL_CALC calc where calc.IMO_NUMBER = vw.IMO_NUMBER and calc.ENTRY_SL_NO = '1') as PREV_ANCHORAGE_DT, "+
//							 " (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
//							 " (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE "+
//							 " from VS_VSINFO_VW vw where nvl(vw.ZONE_ID,'ZONE/1')='"+zonefiltr+"' order by vw.VESSEL_NO desc ";
//					 
//					    Query query1 = em.createNativeQuery(s);
//					    @SuppressWarnings("unchecked")
//					 	ArrayList<Object> resultList2= (ArrayList<Object>) query1.getResultList();
//						ArrayList<BerthPilotageMovementModPOJO> list2 = new ArrayList<BerthPilotageMovementModPOJO>();
//						
//						for(int k=0;resultList2!=null && k<resultList2.size();k++)
//						{
//							BerthPilotageMovementModPOJO eebean = new BerthPilotageMovementModPOJO();
//							eebean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList2.get(k),new String[]{"vessel_no","imoNo","anchorageDt","berthingDt","vessel_name","status","voyageNo","ancDt","grt","cargo","berthDt","sailDt","agentConvDt","voyageConv","voyageCancelledonDate","directBerth","anchorageHours","lighteningHours","tripNo","previousVesselNo","previousAnchoredDate","importTonnage","exportTonnage"},BerthPilotageMovementModPOJO.class.getName());
//							list2.add(eebean);	
//						}	
//						return list2;
//				}
//				if(anchoragedt_s==null || anchoragedt_s.trim().equals(""))
//				{
//					DateFormat df = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//					try {
//						 anchoragedt =  df.parse(berthDt);
//					} catch (ParseException e1) {
//						// TODO Auto-generated catch block
//						e1.printStackTrace();
//					}
//				}
//				else{
//							DateFormat df = new SimpleDateFormat("dd-MM-yyyy HH:mm");
//							try {
//								
//								 anchoragedt =  df.parse(anchoragedt_s);
//							} catch (ParseException e1) {
//								// TODO Auto-generated catch block
//								e1.printStackTrace();
//							}
//				    }		
//				
//				 java.sql.Date anchorageDt = new java.sql.Date(anchoragedt.getTime());
//				
//				String tripNo=null;
//				String balast=null;
//				String previousVesselNo=null; 
//				Date previousAnchoredDate=null;
//				try{	
//					Connection conn = ModelUtil.getDSConnection();
//					CallableStatement cs = null;
//					cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_PORT_DUES_TRIP_PROC(?,?,?,?,?,?,?)}");
//					//VS_SERVICE_ENDR_CALC_PROC(P_VESSEL_NO VARCHAR2,P_CAL_TYPE CHAR,P_PARTY_CD VARCHAR2,P_TRN_CD OUT VARCHAR2,P_SERVICE_CAT VARCHAR2 DEFAULT NULL)
//					cs.setString(1, vesselNo);
//					cs.setString(2, imoNo);
//					cs.setDate(3, anchorageDt);
//					cs.registerOutParameter(4, Types.VARCHAR);
//					cs.registerOutParameter(5, Types.VARCHAR);
//					cs.registerOutParameter(6, Types.VARCHAR);
//					cs.registerOutParameter(7, Types.DATE);
//					cs.execute();
//					tripNo = cs.getString(4);
//					balast=cs.getString(5);
//					previousVesselNo=cs.getString(6);
//					previousAnchoredDate=cs.getDate(7);
//					cs.close();
//					conn.close();
//				}
//				catch (SQLException e) {
//					// TODO Auto-generated catch block			
//					e.printStackTrace();
//					return new String[] {null,null};
//				}
//				catch(Exception e)
//				{
//					e.printStackTrace();
//					return new String[] {null,null};
//				}
//				
//				ebean.setTripNo(tripNo);
//				ebean.setPreviousVesselNo(previousVesselNo);
//				ebean.setPreviousAnchoredDate(ModelUtil.dateTimeToString(previousAnchoredDate));
//				
//				finalList.add(ebean);
//			}
//			
//			
//				
//		}
//
//		return finalList;
//		
//	}
	@SuppressWarnings("unchecked")
	/*@Override
	public Object lookUpVesselNumber(Object ob) {
		

		//@@@@@@@@@@@@@@@@@@@@@@@@@@ FOR PAGINATION PART :START @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@    
		Object obj[] =(Object[])ob;
		//String zonefiltr=ob.toString();
		String zonefiltr=obj[0].toString();
		String index=obj[1].toString();
		String searchfld=obj[2].toString();
		String searchVal=obj[3].toString();
	    //	int indx = Integer.parseInt(index);
	   //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HAVE TO MAKE SEARCHING FIELD EXACTLY SAME WITH THE FIELD WRITTEN IN QUERY @@@@@@@@@@@@@@@@@@@@@@@@@@
		if(searchfld.equalsIgnoreCase("VOYAGENO"))
		{
			searchfld="voyage_number";
		}
		else if(searchfld.equalsIgnoreCase("VESSEL_NAME"))
		{
			searchfld="vessel_nm";
		}
		else if(searchfld.equalsIgnoreCase("CARGO"))
		{
			searchfld="cargo_desc";
		}
		else if(searchfld.equalsIgnoreCase("GRT"))
		{
			searchfld="grt_mt";
		}
	   //@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ HAVE TO MAKE SEARCHING FIELD EXACTLY SAME WITH THE FIELD WRITTEN IN QUERY @@@@@@@@@@@@@@@@@@@@@@@@@@
		String s="";
		ArrayList<Object> resultList= new ArrayList<Object>();
	
		if(searchfld.equals(""))
		{
//				         s= " Select vw.VESSEL_NO,  vw.IMO_NUMBER, "+
//							" to_char(vw.anchorage_dt,'dd-mm-rrrr hh24:mi') as ANCHORAGE_DT, "+
//							" to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') as BERTH_DT , "+
//							" to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, "+ 
//							" decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS, " +
//							" vw.VOYAGE_NUMBER, "+ 
//							" vw.GRT_MT, "+
//							" vw.CARGO_DESC, "+
//							" to_char(vw.SAILED_DT,'dd-mm-rrrr hh24:mi') as SAIL_DATE, "+
//							" (select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
//							" to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE , "+
//							" (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
//							" vw.DIRECT_BERTH, "+
//							" (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
//							" select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/19'))) as LIGHTENING_HOUR, "+
//							" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
//							" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE, "+
//							" vw.ANC_DIRECT_BERTH_DT "+
//							" from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw "+
//							" where vw.vessel_no = cvw.VSL_NO "+
//							 " and nvl(vw.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' order by vw.VESSEL_NO desc ";

				         s= " Select vw.VESSEL_NO,  vw.IMO_NUMBER, "+
							" to_char(vw.anc_direct_berth_dt,'dd-mm-rrrr hh24:mi') as ANCHORAGE_DT, "+
							" to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') as BERTH_DT , "+
							" to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, "+ 
							" decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS, " +
							" vw.VOYAGE_NUMBER, "+ 
							" vw.GRT_MT, "+
							" vw.CARGO_DESC, "+
							" to_char(vw.SAILED_DT,'dd-mm-rrrr hh24:mi') as SAIL_DATE, "+
							" (select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
							" to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE , "+
							" (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
							" vw.DIRECT_BERTH, "+
							" (select ceil((COMPLETION_DT - COMMENCE_DT)*24) from VS_TH_SERVICE_LIGHTERAGE lg where lg.VESSEL_NO = vw.VESSEL_NO) as LIGHTENING_HOUR, "+
							" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
							" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE, "+
							" vw.ANC_DIRECT_BERTH_DT "+
							" from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw "+
							" where vw.vessel_no = cvw.VSL_NO "+
							 " and nvl(vw.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' order by vw.VESSEL_NO desc ";
		
		}else{
			
//			      s=" Select vw.VESSEL_NO,  vw.IMO_NUMBER, "+
//					" to_char(vw.anchorage_dt,'dd-mm-rrrr hh24:mi') as ANCHORAGE_DT, "+
//					" to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') as BERTH_DT , "+
//					" to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, "+ 
//					" decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS, " +
//					" vw.VOYAGE_NUMBER, "+ 
//					" vw.GRT_MT, "+
//					" vw.CARGO_DESC, "+
//					" to_char(vw.SAILED_DT,'dd-mm-rrrr hh24:mi') as SAIL_DATE, "+
//					" (select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
//					" to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE , "+
//					" (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
//					" vw.DIRECT_BERTH, "+
//					" (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
//					" select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/19'))) as LIGHTENING_HOUR, "+
//					" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
//					" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE, "+
//					" vw.ANC_DIRECT_BERTH_DT "+
//					" from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw "+
//					" where vw.vessel_no = cvw.VSL_NO "+
//					" and nvl(vw.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' " +
//					"AND upper(vw."+searchfld+") LIKE upper('"+searchVal+"') "+
//					"order by vw.VESSEL_NO desc ";

		      s=" Select vw.VESSEL_NO,  vw.IMO_NUMBER, "+
				" to_char(vw.anc_direct_berth_dt,'dd-mm-rrrr hh24:mi') as ANCHORAGE_DT, "+
				" to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') as BERTH_DT , "+
				" to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, "+ 
				" decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS, " +
				" vw.VOYAGE_NUMBER, "+ 
				" vw.GRT_MT, "+
				" vw.CARGO_DESC, "+
				" to_char(vw.SAILED_DT,'dd-mm-rrrr hh24:mi') as SAIL_DATE, "+
				" (select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
				" to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE , "+
				" (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
				" vw.DIRECT_BERTH, "+
				" (select ceil((COMPLETION_DT - COMMENCE_DT)*24) from VS_TH_SERVICE_LIGHTERAGE lg where lg.VESSEL_NO = vw.VESSEL_NO) as LIGHTENING_HOUR, "+				" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
				" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE, "+
				" vw.ANC_DIRECT_BERTH_DT "+
				" from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw "+
				" where vw.vessel_no = cvw.VSL_NO "+
				" and nvl(vw.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' " +
				"AND upper(vw."+searchfld+") LIKE upper('"+searchVal+"') "+
				"order by vw.VESSEL_NO desc ";
		
		}
				   
		                System.out.println("sql :"+s);	
				        String[] params={index,searchfld,searchVal};
				        resultList = ModelUtil.getNativeResultsetLookupPagination(em,s,params);// resultList = ModelUtil.getEQLResultsetLookupPagination(em,s,params); / if eql
	  //@@@@@@@@@@@@@@@@@@@@@@@@@@ FOR PAGINATION PART : ENDS @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@    

						ArrayList<BerthPilotageMovementModPOJO> list = new ArrayList<BerthPilotageMovementModPOJO>();
						for(int i=0;resultList!=null && i<resultList.size();i++)
						{
							BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
							bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),
							new String[]{"vessel_no","imoNo","anchorageDt","berthingDt","vessel_name","status","voyageNo","grt","cargo","sailDt","agentConvDt","voyageConv","voyageCancelledonDate","directBerth","lighteningHours","importTonnage","exportTonnage","ancDt"},BerthPilotageMovementModPOJO.class.getName()); //"anchorageHours",
							
							Date anchoragedt=null;
							String vesselNo =bean.getVessel_no();
							String imoNo =bean.getImoNo();
							
							  if(bean.getAncDt()==null || bean.getAncDt().equals(""))
							  {
								    list.add(bean); 
							  }
							   else	
									{
											DateFormat df = new SimpleDateFormat("yyyy-mm-dd");
											try {
												//System.out.println("Achorage DT: "+ bean.getAncDt());
												 anchoragedt =  df.parse(bean.getAncDt());
											} catch (ParseException e1) {
												// TODO Auto-generated catch block
												e1.printStackTrace();
											}
											 java.sql.Date anchorageDt = new java.sql.Date(anchoragedt.getTime());
											
											String tripNo=null;
											String previousVesselNo=null; 
											Date previousAnchoredDate=null;
											Date previousAnchoredTime=null;
											String dt=null;
											try{	
												Connection conn = ModelUtil.getDSConnection();
												CallableStatement cs = null;
												cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_PORT_DUES_TRIP_PROC(?,?,?,?,?,?,?)}");
												//VS_SERVICE_ENDR_CALC_PROC(P_VESSEL_NO VARCHAR2,P_CAL_TYPE CHAR,P_PARTY_CD VARCHAR2,P_TRN_CD OUT VARCHAR2,P_SERVICE_CAT VARCHAR2 DEFAULT NULL)
												cs.setString(1, vesselNo);
												cs.setString(2, imoNo);
												cs.setDate(3, anchorageDt);
												cs.registerOutParameter(4, Types.VARCHAR);
												cs.registerOutParameter(5, Types.VARCHAR);
												cs.registerOutParameter(6, Types.VARCHAR);
												cs.registerOutParameter(7, Types.DATE);
												cs.execute();
												tripNo = cs.getString(4);
												cs.getString(5);
												previousVesselNo=cs.getString(6);
												previousAnchoredDate=cs.getDate(7);
												if(previousAnchoredDate==null ||previousAnchoredDate.equals("null"))
												{
													dt="";
												}else
												{
													DateFormat df1 = new SimpleDateFormat("dd-MM-yyyy");
													dt =df1.format(previousAnchoredDate);
													previousAnchoredTime=cs.getTime(7);
													dt=dt+" "+(previousAnchoredTime.toString()).substring(0, 5);
													//System.out.println("previousAnchoredDate :" +dt);
												}
												cs.close();
												conn.close();
											}
											catch (SQLException e) {
												// TODO Auto-generated catch block			
												e.printStackTrace();
												return new String[] {null,null};
											}
											catch(Exception e)
											{
												e.printStackTrace();
												return new String[] {null,null};
											}
											
											bean.setTripNo(tripNo);
											bean.setPreviousVesselNo(previousVesselNo);
											bean.setPreviousAnchoredDate(dt);
											list.add(bean);
									}
						}
	
		return list;
	}*/

	/*@Override
	public Object lookUpVesselNumber(Object ob) {
		
		//Object obj[] =(Object[])ob;
		String zonefiltr=ob.toString();
		//String zonefiltr=obj[0].toString();
		//String index=obj[1].toString();
		//int indx = Integer.parseInt(index);

		String s=   " Select vw.VESSEL_NO,  vw.IMO_NUMBER, "+
					" to_char(vw.anchorage_dt,'dd-mm-rrrr hh24:mi') as ANCHORAGE_DT, "+
					" to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') as BERTH_DT , "+
					" to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, "+ 
					" decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS, " +
					" vw.VOYAGE_NUMBER, "+ 
					" vw.GRT_MT, "+
					" vw.CARGO_DESC, "+
					" to_char(vw.SAILED_DT,'dd-mm-rrrr hh24:mi') as SAIL_DATE, "+
					" (select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, "+
					" to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE , "+
					" (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, "+
					" vw.DIRECT_BERTH, "+
					" (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
					" select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/6','ST/24'))) as ANC_HOUR, "+
					" (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( "+
					" select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/19'))) as LIGHTENING_HOUR, "+
					" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, "+
					" (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE, "+
					" vw.ANC_DIRECT_BERTH_DT "+
					" from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw "+
					" where vw.vessel_no = cvw.VSL_NO "+
					 " and nvl(vw.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' order by vw.VESSEL_NO desc ";
		 

		String s="select vw.vessel_no,vw.imo_number,vw.anchorage_dt,vw.berth_dt,vw.vessel_nm,vw.status,vw.voyage_number,vw.grt_mt,vw.cargo_desc, " +
				 "vw.sail_date,vw.agt_convt_date,vw.vsl_convt_date,vw.voy_cancel_dt,vw.direct_berth,vw.anc_hour, " +
				 "vw.lightening_hour,vw.imp_tonnege,vw.exp_tonnege,anc_direct_berth_dt " +
				 "from VS_BERTH_PILOT_MOV_VW vw where nvl(vw.ZONE_ID,'ZONE/1')='"+zonefiltr+"' order by vw.VESSEL_NO desc ";
		
						Query query = em.createNativeQuery(s);
					//	query.setFirstResult(indx);
						@SuppressWarnings("unchecked")
					//	ArrayList<Object> resultList= (ArrayList<Object>) query.setMaxResults(10).getResultList();
						ArrayList<Object> resultList= (ArrayList<Object>) query.getResultList();
						//query.setMaxResults(resultList.size());
						ArrayList<BerthPilotageMovementModPOJO> list = new ArrayList<BerthPilotageMovementModPOJO>();
						for(int i=0;resultList!=null && i<resultList.size();i++)
						{
							BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
							bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),
							new String[]{"vessel_no","imoNo","anchorageDt","berthingDt","vessel_name","status","voyageNo","grt","cargo","sailDt","agentConvDt","voyageConv","voyageCancelledonDate","directBerth","anchorageHours","lighteningHours","importTonnage","exportTonnage","ancDt"},BerthPilotageMovementModPOJO.class.getName());
							
							Date anchoragedt=null;
							String vesselNo =bean.getVessel_no();
							String imoNo =bean.getImoNo();
							
							  if(bean.getAncDt()==null || bean.getAncDt().equals(""))
							  {
								    list.add(bean); 
							  }
							   else	
									{
											DateFormat df = new SimpleDateFormat("dd-MM-yyyy");
											try {
												 anchoragedt =  df.parse(bean.getAncDt());
											} catch (ParseException e1) {
												// TODO Auto-generated catch block
												e1.printStackTrace();
											}
											 java.sql.Date anchorageDt = new java.sql.Date(anchoragedt.getTime());
											
											String tripNo=null;
											String previousVesselNo=null; 
											Date previousAnchoredDate=null;
											try{	
												Connection conn = ModelUtil.getDSConnection();
												CallableStatement cs = null;
												cs = conn.prepareCall("{call VS_SERVICE_CALC_AMT_PKG.VS_PORT_DUES_TRIP_PROC(?,?,?,?,?,?,?)}");
												//VS_SERVICE_ENDR_CALC_PROC(P_VESSEL_NO VARCHAR2,P_CAL_TYPE CHAR,P_PARTY_CD VARCHAR2,P_TRN_CD OUT VARCHAR2,P_SERVICE_CAT VARCHAR2 DEFAULT NULL)
												cs.setString(1, vesselNo);
												cs.setString(2, imoNo);
												cs.setDate(3, anchorageDt);
												cs.registerOutParameter(4, Types.VARCHAR);
												cs.registerOutParameter(5, Types.VARCHAR);
												cs.registerOutParameter(6, Types.VARCHAR);
												cs.registerOutParameter(7, Types.DATE);
												cs.execute();
												tripNo = cs.getString(4);
												cs.getString(5);
												previousVesselNo=cs.getString(6);
												previousAnchoredDate=cs.getDate(7);
												cs.close();
												conn.close();
											}
											catch (SQLException e) {
												// TODO Auto-generated catch block			
												e.printStackTrace();
												return new String[] {null,null};
											}
											catch(Exception e)
											{
												e.printStackTrace();
												return new String[] {null,null};
											}
											
											bean.setTripNo(tripNo);
											bean.setPreviousVesselNo(previousVesselNo);
											bean.setPreviousAnchoredDate(ModelUtil.dateTimeToString(previousAnchoredDate));
											list.add(bean);
									}
						}
	
		return list;
	}
	*/
	
	@Override
	public Object add(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object edit(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object delete(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object show(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getByPK(Object obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getView(Object ob) {
		// TODO Auto-generated method stub
		return null;
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object createViewReplace(Object ob) {
		// TODO Auto-generated method stub
		String vesselNo =(String)ob;
		
		/*Query query = em.createNativeQuery( " select "+
											"	vw.MOVEMENT_TYPE, vw.BERTH_TO, vw.IN_TIME, "+
											"	  (select avw.OUT_TIME from VS_BERTHWISE_MOVEMENT_VW avw where avw.MOVEMENT_SL_NO = (vw.MOVEMENT_SL_NO +1) ) as BERTH_OUT_TIME,  "+
											"	  ceil(((select avw.OUT_TIME from VS_BERTHWISE_MOVEMENT_VW avw where avw.MOVEMENT_SL_NO = (vw.MOVEMENT_SL_NO +1) ) - IN_TIME)*24) as DURATION_IN_HOUR,  "+ 
											"	 vw.BERTH_TYPE, vw.REF_VESSEL_NO,  "+
											"	 (select to_char(endrvw.MT_MV ||' ' ||endrvw.VESSEL_NAME) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO = vw.REF_VESSEL_NO) as REF_VESSEL_NAME  "+
											"	 from "+ 
											"	(  "+
											"	Select 'Inward' MOVEMENT_TYPE, (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = LOC_CD_FROM) as BERTH_FROM, "+
											"	(Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = LOC_CD_TO) as BERTH_TO,  "+
											"	ANCH_WEIGH_DT as OUT_TIME, VESSEL_ALONG_BERTH_DT as IN_TIME,  "+
											"	decode(ba.BERTH_TYPE_FLAG,'N','Normal','P','Priority','O','Ousting Priority') as BERTH_TYPE,  "+
											"	ba.REF_VESSEL_NO,  "+
											"	ba.SHIFTING_SL_NO as MOVEMENT_SL_NO   "+
											"	from VS_T_IW_PILOTAGE_CERTF iw, VS_TD_BERTH_ACTUAL ba  "+
											"	where iw.VESSEL_NO =ba.VESSEL_NO  "+
											"	and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO  "+
											"	and iw.VESSEL_NO = '"+vesselNo+"'  "+
											"	and ba.MOVEMENT_TYPE ='I'  "+
											"	and iw.CERTF_TYPE_FLAG ='N'  "+
											"	union  "+
											"	Select 'Shifting', (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = LOC_CD_FROM) as BERTH_FROM,  "+
											"	(Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = LOC_CD_TO) as BERTH_TO,  "+
											"	VESSEL_VACATE_DT as OUT_TIME, VESSEL_SECURED_DT as IN_TIME,  "+
											"	decode(ba.BERTH_TYPE_FLAG,'N','Normal','P','Priority','O','Ousting Priority') as BERTH_TYPE,  "+
											"	ba.REF_VESSEL_NO,  "+
											"	ba.SHIFTING_SL_NO as MOVEMENT_SL  "+ 
											"	from VS_T_SHIFT_PILOTAGE_CERTF iw, VS_TD_BERTH_ACTUAL ba  "+
											"	where iw.VESSEL_NO =ba.VESSEL_NO  "+
											"	and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO  "+
											"	and iw.VESSEL_NO = '"+vesselNo+"'  "+
											"	and ba.MOVEMENT_TYPE ='S'  "+
											"	and iw.CERTF_TYPE_FLAG ='N'  "+
											"	union  "+
											"	Select 'Outward', (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = LOC_CD_FROM) as BERTH_FROM, "+
											"	(Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = LOC_CD_FROM) as BERTH_TO,  "+
											"	BERTH_VACATE_DT as OUT_TIME, PILOT_DISEM_DT as IN_TIME,  "+
											"	decode(ba.BERTH_TYPE_FLAG,'N','Normal','P','Priority','O','Ousting Priority') as BERTH_TYPE,  "+
											"	ba.REF_VESSEL_NO,  "+
											"	ba.SHIFTING_SL_NO as MOVEMENT_SL_NO  "+
											"	from VS_T_OW_PILOTAGE_CERTF iw, VS_TD_BERTH_ACTUAL ba  "+
											"	where iw.VESSEL_NO =ba.VESSEL_NO  "+
											"	and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO  "+
											"	and iw.VESSEL_NO = '"+vesselNo+"'  "+
											"	and ba.MOVEMENT_TYPE ='O'  "+
											"	and iw.CERTF_TYPE_FLAG ='N'  "+
											"	) vw  "+
											"	order by MOVEMENT_SL_NO  ");
		*/
		
		Query query = em.createNativeQuery("SELECT   DECODE (a.movement_type, "+
                " 'I', "+
                " 'Inward', "+
                " 'S', "+
                " 'Shifting', "+
                "  'O', "+
                " 'Outward') "+
                " AS movement_type, "+
                " CASE "+
                "  WHEN LEAD (b.start_dt, 1) OVER (ORDER BY a.shifting_sl_no) IS NULL "+
                " AND a.movement_type = 'O' "+
                " THEN "+
                " (SELECT   man_loc_cd "+
                " FROM   vs_mh_locmaster "+
               " WHERE   location_cd = b.from_location_cd) "+
               " ELSE "+
               " (SELECT   man_loc_cd "+
               " FROM   vs_mh_locmaster "+
               " WHERE   location_cd = b.to_location_cd) "+
               " END "+
               " AS berth_to, "+
               " TO_CHAR ( "+
               "  CASE "+
               "  WHEN LEAD (b.start_dt, 1) OVER (ORDER BY a.shifting_sl_no) IS NULL "+
               "   AND a.movement_type = 'O' "+
               "  THEN "+
               "   b.start_dt "+
                "  ELSE "+
                "  b.end_date "+
            "  END, "+
           "  'dd-mm-rrrr hh24:mi' "+
           "  ) "+
          " in_time, "+
         " TO_CHAR (LEAD (b.start_dt, 1) OVER (ORDER BY a.shifting_sl_no), "+
               " 'dd-mm-rrrr hh24:mi') "+
         "  berth_out_time, "+
         "  CEIL( (LEAD (b.start_dt, 1) OVER (ORDER BY a.shifting_sl_no) "+
         "     - b.end_date) "+
         "   * 24)  "+
         "  duration_in_hour, "+
         " DECODE (a.berth_type_flag, "+
          "     'N', "+
          "     'Normal', "+
          "      'P', "+
          "     'Priority', "+
          "     'O', "+
           "    'Ousting Priority') "+
          " AS berth_type, "+
        " a.ref_vessel_no, "+
       " d.mt_mv || ' ' || d.vessel_name ref_vessel_name "+
       "  FROM   vs_th_berth_actual c, "+
       " vs_td_berth_actual a, "+
       " vs_vsinfo_endr_vw d, "+
        " table(vs_endr_data_gen_pkg.vs_fetch_certf_data_fn ( "+
              "  cursor (SELECT   movement_type, vessel_no, shifting_sl_no "+
                     "     FROM   vs_td_berth_actual "+
                      "   WHERE   vessel_no = '"+vesselNo+"') "+
          "   )) b "+
       " WHERE       a.vessel_no = b.vessel_no "+
       " AND a.shifting_sl_no = b.shifting_sl_no "+
       " AND a.vessel_no = c.vessel_no "+
       " AND d.vessel_no(+) = a.ref_vessel_no "+
       " ORDER BY   a.shifting_sl_no");
		
		
		ArrayList<Object> resultSet = (ArrayList<Object>)query.getResultList();
		ArrayList<BerthPilotageMovementModPOJO> newList = new ArrayList<BerthPilotageMovementModPOJO>();
		for(int i=0;resultSet!=null && i<resultSet.size();i++)
		{
		   // Object result[] = (Object[])resultSet.get(i);	
			BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
			bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultSet.get(i),new String[]{"serviceType","berthCode","fromTime","toTime","duration","berthType","refVesselNo","refVesselName"},BerthPilotageMovementModPOJO.class.getName());
		
			
			newList.add(bean);
		}
		
		String sql= "Select '1' as SL, 'Inward' as MOV, " +
				    " (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = FROM_LOCATION_CD) as BERTH_FROM, "+
					" (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = TO_LOCATION_CD) as BERTH_TO, "+
					" decode(iw.CERTF_TYPE_FLAG,'N','Normal','D','Detention','C','Cancellation') as CERTF_TYPE, "+ 
					" to_char(iw.ANCH_WEIGH_DT,'dd-mm-rrrr hh24:mi') as OUT_TIME, to_char(iw.VESSEL_ALONG_BERTH_DT,'dd-mm-rrrr hh24:mi') as IN_TIME, "+
					" decode(iw.COLD_MOVE_FLAG,'C','Yes',' ') as COLD_MOVE, "+
					" to_char(iw.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi'), to_char(iw.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi'), "+
					" (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO) as REF_VSL_NO, "+
					" (select to_char(endrvw.MT_MV ||' ' ||endrvw.VESSEL_NAME) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO =  "+
					" (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO)) as REF_VESSEL_NAME  , "+
					" iw.CREATED_ON as CREATED_ON  "+
					" from VS_T_IW_PILOTAGE_CERTF iw "+
					" where iw.VESSEL_NO = '"+vesselNo+"' "+
					" union "+
					" Select '2' as SL, 'Shifting' as MOV," +
					" (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = FROM_LOCATION_CD) as BERTH_FROM, "+
					" (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = TO_LOCATION_CD) as BERTH_TO, "+
					" decode(iw.CERTF_TYPE_FLAG,'N','Normal','D','Detention','C','Cancellation') as CERTF_TYPE, "+ 
					" to_char(iw.VESSEL_VACATE_DT,'dd-mm-rrrr hh24:mi') as OUT_TIME, to_char(iw.VESSEL_SECURED_DT,'dd-mm-rrrr hh24:mi') as IN_TIME, "+
					" decode(iw.COLD_MOVE_FLAG,'C','Yes',' ') as COLD_MOVE, "+
					" to_char(iw.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi'), to_char(iw.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') ,"+
					" (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO) as REF_VSL_NO, "+
					" (select to_char(endrvw.MT_MV ||' ' ||endrvw.VESSEL_NAME) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO =  "+
					" (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO)) as REF_VESSEL_NAME  , "+
					" iw.CREATED_ON as CREATED_ON "+
					" from VS_T_SHIFT_PILOTAGE_CERTF iw "+
					" where iw.VESSEL_NO = '"+vesselNo+"'  "+
					" union "+
					" Select '3' as SL, 'Outward'as MOV, "+
				    " (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = FROM_LOCATION_CD) as BERTH_FROM, "+
				    " (Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = TO_LOCATION_CD) as BERTH_TO, "+
					" decode(iw.CERTF_TYPE_FLAG,'N','Normal','D','Detention','C','Cancellation') as CERTF_TYPE, "+ 
					" to_char(iw.BERTH_VACATE_DT,'dd-mm-rrrr hh24:mi') as OUT_TIME,to_char(ba.ACTUAL_TIME_IN,'dd-mm-rrrr hh24:mi') as IN_TIME, "+
					" decode(iw.COLD_MOVE_FLAG,'C','Yes',' ') as COLD_MOVE, "+
					" to_char(iw.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi'), to_char(iw.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') ,"+
					" (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO) as REF_VSL_NO, "+
					" (select to_char(endrvw.MT_MV ||' ' ||endrvw.VESSEL_NAME) from VS_VSINFO_ENDR_VW endrvw where endrvw.VESSEL_NO =  "+
					" (Select ba.REF_VESSEL_NO from VS_TD_BERTH_ACTUAL ba where iw.VESSEL_NO =ba.VESSEL_NO and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO)) as REF_VESSEL_NAME  , "+
					" iw.CREATED_ON as CREATED_ON "+  
					" from VS_T_OW_PILOTAGE_CERTF iw, VS_TD_BERTH_ACTUAL ba "+
					" where iw.VESSEL_NO =ba.VESSEL_NO "+
					" and iw.SHIFTING_SL_NO = ba.SHIFTING_SL_NO "+
					" and ba.MOVEMENT_TYPE ='O' "+
					" and iw.VESSEL_NO = '"+vesselNo+"' "+
					" order by SL, CREATED_ON ";
		Query query1 = em.createNativeQuery(sql);
		ArrayList<Object> resultSet1 = (ArrayList<Object>)query1.getResultList();
		ArrayList<BerthPilotageMovementModPOJO> pilotageList = new ArrayList<BerthPilotageMovementModPOJO>();
		for(int i=0;resultSet1!=null && i<resultSet1.size();i++)
		{
		   // Object result[] = (Object[])resultSet.get(i);	
			BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
			bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultSet1.get(i),new String[]{"sl","movement","berthfrom","berthTo","certfType","anchorAweighVacatedDate","berthedSecuredDate","coldMove","detentionFrom","detentionTo","on_accOf","vesslnm"},BerthPilotageMovementModPOJO.class.getName());
			pilotageList.add(bean);
		}
		
		sql= "Select decode(iw.MOVEMENT_TYPE, 'I','Inward','S','Shifting','O','Outward') as MOV, "+
				 "	(Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = iw.LOC_CD_FROM) as BERTH_FROM, "+
				 "	(Select MAN_LOC_CD from VS_MH_LOCMASTER where LOCATION_CD = iw.LOC_CD_TO) as BERTH_TO, "+
				 "	 to_char(iw.MEETING_DATE,'dd-mm-rrrr hh24:mi') ,"+
				 "	iw.MEETING_AMD_NO, "+
				 "	iw.REMARKS "+
				 "	from VS_TD_BERTH_PROGRAM iw "+
				 "	where iw.BERTH_TYPE_FLAG ='C' "+
				 "	and iw.DEL_FLAG ='N' "+
				 "	and iw.VESSEL_NO = '"+vesselNo+"' "+
				 "	order by MEETING_DATE, MEETING_AMD_NO ";
	Query query2 = em.createNativeQuery(sql);
	ArrayList<Object> resultSet2 = (ArrayList<Object>)query2.getResultList();
	ArrayList<BerthPilotageMovementModPOJO> berthcancelList = new ArrayList<BerthPilotageMovementModPOJO>();
	for(int i=0;resultSet2!=null && i<resultSet2.size();i++)
	{
	   // Object result[] = (Object[])resultSet.get(i);	
		BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
		bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultSet2.get(i),new String[]{"movementType","fromBerth","toBerth","meetingDate","amdNo","remarksberth"},BerthPilotageMovementModPOJO.class.getName());
		berthcancelList.add(bean);
	}
	
	
	sql= "select li.OPERATION_DATE, li.BARGE_VESSEL_NO, "+
		 "	(Select  vw.VESSEL_NAME from VS_VSINFO_ENDR_VW vw where vw.VESSEL_NO = li.BARGE_VESSEL_NO) as BARGE_NAME, "+
		 "	li.CARGO_CD,(Select ca.CARGO_CD_DESC from VS_M_CARGOMST ca where ca.CARGO_CD = li.CARGO_CD ) as CARGO_DESC, "+
		 "	li.CARGO_TONNAGE,li.REMARKS from VS_TD_SERVICE_LIGHTERAGE li where li.VESSEL_NO = '"+vesselNo+"' order by li.SL_NO ";
	
	Query query3 = em.createNativeQuery(sql);
	ArrayList<Object> resultSet3 = (ArrayList<Object>)query3.getResultList();
	ArrayList<BerthPilotageMovementModPOJO> LightenList = new ArrayList<BerthPilotageMovementModPOJO>();
	for(int i=0;resultSet3!=null && i<resultSet3.size();i++)
	{
	   // Object result[] = (Object[])resultSet.get(i);	
		BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
		bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultSet3.get(i),new String[]{"operationDate","bargeNo","bargeName","cargolightn","tonnage","remarkslight"},BerthPilotageMovementModPOJO.class.getName());
		LightenList.add(bean);
	}
	
		return new Object[]{newList,pilotageList,berthcancelList,LightenList};
	}

	@SuppressWarnings("unchecked")
	@Override
	public Object getAnchorageHour(Object ob) {
		// TODO Auto-generated method stub
		String vesselNo = ob.toString();
		String anchgHr="";
		String sql= " select vs_anchorage_calc_pkg.ANCHORAGE_GEN_MAIN_FN('"+vesselNo+"') from dual";
			
			Query query = em.createNativeQuery(sql);
			ArrayList<Object> resultSet = (ArrayList<Object>)query.getResultList();
			
			if(resultSet==null||resultSet.get(0)==null||resultSet.get(0).toString().trim().equals(""))anchgHr="";
			else anchgHr=resultSet.get(0).toString();	
		
		return anchgHr;
	}
	
	@Override
	public Object lookUpVesselNumber(Object ob) {
		Object obj[] =(Object[])ob;
		String zonefiltr=obj[0].toString();
		String index=obj[1].toString();
		String searchfld=obj[2].toString();
		String searchVal=obj[3].toString();
		if(searchfld.equalsIgnoreCase("VESSEL_NO"))
		{
			searchfld="vessel_no";
		}
		else if(searchfld.equalsIgnoreCase("VESSEL_NAME"))
		{
			//searchfld="vessel_nm";
			searchfld="vessel_name";
		}
		String s = "";
		if(searchfld.equals(""))
		{
			s=" select c.VESSEL_NO,a.VESSEL_NAME FROM vs_th_vespro_vessel_details a,"+
	                 " vs_t_vessel_number c,"+
	                 " po_t_calinv_pcs e "+
	                 " WHERE e.calinv_vcn = c.calinv_vcn "+
	                 " AND e.imo_number = a.imo_number "+
	                 " and e.calinv_amendment_number = '0'"+
	                         " and nvl(c.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' order by c.VESSEL_NO desc ";
		}else{
			s=" select c.VESSEL_NO,a.VESSEL_NAME FROM vs_th_vespro_vessel_details a,"+
	                 " vs_t_vessel_number c,"+
	                 " po_t_calinv_pcs e "+
	                 " WHERE e.calinv_vcn = c.calinv_vcn "+
	                 " AND e.imo_number = a.imo_number "+
	                 " and e.calinv_amendment_number = '0'"+
	                         " and nvl(c.ZONE_ID,'ZONE/1') = '"+zonefiltr+"' " +
	                         "AND upper("+searchfld+") LIKE upper('"+searchVal+"') "+
	                         		"order by c.VESSEL_NO desc ";
		}
		ArrayList<Object> resultList= new ArrayList<Object>();
		String[] params={index,searchfld,searchVal};
        resultList = ModelUtil.getNativeResultsetLookupPagination(em,s,params);
		ArrayList<BerthPilotageMovementModPOJO> newList = new ArrayList<BerthPilotageMovementModPOJO>();
		for(int i=0;resultList!=null && i<resultList.size();i++)
		{
		   // Object result[] = (Object[])resultSet.get(i);	
			BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
			bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultList.get(i),new String[]{"vessel_no","vessel_name"},BerthPilotageMovementModPOJO.class.getName());
		
			
			newList.add(bean);
		}
		
        return newList;
	}
	
	
	
	/*********************************************************************
	*
	* Method Name:			populate
	* Date of Creation:		21-APR-2015
	* Author Name:			Data Core India Pvt. Ltd.
	* Inputs Params:		N/A
	* Outputs:				java.lang.String
	* Purpose:				Populates the Berth Movement list
	*
	********************************************************************/
	
	@SuppressWarnings("unchecked")
	@Override
	public Object populate(Object ob) {
		// TODO Auto-generated method stub
		String vesselNo = ob.toString();
		String sql= "  Select vw.VESSEL_NO,  vw.IMO_NUMBER, "+
				"  to_char(vw.anc_direct_berth_dt,'dd-mm-rrrr hh24:mi') as ANCHORAGE_DT, "+ 
				"  to_char(vw.berthing_date,'dd-mm-rrrr hh24:mi') as BERTH_DT , "+ 
				"  to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM,  "+
				"  decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS,  "+
				"  vw.VOYAGE_NUMBER,  "+
				"  vw.GRT_MT,  "+
				"  vw.CARGO_DESC,  "+
				"  to_char(vw.SAILED_DT,'dd-mm-rrrr hh24:mi') as SAIL_DATE, "+ 
				"  (select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr hh24:mi') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE,  "+
				"  to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE ,  "+
				"  (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT,  "+
				"  vw.DIRECT_BERTH,  "+
				"  (select ceil((COMPLETION_DT - COMMENCE_DT)*24) from VS_TH_SERVICE_LIGHTERAGE lg where lg.VESSEL_NO = vw.VESSEL_NO) as LIGHTENING_HOUR,  "+
				"  (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE,  "+
				"  (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE,  "+
				"  vw.ANC_DIRECT_BERTH_DT , to_char(vessel_BERTHING_Assd_upto(vw.vessel_no),'dd-mm-rrrr hh24:mi')  berthing_assd_upto "+
				"  from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw "+ 
				"  where vw.vessel_no = cvw.VSL_NO  "+
				"  and vw.vessel_no = '"+vesselNo+"' order by vw.VESSEL_NO desc";
		Query query = em.createNativeQuery(sql);
		ArrayList<Object> resultSet = (ArrayList<Object>)query.getResultList();
//		ArrayList<BerthPilotageMovementModPOJO> newList = new ArrayList<BerthPilotageMovementModPOJO>();
		BerthPilotageMovementModPOJO bean = new BerthPilotageMovementModPOJO();
		for(int i=0;resultSet!=null && i<resultSet.size();i++)
		{
		   // Object result[] = (Object[])resultSet.get(i);	
			
			bean=(BerthPilotageMovementModPOJO)ModelUtil.getObjectFromObjecArrayOfString((Object[])resultSet.get(i),new String[]{"vessel_no","imoNo","anchorageDt","berthingDt","vessel_name","status","voyageNo","grt","cargo","sailDt","agentConvDt","voyageConv","voyageCancelledonDate","directBerth","lighteningHours","importTonnage","exportTonnage","ancDt","berthHireAssedUpto"},BerthPilotageMovementModPOJO.class.getName());
		
			
			//newList.add(bean);
		}
		
        return bean;
	}

}
