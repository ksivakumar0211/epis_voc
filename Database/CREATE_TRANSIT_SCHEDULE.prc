CREATE OR REPLACE procedure EPISVOC.create_transit_schedule (f_from_date     date,
                                f_to_date       date,
                                --f_interval_days number,
                                f_allotment_no  varchar2,
                                f_plot_type     varchar2,
                                f_plot_area     number,
                                f_area_uom      varchar,
                                f_zone          varchar2,
                                f_assess_date   date,
                                f_party_code    varchar2,
                                f_free_period   number,
                                f_IA_EA         varchar2
                                )
is
l_interval_days       number(3);
l_temp_date           date;
l_interval_start      date;
l_interval_end        date;
l_schedule_id         number:=0;
l_total_date_diff     number(10,2);
l_schedule_end_date   date;
l_unit_qty            number(14,5);
l_unit_qty_uom_cd     varchar(10);
l_rate                number(14,5);
l_rent_amount         number(14,5):=0;
p_cargo_cd   varchar2(10);
p_application_type varchar2(10);
p_location_code varchar2(10);
p_uom_cd  varchar2(10);
p_zone_id varchar2(10);
--added by suman
l_from_loc varchar2(10);
l_to_loc varchar2(10);

p_trans_date date;
p_days number;
p_foreign_coastal_flag varchar2(10);
p_qty number(10,2);
l_occupancy_qty number(10,2);
l_upto_release_qty number(10,2);
l_sum_rent_amount        number(14,5):=0;
v_free_period_days       number:=0;
l_free_period_counter    number:=0;
prev_p_qty               number:=0;                
begin

--po_error_trap('subha--'||f_from_date||f_to_date
--                                ||f_allotment_no
--                                ||f_plot_type
--                                ||f_plot_area
--                                ||f_area_uom 
--                                ||f_zone     
--                                ||f_assess_date
--                                ||f_party_code 
--                                ||f_free_period);


        /*if f_to_date-f_from_date >= 5 then
         l_interval_days:=6;
         else
         l_interval_days:=1;
         end if;*/
       l_interval_days:=1;

l_total_date_diff:=ceil((f_to_date-(f_from_date))/l_interval_days);

--l_schedule_end_date:=f_to_date+1;
l_schedule_end_date:=f_to_date;
l_temp_date:=f_from_date;
l_interval_start:=l_temp_date;
delete from PO_RENT_SCHEDULE_PROCESS;
delete from PO_RENT_SCHEDULE_DAILY_PROCESS;
     l_SCHEDULE_ID:=1;
     l_free_period_counter   :=0;
     while  l_temp_date <=l_schedule_end_date
     loop
       
        if f_IA_EA='E' then 
        
        prev_p_qty:=p_qty;
            
            begin
             select (select  sum(QUANTITY) from po_transit_export_qty 
                       where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO
                       and RENT_START_DATE between (select min(RENT_START_DATE) from po_transit_export_qty 
                                                        where ALLOTMENT_ORDER_NO=a.ALLOTMENT_ORDER_NO) 
                                                         and a.RENT_START_DATE) Effective_QTY
             into p_qty
             from 
             po_transit_export_qty a
             where ALLOTMENT_ORDER_NO=f_allotment_no
             and to_date(RENT_START_DATE,'dd/mm/rrrr')=to_date(l_temp_date,'dd/mm/rrrr');
             
            
            exception when others then
             p_qty:=prev_p_qty;            
            end;
        
        begin
           select TRADE_TYPE,CARGO_CD,QUANTITY_UOM
           into p_foreign_coastal_flag,p_cargo_cd,p_uom_cd
           from PO_TH_IA_EA a,PO_TD_IA_EA_CONV_CARGO b
           where a.IA_EA_NO=b.IA_EA_NO 
           and a.IA_EA_NO=f_allotment_no and rownum=1;
        
        exception when others then
          null;        
        end;
         
        else
        begin
          select TRADE_TYPE,CARGO_CD,QUANTITY_UOM
          into p_foreign_coastal_flag,p_cargo_cd,p_uom_cd
          from PO_TH_IA_EA a,PO_TD_IA_EA_CONV_CARGO b
          where a.IA_EA_NO=b.IA_EA_NO 
          and a.IA_EA_NO=f_allotment_no and rownum=1;
        
        exception when others then
          null;        
        end;


          select nvl(sum(QTY),0) into l_occupancy_qty
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=f_allotment_no
          and  to_date(MOVEMENT_DATE,'dd/mm/rrrr') <=to_date(l_temp_date,'dd/mm/rrrr')
          and IN_OUT_FLAG='I';
          
