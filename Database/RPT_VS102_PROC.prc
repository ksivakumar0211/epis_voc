CREATE OR REPLACE procedure EPISVOC.RPT_VS102_PROC(P_RECORDSET  OUT   SYS_REFCURSOR,
p_year varchar2)
is
begin


OPEN P_RECORDSET FOR 
SELECT cargo_category, cargo_cat_desc,
       CASE
          WHEN cargo_category = 'Lash'
             THEN 0
          WHEN cargo_category = 'Ro-Ro'
             THEN 0
          ELSE no_vsl
       END no_vsl,
       nrt_tot, grt_tot, dwt_tot
  FROM (SELECT
     cargo_category, cargo_cat_desc, COUNT (*) AS no_vsl,
                 SUM (nrt_mt) AS nrt_tot, SUM (grt_mt) AS grt_tot,
                 SUM (dwt_mt) AS dwt_tot
            FROM vs_stat_vsinfo_vslcat_vw vw
           WHERE vw.anchorage_dt BETWEEN TO_DATE ('01-04-'||substr(p_year,1,instr(p_year,'-')-1), 'dd-mm-rrrr')
                                     AND TO_DATE ('31-03-'||substr(p_year,1,2)||substr(p_year,instr(p_year,'-')+1), 'dd-mm-rrrr')
        GROUP BY cargo_category, cargo_cat_desc
        ORDER BY cargo_cat_order);
end; 
/

