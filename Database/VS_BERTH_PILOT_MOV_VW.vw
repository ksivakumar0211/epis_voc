CREATE OR REPLACE FORCE VIEW EPISVOC.VS_BERTH_PILOT_MOV_VW
(VESSEL_NO, IMO_NUMBER, ANCHORAGE_DT, BERTH_DT, VESSEL_NM, 
 STATUS, VOYAGE_NUMBER, GRT_MT, CARGO_DESC, SAIL_DATE, 
 AGT_CONVT_DATE, VSL_CONVT_DATE, VOY_CANCEL_DT, DIRECT_BERTH, ANC_HOUR, 
 LIGHTENING_HOUR, IMP_TONNEGE, EXP_TONNEGE, ZONE_ID, ANC_DIRECT_BERTH_DT)
AS 
Select vw.VESSEL_NO,  vw.IMO_NUMBER, 
to_char(vw.anchorage_dt,'dd-mm-rrrr HH24:MI') as ANCHORAGE_DT,
to_char(vw.berthing_date,'dd-mm-rrrr HH24:MI') as BERTH_DT ,
to_char(vw.MT_MV ||' '|| vw.VESSEL_NAME) as VESSEL_NM, 
decode(cvw.PREV_STATUS,'C','Coastal','Foreign') as STATUS, 
vw.VOYAGE_NUMBER, 
vw.GRT_MT, 
vw.CARGO_DESC, 
to_char(vw.SAILED_DT,'dd-mm-rrrr HH24:MI') as SAIL_DATE, 
(select to_char(max(pcs.CONV_DATE),'dd-mm-rrrr HH24:MI') from PO_T_CALINV_PCS pcs where pcs.CALINV_VCN = vw.CALINV_VCN and pcs.CONV_TYPE = 'AGT') as AGT_CONVT_DATE, 
to_char(cvw.CONV_DATE,'dd-mm-rrrr hh24:mi') as VSL_CONVT_DATE , 
 (Select to_char(nu.CANCEL_DT,'dd-mm-rrrr hh24:mi') from VS_T_VESSEL_NUMBER nu where nu.VESSEL_NO = vw.VESSEL_NO) VOY_CANCEL_DT, 
vw.DIRECT_BERTH, 
(Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( 
 select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/6','ST/24'))) as ANC_HOUR, 
 (Select sum(ac.TOTAL_QTY) from VS_TD_SERVICE_ACTUAL ac where ac.CALINV_VCN = vw.CALINV_VCN and ac.SERVICE_CD in ( 
 select sc.SERVICE_CD from VS_M_SERVICES sc where sc.SERVICE_TYPE_CD in ('ST/19'))) as LIGHTENING_HOUR, 
 (Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'I' and th.VCN = vw.CALINV_VCN) as IMP_TONNEGE, 
(Select sum(td.QTY_MT) from PO_TH_LOGSHEET_TR th,PO_TD_LOGSHEET_CAR_TR td where th.LOG_SHEET_NO = td.LOG_SHEET_NO and td.IMP_EXP_TRANS_FLG = 'E' and th.VCN = vw.CALINV_VCN) as EXP_TONNEGE,
 vw.ZONE_ID,
 vw.ANC_DIRECT_BERTH_DT 
 from VS_VSINFO_VW vw, VS_VOYAGE_CONVT_VW cvw
 where vw.vessel_no = cvw.VSL_NO
  order by vw.VESSEL_NO desc, vw.ZONE_ID
/



