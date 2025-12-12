CREATE OR REPLACE PROCEDURE "RPT_CN007_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date         varchar2 default null
)
is
begin

OPEN P_RECORDSET FOR
select  rownum Sl_No,CONTAINER_NO Container,CONTAINER_SIZE,LOADING_STATUS,SICAL_OUT_DATE_TIME Terminal_Out,GATE_OUT_DATE_TIME TPT_Out,
        SICAL_LINE_CODE Line,SICAL_LINE_NAME Liner,IMP_EXP_TRNS Imp_Exp   
from    CT_T_CONTAINER_IN_PORT_AREA
where   SICAL_OUT_DATE_TIME is null
and     GATE_OUT_DATE_TIME is not null
and     nvl(to_date(GATE_OUT_DATE_TIME,'dd/mm/rrrr'),to_date(SICAL_OUT_DATE_TIME,'dd/mm/rrrr')) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr')
union
select  rownum Sl_No,CONTAINER_NO Container,CONTAINER_SIZE,LOADING_STATUS,SICAL_OUT_DATE_TIME Terminal_Out,GATE_OUT_DATE_TIME TPT_Out,
        SICAL_LINE_CODE Line,SICAL_LINE_NAME Liner,IMP_EXP_TRNS Imp_Exp   
from    CT_T_CONTAINER_IN_PORT_AREA
where   SICAL_OUT_DATE_TIME is not null
and     GATE_OUT_DATE_TIME is null
and     nvl(to_date(GATE_OUT_DATE_TIME,'dd/mm/rrrr'),to_date(SICAL_OUT_DATE_TIME,'dd/mm/rrrr')) between to_date(p_from_date,'dd/mm/rrrr') and to_date(p_to_date,'dd/mm/rrrr');
    /* select  rownum SL_NO, A.*;
       /* select  rownum Sl_No,CONTAINER_NO Container,CONTAINER_SIZE,IMP_EXP_TRNS Imp_Exp,SICAL_LINE_CODE Liner,to_char(SICAL_OUT_DATE_TIME,'dd-mm-yyyy HH12:MI') Terminal_Out,
        to_char(GATE_OUT_DATE_TIME,'dd-mm-yyyy HH12:MI') TPT_Out   
        from    CT_T_CONTAINER_IN_PORT_AREA
        where   to_char(GATE_OUT_DATE_TIME,'dd/mm/yyyy HH12:MI:SS') is not null
        and     to_char(GATE_OUT_DATE_TIME,'dd/mm/yyyy HH12:MI:SS') < to_char(SICAL_OUT_DATE_TIME,'dd/mm/yyyy HH12:MI:SS')
        or      to_char(SICAL_OUT_DATE_TIME,'dd/mm/yyyy HH12:MI:SS') is null
        and     GATE_OUT_DATE_TIME between to_date(p_from_date,'dd/mm/yyyy') and to_date(p_to_date,'dd/mm/yyyy'); */
  end ; 
/

