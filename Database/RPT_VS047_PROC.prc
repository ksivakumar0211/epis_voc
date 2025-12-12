CREATE OR REPLACE PROCEDURE "RPT_VS047_PROC" (
 P_RECORDSET          OUT    SYS_REFCURSOR,
 F_VESSEL_NO   VARCHAR2 DEFAULT NULL,
 p_from_date   varchar2 default null,
 p_to_date     varchar2 default null,
 F_FLAG        VARCHAR2
 )
  IS

  L_VESSEL_NO varchar2(50);

 BEGIN

/* procedure modified on 21.05.2013 by prosenjit,as instructed by Arnab da. **/

   IF F_FLAG = '1'
   THEN
       OPEN P_RECORDSET FOR

              /*SELECT DISTINCT VESSEL_NO, VESSEL_NAME, MASTER_NAME, CATEGORY, NRT, GRT, DWT, LENGTH, BEAM,
              VOYAGE_NATURE, COUNTRY, LAST_PORT_CODE, LAST_PORT_NAME, NEXT_PORT_CODE,
            NEXT_PORT_NAME, LINE_CODE,AGENT_CODE, AGENT_NAME
              FROM RPT_VS047_TEMP
           WHERE VESSEL_NO=F_VESSEL_NO
              --WHERE TO_DATE(TRANSACTION_DATE,'DD-mm-RRRR') = TO_DATE(F_TRANSACTION_DATE,'DD-mm-RRRR')
              ORDER BY VESSEL_NO;*/
              
              /* Achintya Start - 08072013 
                 Type of Change: Block the following query and re-write it with Shifting Details information 
                 Reason for change: To display the Report UI (Shifting Details Information) properly as per requirement... */
              
              /* Select vw.VESSEL_NO, vw.VESSEL_NAME, vw.CAPT, decode(vw.MT_MV,'MT','TANKER','MV','GENERAL CARGO') as CATEGORY,
              vw.NRT_MT, vw.GRT_MT, vw.DWT_MT, vw.LOA_METER, vw.BEAM_METER, 
                decode(vw.STATUS_FOREIGN_COASTAL,'F','Foreign','C','Coastal') as VOYAGE_NATURE,
                vw.COUNTRY_NAME, 
                (select port.MAN_PORT_CD from vs_m_port port where port.PORT_CD = vw.LAST_PORT) as last_port_code,   
                (select port.PORT_NM from vs_m_port port where port.PORT_CD = vw.LAST_PORT) as last_port_name,
                (select port.MAN_PORT_CD from vs_m_port port where port.PORT_CD = vw.NEXT_PORT_CALL) as next_port_code,   
                (select port.PORT_NM from vs_m_port port where port.PORT_CD = vw.NEXT_PORT_CALL) as next_port_name,
                vw.PARTY_CD,
                vw.AGENT_NAME, vw.LINE_CODE, vw.LINE_AGENT_NM
                from vs_vsinfo_vw vw where vw.VESSEL_NO = decode(F_VESSEL_NO,'All',vw.VESSEL_NO,F_VESSEL_NO)
                and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr'); */
                
                Select vw.VESSEL_NO, vw.VESSEL_NAME, vw.CAPT, decode(vw.MT_MV,'MT','TANKER','MV','GENERAL CARGO') as CATEGORY,
              vw.NRT_MT, vw.GRT_MT, vw.DWT_MT, vw.LOA_METER, vw.BEAM_METER, 
                decode(vw.STATUS_FOREIGN_COASTAL,'F','Foreign','C','Coastal') as VOYAGE_NATURE,
                vw.COUNTRY_NAME, 
                (select port.MAN_PORT_CD from vs_m_port port where port.PORT_CD = vw.LAST_PORT) as last_port_code,   
                (select port.PORT_NM from vs_m_port port where port.PORT_CD = vw.LAST_PORT) as last_port_name,
                (select port.MAN_PORT_CD from vs_m_port port where port.PORT_CD = vw.NEXT_PORT_CALL) as next_port_code,   
                (select port.PORT_NM from vs_m_port port where port.PORT_CD = vw.NEXT_PORT_CALL) as next_port_name,
                vw.PARTY_CD,
                vw.AGENT_NAME, vw.LINE_CODE, vw.LINE_AGENT_NM,
                (SELECT COUNT(*) FROM VS_T_SHIFT_PILOTAGE_CERTF cf where cf.VESSEL_NO = vw.VESSEL_NO) as SHIFTING_DTL_REC_NO
                from vs_vsinfo_vw vw where vw.VESSEL_NO = decode(F_VESSEL_NO,'All',vw.VESSEL_NO,F_VESSEL_NO)
                and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr');
                
              /* Achintya End - 08072013 */

   ELSE
   IF F_FLAG = '2'
   THEN
   OPEN P_RECORDSET FOR

           /*SELECT ANCHORAGE_TIME_IN, SIGNALLED_TIME_IN, PILOT_BOARD_TIME_IN, ENTERED_TIME_IN,
            BERTHED_TIME_IN, WORK_COMPLETED_TIME_IN, COLD_MOVE_IN, DETENTION_FLAG_IN, FROM_TIME_IN,
            TO_TIME_IN, PILOT_CODE_IN, PILOT_NAME_IN, DRAFT_FWD_IN, DRAFT_AFT_IN, REMARKS_IN,
            READINESS_TIME_IN, TUG_CODE_IN, TUG_NAME_IN,VESSEL_NO
              FROM RPT_VS047_TEMP
           WHERE VESSEL_NO=F_VESSEL_NO;
             -- WHERE TO_DATE(TRANSACTION_DATE,'DD-mm-RRRR') = TO_DATE(F_TRANSACTION_DATE,'DD-mm-RRRR');*/
            Select vw.vessel_no,to_char(vw.ANCHORAGE_DT, 'dd-mm-rrrr hh24:mi') as anchorage_time,
            to_char(iwh.CREATED_ON,'dd-mm-rrrr hh24:mi') as signal_time, 
            to_char(iwh.PILOT_BOARD_DT,'dd-mm-rrrr hh24:mi') as pilot_boarder_time,
            '' as entered_time, to_char(iwh.VESSEL_ALONG_BERTH_DT,'dd-mm-rrrr hh24:mi') as berthed_time, 
            to_char(iwh.PILOT_WORK_COMPL_DT,'dd-mm-rrrr hh24:mi') as work_completed_time,
            decode(nvl(iwh.COLD_MOVE_FLAG,'N'),'C','Yes','Y','Yes','No') as cold_move,
            decode(nvl(trim(iwh.DETEN_UPTO_DT),'N'),'N','No','Yes') as detention_flag,
            to_char(iwh.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi') as from_dt_time,
            to_char(iwh.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') as to_dt_time,
            iwh.PILOT_CD, (select pl.PILOT_NM from vs_m_pilot pl where pl.PILOT_CD = iwh.PILOT_CD ) as pilot_nm,
            iwh.DRAUGHT_FWD, iwh.DRAUGHT_AFT, iwh.REMARKS, to_char(iwh.READINESS_TIME,'dd-mm-rrrr hh24:mi') as rediness_time,  
            iwt.TUG_CD, (Select TUG_TYPE||' ' ||tug.TUG_NM from vs_m_tug tug where tug.TUG_CD = iwt.TUG_CD) as tug_name
            from vs_vsinfo_vw vw, VS_T_IW_PILOTAGE_CERTF iwh, VS_TD_IW_PILOTAGE_CERTF iwt
            where vw.VESSEL_NO = iwh.VESSEL_NO
            and iwh.IW_PILOTAGE_CERTF_NO = iwt.IW_PILOTAGE_CERTF_NO(+)
            and iwh.CERTF_TYPE_FLAG = 'N'
            and vw.VESSEL_NO = decode(F_VESSEL_NO,'All',vw.VESSEL_NO,F_VESSEL_NO)
            and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr');
           
    ELSE
    IF F_FLAG = '3'
    THEN
    OPEN P_RECORDSET FOR

           /*SELECT DETENTION_CODE, DETENTION_DESCRIPTION, FROM_TIME, TO_TIME, DETENTION_HR,VESSEL_NO
              FROM RPT_VS047_TEMP
           WHERE VESSEL_NO=F_VESSEL_NO;
              --WHERE TO_DATE(TRANSACTION_DATE,'DD-mm-RRRR') = TO_DATE(F_TRANSACTION_DATE,'DD-mm-RRRR');*/
           select vw.vessel_no,td.DTN_CD, (select mst.DTN_DETAIL from vs_m_detention mst where mst.DTN_CD = td.DTN_CD) as description,
            to_char(td.START_TIME,'dd-mm-rrrr hh24:mi') as from_time, 
            to_char(td.END_TIME,'dd-mm-rrrr hh24:mi') as to_time, (td.END_TIME-td.START_TIME)*24 as DTN_HR from
            VS_TH_DETENTION th, VS_TD_DETENTION td,vs_vsinfo_vw vw
            where th.DTN_ID = td.DTN_ID
            and  vw.VESSEL_NO = th.VESSEL_NO
            and  vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr')
            and th.VESSEL_NO = decode(F_VESSEL_NO,'All',th.VESSEL_NO,F_VESSEL_NO);
           
           
    ELSE
    IF F_FLAG = '4'
    THEN
    OPEN P_RECORDSET FOR

           /*SELECT SAILED_TIME_OUT, SIGNALLED_TIME_OUT, PILOT_BOARD_TIME_OUT, LEFT_HARBOUR_TIME_OUT, BERTHED_VACATED_TIME_OUT,
            WORK_DISEMBARKED_TIME_OUT, COLD_MOVE_OUT, DETENTION_FLAG_OUT, FROM_TIME_OUT, TO_TIME_OUT, PILOT_CODE_OUT,
            PILOT_NAME_OUT, DRAFT_FWD_OUT, DRAFT_AFT_OUT, REMARKS_OUT, READINESS_TIME_OUT, TUG_CODE_OUT, TUG_NAME_OUT,VESSEL_NO
              FROM RPT_VS047_TEMP
           WHERE VESSEL_NO=F_VESSEL_NO;
              --WHERE TO_DATE(TRANSACTION_DATE,'DD-mm-RRRR') = TO_DATE(F_TRANSACTION_DATE,'DD-mm-RRRR');*/
           Select vw.vessel_no,to_char(vw.SAILED_DT, 'dd-mm-rrrr hh24:mi') as sailed_time, 
            to_char(iwh.CREATED_ON,'dd-mm-rrrr hh24:mi') as signal_time, 
            to_char(iwh.PILOT_BOARD_DT,'dd-mm-rrrr hh24:mi') as pilot_boarder_time,
            '' as Left_Harbour, to_char(iwh.BERTH_VACATE_DT,'dd-mm-rrrr hh24:mi') as berth_vacated_time, 
            to_char(iwh.PILOT_DISEM_DT,'dd-mm-rrrr hh24:mi') as work_disem_time,
            decode(nvl(iwh.COLD_MOVE_FLAG,'N'),'C','Yes','Y','Yes','No') as cold_move,
            decode(nvl(trim(iwh.DETEN_UPTO_DT),'N'),'N','No','Yes') as detention_flag,
            to_char(iwh.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi') as from_dt_time,
            to_char(iwh.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') as to_dt_time,
            iwh.PILOT_CD, (select pl.PILOT_NM from vs_m_pilot pl where pl.PILOT_CD = iwh.PILOT_CD ) as pilot_nm,
            iwh.DRAUGHT_FWD, iwh.DRAUGHT_AFT, iwh.REMARKS, to_char(iwh.READINESS_TIME,'dd-mm-rrrr hh24:mi') as rediness_time,  
            iwt.TUG_CD, (Select TUG_TYPE||' ' ||tug.TUG_NM from vs_m_tug tug where tug.TUG_CD = iwt.TUG_CD) as tug_name
            from vs_vsinfo_vw vw, VS_T_OW_PILOTAGE_CERTF iwh, VS_TD_OW_PILOTAGE_CERTF iwt
            where vw.VESSEL_NO = iwh.VESSEL_NO
            and iwh.OW_PILOTAGE_CERTF_NO = iwt.OW_PILOTAGE_CERTF_NO(+)
            and iwh.CERTF_TYPE_FLAG = 'N'
            and vw.VESSEL_NO = decode(F_VESSEL_NO,'All',vw.VESSEL_NO,F_VESSEL_NO)
            and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr') ;
           
           
    ELSE
    IF F_FLAG = '5'
    THEN
    OPEN P_RECORDSET FOR

            /*SELECT TUG_CODE_IN, TUG_NAME_IN, VESSEL_NO
            FROM RPT_VS047_TEMP
            WHERE VESSEL_NO=F_VESSEL_NO;*/
            Select vw.vessel_no,(select loc.MAN_LOC_CD from vs_mh_locmaster loc where loc.LOCATION_CD =iwh.FROM_LOCATION_CD) as from_berth, 
            (select loc.MAN_LOC_CD from vs_mh_locmaster loc where loc.LOCATION_CD =iwh.TO_LOCATION_CD) as to_berth,     
            '' as anchor_await_time, 
            to_char(iwh.PILOT_BOARD_DT,'dd-mm-rrrr hh24:mi') as pilot_boarder_time,
            to_char(iwh.VESSEL_VACATE_DT,'dd-mm-rrrr hh24:mi') as vessel_vacated_time, 
            to_char(iwh.VESSEL_SECURED_DT,'dd-mm-rrrr hh24:mi') as vessel_secured_time, 
            to_char(iwh.PILOT_WORK_COMPL_DT,'dd-mm-rrrr hh24:mi') as work_comp_time,
            decode(nvl(iwh.COLD_MOVE_FLAG,'N'),'C','Yes','Y','Yes','No') as cold_move,
            decode(nvl(trim(iwh.DETEN_UPTO_DT),'N'),'N','No','Yes') as detention_flag,
            to_char(iwh.DETEN_FROM_DT,'dd-mm-rrrr hh24:mi') as from_dt_time,
            to_char(iwh.DETEN_UPTO_DT,'dd-mm-rrrr hh24:mi') as to_dt_time,
            iwh.PILOT_CD, (select pl.PILOT_NM from vs_m_pilot pl where pl.PILOT_CD = iwh.PILOT_CD ) as pilot_nm,
            iwh.DRAUGHT_FWD, iwh.DRAUGHT_AFT, iwh.REMARKS, to_char(iwh.READINESS_TIME,'dd-mm-rrrr hh24:mi') as rediness_time,  
            iwt.TUG_CD, (Select TUG_TYPE||' ' ||tug.TUG_NM from vs_m_tug tug where tug.TUG_CD = iwt.TUG_CD) as tug_name
            from vs_vsinfo_vw vw, VS_T_SHIFT_PILOTAGE_CERTF  iwh, VS_TD_SHIFT_PILOTAGE_CERTF  iwt
            where vw.VESSEL_NO = iwh.VESSEL_NO
            and iwh.SHIFT_PILOTAGE_CERTF_NO = iwt.SHIFT_PILOTAGE_CERTF_NO(+)
            and iwh.CERTF_TYPE_FLAG = 'N'
            and vw.VESSEL_NO = decode(F_VESSEL_NO,'All',vw.VESSEL_NO,F_VESSEL_NO)
            and vw.SAILED_DT between to_date(p_from_date,'dd-mm-rrrr') and to_date(p_to_date,'dd-mm-rrrr');
    
            /*ELSE
            IF F_FLAG = '6'
            THEN
            OPEN P_RECORDSET FOR

            /*--SELECT TUG_CODE_OUT, TUG_NAME_OUT, VESSEL_NO
            --FROM RPT_VS047_TEMP
            --WHERE VESSEL_NO=F_VESSEL_NO;

            END IF;*/
    END IF;
    END IF;
    END IF;
    END IF;
    END IF;
 END; 
/

