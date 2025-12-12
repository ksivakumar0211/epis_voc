CREATE OR REPLACE FUNCTION EPISVOC.EQ_ENDORSEMENT_SHIFT_CALC
(p_shift            varchar2,
p_tran_date         date,
p_idle_flag         varchar2,
p_from_date         date,
p_to_date           date) 
return number is
l_no_of_shift                       EQ_T_EQUIP_USAGE.NO_OF_SHIFTS%type :=0;
l_tran_date                         date;
l_first_half_from_date              date;
l_first_half_to_date                date;
l_second_half_from_date             date;
l_second_half_to_date               date;
l_shift                             EQ_T_EQUIP_USAGE.SHIFT%type;
v_cnt                               number := 0;
v_cnt_first_half                    number := 0;
l_status                            varchar2 (1):= 'N';



begin
   l_shift                              := p_shift;
   l_tran_date                          := p_tran_date;

   if l_shift = '1' then
      l_first_half_from_date            :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'06:00'),'dd/mm/rrrr hh24:mi');
      l_first_half_to_date              :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'10:00'),'dd/mm/rrrr hh24:mi');
      l_second_half_from_date           :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'10:00'),'dd/mm/rrrr hh24:mi');
      l_second_half_to_date             :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'14:00'),'dd/mm/rrrr hh24:mi');
   elsif l_shift = '2' then
      l_first_half_from_date            :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'14:00'),'dd/mm/rrrr hh24:mi');
      l_first_half_to_date              :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'18:00'),'dd/mm/rrrr hh24:mi');
      l_second_half_from_date           :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'18:00'),'dd/mm/rrrr hh24:mi');
      l_second_half_to_date             :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'22:00'),'dd/mm/rrrr hh24:mi');
   elsif l_shift = '3' then
      l_first_half_from_date            :=  to_date((to_char(l_tran_date,'dd/mm/rrrr') ||'22:00'),'dd/mm/rrrr hh24:mi');
      l_first_half_to_date              :=  to_date((to_char((l_tran_date +1 ),'dd/mm/rrrr') ||'02:00'),'dd/mm/rrrr hh24:mi');
      l_second_half_from_date           :=  to_date((to_char((l_tran_date +1 ),'dd/mm/rrrr') ||'02:00'),'dd/mm/rrrr hh24:mi');
      l_second_half_to_date             :=  to_date((to_char((l_tran_date +1 ),'dd/mm/rrrr') ||'06:00'),'dd/mm/rrrr hh24:mi');
   end if;

   if p_idle_flag = 'N' then

         if (p_from_date between l_first_half_from_date and l_first_half_to_date) and  (p_to_date between l_first_half_from_date and l_first_half_to_date) then
        
             l_no_of_shift := 0.5 ;

         elsif (p_from_date between l_first_half_from_date and l_first_half_to_date) and  (p_to_date between l_second_half_from_date and l_second_half_to_date) then
           
                l_no_of_shift := 1 ;
      elsif (p_from_date between l_second_half_from_date and l_second_half_to_date) and  (p_to_date between l_second_half_from_date and l_second_half_to_date) then
      
             l_no_of_shift := 0.5 ;
      end if;
   else
      l_no_of_shift := 0;
   end if;

return (l_no_of_shift);
end; 
/