-- added by suman        
          select distinct TO_LOCATION into l_to_loc
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=f_allotment_no
          and IN_OUT_FLAG='I' and rownum=1;
          
          select distinct FROM_LOCATION into l_from_loc
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=f_allotment_no
          and IN_OUT_FLAG='O' and rownum=1;
          
          select nvl(sum(QTY),0) into l_upto_release_qty
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=f_allotment_no
          and  to_date(MOVEMENT_DATE,'dd/mm/rrrr') <=to_date(l_temp_date,'dd/mm/rrrr')
          and IN_OUT_FLAG='O';

        p_qty:=l_occupancy_qty-l_upto_release_qty;

                --po_error_trap(l_temp_date||'  p_qty--'||p_qty);
        end if;
     
       --p_qty:=l_occupancy_qty-l_upto_release_qty;
       --added by suman
       if l_to_loc=l_from_loc AND (l_to_loc='LOC/22' OR l_to_loc='LOC/8' OR l_to_loc='LOC/23' OR l_to_loc='LOC/21') then
       p_location_code:='OW';
       else
        p_location_code:='TW';
        end if;
        p_zone_id:=f_zone;
        p_trans_date:=f_assess_date;
        p_days:=l_SCHEDULE_ID*l_interval_days;
        p_application_type:=f_IA_EA;
        l_rent_amount:=po_process_pkg.func_get_demurrage_rate 
                                 (p_cargo_cd   ,
                                  p_application_type     ,
                                  p_location_code        ,
                                  p_foreign_coastal_flag ,
                                  p_uom_cd               ,
                                  p_zone_id              ,
                                  p_trans_date           ,
                                  p_days
                                       );
       -- end if;

        if nvl(p_qty,0) > 0 then
        l_sum_rent_amount:=l_sum_rent_amount+
                                  nvl(p_qty,0)*l_rent_amount;

        insert into PO_RENT_SCHEDULE_DAILY_PROCESS
        values
        ( f_allotment_no,
          l_schedule_id,
          l_temp_date,
          p_qty,
          l_upto_release_qty,
          l_rent_amount,
          nvl(p_qty,0)*l_rent_amount,
          0
          );
                 --po_error_trap(l_temp_date||'  l_rent_amount--'||l_rent_amount);
                    
        end if;

     --po_error_trap('l_temp_date'||' '||l_temp_date||' '||'p_days '||p_days||' '||'l_rent_amount'||'  '||l_rent_amount||'l_sum_rent_amount'||' '||l_sum_rent_amount||' '||'l_upto_release_qty'||' '||l_upto_release_qty||'p_qty'||' '||p_qty);


        if l_temp_date-l_interval_start = l_interval_days-1 or l_temp_date =l_schedule_end_date then


           l_interval_end:=l_temp_date;

         insert into PO_RENT_SCHEDULE_PROCESS
         values(f_allotment_no,f_party_code,l_schedule_id,l_interval_start,l_interval_end,l_interval_days,l_rent_amount,0,0,l_sum_rent_amount);
         l_interval_start:=l_temp_date+1;
         l_rent_amount:=0;
         l_sum_rent_amount:=0;

         l_SCHEDULE_ID := l_SCHEDULE_ID+1;
        end if;

        l_temp_date:=l_temp_date+1;


     end loop;
exception when others then
         null;
end; 
/

