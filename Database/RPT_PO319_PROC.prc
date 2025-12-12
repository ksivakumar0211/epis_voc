CREATE OR REPLACE PROCEDURE "RPT_PO319_PROC" (
           P_RECORDSET OUT SYS_REFCURSOR,
           P_TRAN_DATE IN VARCHAR2 default null
 )
IS
BEGIN
     OPEN P_RECORDSET FOR
           select (select CARGO_CD_DESC from vs_m_cargomst where cargo_cd=a.cargo_cd) cargo, DATUM, 
            chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,1,1) slab1, 
            chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,1,2) slab2, 
            chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,1,3) slab3, 
            DECODE(a.operation_type,'S','Sling','G','Grab','B','Bulk') operation_type
            , a.act_deact_flag 
            from CHLP_M_CARGO_TRAFFIC_DATUM a ;
      
END; 
/

