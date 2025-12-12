CREATE OR REPLACE PACKAGE BODY "CT_PROCESS_PKG"
AS
/****************************************************************************************************
  File name:         CT_PROCESS_PKG.pkb
  Description:       This file contains a group of procedures and functions related to
                     CONTAINER MODULE.
  Version log

Version  Date(mm/dd/yyyy)      Developer            CR#/Release      Description
-------  ----------------      --------             -----------    -----------------
 1.0      30-Nov-2012       Supratim Subhabrata     Development    Initial Creation
*****************************************************************************************************/
-- global declaretion
   PROCEDURE ct_demand_note_gen (f_str VARCHAR2, f_userid VARCHAR2)
   IS
      l_year                 VARCHAR2 (4);
      l_month                VARCHAR2 (2);
      l_forthnight_flag      VARCHAR2 (1);
      l_dmd_start_date       DATE;
      l_dmd_end_date         DATE;
      l_temp_date            DATE;
      l_cnt                  NUMBER         := 0;
      l_day_serial           NUMBER         := 0;
      l_counter              NUMBER         := 0;
      l_process_id           VARCHAR2 (20);
      l_only_service_tax     NUMBER (12,2);
      l_edu_cess_st          NUMBER (12,2);
      l_higher_edu_cess_st   NUMBER (12,2);
      l_tds_pct              NUMBER (14,2) := 0;
      l_demand_note_id       VARCHAR2 (40);
      l_run_serial           VARCHAR2 (40);
      l_last_run_date        DATE;
      l_hazardous            CHAR;
      l_trap1                VARCHAR2 (40);
      l_trap                 VARCHAR2 (40);

      CURSOR c1
      IS
         SELECT   chit_no
             FROM ct_td_port_in_cont_status
          --  WHERE party_cd IS NOT NULL
              WHERE chit_no NOT IN (SELECT chit_no
                                    FROM ct_td_rent_demand_note
                                   WHERE demand_note_rent_id = f_str)
            GROUP BY chit_no;                       
         --GROUP BY party_cd, chit_no;

      CURSOR c2 (p_chit_no VARCHAR2)
      IS
         SELECT   *
             FROM ct_td_port_in_cont_status
         --   WHERE party_cd IS NOT NULL
              WHERE chit_no = p_chit_no
              AND NVL (day_serial, 0) = 0
         ORDER BY in_date;

      CURSOR c3
      IS
         SELECT *
           FROM ct_t_port_in_cont_status
          WHERE chit_no NOT IN (SELECT chit_no
                                FROM ct_td_rent_demand_note
                                WHERE demand_note_rent_id = f_str)
          AND trunc(in_date) between l_dmd_start_date and l_dmd_end_date
          AND chit_no like '%GI';
              
   BEGIN
      l_run_serial := TO_CHAR (SYSDATE, 'ddmmrrrrhhmiss');
      l_process_id := f_str;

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

      l_temp_date := l_dmd_start_date;

      FOR k IN c3
      LOOP
         l_temp_date :=
                LEAST (k.in_date, NVL (k.sical_landing_date_time, k.in_date));
         l_cnt := 0;

         BEGIN
            SELECT MAX (in_date)
              INTO l_last_run_date
              FROM ct_td_port_in_cont_status
             WHERE chit_no = k.chit_no;
         EXCEPTION
            WHEN OTHERS
            THEN
               l_last_run_date := l_dmd_end_date;
         END;

         IF l_last_run_date IS NULL
         THEN
            l_last_run_date := l_dmd_end_date;
         END IF;

         DELETE FROM ct_td_port_in_cont_status
               WHERE chit_no = k.chit_no;

         WHILE l_temp_date <= GREATEST (l_dmd_end_date, l_last_run_date) + 1
         LOOP
            SELECT COUNT (*)
              INTO l_cnt
              FROM ct_t_port_in_cont_status
             WHERE TO_DATE (l_temp_date, 'dd/mm/rrrr')
                      BETWEEN TO_DATE (LEAST (in_date,
                                              NVL (sical_landing_date_time,
                                                   in_date
                                                  )
                                             ),
                                       'dd/mm/rrrr'
                                      )
                          AND NVL (TO_DATE (out_date, 'dd/mm/rrrr'),
                                   l_dmd_end_date
                                  )
               AND chit_no NOT IN (SELECT chit_no
                                     FROM ct_td_rent_demand_note
                                    WHERE demand_note_rent_id = f_str)
               AND chit_no = k.chit_no;

            IF l_cnt > 0
            THEN
               INSERT INTO ct_td_port_in_cont_status
                  SELECT chit_no, container_no, in_port_status,
                         TO_DATE (l_temp_date, 'dd/mm/rrrr'),
                         TO_DATE (l_temp_date, 'dd/mm/rrrr'), rent_id,
                         rent_life_flag, nvl(party_cd,'X'), 0, 0, 0, l_process_id,
                         l_run_serial,
                            TO_CHAR (l_temp_date, 'RRRR')
                         || TO_CHAR (l_temp_date, 'MM')
                         || CASE
                               WHEN TO_NUMBER (TO_CHAR (l_temp_date, 'DD')) <=
                                                                            15
                                  THEN 1
                               ELSE 2
                            END,
                         sical_landing_date_time, 'N', NULL, sical_line_code, sical_line_name
                    FROM ct_t_port_in_cont_status
                   WHERE TO_DATE (l_temp_date, 'dd/mm/rrrr')
                            BETWEEN TO_DATE
                                        (LEAST (in_date,
                                                NVL (sical_landing_date_time,
                                                     in_date
                                                    )
                                               ),
                                         'dd/mm/rrrr'
                                        )
                                AND NVL (TO_DATE (out_date, 'dd/mm/rrrr'),
                                         l_dmd_end_date
                                        )
                     AND chit_no NOT IN (SELECT chit_no
                                           FROM ct_td_rent_demand_note
                                          WHERE demand_note_rent_id = f_str)
                     AND chit_no = k.chit_no;

               UPDATE ct_td_port_in_cont_status
                  SET sical_period_flag = 'Y'
                WHERE in_date BETWEEN NVL (sical_landing_date_time,
                                           ADD_MONTHS (in_date, 50)
                                          )
                                  AND k.in_date
                  AND TO_DATE (l_temp_date, 'dd/mm/rrrr')
                         BETWEEN TO_DATE
                                        (LEAST (in_date,
                                                NVL (sical_landing_date_time,
                                                     in_date
                                                    )
                                               ),
                                         'dd/mm/rrrr'
                                        )
                             AND NVL (TO_DATE (out_date, 'dd/mm/rrrr'),
                                      l_dmd_end_date
                                     )
                  AND chit_no NOT IN (SELECT chit_no
                                        FROM ct_td_rent_demand_note
                                       WHERE demand_note_rent_id = f_str)
                  AND chit_no = k.chit_no;
            END IF;

            l_temp_date := l_temp_date + 1;
         END LOOP;
      END LOOP;

      COMMIT;
      l_counter := 0;

      FOR i IN c1
      LOOP
         BEGIN
            SELECT MAX (NVL (day_serial, 0))
              INTO l_day_serial
              FROM ct_td_port_in_cont_status
             WHERE chit_no = i.chit_no AND process_id <> l_process_id;
         EXCEPTION
            WHEN OTHERS
            THEN
               l_day_serial := 0;
         END;

         l_counter := NVL (l_day_serial, 0);

         FOR j IN c2 (i.chit_no)
         LOOP
            l_counter := l_counter + 1;

            IF j.process_id = l_process_id
            THEN
               UPDATE ct_td_port_in_cont_status
                  SET day_serial = l_counter,
                      slab =
                         (CASE
                             WHEN l_counter BETWEEN 1 AND 5
                                THEN 0
                             WHEN l_counter BETWEEN 6 AND 15
                                THEN 1
                             WHEN l_counter BETWEEN 16 AND 22
                                THEN 2
                             ELSE 3
                          END
                         )
                WHERE chit_no = j.chit_no
                  AND chit_no = i.chit_no
                  AND in_date = j.in_date
                  AND NVL (rent_rate, 0) = 0
                  AND day_serial = 0
                  AND process_id = l_process_id;
            END IF;
         END LOOP;
      END LOOP;

      COMMIT;

      UPDATE ct_td_port_in_cont_status d
         SET rent_rate =
                func_get_container_rate (rent_id, day_serial,
                                         l_dmd_start_date,(select HAZARDOUS from ct_t_container_in_port_area where chit_no=d.chit_no),d.chit_no,d.container_no),
             rent_amt =
                func_get_container_rate (rent_id, day_serial,
                                         l_dmd_start_date,(select HAZARDOUS from ct_t_container_in_port_area where chit_no=d.chit_no),d.chit_no,d.container_no)
       WHERE NVL (rent_rate, 0) = 0 AND process_id = l_process_id;

      UPDATE ct_td_port_in_cont_status
         SET rent_rate = 0,
             rent_amt = 0
       WHERE sical_period_flag = 'Y' AND process_id = l_process_id; 

      BEGIN
         SELECT pval
           INTO l_only_service_tax
           FROM tc_gn_m_systemparams
          WHERE pkey = 'eq.ass.onlyservicetax';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_only_service_tax := 0;
      END;

      BEGIN
         SELECT pval
           INTO l_edu_cess_st
           FROM tc_gn_m_systemparams
          WHERE pkey = 'eq.ass.edu_cess_on_st';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_edu_cess_st := 0;
      END;

      BEGIN
         SELECT pval
           INTO l_higher_edu_cess_st
           FROM tc_gn_m_systemparams
          WHERE pkey = 'eq.ass.higher_edu_cess_on_st';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_higher_edu_cess_st := 0;
      END;

      BEGIN
         SELECT pval
           INTO l_tds_pct
           FROM tc_gn_m_systemparams
          WHERE pkey = 'po.tdsVal.rental';
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            l_tds_pct := 0;
      END;

      /*INSERT INTO ct_th_rent_demand_note
                  (demand_note_gen_date, party_cd, sical_line_code,
                   total_no_of_cont, total_rent_charge, service_tax, edu_cess,
                   higher_edu_cess, less_tds, grand_total_amt, created_by,
                   created_on, modified_by, modified_on, process_id,confirmation_flag)
         SELECT   SYSDATE demand_note_gen_date, NVL (party_cd, 'X'),
                  (SELECT sical_line_code
                     FROM ct_m_sical_port_agent_mapping
                    WHERE party_cd = a.party_cd) liner_code,
                  COUNT (DISTINCT container_no) total_no_of_cont,
                  SUM (rent_amt) total_rent_charge,
                  SUM (rent_amt * (l_only_service_tax / 100)) service_tax,
                    SUM (rent_amt * (l_only_service_tax / 100))
                  * (l_edu_cess_st / 100) edu_cess,
                    SUM (rent_amt * (l_only_service_tax / 100)
                        )
                  * (l_higher_edu_cess_st / 100) higher_edu_cess,
                    (  SUM (rent_amt)
                     + SUM (rent_amt * (l_only_service_tax / 100))
                     +   SUM (rent_amt * (l_only_service_tax / 100))
                       * (l_edu_cess_st / 100)
                     +   SUM (rent_amt * (l_only_service_tax / 100))
                       * (l_higher_edu_cess_st / 100)
                    )
                  * (l_tds_pct / 100) less_tds,
                    (  SUM (rent_amt)
                     + SUM (rent_amt * (l_only_service_tax / 100))
                     +   SUM (rent_amt * (l_only_service_tax / 100))
                       * (l_edu_cess_st / 100)
                     +   SUM (rent_amt * (l_only_service_tax / 100))
                       * (l_higher_edu_cess_st / 100)
                    )
                  - (  (  SUM (rent_amt)
                        + SUM (rent_amt * (l_only_service_tax / 100))
                        +   SUM (rent_amt * (l_only_service_tax / 100))
                          * (l_edu_cess_st / 100)
                        +   SUM (rent_amt * (l_only_service_tax / 100))
                          * (l_higher_edu_cess_st / 100)
                       )
                     * (l_tds_pct / 100)
                    ) grand_total_amt,
                  f_userid created_by, SYSDATE created_on, NULL modified_by,
                  NULL modified_on, l_process_id, NULL confirmation_flag
             FROM ct_td_port_in_cont_status a
            WHERE forthnight = l_process_id
              AND run_serial = l_run_serial
              AND party_cd <> 'X'
         GROUP BY party_cd;*/


