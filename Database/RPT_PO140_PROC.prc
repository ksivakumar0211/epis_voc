CREATE OR REPLACE procedure EPISVOC.RPT_PO140_PROC
(
p_recordset   OUT   sys_refcursor,
p_ia_ea_no             Varchar2)
is
l_from_date     date;
l_to_date       date;
l_temp_date       date;
l_IA_EA_NO      varchar2(20);
l_QTY_TONS      number;
l_VESSEL_NO     varchar2(20);
l_VESSEL_NAME   varchar2(200);
l_CARGO_CD_DESC varchar2(200);
l_occupancy_qty    number;
l_upto_release_qty number;
l_addmission_qty   number;
l_delivery_qty     number;
l_prev_bal_qty     number;
l_bal_qty          number;

 begin 
 delete from RPT_PO140_TEMP;
 
 select min(MOVEMENT_DATE) into l_from_date from PO_T_TRANSIT_MOVEMENT_CR where IA_EA_NO=p_ia_ea_no;
 select max(MOVEMENT_DATE) into l_to_date from PO_T_TRANSIT_MOVEMENT_CR where IA_EA_NO=p_ia_ea_no;

    select h.IA_EA_NO,d.QTY_TONS,v.VESSEL_NO ,v.VESSEL_NAME,c.CARGO_CD_DESC
    into l_IA_EA_NO,l_QTY_TONS,l_VESSEL_NO ,l_VESSEL_NAME,l_CARGO_CD_DESC
    from PO_TH_IA_EA h, PO_TD_IA_EA_CONV_CARGO d,
    vs_vsinfo_vw v,vs_m_cargomst c
    where h.IA_EA_NO=d.IA_EA_NO
    and h.vessel_no=v.vessel_no 
    and d.cargo_cd=c.cargo_cd
    and h.IA_EA_NO=p_ia_ea_no;

 l_temp_date:=l_from_date;

  while l_temp_date <= l_to_date+1
  loop
  
  
  select nvl(sum(QTY),0) into l_occupancy_qty
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=p_ia_ea_no
          and  to_date(MOVEMENT_DATE,'dd/mm/rrrr') <to_date(l_temp_date,'dd/mm/rrrr')
          and IN_OUT_FLAG='I';
  
  select nvl(sum(QTY),0) into l_upto_release_qty
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=p_ia_ea_no
          and  to_date(MOVEMENT_DATE,'dd/mm/rrrr') <to_date(l_temp_date,'dd/mm/rrrr')
          and IN_OUT_FLAG='O';

        l_prev_bal_qty:=l_occupancy_qty-l_upto_release_qty;
  
  select nvl(sum(QTY),0) into l_addmission_qty
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=p_ia_ea_no
          and  to_date(MOVEMENT_DATE,'dd/mm/rrrr') =to_date(l_temp_date,'dd/mm/rrrr')
          and IN_OUT_FLAG='I';
  
  select nvl(sum(QTY),0) into l_delivery_qty
          from PO_T_TRANSIT_MOVEMENT_CR
          where IA_EA_NO=p_ia_ea_no
          and  to_date(MOVEMENT_DATE,'dd/mm/rrrr') =to_date(l_temp_date,'dd/mm/rrrr')
          and IN_OUT_FLAG='O';
  
  
        l_bal_qty:=(l_prev_bal_qty +l_addmission_qty)-l_delivery_qty;

         
   insert into 
   RPT_PO140_TEMP
   values (
   l_IA_EA_NO,           
   l_CARGO_CD_DESC,           
   l_QTY_TONS,     
   l_VESSEL_NO,          
   l_VESSEL_NAME,        
   l_temp_date, 
   l_prev_bal_qty,          
   l_addmission_qty,    
   l_delivery_qty,       
   l_bal_qty   
   );
   
   
   l_temp_date:=l_temp_date+1;
  end loop;
  
commit;
OPEN P_RECORDSET FOR
select * from RPT_PO140_TEMP order by MOVE_DATE;


 end; 
/

