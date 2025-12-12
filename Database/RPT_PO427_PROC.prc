CREATE OR REPLACE PROCEDURE "RPT_PO427_PROC" (
P_RECORDSET          OUT     SYS_REFCURSOR,
P_FROM_DATE          VARCHAR2,
P_TO_DATE            VARCHAR2
)
is
begin

 OPEN P_RECORDSET FOR
  select rownum,commodity,imp_country_port,imp_indian_flag,imp_foreign_flag,imp_total,0 imp_indian_flag_prev,0 imp_foreign_flag_prev,0 imp_total_prev,
exp_country_port,exp_indian_flag,exp_foreign_flag,exp_total,0 exp_indian_flag_prev,0 exp_foreign_flag_prev,0 exp_total_prev
from
(
select n.exp_commodity commodity,m.imp_country_port,m.imp_indian_flag,m.imp_foreign_flag,m.imp_total,
n.exp_country_port,n.exp_indian_flag,n.exp_foreign_flag,n.exp_total
from
(
select imp_commodity,imp_country_port,imp_indian_flag,imp_foreign_flag,(nvl(imp_indian_flag,0) + nvl(imp_foreign_flag,0)) imp_total
from
(
select e.CARGO_CD_DESC imp_commodity,d.COUNTRY_NAME imp_country_port ,0 imp_indian_flag, count(*) imp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_COUNTRY d , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND A.VCN = c.CALINV_VCN
and b.ORG_DES_COUNTRY = d.COUNTRY_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'I'
and c.STATUS_FOREIGN_COASTAL = 'F'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy') 
group by e.CARGO_CD_DESC, d.COUNTRY_NAME
UNION
select e.CARGO_CD_DESC imp_commodity,d.PORT_NM imp_country_port, count(*)  imp_indian_flag, 0 imp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_PORT d  , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND a.VCN = c.CALINV_VCN
and b.ORG_DES_PORT = d.PORT_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'I'
and c.STATUS_FOREIGN_COASTAL = 'C'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy')  
group by e.CARGO_CD_DESC,d.PORT_NM 
)
ORDER BY 1) M,
(
select exp_commodity,exp_country_port,exp_indian_flag,exp_foreign_flag,(nvl(exp_indian_flag,0) + nvl(exp_foreign_flag,0)) exp_total
from
(
select e.CARGO_CD_DESC exp_commodity,d.COUNTRY_NAME exp_country_port ,0 exp_indian_flag, count(*) exp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_COUNTRY d , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND A.VCN = c.CALINV_VCN
and b.ORG_DES_COUNTRY = d.COUNTRY_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'E'
and c.STATUS_FOREIGN_COASTAL = 'F'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy')  
group by e.CARGO_CD_DESC, d.COUNTRY_NAME
UNION
select e.CARGO_CD_DESC exp_commodity,d.PORT_NM exp_country_port, count(*)  exp_indian_flag, 0 exp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_PORT d  , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND a.VCN = c.CALINV_VCN
and b.ORG_DES_PORT = d.PORT_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'E'
and c.STATUS_FOREIGN_COASTAL = 'C'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy') 
group by e.CARGO_CD_DESC,d.PORT_NM 
)
ORDER BY 1
) N
where m.imp_commodity(+)  = n.exp_commodity
and m.imp_commodity is null
union
select m.imp_commodity commodity,m.imp_country_port,m.imp_indian_flag,m.imp_foreign_flag,m.imp_total,
n.exp_country_port,n.exp_indian_flag,n.exp_foreign_flag,n.exp_total
from
(
select imp_commodity,imp_country_port,imp_indian_flag,imp_foreign_flag,(nvl(imp_indian_flag,0) + nvl(imp_foreign_flag,0)) imp_total
from
(
select e.CARGO_CD_DESC imp_commodity,d.COUNTRY_NAME imp_country_port ,0 imp_indian_flag, count(*) imp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_COUNTRY d , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND A.VCN = c.CALINV_VCN
and b.ORG_DES_COUNTRY = d.COUNTRY_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'I'
and c.STATUS_FOREIGN_COASTAL = 'F'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy') 
group by e.CARGO_CD_DESC, d.COUNTRY_NAME
UNION
select e.CARGO_CD_DESC imp_commodity,d.PORT_NM imp_country_port, count(*)  imp_indian_flag, 0 imp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_PORT d  , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND a.VCN = c.CALINV_VCN
and b.ORG_DES_PORT = d.PORT_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'I'
and c.STATUS_FOREIGN_COASTAL = 'C'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy') 
group by e.CARGO_CD_DESC,d.PORT_NM 
)
ORDER BY 1) M,
(
select exp_commodity,exp_country_port,exp_indian_flag,exp_foreign_flag,(nvl(exp_indian_flag,0) + nvl(exp_foreign_flag,0)) exp_total
from
(
select e.CARGO_CD_DESC exp_commodity,d.COUNTRY_NAME exp_country_port ,0 exp_indian_flag, count(*) exp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_COUNTRY d , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND A.VCN = c.CALINV_VCN
and b.ORG_DES_COUNTRY = d.COUNTRY_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'E'
and c.STATUS_FOREIGN_COASTAL = 'F'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy') 
group by e.CARGO_CD_DESC, d.COUNTRY_NAME
UNION
select e.CARGO_CD_DESC exp_commodity,d.PORT_NM exp_country_port, count(*)  exp_indian_flag, 0 exp_foreign_flag
from  PO_TH_IA_EA a, PO_TD_IA_EA_CONV_CARGO b, VS_VSINFO_RPTVW c,VS_M_PORT d  , VS_M_CARGOMST e
where a.IA_EA_NO = b.IA_EA_NO
and a.IA_EA_AMEND_SRL_NO  = b.IA_EA_AMEND_SRL_NO 
AND a.VCN = c.CALINV_VCN
and b.ORG_DES_PORT = d.PORT_CD
and b.CARGO_CD = e.CARGO_CD
and a.PURPOSE = 'E'
and c.STATUS_FOREIGN_COASTAL = 'C'
and c.ANCHORAGE_DT between to_date(P_FROM_DATE, 'dd-mm-yyyy') and to_date(P_TO_DATE, 'dd-mm-yyyy') 
group by e.CARGO_CD_DESC,d.PORT_NM 
)
ORDER BY 1
) N
where m.imp_commodity  = n.exp_commodity (+)
);

end; 
/

