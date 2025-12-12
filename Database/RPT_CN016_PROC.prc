CREATE OR REPLACE PROCEDURE "RPT_CN016_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           forthnight IN VARCHAR2
)
IS
BEGIN
     OPEN P_RECORDSET FOR
        select A.Container_No,C.SICAL_LANDING_DATE_TIME Day_Starts,A.sical_line_code LINER,A.sical_line_name LINER_NAME,A.party_cd PARTY,A.Cont_Type,
        D.ICD_CFS_FSC_NONE PC,D.IMP_EXP_TRNS Imp_Exp,C.IN_DATE,C.OUT_DATE,A.Free_Days,A.Slab1_Days,A.Slab2_Days,A.Slab3_Days,B.DEMAND_NOTE_ID CDN_NO,
        CT_PROCESS_PKG.get_exchange_rate(to_char(C.sical_landing_date_time,'dd/mm/yyyy')) Ex_Rate,
        ceil(B.RENT_CHARGE) Amount,E.DEMAND_NOTE_GEN_DATE,E.PAYABLE_DATE
           from
           (select container_no,SICAL_LANDING_DATE_TIME,sical_line_code,sical_line_name,party_cd,substr(RENT_ID,3,2) cont_type,sum(free) free_days,sum(slab1) slab1_days,sum(slab2) slab2_days,sum(slab3) slab3_days
            from
            (select container_no,decode(slab,0,rec,0) Free,decode(slab,1,rec,0) Slab1,decode(slab,2,rec,0) Slab2,decode(slab,3,rec,0) Slab3,
              SICAL_LANDING_DATE_TIME,RENT_ID,sical_line_code,sical_line_name,party_cd
           from
            (select  distinct container_no,slab,count(slab) rec,SICAL_LANDING_DATE_TIME,RENT_ID,sical_line_code,sical_line_name,party_cd
            from     ct_td_port_in_cont_status
            where    forthnight = forthnight
            group by container_no,slab,SICAL_LANDING_DATE_TIME,RENT_ID,sical_line_code,sical_line_name,party_cd
            order by 1,2))  
            group by container_no,SICAL_LANDING_DATE_TIME,RENT_ID,sical_line_code,sical_line_name,party_cd) A,ct_td_rent_demand_note B,ct_t_port_in_cont_status C,ct_t_container_in_port_area D,CT_T_ASSESS_DEMAND_NOTE E
            where A.container_no = B.container_no
            and   B.container_no = C.container_no
            and   C.container_no = D.CONTAINER_NO
            and   B.DEMAND_NOTE_ID = E.DEMAND_NOTE_ID
            and   ceil(B.RENT_CHARGE) > 0
            and   B.demand_note_rent_id = forthnight
            order by A.Container_No ;   
END; 
/