INSERT INTO ct_th_rent_demand_note
                  (demand_note_gen_date, party_cd, sical_line_code,
                   total_no_of_cont, total_rent_charge,created_by,
                   created_on, modified_by, modified_on, process_id,confirmation_flag)
         SELECT   SYSDATE demand_note_gen_date, NVL (party_cd, 'X'),
                  /*(SELECT sical_line_code
                     FROM ct_m_sical_port_agent_mapping
                    WHERE party_cd = a.party_cd) */ 
                 sical_line_code, 
                 COUNT (DISTINCT container_no) total_no_of_cont,
                  CEIL(SUM (rent_amt)) total_rent_charge,
                  f_userid created_by, SYSDATE created_on, NULL modified_by,
                  NULL modified_on, l_process_id, NULL confirmation_flag
             FROM ct_td_port_in_cont_status a
            WHERE forthnight = l_process_id
              AND run_serial = l_run_serial
             -- AND party_cd <> 'X'
        GROUP BY  party_cd,sical_line_code; 

    INSERT INTO ct_td_rent_demand_note
         SELECT   (SELECT MAX (demand_note_id)
                     FROM ct_th_rent_demand_note h
                    WHERE sical_line_code = a.sical_line_code
                      AND process_id = l_process_id) demand_note_id,
                  chit_no,
                  (SELECT eir
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) eir,
                  (SELECT ia_ea_no
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) ia_ea_no,
                  (SELECT gate_in_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) gate_in_date_time,
                  (SELECT gate_out_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) gate_out_date_time,
                  (SELECT sical_in_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) sical_in_date_time,
                  (SELECT sical_out_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) sical_out_date_time,
                  (SELECT sical_landing_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no AND x.sical_line_code = a.sical_line_code)
                                                      sical_landing_date_time,
                  (SELECT vessel_in_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) vessel_in_date_time,
                  (SELECT vessel_out_date_time
                     FROM ct_t_container_in_port_area x
                    WHERE x.chit_no = a.chit_no
                      AND x.sical_line_code = a.sical_line_code) vessel_out_date_time,
                  container_no,
                  (SELECT container_size
                     FROM ct_t_container_in_port_area
                    WHERE chit_no = a.chit_no) container_size, in_port_status,
                  SUM (rent_amt) rent_charge, f_userid created_by,
                  SYSDATE created_on, NULL modified_by, NULL modified_on,
                  f_str demand_note_rent_id
             FROM ct_td_port_in_cont_status a
            WHERE forthnight = l_process_id
              AND run_serial = l_run_serial
           -- AND party_cd <> 'X'
          GROUP BY chit_no, container_no, in_port_status,party_cd,sical_line_code;  
   /*EXCEPTION
      WHEN OTHERS
      THEN
         raise_application_error (-20000, SQLERRM);  */
   END;
   
   FUNCTION func_get_container_rate (
      f_rent_id          VARCHAR2,
      f_day_serial       NUMBER,
      f_dmd_start_date   DATE,
      f_hazardous        VARCHAR2,
      f_chit_no          VARCHAR2,
      f_container_no     VARCHAR2
   )
      RETURN NUMBER
   IS
      l_rate            NUMBER;
      l_length          VARCHAR2 (2);
      l_origin          VARCHAR2 (1);
      l_movement        VARCHAR2 (1);
      l_security_wall   VARCHAR2 (1);
      l_free_days       NUMBER         := 0;
      l_rate_per_day    NUMBER (12, 3) := 0;
      l_exchange_rate   NUMBER;
      l_per_hazardous   NUMBER;
      l_str             VARCHAR2 (100);              
   BEGIN
      l_length        := SUBSTR (f_rent_id, 3, 2);
      l_origin        := SUBSTR (f_rent_id, 5, 1);
      l_movement      := SUBSTR (f_rent_id, 6, 1);
      l_security_wall := SUBSTR (f_rent_id, 7, 1);

      BEGIN
         BEGIN
