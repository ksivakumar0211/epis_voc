CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_DEMAND_VW
(SLNO, BERTH, LUSER, VESSEL_OPERATION, CARGO, 
 STEVADOR_GANG, OBS, TC, MAI, WM, 
 SM, MAZ, SHORE_GANG, SHORE_TC, SHORE_MAS, 
 SHORE_MAZ, TRANS_DATE, TRANS_DAY, SHIFT)
AS 
select (select max(SLNO) from RPT_CH004_TEMP ppp ) +1 SLNO,
                xx.berth,
                xx.luser,
                xx.vessel_operation,
                xx.cargo,
                null stevador_gang,
               -- xx.type_of_indent,--xx.indent_code,
                0 obs,
                null tc,
                null mai,
                null wm,
                null sm,
               null maz,
               xx.g shore_gang,
                yy.tc shore_tc,
                yy.mai shore_mas,
                yy.maz shore_maz,
                xx.trans_date,
               to_char(xx.trans_date,'Day') trans_day,
                 xx.shift
from (select distinct (select c.position_name from vs_md_loc_position c where c.position_cd=a.position_cd)berth,
       a.stevedor_agent luser,
       (select d.vessel_name from vs_vsinfo_endr_vw d where d.calinv_vcn=a.vcn) vessel_operation,
       f.cargo_cd_desc cargo,
       a.no_of_gang_demanded g,
       a.type_of_indent type_of_indent,
       a.indent_code indent_code,
       a.expected_date_of_work trans_date,
       a.shift_asked shift
     from chlp_th_agent_indent_info a,chlp_m_cargo_manscale_datum e,vs_m_cargomst f
where a.type_of_indent ='S'
--and a.indent_code=b.indent_code
--and a.position_cd=c.position_cd
and a.commodity_id=e.commodity_id
and e.cargo_cd=f.cargo_cd)xx,
(select b.indent_code,
sum(b.tc) tc,
sum(b.mai) mai,
sum(b.wm) wm,
sum(b.sm)sm,
sum(b.maz) maz
from chlp_td_agent_indent_info b
--where b.indent_code='IND/000029'
group by b.indent_code)yy
where xx.indent_code=yy.indent_code
/



