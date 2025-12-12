CREATE OR REPLACE PROCEDURE EPISVOC."CHLP_PROC_DEMAND" (p_date varchar2,p_shift varchar2) is
cursor cur_demand is
select rownum rn,pp.priority_srl_no,pp.berth,pp.luser,pp.vessel_operation,pp.cargo,pp.stevador_gang,
pp.type_of_indent,pp.obs,pp.tc,pp.mai,pp.wm,pp.sm,pp.maz,pp.trans_date,pp.shift,pp.shore_gang,pp.shore_tc,pp.shore_mas,pp.shore_maz,
to_char(pp.trans_date,'Day') trans_day
from(select   a.priority_srl_no,
              a.BERTH,
              a.LUSER,
              a.VESSEL_OPERATION,
              a.CARGO,
               to_char(a.STEVADOR_GANG)STEVADOR_GANG,
              a.TYPE_OF_INDENT,
              a.OBS,
              to_char(a.TC)TC,
              to_char(a.MAI)MAI,
              to_char(a.WM)WM,
              to_char(a.SM)SM,
              to_char(a.MAZ)MAZ,
              a.TRANS_DATE,
              a.SHIFT,
              to_char(a.SHORE_GANG)SHORE_GANG,
              to_char(a.SHORE_TC)SHORE_TC,
              to_char(a.SHORE_MAS)SHORE_MAS,
              to_char(a.SHORE_MAZ)SHORE_MAZ,
              a.TRANS_DAY,
              a.POSITION_CD
from chlp_demand_n_vw a
union all
select  b.priority_srl_no,
        b.BERTH,
        b.LUSER,
        b.VESSEL_OPERATION,
        b.CARGO,
        to_char(b.STEVADOR_GANG)STEVADOR_GANG,
        b.TYPE_OF_INDENT,
        b.OBS,
      to_char(b.TC)TC,
      to_char(b.MAI)MAI,
      to_char(b.WM)WM,
      to_char(b.SM)SM,
      to_char(b.MAZ)MAZ,
        b.TRANS_DATE,
        b.SHIFT,
    to_char(b.SHORE_GANG)SHORE_GANG,
    to_char(b.SHORE_TC)SHORE_TC,
    to_char(b.SHORE_MAS)SHORE_MAS,
    to_char(b.SHORE_MAZ)SHORE_MAZ,
        b.TRANS_DAY,
        b.POSITION_CD
from  chlp_demand_s_vw b
)pp
where to_date(TRANS_DATE,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
and shift=p_shift
order by 2,5,1;

--cursor cur_demand_s is
l_srno number;
l_sm varchar2(5);
l_wm varchar2(5);
l_tc varchar2(5);
l_sm_num  number;
l_wm_num number;
l_tc_num number;
l_vassel varchar2(200);
count_v number;
cj_flag number;
begin
    delete from RPT_CH004_TEMP ;
   commit;
     for r in cur_demand loop
      if r.type_of_indent ='N' then
    ----------------
   begin
            select distinct substr(bb.reliever,1,2)reliever_s,
                            substr(bb.reliever,4,2)reliever_w,
                            substr(bb.reliever,7,2)reliever_c
            into l_sm,l_wm,l_tc
            from chlp_th_agent_indent_info aa,
                Chlp_Mh_Cargo_Man_Scal_Dtls bb
            where aa.is_reliever='Y'
             and aa.type_of_indent='N'
             and aa.manning_scale_id =bb.manning_scale_id --= 'MS/0000024'
             and trunc(aa.expected_date_of_work)=TO_DATE(p_date,'dd/mm/rrrr')
             and aa.shift_asked=p_shift
             and bb.reliever is not null;
   /* exception when others then
      l_sm:=0;
      l_wm:=0;
      l_tc:=0;
      */
      
            if l_sm='SM' then
             l_sm_num:=1;
            end if; 
            if l_wm='WM' then
               l_wm_num:=1;
            end if; 
            if l_tc='TC' then
               l_tc_num:=1;
            end if;   
    end ;
 
  ------------------------------------     
if nvl(l_vassel,' ') <> r.VESSEL_OPERATION then
     l_vassel:=r.VESSEL_OPERATION; 
      cj_flag:=0;
     if r.BERTH='CJ2' then
        count_v:=0;
        cj_flag:=1;
     else
        count_v:=1;
     end if;
 else 
       count_v:=count_v+1;
 end if;
 if cj_flag=1 then
      if count_v=0 then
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
                                        1 ,    ---r.OBS,
                                        r.TC , ---+ nvl(l_sm_num,0)
                                        0 ,       ----r.MAI,
                                        r.WM ,----+ nvl(l_wm_num,0)
                                        r.SM ,---+ nvl(l_tc_num,0)
                                        r.MAZ,
                                        null,
                                        null,
                                        null,
                                        null,
                                        r.TRANS_DATE,
                                        r.TRANS_DAY,
                                        r.SHIFT);                         
        elsif count_v=1 then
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
                                        0 ,    ---r.OBS,
                                        r.TC + nvl(l_sm_num,0),
                                        1 ,       ----r.MAI,
                                        r.WM + nvl(l_wm_num,0),
                                        r.SM + nvl(l_tc_num,0),
                                        r.MAZ,
                                        null,
                                        null,
                                        null,
                                        null,
                                        r.TRANS_DATE,
                                        r.TRANS_DAY,
                                        r.SHIFT);
          elsif count_v>1 then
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
                                    0 ,    ---r.OBS,
                                    r.TC , ---+ nvl(l_sm_num,0)
                                    0 ,       ----r.MAI,
                                    r.WM ,----+ nvl(l_wm_num,0)
                                    r.SM ,---+ nvl(l_tc_num,0)
                                    r.MAZ,
                                    null,
                                    null,
                                    null,
                                    null,
                                    r.TRANS_DATE,
                                    r.TRANS_DAY,
                                    r.SHIFT); 
          end if;                          
    elsif count_v=1 then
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
                                        1 ,    ---r.OBS,
                                        r.TC + nvl(l_sm_num,0),
                                        1 ,       ----r.MAI,
                                        r.WM + nvl(l_wm_num,0),
                                        r.SM + nvl(l_tc_num,0),
                                        r.MAZ,
                                        null,
                                        null,
                                        null,
                                        null,
                                        r.TRANS_DATE,
                                        r.TRANS_DAY,
                                        r.SHIFT);
          elsif count_v>1 then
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
                                    0 ,    ---r.OBS,
                                    r.TC , ---+ nvl(l_sm_num,0)
                                    0 ,       ----r.MAI,
                                    r.WM ,----+ nvl(l_wm_num,0)
                                    r.SM ,---+ nvl(l_tc_num,0)
                                    r.MAZ,
                                    null,
                                    null,
                                    null,
                                    null,
                                    r.TRANS_DATE,
                                    r.TRANS_DAY,
                                    r.SHIFT);                                                          
    end if;                            
           commit;
       
    /* if r.berth='CJ2' then
       update RPT_CH004_TEMP
       set STEVADOR_MAS=0;
      end if; */
      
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
         commit;
     for rec in ( select * from chlp_demand_s_vw x
                    where to_date( x.trans_date,'dd/mm/rrrr') =TO_DATE(p_date,'dd/mm/rrrr')
                    and  x.shift=p_shift
                    and NOT EXISTS (select * from RPT_CH004_TEMP y Where y.berth=x.berth and y.usr=x.luser and y.vessel_operation=x.vessel_operation and y.cargo=x.cargo))
         loop
         
        -- exit when rec%NOTFOUND;

         
            select nvl(max(SLNO),0) + 1 into l_srno
             from  RPT_CH004_TEMP;
         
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
                         values(l_srno,
                                                rec.BERTH,
                                                rec.LUSER,
                                                rec.VESSEL_OPERATION,
                                                rec.CARGO,
                                                null,
                                                null,
                                                null,
                                                null,
                                                null,
                                                null,
                                                null,
                                                rec.SHORE_GANG,
                                      rec.SHORE_TC,
                                      rec.SHORE_MAS,
                                      rec.SHORE_MAZ,
                                                rec.TRANS_DATE,
                                                rec.TRANS_DAY,
                                                rec.SHIFT);                       
      
      commit;
      end loop;
     
    end if;
   end loop;
 
end;
/
