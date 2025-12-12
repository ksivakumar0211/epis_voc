CREATE OR REPLACE function EPISVOC.ct_get_last_day_forthnight(f_str varchar2)
return date
is
l_year             varchar2(4);
l_month            varchar2(2);
l_forthnight_flag  varchar2(1);
l_dmd_start_date       DATE;
l_dmd_end_date         DATE;
begin
      SELECT SUBSTR (f_str, 1, 4)
        INTO l_year
        FROM DUAL;

      SELECT SUBSTR (f_str, 5, 2)
        INTO l_month
        FROM DUAL;

      SELECT SUBSTR (f_str, 7, 1)
        INTO l_forthnight_flag
        FROM DUAL;

      IF l_forthnight_flag = 1
      THEN
         l_dmd_start_date :=
                     TO_DATE ('1/' || l_month || '/' || l_year, 'dd/mm/rrrr');
         l_dmd_end_date :=
                    TO_DATE ('15/' || l_month || '/' || l_year, 'dd/mm/rrrr');
      ELSE
         l_dmd_start_date :=
                    TO_DATE ('16/' || l_month || '/' || l_year, 'dd/mm/rrrr');
         l_dmd_end_date := LAST_DAY (l_dmd_start_date);
      END IF;

   return l_dmd_end_date;  
exception when others then
  return LAST_DAY (sysdate);          
end; 
/