/* select exchange_rate
 into   l_exchange_rate
 from   vs_t_usd_exchange_rate
 where  trunc(exchange_date) = trunc(f_dmd_start_date);
 exception
 when no_data_found then
 select a.exchange_rate
 into   l_exchange_rate
 from   (select exchange_rate
         from vs_t_usd_exchange_rate
         order by exchange_date desc) a
 where rownum = 1;
 end;  */
 
           
            SELECT distinct exchange_rate
            INTO  l_exchange_rate
            FROM  vs_t_usd_exchange_rate
            WHERE TRUNC (exchange_date) = (select TRUNC (sical_landing_date_time)
                                           from ct_t_port_in_cont_status
                                           where CHIT_NO=f_CHIT_NO
                                           and  CONTAINER_NO=f_CONTAINER_NO);
        EXCEPTION
           WHEN NO_DATA_FOUND THEN
            SELECT a.exchange_rate
            INTO l_exchange_rate
            FROM (SELECT   exchange_rate
                  FROM     vs_t_usd_exchange_rate
                  ORDER BY exchange_date DESC) a
            WHERE ROWNUM = 1;
         END;

         BEGIN
         SELECT pval
         INTO l_per_hazardous
         FROM tc_gn_m_systemparams
         WHERE pkey = 'ct.hazardous.percent';
       EXCEPTION
         WHEN NO_DATA_FOUND THEN
            l_per_hazardous := 0;
         END;
         
         SELECT NVL (free_days, 0)
         INTO  l_free_days
         FROM  ct_m_sor43_rental_charges
         WHERE ct_length_in_foot = l_length
         AND origin = l_origin
         AND MOVEMENT = l_movement
         AND security_wall = l_security_wall
         AND f_day_serial BETWEEN start_day AND end_day;

         SELECT NVL (rate_per_day, 0)
         INTO  l_rate_per_day
         FROM  ct_m_sor43_rental_charges
         WHERE ct_length_in_foot = l_length
         AND   origin = l_origin
         AND   MOVEMENT = l_movement
            AND security_wall = l_security_wall
            AND f_day_serial BETWEEN start_day AND end_day;
      EXCEPTION
         WHEN OTHERS
         THEN
            l_rate_per_day := 0;
      END;
      
      if f_hazardous ='Y' then
        l_rate_per_day:=l_rate_per_day+round(((l_rate_per_day*l_per_hazardous)/100),2);
      end if;
      
      IF f_day_serial <= l_free_days
      THEN
         RETURN 0;
      ELSE
         IF l_origin = 'F'
         THEN
            RETURN l_rate_per_day * l_exchange_rate;
         ELSE
            RETURN l_rate_per_day;
         END IF;
      END IF;
   EXCEPTION
      WHEN OTHERS
      THEN
         l_rate_per_day := 0;
   END;
   

   PROCEDURE ct_demand_note_id_set (f_pval NUMBER)
   IS
      PRAGMA AUTONOMOUS_TRANSACTION;
   BEGIN
      UPDATE tc_gn_m_systemparams
         SET pval = f_pval
       WHERE pkey = 'ct.demand_id_max_val';
       COMMIT;
   EXCEPTION
      WHEN OTHERS
      THEN
         ROLLBACK;
   END;

     FUNCTION gn_chit_code_gen_fn (
      p_postfix         IN   VARCHAR2,
      p_tab_name        IN   VARCHAR2,
      p_col_name        IN   VARCHAR2,
      p_srl_no_length   IN   NUMBER,
      p_gen_date        IN   DATE DEFAULT SYSDATE
      
   )
      RETURN VARCHAR2
   IS
      l_val        VARCHAR2 (20);
      l_month      VARCHAR2 (2);
      l_year       VARCHAR2 (2);
      l_ret_year   VARCHAR2 (2);
      l_srl_no     VARCHAR2 (6);
   BEGIN
      BEGIN
         SELECT TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'MM'),
                TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'RR')
           INTO l_month,
                l_year
           FROM DUAL;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            raise_application_error (-20001, 'Wrong Date Parameters....');
      END;

      l_ret_year := l_year;

      BEGIN
      
         SELECT LPAD ((NVL (MAX (TO_NUMBER (SUBSTR (chit_no, 4, 6))), 0) + 1),
                      6,
                      0
                     )
           INTO l_srl_no
           FROM ct_t_container_in_port_area
          WHERE SUBSTR (chit_no, 1, 2) = l_ret_year
          and CHIT_NO like '%'||p_postfix;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            IF p_srl_no_length = 6
            THEN
               l_srl_no := '000001';
            ELSIF p_srl_no_length = 5
            THEN
               l_srl_no := '00001';
            ELSIF p_srl_no_length = 4
            THEN
               l_srl_no := '0001';
            ELSE
               raise_application_error (-20001, 'Wrong last Parameters....');
            END IF;
      END;

      l_val := l_ret_year || '/' || l_srl_no || '/' || p_postfix;
      RETURN (l_val);
   END gn_chit_code_gen_fn;
   
