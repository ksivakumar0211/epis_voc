CREATE OR REPLACE procedure EPISVOC.proc_demand(p_date varchar2,p_shift varchar2) is
cursor cur_demand is
select rownum rn,pp.berth,pp.luser,pp.vessel_operation,pp.cargo,pp.stevador_gang,pp.type_of_indent,pp.obs,pp.tc,pp.mai,pp.wm,pp.sm,pp.maz,pp.trans_date,pp.shift,pp.shore_gang,pp.shore_tc,pp.shore_mas,pp.shore_maz,to_char(pp.trans_date,'Day') trans_day
from(
select distinct xx.berth,
                xx.luser,
                xx.vessel_operation,
                xx.cargo,
                xx.g stevador_gang,
                xx.type_of_indent,--xx.indent_code,
                1 obs,
                yy.tc,
                yy.mai,
                yy.wm,
                yy.sm,
                yy.maz,
                xx.trans_date,
                xx.shift,
                null shore_gang,
                null shore_tc,
                null shore_mas,
                null shore_maz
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
where a.type_of_indent ='N'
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
union all
select distinct xx.berth,
                xx.luser,
                xx.vessel_operation,
                xx.cargo,
                null stevador_gang,
                xx.type_of_indent,--xx.indent_code,
                0 obs,
                null tc,
                null mai,
                null wm,
                null sm,
               null maz,
                xx.trans_date,
                xx.shift,
                xx.g shore_gang,
                yy.tc shore_tc,
                yy.mai shore_mas,
                yy.maz shore_maz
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
where xx.indent_code=yy.indent_code)pp
where to_date(TRANS_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
and shift=p_shift
order by 1,3;

begin
	delete from RPT_CH004_TEMP ;
   commit;
	 for r in cur_demand loop
	  if r.type_of_indent ='N' then
	   insert into RPT_CH004_TEMP  (SLNO,
                                  BERTH,
                                  USR,
                                  VESSEL_OPERATION,
                								  CARGO,
                								  STEVADOR_GANG,
                								  STEVADOR_OBS,
                								  STEVADOR_TC,
                								  STEVADOR_MAS,
                								  STEVADOR_WM,
                								  STEVADOR_SM,
                								  STEVADOR_MAZ,
                								  SHORE_GANG,
                								  SHORE_TC,
                								  SHORE_MAS,
                								  SHORE_MAZ,
                								  TRANS_DATE,
                								  TRANS_DAY,
                								  SHIFT)
                         values(r.RN,
                								r.BERTH,
                								r.LUSER,
                								r.VESSEL_OPERATION,
                								r.CARGO,
                								r.STEVADOR_GANG,
                								r.OBS,
                								r.TC,
                								r.MAI,
                								r.WM,
                								r.SM,
                								r.MAZ,
                								null,
                								null,
                								null,
                								null,
                								r.TRANS_DATE,
                								r.TRANS_DAY,
                								r.SHIFT);
           -- commit;
    elsif r.type_of_indent ='S' then
	       update RPT_CH004_TEMP cc
		     set SHORE_GANG=r.SHORE_GANG,
  			     SHORE_TC=r.SHORE_TC,
			       SHORE_MAS=r.SHORE_MAS,
			       SHORE_MAZ=r.SHORE_MAZ
         where to_date(cc.trans_date,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
          and cc.shift=p_shift
          and cc.BERTH=r.BERTH
          and cc.USR=r.LUSER
          and cc.VESSEL_OPERATION=r.VESSEL_OPERATION
          and cc.CARGO=r.CARGO;
          
        insert into RPT_CH004_TEMP(SLNO,
                                   BERTH,
                                   USR,
                                   VESSEL_OPERATION,
                          				 CARGO,
                          				 STEVADOR_GANG,
                          				 STEVADOR_OBS,
                          				 STEVADOR_TC,
                          				 STEVADOR_MAS,
                          				 STEVADOR_WM,
                          				 STEVADOR_SM,
                          				 STEVADOR_MAZ,
                          				 SHORE_GANG,
                          				 SHORE_TC,
                          				 SHORE_MAS,
                          				 SHORE_MAZ,
                          				 TRANS_DATE,
                          				 TRANS_DAY,
                          				 SHIFT)  
       select * from chlp_demand_vw x
       where to_date( x.trans_date,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
        and  x.shift=p_shift
       and NOT EXISTS (select * from RPT_CH004_TEMP y Where y.berth=x.berth and y.usr=x.luser and y.vessel_operation=x.vessel_operation and y.cargo=x.cargo);
      commit;
    end if;
   end loop;
end;
/

