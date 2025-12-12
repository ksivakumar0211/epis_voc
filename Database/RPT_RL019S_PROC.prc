CREATE OR REPLACE PROCEDURE EPISVOC.RPT_RL019S_PROC (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date           varchar2 default null,
p_to_date             varchar2 default null)
is
begin
 OPEN P_RECORDSET FOR
 SELECT SUM(NO_OF_RAKES) TOT_NO_OF_RAKES FROM RO_CONTAINER_RAKE_VW
WHERE to_date(PLACE_DATE,'dd-mm-yyyy') BETWEEN to_date(p_from_date,'dd-mm-yyyy') AND to_date(p_to_date,'dd-mm-yyyy');
end ; 
/

