CREATE OR REPLACE PROCEDURE "RPT_CH023_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_berth           varchar2 default null,
p_date             varchar2 default null,
p_emp      varchar2 default null,
p_vessel    varchar2 default null,
p_cargo varchar2 default null,
p_shift varchar2 default null,
p_emp1 varchar2 default null,
p_vessel1   varchar2 default null,
p_zone  varchar2 default null
)
is
begin

OPEN P_RECORDSET FOR 
select * from RPT_CH023_TEMP
    where BERTH = p_berth        
     and TO_DATE(TRANSACTION_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')             
     and EMPLOYER = p_emp
     and VESSEL = p_vessel 
     and CARGO =p_cargo
     and SHIFT = p_shift
     and EMPLOYER_1 =p_emp1
     and VESSEL_1 = p_vessel1  
     and ZONE_CODE = p_zone; 
end; 
/

