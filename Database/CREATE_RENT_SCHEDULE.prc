CREATE OR REPLACE procedure EPISVOC.create_rent_schedule (f_from_date     date,
                                f_to_date       date,
                                --f_interval_days number,
                                f_allotment_no  varchar2,
                                f_plot_type     varchar2,
                                f_plot_area     number,
                                f_area_uom      varchar,
                                f_zone          varchar2,
                                f_assess_date   date,
                                f_party_code    varchar2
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
l_plot_area           number(14,5):=0;
l_Ground_type         varchar(30);
l_rent_basis          varchar(30);
l_time_uom            varchar(30); 
l_occupancy_cnt       number:=0;
ex_occupancy_not_found EXCEPTION ;
begin

      begin
      select RENT_BASIS,(select remarks from po_m_tabdet_pcs where TABTYPE = 'CDU' and SHORT_NAME =h.RENT_BASIS)
      into l_rent_basis,l_time_uom
      from po_t_rent_req_tr h
      where trim(status_flag)='A' and ALLOTMENT_ORDER_NO=f_allotment_no;
      exception when others then
       l_rent_basis:='W';
      end;
          
     /* if l_rent_basis = 'W' then
        l_time_uom :='U/16';
      elsif l_rent_basis = 'M' then
        l_time_uom :='U/5';
      else
        l_time_uom :='U/4';  
      end if;*/

  begin
  select po_process_pkg.FUNC_GET_UNIT_CONV_FACTOR(UNIT_TIME_UOM_CD,'U/4')
  into   l_interval_days
  from   po_m_rent_license_sor
  where  location_code=f_plot_type
  and    ZONE_ID=f_zone
  and    UNIT_TIME_UOM_CD=l_time_uom
  and    f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
  and rownum = 1;
  exception when others then
   l_interval_days :=0;
  end;



if l_interval_days > 0 then
  l_total_date_diff:=ceil((f_to_date-(f_from_date-1))/l_interval_days);

  l_schedule_end_date:=f_from_date+(l_total_date_diff*l_interval_days);
  --l_temp_date:=f_from_date+1;
  l_temp_date:=f_from_date;
  l_interval_start:=l_temp_date;

  delete from PO_RENT_SCHEDULE_PROCESS;


--dbms_output.put_line(l_total_date_diff);

      if l_RENT_BASIS='M' then
        l_temp_date:=  last_day(add_months(l_temp_date,-1))+1;   
        l_interval_start:=  last_day(add_months(l_temp_date,-1))+1;
         
      end if;
    
     while  l_temp_date <=l_schedule_end_date
     loop
       if l_RENT_BASIS='M' then
         l_interval_days:=to_number(to_char(last_day(l_temp_date),'dd'));
       end if;
     
     
        if l_temp_date-l_interval_start = l_interval_days-1 then
           l_SCHEDULE_ID := l_SCHEDULE_ID+1;
           l_interval_end:=l_temp_date;
          
           
         select UNIT_QTY,UNIT_QTY_UOM_CD
         into   l_unit_qty,l_unit_qty_uom_cd
         from   po_m_rent_license_sor
         where  location_code=f_plot_type
         and    ZONE_ID=f_zone
         and    UNIT_TIME_UOM_CD=l_time_uom
         and    f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date)
         and rownum = 1;

         select RATE
         into   l_rate
         from   po_m_rent_license_sor
         where  location_code=f_plot_type
         and    ZONE_ID=f_zone
         and    UNIT_TIME_UOM_CD=l_time_uom
         and    l_SCHEDULE_ID between LOW_LIMIT and HIGH_LIMIT
         and    f_assess_date between EFFECTIVE_FROM and nvl(EFFECTIVE_TO,f_assess_date);

         begin
         --po_error_trap(l_Ground_type);
         select REMARKS into l_Ground_type
         from po_m_tabdet_pcs
         where tabtype='GT' and SHORT_NAME=f_plot_type;
         exception
         when others then
          l_Ground_type:='COVERED';
          --po_error_trap(l_Ground_type||SQLERRM);
         end;

         if l_Ground_type in ('OPEN','ROOM') then
          --po_error_trap(l_Ground_type||'IF');
         /* begin
          
          select max(TOTAL_AREA) into l_plot_area
          from po_td_rent_req_tr where RENT_REQ_DOCUMENT_NO=
          (select h.RENT_REQ_DOCUMENT_NO from po_t_rent_req_tr h
          where trim(status_flag)='A' and ALLOTMENT_ORDER_NO=f_allotment_no)
          and (start_date between l_interval_start and l_interval_end or end_date between l_interval_start and l_interval_end);

          exception when others then
            l_plot_area:=f_plot_area;
          end;*/
           l_plot_area:=f_plot_area;

         else 
         
          select count(*) 
               into  l_occupancy_cnt
              from PO_TD_RENTAL_OCCUPANCY
               where ALLOTMENT_NO=f_allotment_no 
               and to_date(OCCUPANCY_DATE,'dd/mm/rrrr')=to_date(l_temp_date,'dd/mm/rrrr');
               
         /*--by suman 
 select
(select count(*) from PO_TD_RENTAL_OCCUPANCY
where ALLOTMENT_NO=:param and OCCUPANCY_DATE>(
select max(INTERVAL_END_DATE) from PO_RENT_SCHEDULE_DATA
where PROCESS_ID in (select PROCESS_ID from PO_DEMAND_NOTE_DATA
where allotment_order_no=:param) and OCCUPANCY_DATE<=:rundate))-
(select to_date(:rundate,'dd-mm-rrrr')-max(INTERVAL_END_DATE) from PO_RENT_SCHEDULE_DATA
where PROCESS_ID in (select PROCESS_ID from PO_DEMAND_NOTE_DATA
where allotment_order_no=:param)) count_day from dual;

         */      
           
