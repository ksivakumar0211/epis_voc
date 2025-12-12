CREATE OR REPLACE PROCEDURE "RPT_VS028_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_date            VARCHAR2
)
is
begin

 OPEN P_RECORDSET FOR
SELECT   a.man_loc_cd BERTH, nvl(b.vessel_no,'Vacant') VESSEL_NO, b.vessel_name NAME, b.grt_mt GRT, b.loa_meter LOA,
initcap(b.CARGO_DESC) CARGO,  b.QTY M_QTY, 
 b.DRAFT_FWD FWD,b.DRAFT_AFT AFT, (SELECT initcap(poa.agent_nm)
                FROM po_mh_agent poa
               WHERE poa.party_cd = b.party_cd) as STEAMER_AGENT, b.BOLLARD_FROM, b.BOLLARD_TO
    FROM
    (select * from (SELECT   a.vessel_no, a.loc_cd_to, b.vessel_name, b.grt_mt,
                   b.loa_meter, b.cargo_desc, b.cargo_tonnage AS qty,
                   b.draft_fwd, b.draft_aft, b.party_cd, a.bollard_from,
                   a.bollard_to,
                   NVL (actual_time_in, actual_time_out) actual_time_in,
                   LEAD (a.actual_time_out) OVER (PARTITION BY a.vessel_no ORDER BY a.shifting_sl_no)
                                                              actual_time_out
              FROM vs_td_berth_actual a, vs_vsinfo_vw b
                --, PO_TH_LOGSHEET_TR d, PO_TD_LOGSHEET_CAR_TR e
             --  WHERE  d.LOG_SHEET_NO = e.LOG_SHEET_NO
               --and  d.VCN = b.CALINV_VCN
          WHERE    a.vessel_no = b.vessel_no
          and b.ANC_DIRECT_BERTH_DT >= to_date('01-06-2013','dd-mm-rrrr')
          ORDER BY a.shifting_sl_no) b
          where
          to_date(p_date,'dd/mm/rrrr') between to_date(b.actual_time_in,'dd/mm/rrrr') and to_date(NVL(b.actual_time_out,to_date(p_date,'dd/mm/rrrr')),'dd/mm/rrrr')
          ) b,
         vs_mh_locmaster a
   WHERE a.location_cd = b.loc_cd_to(+) AND a.berth_flag = 'Y'
         AND a.del_flag = 'N'
         and a.MAN_LOC_CD not in ('OR','ZBB')
ORDER BY a.berth_order, VESSEL_NO ; 
 
   /*select * from RPT_VS028_TEMP
   ORDER BY SL_NO;*/
end ; 
/