function get_exchange_rate(f_sical_landing_date_time varchar2)
RETURN NUMBER IS

l_exchange_rate     number:=1;
begin
   begin   
         SELECT distinct exchange_rate
         INTO   l_exchange_rate
         FROM   vs_t_usd_exchange_rate, ct_t_port_in_cont_status
         WHERE  TRUNC(exchange_date) = TRUNC(to_date(f_sical_landing_date_time,'dd/mm/yyyy'));
        EXCEPTION
            WHEN NO_DATA_FOUND THEN
         SELECT a.exchange_rate
         INTO   l_exchange_rate
         FROM   (SELECT   exchange_rate
                 FROM     vs_t_usd_exchange_rate
                 ORDER BY exchange_date DESC) a
         WHERE ROWNUM = 1;
return(l_exchange_rate);
END;
 return(l_exchange_rate);
END;
procedure populate_rent_check_list(f_forthnight varchar2) 
IS
begin
insert into CT_T_RENT_CHECK_LIST(CONTAINER_NO,FORTNIGHT_PERIOD,LINER_CODE,FREE_DAYS,SLAB1_DAYS,SLAB2_DAYS,SLAB3_DAYS,EXCHANGE_RATE,RENT_AMOUNT,     
                                 START_DATE_TIME,FROM_DATE_TIME,TO_DATE_TIME,CONTAINER_SIZE,ICD_CFS_FSC_NONE,IMP_EXP_TRNS)
