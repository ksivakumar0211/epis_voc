CREATE OR REPLACE FORCE VIEW EPISVOC.PO_TRAFFIC_INCENTIVE_VW
(TRANSACTION_ID, TRANSACTION_DATE, PROCESS_DATE, SHIFT, LOCATION, 
 EMP_NO, DESIGNATION, CARGO_CD, QTY, OPERATION_TYPE, 
 AVG_TOTAL_BASIC, DA_PCT, DA, TOTAL_PAY_PLUS_DA, AVG_PAY_PLUS_DA, 
 PROCESS_WAGE, INCENTIVE_AMOUNT, REMARKS, CARGO, DATUM, 
 SLAB_1, SLAB_2, SLAB_3)
AS 
(select a."TRANSACTION_ID",a."TRANSACTION_DATE",a."PROCESS_DATE",a."SHIFT",a."LOCATION",a."EMP_NO",a."DESIGNATION",a."CARGO_CD",a."QTY",a."OPERATION_TYPE",a."AVG_TOTAL_BASIC",a."DA_PCT",a."DA",a."TOTAL_PAY_PLUS_DA",a."AVG_PAY_PLUS_DA",a."PROCESS_WAGE",a."INCENTIVE_AMOUNT",a."REMARKS",(select cargo_cd_desc from vs_m_cargomst s where s.cargo_cd=a.cargo_cd) cargo,
NVL((select datum from CHLP_M_CARGO_TRAFFIC_DATUM c
where c.cargo_cd=a.cargo_cd and c.OPERATION_TYPE=a.OPERATION_TYPE),0) datum,
chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,QTY,1) slab_1,
chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,QTY,2) slab_2,
chlp_gang_wise_incentive.get_traffic_incentive_slab(CARGO_CD,OPERATION_TYPE,QTY,3) slab_3
 from CHLP_T_TRAFFIC_INCENTIVE_ST a WHERE NVL((select datum from CHLP_M_CARGO_TRAFFIC_DATUM c
where c.cargo_cd=a.cargo_cd and c.OPERATION_TYPE=a.OPERATION_TYPE),0)<>0)
/



