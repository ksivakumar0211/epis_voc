CREATE OR REPLACE function EPISVOC.po_wharfage_rate (p_cargo_cd             varchar2,
                           p_uom_cd               varchar2,
                           p_foreign_coastal_flag varchar2,
                           p_zone_id              varchar2,
                           p_wharfage_qty         number,
                           p_fob_cif_value        number,
                           p_trans_date           date)
return number
is

 v_wharfage_rate    number(12,2):=0;
 v_wharfage_amt     number(12,2):=0;
 v_uom_desc         varchar2(10);
 v_sor_uom_desc     varchar2(10);
 v_sor_uom_cd       varchar2(10);
 v_conv_factor      number(14,5):=1;
 v_wharfage_qty     number(15,2):=0;
 v_advelorum_flag   varchar2(1);
 v_unsp_rate        number(15,2):=42;   
 v_unsp_pct         number(15,2):=0.3;
 v_wharfage_amt_a     number(12,2):=0;
 v_wharfage_amt_b     number(12,2):=0;
 l_unsp_rate        number(15,2):=42;   
 l_unsp_pct         number(15,2):=0.3;

begin

    begin
      select rate, uom_cd,advelorum_flag
      into   v_wharfage_rate, v_sor_uom_cd,v_advelorum_flag
      from   po_m_wharfage_sor
      where  cargo_cd = p_cargo_cd
      and    foreign_coastal_flag = p_foreign_coastal_flag
      and    zone_id = p_zone_id
      and    NVL(ACTIVE_DEACTIVE_FLAG,'Y')='Y'
      and    p_trans_date between effective_from and nvl (effective_to,p_trans_date);


     exception
     when no_data_found then
               v_wharfage_rate:=0;
     when others then
     --pt_trap_exception(8,sysdate, ' from_date',sqlerrm);
               v_wharfage_rate:=0;
               v_sor_uom_cd :=null;
     end;
       --pt_trap_exception(8,sysdate, ' b4',v_wharfage_rate);
       
      
 if v_advelorum_flag = 'N' then
   if v_wharfage_rate <> 0 then

        if nvl(v_sor_uom_cd,'0') <> p_uom_cd then
            v_conv_factor:=po_process_pkg.func_get_unit_conv_factor(p_uom_cd,v_sor_uom_cd);
            v_wharfage_qty:=po_process_pkg.ROUNDPOINT5(p_wharfage_qty)*v_conv_factor;
        else
            v_wharfage_qty:=po_process_pkg.ROUNDPOINT5(p_wharfage_qty);
        end if;

            v_wharfage_amt:= (v_wharfage_qty)*v_wharfage_rate;
   else  --unspecified cargo rate calculation 
    
      begin
      select short_name into l_unsp_rate 
      from po_m_tabdet_pcs
      where tabtype='USC' and DESCRIPT=decode(p_zone_id,'ZONE/1','A','B')||p_foreign_coastal_flag||'M'; 
      exception when others then
       l_unsp_rate:=v_unsp_rate;
      end;
      
      begin
      select short_name into l_unsp_pct 
      from po_m_tabdet_pcs
      where tabtype='USC' and DESCRIPT=decode(p_zone_id,'ZONE/1','A','B')||p_foreign_coastal_flag||'V'; 
      exception when others then
        l_unsp_pct:= v_unsp_pct;
      end; 
      
      v_unsp_rate:=l_unsp_rate;
      v_unsp_pct:=l_unsp_pct;

        if nvl(v_sor_uom_cd,'0') <> p_uom_cd then
            v_conv_factor:=po_process_pkg.func_get_unit_conv_factor(p_uom_cd,v_sor_uom_cd);
            v_wharfage_qty:=po_process_pkg.ROUNDPOINT5(p_wharfage_qty)*v_conv_factor;
        else
            v_wharfage_qty:=po_process_pkg.ROUNDPOINT5(p_wharfage_qty);
        end if;
          v_wharfage_amt_a:=(v_wharfage_qty)*v_unsp_rate ;
          v_wharfage_amt_b:=ceil(((p_fob_cif_value*v_unsp_pct)/100));
          v_wharfage_amt:= greatest(v_wharfage_amt_a,v_wharfage_amt_b);   
    --unspecified cargo rate calculation          
   end if;
 else 
 --pt_trap_exception(8,sysdate, ' after',v_wharfage_rate);
            v_wharfage_amt:=ceil(((p_fob_cif_value*v_wharfage_rate)/100));
 end if;

--return v_wharfage_amt;

if v_wharfage_amt > 0 and v_wharfage_amt <= 50 then  
 return greatest(v_wharfage_amt,50);
else 
 return v_wharfage_amt;
end if;


exception when others then
--pt_trap_exception(8,sysdate, ' excp',sqlerrm);
 return 50;
end po_wharfage_rate; 
/

