CREATE OR REPLACE PROCEDURE           "RPT_CH007_PROC" (
P_RECORDSET  OUT     SYS_REFCURSOR,
p_date               DATE default null,
p_shift              varchar2 default null)
is

begin
OPEN P_RECORDSET FOR 
  select * from RPT_CH007_TEMP
  where TO_DATE(TRANS_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
  and SHIFT=p_shift
  ORDER BY SLNO;
 end; 
/