select A.Container_No,f_forthnight,A.party_cd Liner,A.Free,A.Slab1,A.Slab2,A.Slab3,CT_PROCESS_PKG.get_exchange_rate(C.sical_landing_date_time) Ex_Rate,
       B.RENT_CHARGE Amount,C.SICAL_LANDING_DATE_TIME Terminal_Landing_Date,C.IN_DATE Port_In,C.OUT_DATE Port_Out,A.Cont_Type,D.ICD_CFS_FSC_NONE PC,
       A.Imp_Exp
from
  (select container_no,party_cd,sum(free) free,sum(slab1) slab1,sum(slab2) slab2,sum(slab3) slab3,SICAL_LANDING_DATE_TIME,substr(RENT_ID,3,2) cont_type,
   substr(RENT_ID,6,1) imp_exp
from
(select container_no,decode(slab,0,rec,0) Free,decode(slab,1,rec,0) Slab1,decode(slab,2,rec,0) Slab2,decode(slab,3,rec,0) Slab3,
        SICAL_LANDING_DATE_TIME,RENT_ID,party_cd
from
(select  distinct container_no,slab,count(slab) rec,SICAL_LANDING_DATE_TIME,RENT_ID,party_cd
from     ct_td_port_in_cont_status 
where    forthnight = f_forthnight
group by container_no,slab,SICAL_LANDING_DATE_TIME,RENT_ID,party_cd
order by 1,2))   
group by container_no,SICAL_LANDING_DATE_TIME,RENT_ID,party_cd) A,ct_td_rent_demand_note B,ct_t_port_in_cont_status C, ct_t_container_in_port_area D
where A.container_no = B.container_no
and   B.container_no = C.container_no
and   C.container_no = D.CONTAINER_NO
and   B.demand_note_rent_id = f_forthnight;
end;

