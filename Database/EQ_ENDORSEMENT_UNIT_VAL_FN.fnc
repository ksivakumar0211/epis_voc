CREATE OR REPLACE FUNCTION EPISVOC.EQ_ENDORSEMENT_UNIT_VAL_FN (p_cfs_no  varchar2
)
return varchar2 IS
l_no_of_shifts                             number(5,1);--EQ_T_EQUIP_USAGE.NO_OF_SHIFTS;
l_no_of_hrs                               number(8,2);--EQ_T_EQUIP_USAGE.NO_OF_HRS;
l_tons_handled                            number(14,3);--EQ_T_EQUIP_USAGE.TONS_HANDLED;

l_uom                                     varchar2 (20);
l_unit_val                                number(14,3);
v_val                                     varchar2 (40);
BEGIN

   begin
        select SUM(NVL(a.NO_OF_SHIFTS,0)),SUM(NVL(a.TONS_HANDLED,0)),SUM(NVL(a.NO_OF_HRS,0))
        into l_no_of_shifts,l_tons_handled,l_no_of_hrs
        from EQ_T_EQUIP_USAGE a,EQ_TD_EQUIP_HIRE_ASS b
        where a.EQ_HIRE_ASSM_ID = b.EQ_HIRE_ASSM_ID
        and a.HIRE_ASSM_SRL_NO  = b.HIRE_ASSM_SRL_NO
        and b.CFS_NO            = p_cfs_no
        and a.IDLE_FLAG         = 'N'
        and a.TO_TIME is not null;

   exception
     when no_data_found then
        l_no_of_shifts  := 0;
        l_tons_handled  := 0;
        l_no_of_hrs     := 0;
   end;

   if l_no_of_shifts > 0 and l_tons_handled = 0 and l_no_of_hrs = 0 then
     l_uom      := 'Shift';
     l_unit_val := l_no_of_shifts;
   elsif l_no_of_shifts = 0 and l_tons_handled = 0 and l_no_of_hrs > 0 then
     l_uom := 'Hours';
     l_unit_val := l_no_of_hrs;
   elsif l_no_of_shifts = 0 and l_tons_handled > 0 and l_no_of_hrs = 0 then
     l_uom := 'Tons Handled';
     l_unit_val := l_tons_handled;
   else
     v_val := null;
   end if;
   v_val := l_unit_val ||'   '||l_uom;
return (v_val);
END EQ_ENDORSEMENT_UNIT_VAL_FN; 
/

