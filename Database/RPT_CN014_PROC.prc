CREATE OR REPLACE PROCEDURE "RPT_CN014_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           trans_date IN VARCHAR2 default null
 )
IS
BEGIN
     OPEN P_RECORDSET FOR
                   select  rownum Sl_No,CONTAINER_NO Container,CONTAINER_SIZE || LOADING_STATUS Cont_Size,PARTY_CD Agent_Code,SICAL_LINE_CODE Liner,VESSEL_NO,
          ICD_CFS_FSC_NONE,CHIT_NO,to_char(GATE_IN_DATE_TIME,'dd-mm-yyyy HH12:MI:SS') DateTime    
from    ct_t_container_in_port_area
where  GATE_IN_DATE_TIME is not null
and     SICAL_IN_DATE_TIME is null
and     to_char(GATE_IN_DATE_TIME,'dd-mm-yyyy') = trans_date;            
END; 
/

