CREATE OR REPLACE PROCEDURE "RPT_CN008_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2,
p_to_date             varchar2
)
is
begin

 OPEN P_RECORDSET FOR
 
    select  rownum Sl_NO,CONTAINER_NO CONTAINER, CONTAINER_SIZE, LOADING_STATUS, GATE_IN_DATE_TIME TPT_IN, SICAL_IN_DATE_TIME TO_IN,SICAL_LINE_CODE LINE,
            SICAL_LINE_NAME LINE_NAME,TERMINAL_OPERATOR, IMP_EXP_TRNS, FOREIGN_COASTAL_FLAG,'Present only in GGA file' Status
    from    CT_T_CONTAINER_IN_PORT_AREA
    where   SICAL_IN_DATE_TIME is null
    and     GATE_IN_DATE_TIME is not null
    and     nvl(to_date(gate_in_date_time,'dd/mm/rrrr'),to_date(sical_in_date_time,'dd/mm/rrrr')) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
    union
    select  rownum Sl_NO,CONTAINER_NO CONTAINER, CONTAINER_SIZE, LOADING_STATUS, GATE_IN_DATE_TIME TPT_IN, SICAL_IN_DATE_TIME TO_IN,SICAL_LINE_CODE LINE,
            SICAL_LINE_NAME LINE_NAME,TERMINAL_OPERATOR, IMP_EXP_TRNS, FOREIGN_COASTAL_FLAG,'Present only in GGA file' Status
    from    CT_T_CONTAINER_IN_PORT_AREA
    where   SICAL_IN_DATE_TIME is not null
    and     GATE_IN_DATE_TIME is null
    and     nvl(to_date(gate_in_date_time,'dd/mm/rrrr'),to_date(sical_in_date_time,'dd/mm/rrrr')) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
    --order by GATE_IN_DATE_TIME;
    /* select  rownum SL_NO, A.*
from
    (select CONTAINER_NO CONTAINER, CONTAINER_SIZE, LOADING_STATUS, GATE_IN_DATE_TIME TPT_IN, SICAL_IN_DATE_TIME TO_IN,SICAL_LINE_CODE LINE,
            SICAL_LINE_NAME LINE_NAME,TERMINAL_OPERATOR, IMP_EXP_TRNS, FOREIGN_COASTAL_FLAG,'Present only in GGA file' Status
    from    CT_T_GGA_ST
    where   CONTAINER_NO not in (select CONTAINER_NO from CT_T_CTI_ST)
    and     trunc(tran_date) between to_date(p_from_date,'dd/mm/yyyy') and to_date(p_to_date,'dd/mm/yyyy')
    union
    select CONTAINER_NO CONTAINER, CONTAINER_SIZE, LOADING_STATUS, GATE_IN_DATE_TIME TPT_IN, SICAL_IN_DATE_TIME TO_IN,SICAL_LINE_CODE LINE,
           SICAL_LINE_NAME LINE_NAME,TERMINAL_OPERATOR, IMP_EXP_TRNS, FOREIGN_COASTA0L_FLAG,'Present only in CTI file' Status
    from   CT_T_CTI_ST
    where  CONTAINER_NO not in (select CONTAINER_NO from CT_T_GGA_ST)
    and    trunc(tran_date) between to_date(p_from_date,'dd/mm/yyyy') and to_date(p_to_date,'dd/mm/yyyy')) A;  */
  end ; 
/

