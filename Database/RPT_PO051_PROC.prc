CREATE OR REPLACE PROCEDURE "RPT_PO051_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_IA_EA_NO          varchar2 default null,
P_CARGO         varchar2 default null)
is
begin

 OPEN P_RECORDSET FOR 
  select * from RPT_PO051_TEMP
  where IA_EA_NO = P_IA_EA_NO
  and UPPER(CARGO) = UPPER(P_CARGO);
 
end ; 
/