procedure ct_tues_handled(f_from_date varchar2,f_to_date varchar2)
IS
    l_20_ft_tue              number;    /* 1 tue */
    l_40_ft_tue              number;    /* 2 tue */
    l_45_ft_tue              number;    /* 2.25 tue */
    l_48_ft_tue              number;    /* 2.4 tue */  
    l_53_ft_tue              number;    /* 2.65 tue */
    l_total_tues             number;
begin
null;
 /* select LOG_SHEET_NO,sum(a_20_ft) "20_ft",sum(a_40_ft) "40_ft",sum(a_45_ft) "45_ft",sum(a_48_ft) "48_ft",sum(a_53_ft) "53_ft"
  from   (select LOG_SHEET_NO,decode(CONTAINER_LENGTH_IN_FOOT,20,CTSIZE,0) a_20_ft,decode(CONTAINER_LENGTH_IN_FOOT,40,CTSIZE,0) a_40_ft,
          decode(CONTAINER_LENGTH_IN_FOOT,45,CTSIZE,0) a_45_ft,decode(CONTAINER_LENGTH_IN_FOOT,48,CTSIZE,0) a_48_ft,
          decode(CONTAINER_LENGTH_IN_FOOT,53,CTSIZE,0) a_53_ft
  from 
         (select  LOG_SHEET_NO,CONTAINER_LENGTH_IN_FOOT,count(CONTAINER_LENGTH_IN_FOOT) CTSIZE
          from    PO_TD_LOGSHEET_CONT_TR B
          where   LOG_SHEET_NO in(select LOG_SHEET_NO
                                  from   PO_TH_LOGSHEET_TR A
                                  where  LOG_SHEET_ACTIVITY = 'Y'
                                  and    A.LOG_SHEET_NO = B.LOG_SHEET_NO
                                  and    A.LOGSHEET_DATE between :f_from_date and :f_to_date)     
group by LOG_SHEET_NO,CONTAINER_LENGTH_IN_FOOT))
group by LOG_SHEET_NO
order by 1*/

