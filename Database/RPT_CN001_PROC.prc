CREATE OR REPLACE PROCEDURE "RPT_CN001_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           forthnight IN VARCHAR2
)
IS
BEGIN
     OPEN P_RECORDSET FOR
           select null CH_AGENT,null CHA_NAME,B.demand_note_rent_id PERIOD,A.Container_No CONT_NO,A.party_cd LINE,A.Free FREE,A.Slab1 SLB1,A.Slab2 SLB2,A.Slab3 SLB3,CT_PROCESS_PKG.get_exchange_rate(to_char(C.sical_landing_date_time,'dd/mm/yyyy')) EX_RATE,B.RENT_CHARGE AMOUNT,
           to_char(C.SICAL_LANDING_DATE_TIME,'dd-mm-yyyy') START_DATE,to_char(C.IN_DATE,'dd-mm-yyyy') FROM_DATE,
           to_char(C.OUT_DATE,'dd-mm-yyyy') TO_DATE,A.Cont_Type CONT_TYPE,D.ICD_CFS_FSC_NONE PC,A.Imp_Exp IMP_EXP
       from
       (select container_no,party_cd,sum(free) free,sum(slab1) slab1,sum(slab2) slab2,sum(slab3) slab3,
        SICAL_LANDING_DATE_TIME,substr(RENT_ID,3,2) cont_type,substr(RENT_ID,6,1) imp_exp
       from
        (select container_no,decode(slab,0,rec,0) Free,decode(slab,1,rec,0) Slab1,decode(slab,2,rec,0) Slab2,decode(slab,3,rec,0) Slab3,
        SICAL_LANDING_DATE_TIME,RENT_ID,party_cd
       from
         (select  distinct container_no,slab,count(slab) rec,SICAL_LANDING_DATE_TIME,RENT_ID,party_cd
       from     ct_td_port_in_cont_status
       where    forthnight = forthnight
       group by container_no,slab,SICAL_LANDING_DATE_TIME,RENT_ID,party_cd
       order by 1,2))  
       group by container_no,SICAL_LANDING_DATE_TIME,RENT_ID,party_cd) A,ct_td_rent_demand_note B,ct_t_port_in_cont_status C, ct_t_container_in_port_area D
       where A.container_no = B.container_no
       and   B.container_no = C.container_no
       and   C.container_no = D.CONTAINER_NO
       and   B.demand_note_rent_id = forthnight
       order by CH_AGENT,CONT_NO;

END; 
/