--           if l_occupancy_cnt = 0 then
--            raise ex_occupancy_not_found;
--           end if;
         
          begin
          select RENT_BASIS
          into l_rent_basis
          from po_t_rent_req_tr h
          where trim(status_flag)='A' and ALLOTMENT_ORDER_NO=f_allotment_no;
          exception when others then
           l_rent_basis:='W';
          end;  
                      
            if l_RENT_BASIS='W' then
            
              select max(AREA)
               into  l_plot_area
              from PO_TD_RENTAL_OCCUPANCY
               where ALLOTMENT_NO=f_allotment_no 
               and OCCUPANCY_DATE between l_interval_start and l_interval_start+6 ;
              
            elsif l_RENT_BASIS='M' then
            
               select max(AREA)
               into  l_plot_area
              from PO_TD_RENTAL_OCCUPANCY
               where ALLOTMENT_NO=f_allotment_no 
               and OCCUPANCY_DATE between l_interval_start and add_months(l_interval_start,1) ;              
            
           else
             select max(AREA)
               into  l_plot_area
              from PO_TD_RENTAL_OCCUPANCY
               where ALLOTMENT_NO= f_allotment_no
               and OCCUPANCY_DATE between l_interval_start and l_interval_end ;
           end if; 
             

         end if;
         --l_rent_amount:=l_rate * ceil(f_plot_area/l_unit_qty);

         l_rent_amount:=l_rate * ceil(l_plot_area/l_unit_qty);


         insert into PO_RENT_SCHEDULE_PROCESS
         values(f_allotment_no,f_party_code,l_schedule_id,l_interval_start,l_interval_end,l_interval_days,
         l_rate,l_unit_qty,nvl(l_plot_area,f_plot_area),ceil(l_rent_amount));
         l_interval_start:=l_temp_date+1;
        end if;

        l_temp_date:=l_temp_date+1;


     end loop;
 end if;
exception 
when ex_occupancy_not_found then
null;
--po_error_trap(l_temp_date||'--'||SQLERRM);
--raise_application_error('-20001','Rental Occupancy Not found for some days'||l_temp_date);
WHEN OTHERS THEN
NULL;
end; 
/

