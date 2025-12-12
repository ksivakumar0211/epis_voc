CREATE OR REPLACE PROCEDURE "RPT_PO251_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
p_from_date varchar2,
p_to_date   varchar2)
is
begin
  --  OPEN P_RECORDSET FOR
 --  select *
--from RPT_PO251_TEMP where VACATION_DATE between to_date(p_from_date,'DD-MM-RRRR')
--and to_date(p_to_date,'DD-MM-RRRR');

OPEN P_RECORDSET FOR
select initcap((select AGENT_NM from PO_MH_AGENT where PARTY_CD=a.party_code)) Agent_Name,
initcap((select CARGO_CD_DESC from VS_M_CARGOMST where cargo_cd = a.cargo_code)) Cargo_Name,
initcap((select vessel_name from VS_VSINFO_VW where CALINV_VCN=a.vcn)) Vessel_Name,
 a.ALLOTMENT_ORDER_NO Allotment_no ,
 a.ALLOTMENT_ORDER_DATE Allotment_Date,
a.QUANTITY Area,
b.vacation_date Vacation_Date,
(( select sum(nvl(RENT_AMOUNT,0))+po_process_pkg.PO_GET_ST_VALUE(sum(nvl(RENT_AMOUNT,0))) 
 from PO_DEMAND_NOTE_DATA 
 where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
 and DEMAND_NOTE_ID in 
(select demand_note_id from 
 CT_T_ASSESS_DEMAND_NOTE 
 where cfs_no in 
 (select ref_cfs_no from gn_th_invoice 
 where PAYMENT_REALISED_FLAG='Y')) )
) Rent_collect
from PO_T_RENT_REQ_TR a,PO_TH_RENTAL_ENDORSE b
--VS_M_CARGOMST d,
--VS_VSINFO_VW e
where a.ALLOTMENT_ORDER_NO=b.APPL_NO
--and a.CARGO_CODE=d.CARGO_CD
--and a.vcn=e.CALINV_VCN
and LOCATION_CODE not in ('MYO','MYC')
and VACATION_STATUS='Y'
and to_date(VACATION_DATE,'DD-MM-RRRR') between to_date(p_from_date,'DD-MM-RRRR')
and to_date(p_to_date,'DD-MM-RRRR');


 end; 
/