end;

function convert_size_to_tues(f_size number) return number
IS
l_tue number(12,2);
begin

  select remarks 
  into l_tue  
  from po_m_tabdet_pcs
  where tabtype='TUE'
  and descript=f_size;
  
  return l_tue;
exception when others then
  return 1;  
end;


FUNCTION gn_chit_code_gen_vw_fn (
      p_postfix         IN   VARCHAR2,
      p_tab_name        IN   VARCHAR2,
      p_col_name        IN   VARCHAR2,
      p_srl_no_length   IN   NUMBER,
      p_gen_date        IN   DATE DEFAULT SYSDATE
      
   )
      RETURN VARCHAR2
   IS
      l_val        VARCHAR2 (20);
      l_month      VARCHAR2 (2);
      l_year       VARCHAR2 (2);
      l_ret_year   VARCHAR2 (2);
      l_srl_no     VARCHAR2 (6);
   BEGIN
      BEGIN
         SELECT TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'MM'),
                TO_CHAR (TO_DATE (p_gen_date, 'DD/MM/RRRR'), 'RR')
           INTO l_month,
                l_year
           FROM DUAL;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            raise_application_error (-20001, 'Wrong Date Parameters....');
      END;

      l_ret_year := l_year;

      BEGIN
      
         SELECT LPAD ((NVL (MAX (TO_NUMBER (SUBSTR (chit_no, 4, 6))), 0) + 1),
                      6,
                      0
                     )
           INTO l_srl_no
           FROM ct_chit_no_vw
          WHERE SUBSTR (chit_no, 1, 2) = l_ret_year
          and CHIT_NO like '%'||p_postfix;
      EXCEPTION
         WHEN NO_DATA_FOUND
         THEN
            IF p_srl_no_length = 6
            THEN
               l_srl_no := '000001';
            ELSIF p_srl_no_length = 5
            THEN
               l_srl_no := '00001';
            ELSIF p_srl_no_length = 4
            THEN
               l_srl_no := '0001';
            ELSE
               raise_application_error (-20001, 'Wrong last Parameters....');
            END IF;
      END;

      l_val := l_ret_year || '/' || l_srl_no || '/' || p_postfix;
      RETURN (l_val);
END gn_chit_code_gen_vw_fn;
END; 
/

