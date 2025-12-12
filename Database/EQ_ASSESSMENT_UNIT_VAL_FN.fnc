CREATE OR REPLACE FUNCTION EPISVOC.EQ_ASSESSMENT_UNIT_VAL_FN (p_cfs_no  varchar2
)
return varchar2 IS
l_no_of_shifts                             number(5,1);
l_no_of_hrs                               number(10);
l_tons_handled                            number(14,3);

l_uom                                     varchar2 (20);
l_unit_val                                number(14,3);
v_val                                     varchar2 (40);
BEGIN

   begin
        select SUM(NVL(B.NO_OF_SHIFT,0)),SUM(NVL(B.TOTAL_TONNES,0)),SUM(NVL(B.NO_OF_HOURS,0))
        into l_no_of_shifts,l_tons_handled,l_no_of_hrs
        from EQ_TD_EQUIP_HIRE_ASS b
        where B.CFS_NO            = p_cfs_no;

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
END EQ_ASSESSMENT_UNIT_VAL_FN; 
/

