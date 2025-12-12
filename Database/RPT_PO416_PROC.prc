CREATE OR REPLACE PROCEDURE "RPT_PO416_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_year                    varchar2 default null)
is
begin

-- OPEN P_RECORDSET FOR
--  select VESSEL_NO,
--  VESSEL_NAME,
--  decode(IMP_EXP,'Import', 1, 2) impexp,
--  imp_exp,
--  CARGO,
--  SHIPPER_NAME,
--  PORT,
--  CONT20,
--  CONT40,
--  CONTTOT,
--  TEUS,
--  WEIGHT20,
--  WEIGHT40,
--  WEIGHTTOT,
--  YEAR
--  from RPT_PO416_TEMP
--  where year=p_year
--  order by impexp;

 OPEN P_RECORDSET FOR
 select VESSEL_NO,VESSEL_NAME,impexp,imp_exp,CARGO,SHIPPER_NAME,PORT,
  SUM(CONT20)    CONT20,  
  SUM(CONT40)    CONT40,
  SUM(CONTTOT)   CONTTOT,
  SUM(TEUS)      TEUS,
  SUM(WEIGHT20)  WEIGHT20,
  SUM(WEIGHT40)  WEIGHT40,
  SUM(WEIGHTTOT) WEIGHTTOT,
  YEAR
 from PO_LOGSHEET_TON_HANDLED_YR_VW
 where  
  year=p_year
  group by VESSEL_NO,VESSEL_NAME,impexp,imp_exp,CARGO,SHIPPER_NAME,PORT,YEAR
  order by impexp;
  
end ; 
/

