CREATE OR REPLACE procedure EPISVOC.rpt_po062a_proc
(
P_RECORDSET          OUT     SYS_REFCURSOR,
p_remittance_for_date varchar2,
p_location varchar2
)
as 
l_month number;
l_year  number;
begin

--po_process_pkg.PO_ERROR_TRAP(p_remittance_for_date);

select to_number(to_char(to_date(p_remittance_for_date,'dd/mm/rrrr'),'MM')),to_number(to_char(to_date(p_remittance_for_date,'dd/mm/rrrr'),'RRRR')) 
into l_month,l_year from dual;


 OPEN P_RECORDSET FOR
select distinct details,PASS_RATE rate,INCOME_CODE,
 nvl((select sum(no_of_person) 
  from PO_REMITTANCE_VW x
   where to_number(to_char(a.remittance_for_date,'MM')) =l_month
   and x.details=a.details and x.PASS_RATE=a.PASS_RATE and x.INCOME_CODE=a.INCOME_CODE
   ),0) tot_nos_for_month,
    nvl((select sum(TOT_AMT) 
  from PO_REMITTANCE_VW x
   where to_number(to_char(a.remittance_for_date,'MM')) =l_month
   and x.details=a.details and x.PASS_RATE=a.PASS_RATE and x.INCOME_CODE=a.INCOME_CODE
   ),0) tot_for_month,
    nvl((select sum(no_of_person) 
  from PO_REMITTANCE_VW x
   where to_number(to_char(a.remittance_for_date,'RRRR')) =l_year
   and x.details=a.details and x.PASS_RATE=a.PASS_RATE and x.INCOME_CODE=a.INCOME_CODE
   ),0) tot_nos_for_year,
    nvl((select sum(TOT_AMT) 
  from PO_REMITTANCE_VW x
   where to_number(to_char(a.remittance_for_date,'RRRR')) =l_year
   and x.details=a.details and x.PASS_RATE=a.PASS_RATE and x.INCOME_CODE=a.INCOME_CODE
   ),0) tot_for_year
 from PO_REMITTANCE_VW a
 where a.LOCATION = p_location; 
 
 
exception
 when others then
 null;
 --raise_application_error (-20000,sqlerrm);
 --po_process_pkg.PO_ERROR_TRAP(sqlerrm);
 
end; 
/

