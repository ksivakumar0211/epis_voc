CREATE OR REPLACE FORCE VIEW EPISVOC.VS_LOGSHEET_SHIFT_CARGO_VW
(VCN, QTY_MT, LOGSHEET_DATE, LOCATION, SHIFT, 
 LOG_SHEET_NO)
AS 
select 
vcn, qty_mt, logsheet_date,LOCATION,SHIFT,LOG_SHEET_NO
from
(select 
vcn, cargo_cd_desc,
sum(qty_mt) over(partition by vcn,logsheet_date,LOCATION,SHIFT,LOG_SHEET_NO) qty_mt
, logsheet_date,LOCATION,SHIFT,LOG_SHEET_NO,
row_number() over(partition by vcn,logsheet_date,LOCATION order by qty_mt asc) sl_no,
count(vcn) over(partition by vcn,logsheet_date,LOCATION) max_no 
from
(SELECT vcn, crmst.cargo_cd_desc, NVL (qty_mt, 0) qty_mt, logsheet_date,
       LOCATION,SHIFT,logsh.LOG_SHEET_NO
  FROM po_th_logsheet_tr logsh,
       po_td_logsheet_car_tr cntd,
       (SELECT cargo_cd, cargo_cd_desc
          FROM vs_m_cargomst
         WHERE del_flag = 'N') crmst
 WHERE logsh.log_sheet_no = cntd.log_sheet_no
   AND crmst.cargo_cd = cntd.cargo_desc 
UNION ALL
SELECT vcn, 'Container' cargo_cd_desc,
       (NVL (ia_teus, 0) + NVL (ea_teus, 0)
       + (NVL (ra_teus, 0)))*15 qty_mt, logsheet_date, LOCATION,SHIFT,logsh.LOG_SHEET_NO
  FROM po_th_logsheet_tr logsh, po_td_logsheet_cont_summ_tr cntd
 WHERE logsh.log_sheet_no = cntd.log_sheet_no))
 where
 sl_no = max_no
/



