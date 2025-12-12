CREATE OR REPLACE FORCE VIEW EPISVOC.CHLP_DEMAND_SUPPLY_N_VW
(CNT, SHORT_DESG, TRANS_DATE, BERTH, LUSER, 
 VESSEL_OPERATION, CARGO, PRIORITY_SRL_NO, SHIFT_ID, TYPE_OF_INDENT, 
 SHORE_TC, SHORE_MAS, SHORE_MAZ)
AS 
select sum(xx.cnt)cnt,
       xx.short_desg,
       xx.trans_date,
       yy.berth,
       yy.luser,
       yy.vessel_operation,
       yy.cargo,
       yy.priority_srl_no,
       xx.shift_id,
       xx.type_of_indent,
       null shore_tc,
       null shore_mas,
      null shore_maz
from (select  count(*)cnt,
              cc.short_desg ,
              trunc(aa.date_of_allotment) trans_date,
              aa.indent_code,
              aa.shift_id,
              aa.type_of_indent
      from chlp_th_brth_wise_gng_altmnt aa,
           chlp_td_brthwse_gng_altmnt_rol bb,
           chlp_m_designation  cc,
           vs_vsinfo_endr_vw dd
      where aa.berth_gang_allot_id=bb.berth_gang_allot_id
        and bb.desig_id_in_operation=cc.designation_id
--and trunc(aa.date_of_allotment)='19-nov-2012'
--and aa.shift_id=1
        and aa.type_of_indent='N'
        and dd.calinv_vcn=aa.vcn
        group by cc.short_desg ,
        trunc(aa.date_of_allotment) ,
        aa.indent_code,
        aa.shift_id,
        aa.type_of_indent)xx,
   (select distinct (select c.position_name from vs_md_loc_position c where c.position_cd=a.position_cd)berth,
       a.stevedor_agent luser,
       (select d.vessel_name from vs_vsinfo_endr_vw d where d.calinv_vcn=a.vcn) vessel_operation,
       f.cargo_cd_desc cargo,
       --a.no_of_gang_demanded g,
      -- a.type_of_indent type_of_indent,
       a.indent_code indent_code,
      -- a.expected_date_of_work trans_date,
      -- a.shift_asked shift,
      -- a.position_cd,
       g.priority_srl_no
     from chlp_th_agent_indent_info a,
          chlp_m_cargo_manscale_datum e,
          vs_m_cargomst f,
          chlp_m_day_wise_brth_priority g
    where a.type_of_indent ='N'
    --and a.indent_code=b.indent_code
    --and a.position_cd=c.position_cd
    and a.commodity_id=e.commodity_id
    and e.cargo_cd=f.cargo_cd
    and  a.position_cd=g.position_cd
    and trim(upper(to_char(a.expected_date_of_work,'Day')))=g.day_of_the_week)yy
where xx.indent_code=yy.indent_code
-----and xx.shift_id=1
-----and xx.trans_date='19-nov-2012'
group by xx.short_desg,
         xx.trans_date,
         yy.berth,
         yy.luser,
         yy.vessel_operation,
         yy.cargo,
         yy.priority_srl_no,
         xx.shift_id,
          xx.type_of_indent
order by yy.priority_srl_no,yy.berth,yy.luser,yy.vessel_operation
/*
union all
select sum(xx.cnt)cnt,
       xx.short_desg,
       xx.trans_date,
       yy.berth,
       yy.luser,
       yy.vessel_operation,
       yy.cargo,
       yy.priority_srl_no,
       xx.shift_id,
       xx.type_of_indent,
       null shore_tc,
       null shore_mas,
      null shore_maz
from (select  count(*)cnt,
              cc.short_desg ,
              trunc(aa.date_of_allotment) trans_date,
              aa.indent_code,
              aa.shift_id,
              aa.type_of_indent
      from chlp_th_brth_wise_gng_altmnt aa,
           chlp_td_brthwse_gng_altmnt_rol bb,
           chlp_m_designation  cc,
           vs_vsinfo_endr_vw dd
      where aa.berth_gang_allot_id=bb.berth_gang_allot_id
        and bb.desig_id_in_operation=cc.designation_id
--and trunc(aa.date_of_allotment)='19-nov-2012'
--and aa.shift_id=1
        and aa.type_of_indent='S'
        and dd.calinv_vcn=aa.vcn
        group by cc.short_desg ,
        trunc(aa.date_of_allotment) ,
        aa.indent_code,
        aa.shift_id,
        aa.type_of_indent)xx,
   (select distinct (select c.position_name from vs_md_loc_position c where c.position_cd=a.position_cd)berth,
       a.stevedor_agent luser,
       (select d.vessel_name from vs_vsinfo_endr_vw d where d.calinv_vcn=a.vcn) vessel_operation,
       f.cargo_cd_desc cargo,
       --a.no_of_gang_demanded g,
      -- a.type_of_indent type_of_indent,
       a.indent_code indent_code,
      -- a.expected_date_of_work trans_date,
      -- a.shift_asked shift,
      -- a.position_cd,
       g.priority_srl_no
     from chlp_th_agent_indent_info a,
          chlp_m_cargo_manscale_datum e,
          vs_m_cargomst f,
          chlp_m_day_wise_brth_priority g
    where a.type_of_indent ='S'
    --and a.indent_code=b.indent_code
    --and a.position_cd=c.position_cd
    and a.commodity_id=e.commodity_id
    and e.cargo_cd=f.cargo_cd
    and  a.position_cd=g.position_cd
    and trim(upper(to_char(a.expected_date_of_work,'Day')))=g.day_of_the_week)yy
where xx.trans_date='19-nov-2012'
and xx.shift_id=1
and xx.indent_code=yy.indent_code
group by xx.short_desg,
         xx.trans_date,
         yy.berth,
         yy.luser,
         yy.vessel_operation,
         yy.cargo,
         yy.priority_srl_no,
         xx.shift_id,
         xx.type_of_indent
--order by yy.priority_srl_no,yy.berth,yy.luser,yy.vessel_operation
*/
/



