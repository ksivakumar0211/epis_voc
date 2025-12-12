CREATE OR REPLACE PACKAGE BODY EPISVOC.PO_TRAFFIC_INCENTIVE_PKG
AS
/****************************************************************************************************************************************************
  file name:         PO_TRAFFIC_INCENTIVE_PKG.pkb

  description:       this file contains PO Traffic incentive related procedure and functions
version log 

version  date(mm/dd/yyyy)  developer                cr#/release      description
-------  -----------       --------                 -----------   ---------------------------------
1.0      1-jun-2013       Subhabrata 
/******************************************************************************************************************************************************/

   FUNCTION calculate (p_cal_str VARCHAR2)
      RETURN NUMBER
   IS
      v_return   NUMBER;
   BEGIN
      EXECUTE IMMEDIATE 'select ' || p_cal_str || ' from dual'
                   INTO v_return;

      RETURN ROUND (v_return, 2);
   END calculate;

FUNCTION get_traffic_incentive_slab (
      f_cargo_cd         VARCHAR2,
      f_operation_type   VARCHAR2,
      f_qty              NUMBER,
      f_slab_no          NUMBER
   )                                                                                         --subhabrata 
      RETURN VARCHAR
   IS
      l_datum           NUMBER;
      l_incentive_amt   NUMBER (14, 5) := 0;
      l_factor          NUMBER (14, 5) := 0;
      l_datum_1L           NUMBER;
      l_datum_1H           NUMBER;
      l_datum_2L           NUMBER;
      l_datum_2H           NUMBER;
      l_datum_3L           NUMBER;
      l_datum_3H           NUMBER;
      l_slab1           NUMBER;
      l_slab2           NUMBER;
      l_slab3           NUMBER;
      l_qty1            NUMBER:=0;
      l_qty2            NUMBER:=0;
      l_qty3            NUMBER:=0;
      l_slab            varchar2(100); 
   BEGIN
      BEGIN
         SELECT datum
           INTO l_datum
           FROM chlp_m_cargo_traffic_datum a
          WHERE a.cargo_cd = f_cargo_cd
            AND a.operation_type = f_operation_type
            AND act_deact_flag = 'N';
      EXCEPTION
         WHEN OTHERS
         THEN
            l_datum := 0;
      END;
      
--     l_datum:=100;
      l_datum_1L:=l_datum+1;
      l_datum_1H:=l_datum*1.2;
      l_datum_2L:=l_datum_1H+1;
      l_datum_2H:=l_datum*1.4;
      l_datum_3L:=l_datum_2H+1;
      l_datum_3H:=99999999;
      
      l_slab1:=0.30;
      l_slab2:=0.36;
      l_slab3:=0.44;
      
      IF f_slab_no =1 then
      l_slab:=ceil(l_datum_1L)||'-'||ceil(l_datum_1H);
      elsif f_slab_no =2 then
      l_slab:=ceil(l_datum_2L)||'-'||ceil(l_datum_2H);
      elsif f_slab_no =3 then
      l_slab:=ceil(l_datum_3L)||'-'||'Above';
      end if; 
        
      
      RETURN l_slab;
   END;

   FUNCTION incentive_for_gang (p_datum NUMBER, p_cal_gang_datum NUMBER)
      RETURN NUMBER
   AS
      l_base_rate      NUMBER;
      l_work_rate      NUMBER;
      l_f_slab         NUMBER;
      l_s_slab         NUMBER;
      l_p_r_f_slab     NUMBER;
      l_p_r_s_slab     NUMBER;
      l_total_p_rate   NUMBER;
      l_sql            LONG;
   BEGIN
      SELECT calculate (text)
        INTO l_base_rate
        FROM system_parameters
       WHERE description = 'BASE RATE FOR CHLP INSENTIVE';

      SELECT calculate (REPLACE (REPLACE (text, 'BASE RATE', l_base_rate),
                                 'ACTUAL DATUM',
                                 p_datum
                                )
                       )
        INTO l_work_rate
        FROM system_parameters
       WHERE description = 'WORKING RATE FOR CHLP INSENTIVE';

      SELECT calculate (REPLACE (text, 'ACTUAL DATUM', p_datum))
        INTO l_f_slab
        FROM system_parameters
       WHERE description = 'FIRST SLAB FOR CHLP INSENTIVE';

      SELECT calculate (REPLACE (REPLACE (REPLACE (text,
                                                   'ACTUAL DATUM',
                                                   p_datum
                                                  ),
                                          'CACULATED DATUM',
                                          p_cal_gang_datum
                                         ),
                                 ' FIRST SLAB',
                                 l_f_slab
                                )
                       )
        INTO l_s_slab
        FROM system_parameters
       WHERE description = 'SECOND SLAB FOR CHLP INSENTIVE';

      SELECT calculate (REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
                                 'FIRST SLAB',
                                 l_f_slab
                                )
                       )
        INTO l_p_r_f_slab
        FROM system_parameters
       WHERE description = 'PIECE RATE FOR FIRST SLAB CHLP INSENTIVE';

      SELECT calculate (REPLACE (REPLACE (text, 'WORK RATE', l_work_rate),
                                 'SECOND SLAB',
                                 l_s_slab
                                )
                       )
        INTO l_p_r_s_slab
        FROM system_parameters
       WHERE description = 'PIECE RATE FOR SECOND SLAB CHLP INSENTIVE';

      IF l_p_r_s_slab < 0
      THEN
         l_p_r_s_slab := 0;
      END IF;

      l_total_p_rate := l_p_r_f_slab + l_p_r_s_slab;
      RETURN l_total_p_rate;
   END incentive_for_gang;

/*procedure incentive_for_ps
AS
     l_base_rate                    NUMBER;
      l_work_rate                    NUMBER;
      l_f_slab                       NUMBER;
      l_s_slab                       NUMBER;
      l_p_r_f_slab                   NUMBER;
      l_p_r_s_slab                   NUMBER;
      l_total_p_rate                 NUMBER;
      l_sql long;

      TYPE vessel_level_amt_ref IS RECORD (
         vcn                 VARCHAR2 (20),
         date_of_allotment   DATE,
         amt                 NUMBER
      );

      TYPE vessel_level_amt_tab_ref IS TABLE OF vessel_level_amt_ref;

      TYPE chlp_incentive_calculate_ref IS TABLE OF chlp_incentive_calculate_st%ROWTYPE;

      vessel_level_amt_tab           vessel_level_amt_tab_ref
                                                := vessel_level_amt_tab_ref
                                                                           ();
      chlp_incentive_calculate_tab   chlp_incentive_calculate_ref
                                            := chlp_incentive_calculate_ref
                                                                           ();
                                                                           null;
   BEGIN

   null;


   end  incentive_for_ps;*/
   FUNCTION get_traffic_incentive (
      f_cargo_cd         VARCHAR2,
      f_operation_type   VARCHAR2,
      f_qty              NUMBER,
      f_process_wage     NUMBER
   )                                                              --subhabrata
      RETURN NUMBER
   IS
      l_datum           NUMBER;
      l_incentive_amt   NUMBER (14, 5) := 0;
      l_factor          NUMBER (14, 5) := 0;
   BEGIN
      BEGIN
         SELECT datum
           INTO l_datum
           FROM chlp_m_cargo_traffic_datum a
          WHERE a.cargo_cd = f_cargo_cd
            AND a.operation_type = f_operation_type
            AND act_deact_flag = 'N';
      EXCEPTION
         WHEN OTHERS
         THEN
            l_datum := 0;
      END;

      IF l_datum > 0
      THEN
         l_factor := f_process_wage / l_datum;
         l_incentive_amt := ROUND (((f_qty - l_datum) * l_factor));
      END IF;

      RETURN l_incentive_amt;
   END;

FUNCTION get_traffic_incentive_slab_amt (
      f_cargo_cd         VARCHAR2,
      f_operation_type   VARCHAR2,
      f_qty              NUMBER
   )                                                              --subhabrata 
      RETURN NUMBER
   IS
      l_datum           NUMBER;
      l_incentive_amt   NUMBER (14, 5) := 0;
      l_factor          NUMBER (14, 5) := 0;
      l_datum_1L           NUMBER;
      l_datum_1H           NUMBER;
      l_datum_2L           NUMBER;
      l_datum_2H           NUMBER;
      l_datum_3L           NUMBER;
      l_datum_3H           NUMBER;
      l_slab1           NUMBER;
      l_slab2           NUMBER;
      l_slab3           NUMBER;
      l_qty1            NUMBER:=0;
      l_qty2            NUMBER:=0;
      l_qty3            NUMBER:=0; 
   BEGIN
      BEGIN
         SELECT datum
           INTO l_datum
           FROM chlp_m_cargo_traffic_datum a
          WHERE a.cargo_cd = f_cargo_cd
            AND a.operation_type = f_operation_type
            AND act_deact_flag = 'N';
      EXCEPTION
         WHEN OTHERS
         THEN
            l_datum := 0;
      END;
      
      -- l_datum:=100;
      l_datum_1L:=l_datum+1;
      l_datum_1H:=l_datum*1.2;
      l_datum_2L:=l_datum_1H+1;
      l_datum_2H:=l_datum*1.4;
      l_datum_3L:=l_datum_2H+1;
      l_datum_3H:=99999999;
      
      l_slab1:=0.30;
      l_slab2:=0.36;
      l_slab3:=0.44;
      
      l_qty1:=f_qty-l_datum ;
      if l_qty1 > 0 then
      l_incentive_amt:=l_incentive_amt+( least(l_datum_1H,f_qty) - (l_datum_1L-1))*l_slab1;
      l_qty2 :=l_qty1- ( l_datum_1H - (l_datum_1L-1));
       if l_qty2 > 0 then
       l_incentive_amt:=l_incentive_amt+( least(l_datum_2H,f_qty) - (l_datum_2L-1))*l_slab2;
         l_qty3 := l_qty2 -( l_datum_2H - (l_datum_2L-1));
        if l_qty3 > 0 then
         l_incentive_amt:=l_incentive_amt+( f_qty - (l_datum_3L-1))*l_slab3;
        end if; 
       end if;
      else
      l_incentive_amt:=0;
      end if;
      
      IF l_datum= 0 THEN
       l_incentive_amt:=0;
       RETURN 0;
      ELSE
       RETURN l_incentive_amt;
      END IF;  
   
   END;

   PROCEDURE incentive_for_po (f_trans_date DATE)                 --subhabrata
   IS
      l_avg_total_basic     NUMBER;
      l_da_pct              NUMBER;
      l_da                  NUMBER;
      l_total_pay_plus_da   NUMBER;
      l_avg_pay_plus_da     NUMBER;
      l_process_wage        NUMBER;
   BEGIN
      SELECT ROUND (  (  basic1
                       + basic2
                       + basic3
                       + basic4
                       + basic5
                       + basic6
                       + basic7
                       + basic8
                       + basic9
                       + basic10
                      )
                    / 10
                   )
        INTO l_avg_total_basic
        FROM chlp_m_traffic_avg_basic
       WHERE del_flag = 'N';

      SELECT ROUND (((l_avg_total_basic * da_percentage) / 100)),
             da_percentage
        INTO l_da,
             l_da_pct
        FROM chlp_m_traffic_da
       WHERE del_flag = 'N';

      l_total_pay_plus_da := l_avg_total_basic + l_da;
      l_avg_pay_plus_da := ROUND (((l_avg_total_basic + l_da) / 30));
      l_process_wage := ROUND ((l_avg_pay_plus_da * 0.25));

      DELETE FROM chlp_t_traffic_incentive_st
            WHERE TO_DATE (process_date, 'dd/mm/rrrr') =
                                          TO_DATE (f_trans_date, 'dd/mm/rrrr');
---Supervisor ----
     INSERT INTO chlp_t_traffic_incentive_st
                  (transaction_id, transaction_date, process_date, shift,
                   LOCATION, emp_no, designation, cargo_cd, qty,
                   operation_type, avg_total_basic, da_pct, da,
                   total_pay_plus_da, avg_pay_plus_da, process_wage,
                   incentive_amount, remarks,GANG_NO,TOTAL_AMOUNT)
         SELECT   TO_CHAR (SYSDATE, 'DDMMRRRRHHMISS'), SYSDATE,
                  h.logsheet_date, h.shift, h.LOCATION,  e.empno, e.JOB job,
                  g.CARGO_DESC, round(SUM(g.qty)), g.SLING_GRAB operation_type,
                  l_avg_total_basic, l_da_pct, l_da, l_total_pay_plus_da,
                  l_avg_pay_plus_da, l_process_wage,
                  round(get_traffic_incentive_slab_amt(g.CARGO_DESC, g.SLING_GRAB, round(SUM(g.qty)))
                  /(select count(distinct GANG_NO) from PO_TD_LOGSHEET_CAR_TR where log_sheet_no = g.log_sheet_no),2),
                  '',g.GANG_NO,get_traffic_incentive_slab_amt(g.CARGO_DESC, g.SLING_GRAB, round(SUM(g.qty)) )
             FROM po_th_logsheet_tr h,
                  PO_TD_LOGSHEET_CAR_TR g,
                  PO_TD_LOGSHEET_EMP_TR e
            WHERE  h.log_sheet_no=e.LOG_SHEET_NO
               and substr(h.LOG_SHEET_NO,1,1)in ('C','L')
               and substr(g.LOG_SHEET_NO,1,1)in ('C','L')
               and substr(e.LOG_SHEET_NO,1,1)in ('C','L')
               and h.log_sheet_no = g.log_sheet_no
               and h.ZONE_ID='ZONE/1' 
               and cargo_desc in (select CARGO_CD from CHLP_M_CARGO_TRAFFIC_DATUM where DATUM > 0)
              AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
                                          TO_DATE (f_trans_date, 'dd/mm/rrrr')
         and h.logsheet_date not in (select PROCESS_DATE from chlp_t_traffic_incentive)
         and job in ('00005277')
         GROUP BY g.log_sheet_no,
                  h.logsheet_date,
                  h.shift,
                  h.LOCATION,
                  e.empno,
                  e.job,
                  g.CARGO_DESC,
                  g.SLING_GRAB,
                  g.GANG_NO;
---ODC ----
     INSERT INTO chlp_t_traffic_incentive_st
                  (transaction_id, transaction_date, process_date, shift,
                   LOCATION, emp_no, designation, cargo_cd, qty,
                   operation_type, avg_total_basic, da_pct, da,
                   total_pay_plus_da, avg_pay_plus_da, process_wage,
                   incentive_amount, remarks,GANG_NO,TOTAL_AMOUNT)
         SELECT   TO_CHAR (SYSDATE, 'DDMMRRRRHHMISS'), SYSDATE,
                  h.logsheet_date, h.shift, h.LOCATION,e.empno, e.JOB job,
                  g.CARGO_DESC, round(SUM(g.qty)), g.SLING_GRAB operation_type,
                  l_avg_total_basic, l_da_pct, l_da, l_total_pay_plus_da,
                  l_avg_pay_plus_da, l_process_wage,
                  round(round(get_traffic_incentive_slab_amt(g.CARGO_DESC, g.SLING_GRAB, round(SUM(g.qty)))
                  /(select count(distinct GANG_NO) from PO_TD_LOGSHEET_CAR_TR where log_sheet_no = g.log_sheet_no),2) / NVL((select decode(count(distinct EMPNO),0,1,count(distinct EMPNO)) 
                                                                 from PO_TD_LOGSHEET_EMP_TR e1 
                                                                 where e1.log_sheet_no=e.LOG_SHEET_NO and job in ('00005168') ),1),2),
                  '',g.GANG_NO,get_traffic_incentive_slab_amt(g.CARGO_DESC, g.SLING_GRAB, round(SUM(g.qty)))
             FROM po_th_logsheet_tr h,
                  PO_TD_LOGSHEET_CAR_TR g,
                  PO_TD_LOGSHEET_EMP_TR e         
          WHERE h.log_sheet_no=e.LOG_SHEET_NO
          and substr(h.LOG_SHEET_NO,1,1)in ('C','L')
               and substr(g.LOG_SHEET_NO,1,1)in ('C','L')
               and substr(e.LOG_SHEET_NO,1,1)in ('C','L')
               and h.log_sheet_no = g.log_sheet_no
               and h.ZONE_ID='ZONE/1'
               and cargo_desc in (select CARGO_CD from CHLP_M_CARGO_TRAFFIC_DATUM where DATUM > 0) 
              AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
                                          TO_DATE (f_trans_date, 'dd/mm/rrrr')
         and h.logsheet_date not in (select PROCESS_DATE from chlp_t_traffic_incentive)
         and job in ('00005168') 
         GROUP BY g.log_sheet_no,
                  e.LOG_SHEET_NO,
                  h.logsheet_date,
                  h.shift,
                  h.LOCATION,
                  e.empno,
                  e.job,
                  g.CARGO_DESC,
                  g.SLING_GRAB,
                  ODC_ID,
                  g.GANG_NO;


---OPERATOR  ----

          INSERT INTO chlp_t_traffic_incentive_st
                  (transaction_id, transaction_date, process_date, shift,
                   LOCATION, emp_no, designation, cargo_cd, qty,
                   operation_type, avg_total_basic, da_pct, da,
                   total_pay_plus_da, avg_pay_plus_da, process_wage,
                   incentive_amount, remarks,GANG_NO,TOTAL_AMOUNT)
         SELECT   TO_CHAR (SYSDATE, 'DDMMRRRRHHMISS'), SYSDATE,
                  h.logsheet_date, h.shift, h.LOCATION, OPERATOR_CODE empno, 
                  --(select JOB from po_td_logsheet_emp_tr where empno=OPERATOR_CODE) job,
                  (select (select DESIGNATION_ID from chlp_m_designation where DESIGNATION_ID=ee.DESIGNATION_ID ) from CHLP_M_EMPLOYEE ee where EMPLOYEE_ROLL=OPERATOR_CODE)  job,
                  g.CARGO_DESC, round(SUM(g.qty)), g.SLING_GRAB operation_type,
                  l_avg_total_basic, l_da_pct, l_da, l_total_pay_plus_da,
                  l_avg_pay_plus_da, l_process_wage,
                  round(get_traffic_incentive_slab_amt(g.CARGO_DESC, g.SLING_GRAB, round(SUM(g.qty)))
                  /(select count(distinct GANG_NO) from PO_TD_LOGSHEET_CAR_TR where log_sheet_no = g.log_sheet_no),2),
                  '',g.GANG_NO,get_traffic_incentive_slab_amt(g.CARGO_DESC, g.SLING_GRAB, round(SUM(g.qty)))
             FROM po_th_logsheet_tr h,
                  PO_TD_LOGSHEET_CAR_TR g
            WHERE  h.log_sheet_no = g.log_sheet_no
               and substr(h.LOG_SHEET_NO,1,1)in ('C','L')
               and substr(g.LOG_SHEET_NO,1,1)in ('C','L')
               and h.ZONE_ID='ZONE/1' 
              AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
                                          TO_DATE (f_trans_date, 'dd/mm/rrrr')
         and h.logsheet_date not in (select PROCESS_DATE from chlp_t_traffic_incentive)
         and cargo_desc in (select CARGO_CD from CHLP_M_CARGO_TRAFFIC_DATUM where DATUM > 0)
         and OPERATOR_CODE is not null
         GROUP BY g.log_sheet_no,
                  h.logsheet_date,
                  h.shift,
                  h.LOCATION,
                  OPERATOR_CODE,
                  --e.job,
                  g.CARGO_DESC,
                  g.SLING_GRAB,
                  OPERATOR_CODE,
                  g.GANG_NO;


      COMMIT;
   EXCEPTION
      WHEN OTHERS
      THEN
         ROLLBACK;
   END;

PROCEDURE gen_incentive_for_po (
 f_monthyear VARCHAR2,
 f_from_date OUT VARCHAR2,
 f_to_date OUT VARCHAR2
 ) --Subhabrata
 IS
 l_from_date VARCHAR2 (20);
 l_to_date VARCHAR2 (20);
 l_month VARCHAR2 (2);
 l_year VARCHAR2 (4);
 l_temp_date DATE;
 l_from_dt DATE;
 l_to_dt DATE;
 BEGIN

-- po_process_pkg.PO_ERROR_TRAP(f_monthyear);
-- po_process_pkg.PO_ERROR_TRAP(f_from_date);
-- po_process_pkg.PO_ERROR_TRAP(f_to_date);
--
 l_month := SUBSTR (f_monthyear, 1, 2);
 l_year := SUBSTR (f_monthyear, 3, 4);
 l_from_date := '01/' || l_month || '/' || l_year;
 
 /*IF l_month = '12'
 THEN
 l_to_date :=
 '20/'
 || TO_CHAR (TO_NUMBER (l_month) + 1)
 || '/'
 || TO_CHAR (TO_NUMBER (l_year) + 1);
 ELSE
 l_to_date :=
 '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/'
 || l_year;
 END IF;*/

 l_from_dt := TO_DATE (l_from_date, 'dd/mm/rrrr');
 --l_to_dt := TO_DATE (l_to_date, 'dd/mm/rrrr');
 l_to_dt:=last_day(l_from_dt);
 l_temp_date := l_from_dt;
 f_from_date := l_from_date;
 f_to_date := l_to_date;

 WHILE l_temp_date <= l_to_dt
 LOOP
 incentive_for_po (l_temp_date);
 l_temp_date := l_temp_date + 1;
 END LOOP;
 END;

   PROCEDURE gen_confirm_incentive_po (
      f_monthyear     VARCHAR2,
      f_action_flag   VARCHAR
   )                                                              --subhabrata
   IS
      l_from_date   VARCHAR2 (20);
      l_to_date     VARCHAR2 (20);
      l_month       VARCHAR2 (2);
      l_year        VARCHAR2 (4);
      l_temp_date   DATE;
      l_from_dt     DATE;
      l_to_dt       DATE;
   BEGIN
      l_month := SUBSTR (f_monthyear, 1, 2);
      l_year := SUBSTR (f_monthyear, 3, 4);
      l_from_date := '21/' || l_month || '/' || l_year;

      IF l_month = '12'
      THEN
         l_to_date :=
               '20/'
            || TO_CHAR (TO_NUMBER (l_month) + 1)
            || '/'
            || TO_CHAR (TO_NUMBER (l_year) + 1);
      ELSE
         l_to_date :=
                    '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/'
                    || l_year;
      END IF;

      l_from_dt := TO_DATE (l_from_date, 'dd/mm/rrrr');
      l_to_dt := TO_DATE (l_to_date, 'dd/mm/rrrr');

      IF f_action_flag = 'C'
      THEN
         DELETE FROM chlp_t_traffic_incentive
               WHERE transaction_date BETWEEN l_from_dt AND l_to_dt;

         INSERT INTO chlp_t_traffic_incentive
            SELECT *
              FROM chlp_t_traffic_incentive_st;
       
           
         update po_th_logsheet_tr
         set log_sheet_activity = 'Y'
         where  LOGSHEET_DATE in (select PROCESS_DATE
                               from chlp_t_traffic_incentive_st);
      
         DELETE FROM chlp_t_traffic_incentive_st;
      ELSE
         DELETE FROM chlp_t_traffic_incentive_st;
      END IF;

   EXCEPTION
      WHEN OTHERS
      THEN
         raise_application_error (-20000, 'Error in incentive generation');
   END;

   FUNCTION chlp_supv_wise_gang (
      f_date             VARCHAR2,
      f_shift            VARCHAR2,
      f_empno            VARCHAR2,
      f_operation_type   VARCHAR2
   )
      RETURN VARCHAR2
   IS
      CURSOR c1
      IS
         SELECT e.gang_no
           FROM po_th_logsheet_tr h,
                po_td_logsheet_emp_tr e,
                po_td_logsheet_gang_tr g
          WHERE h.log_sheet_no = e.log_sheet_no
            AND h.log_sheet_no = g.log_sheet_no
            AND h.log_sheet_activity = 'Y'
            AND e.gang_no = g.gang_no
            AND TO_DATE (logsheet_date, 'dd/mm/rrrr') =
                                                TO_DATE (f_date, 'dd/mm/rrrr')
            AND shift = f_shift
            AND empno = f_empno
            AND operation_type = f_operation_type;

      l_g_str   VARCHAR2 (1000);
   BEGIN
      FOR i IN c1
      LOOP
         l_g_str := l_g_str || 'G' || TO_CHAR (TO_NUMBER (i.gang_no)) || ',';
      END LOOP;

      l_g_str := SUBSTR (l_g_str, 1, LENGTH (l_g_str) - 1);
      RETURN l_g_str;
   END;

   PROCEDURE gen_incentive_for_gang (
      f_monthyear         VARCHAR2,
      f_from_date   OUT   VARCHAR2,
      f_to_date     OUT   VARCHAR2
   )                                                              --Subhabrata
   IS
      l_from_date                    VARCHAR2 (20);
      l_to_date                      VARCHAR2 (20);
      l_month                        VARCHAR2 (2);
      l_year                         VARCHAR2 (4);
      l_temp_date                    DATE;
      l_from_dt                      DATE;
      l_to_dt                        DATE;

      TYPE chlp_incentive_calculate_ref IS TABLE OF chlp_incentive_calculate_st%ROWTYPE;

      chlp_incentive_calculate_tab   chlp_incentive_calculate_ref
                                           := chlp_incentive_calculate_ref
                                                                          ();
   BEGIN
      l_month := SUBSTR (f_monthyear, 1, 2);
      l_year := SUBSTR (f_monthyear, 3, 4);
      l_from_date := '21/' || l_month || '/' || l_year;

      IF l_month = '12'
      THEN
         l_to_date :=
               '20/'
            || TO_CHAR (TO_NUMBER (1))
            || '/'
            || TO_CHAR (TO_NUMBER (l_year) + 1);
      ELSE
         l_to_date :=
                    '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/'
                    || l_year;
      END IF;

      l_from_dt := TO_DATE (l_from_date, 'dd/mm/rrrr');
      l_to_dt := TO_DATE (l_to_date, 'dd/mm/rrrr');

      DELETE FROM chlp_incentive_calculate_st;

      DELETE FROM chlp_t_incentive_allowance_st;

      FOR i IN
         (SELECT DISTINCT b.berth_gang_allot_id, b.shift_id, b.hook_point,
                          b.vcn, b.type_of_indent, b.is_dust_allow,
                          b.is_crane_allow, b.date_of_allotment, d.datum,d.commodity_id,
                          c.stevedor_agent, a.cargo_cd,
                          SUM (a.qty) OVER (PARTITION BY b.berth_gang_allot_id ORDER BY b.berth_gang_allot_id)
                                                               cal_gang_datum,
                          (SELECT COUNT (*)
                             FROM chlp_td_brthwse_gng_altmnt_rol
                            WHERE berth_gang_allot_id =
                                              b.berth_gang_allot_id
                              AND NVL (is_reliever, 'N') = 'N'
                              AND NVL (work_level, 'G') = 'G') no_of_emp
                     FROM po_td_logsheet_gang_tr a,
                          chlp_th_brth_wise_gng_altmnt b,
                          chlp_th_agent_indent_info c,
                          chlp_m_cargo_manscale_datum d
                    WHERE a.bga_id = b.berth_gang_allot_id
                      AND b.indent_code = c.indent_code
                      AND c.commodity_id = d.commodity_id
                      AND a.detaintion_type = 'W'
                      AND b.act_deact_flag = 'N'
                      AND b.date_of_allotment BETWEEN l_from_dt AND l_to_dt)
      LOOP
         chlp_incentive_calculate_tab.EXTEND;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).berth_gang_allot_id :=
                                                        i.berth_gang_allot_id;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).vcn :=
                                                                        i.vcn;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).type_of_indent :=
                                                             i.type_of_indent;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).is_dust_allow :=
                                    CASE
                                       WHEN i.is_dust_allow = 'Y'
                                          THEN 10
                                       ELSE 0
                                    END;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).is_crane_allow :=
                                   CASE
                                      WHEN i.is_crane_allow = 'Y'
                                         THEN 10
                                      ELSE 0
                                   END;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).hook_point :=
                                                                 i.hook_point;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).date_of_allotment :=
                                                          i.date_of_allotment;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).datum :=
                                                                      i.datum;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).cal_gang_datum :=
                                                             i.cal_gang_datum;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).no_of_emp :=
                                                                  i.no_of_emp;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).amt_per_gang :=
                               incentive_for_gang (i.datum, i.cal_gang_datum);
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).shift_id :=
                                                                   i.shift_id;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).stevedor_agent :=
                                                             i.stevedor_agent;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).cargo_cd :=
                                                                   i.cargo_cd;
         chlp_incentive_calculate_tab (chlp_incentive_calculate_tab.LAST).commodity_id :=
                                                                   i.commodity_id;
      END LOOP;

      FORALL j IN chlp_incentive_calculate_tab.FIRST .. chlp_incentive_calculate_tab.LAST
         INSERT INTO chlp_incentive_calculate_st
              VALUES chlp_incentive_calculate_tab (j);

      --COMMIT;
      INSERT INTO chlp_t_incentive_allowance_st
         SELECT a.vcn, b.employee_roll, b.desig_id_actual,
                b.desig_id_in_operation,
                TRUNC (a.date_of_allotment) date_of_allotment, a.shift_id,
                a.cal_gang_datum,
                ROUND ((a.amt_per_gang / a.no_of_emp), 2) incentive_amt,
                a.is_dust_allow dust_allow,
                CASE
                   WHEN b.desig_id_in_operation <> '00005003'
                      THEN 0
                   ELSE a.is_crane_allow
                END crane_allow,
                'ADMIN', SYSDATE, NULL, NULL, a.stevedor_agent, a.cargo_cd,null,null
           FROM chlp_incentive_calculate_st a,
                chlp_td_brthwse_gng_altmnt_rol b
          WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
            AND b.work_level IS NULL;

      FOR k IN (SELECT   vcn, TRUNC (date_of_allotment) date_of_allotment,
                         shift_id, stevedor_agent, cargo_cd,AVG(datum) datum,
                        -- SUM (amt_per_gang / no_of_emp) incentive_amt,
                         SUM (is_crane_allow) crane_allow,
                         SUM (is_dust_allow) dust_allow,
                         AVG (cal_gang_datum) tot_ton_handled
                    FROM chlp_incentive_calculate_st
                GROUP BY vcn,
                         TRUNC (date_of_allotment),
                         shift_id,
                         stevedor_agent,
                         cargo_cd,
                         commodity_id)
      LOOP
         INSERT INTO chlp_t_incentive_allowance_st
            SELECT k.vcn, a.employee_roll, a.desig_id_actual,
                   a.desig_id_in_operation, k.date_of_allotment, k.shift_id,
                   ROUND(k.tot_ton_handled,0),incentive_for_gang (k.datum, ROUND(k.tot_ton_handled,0))/* k.incentive_amt*/, k.dust_allow,
                   CASE
                      WHEN a.desig_id_in_operation <> '00005003'
                         THEN 0
                      ELSE k.crane_allow
                   END crane_allow,
                   'ADMIN', SYSDATE, NULL, NULL, k.stevedor_agent,
                   k.cargo_cd,null,null
              FROM chlp_td_brthwse_gng_altmnt_rol a,
                   chlp_th_brth_wise_gng_altmnt b
             WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
               AND a.work_level = 'V'
               AND TRUNC (b.date_of_allotment) = k.date_of_allotment
               AND b.shift_id = k.shift_id
               AND b.vcn = k.vcn;
      END LOOP;

      /*  UNION
        SELECT   b.vcn, b.employee_roll, b.desig_id_actual,
                 b.desig_id_in_operation,
                 TRUNC (a.date_of_allotment) date_of_allotment, a.shift_id,
                 ROUND (AVG (a.cal_gang_datum), 0) cal_gang_datum,
                   incentive_for_gang
                                (AVG (a.datum),
                                 ROUND (AVG (a.cal_gang_datum), 0)
                                )
                 / (SELECT COUNT (*)
                      FROM chlp_incentive_calculate_st c,
                           chlp_td_brthwse_gng_altmnt_rol d
                     WHERE c.berth_gang_allot_id = d.berth_gang_allot_id
                       AND d.work_level = 'V'
                       AND c.vcn = b.vcn) incentive_amt,
                 SUM (a.is_dust_allow) dust_allow,
                 CASE
                    WHEN b.desig_id_in_operation <> '01000405'
                       THEN 0
                    ELSE SUM (a.is_crane_allow)
                 END crane_allow,
                  'ADMIN', SYSDATE, NULL, NULL,a.stevedor_agent, a.cargo_cd
            FROM (SELECT a.vcn, b.employee_roll, b.desig_id_actual,
                         b.desig_id_in_operation, a.shift_id,
                         a.stevedor_agent, a.cargo_cd
                    FROM chlp_incentive_calculate_st a,
                         chlp_td_brthwse_gng_altmnt_rol b
                   WHERE a.berth_gang_allot_id = b.berth_gang_allot_id
                     AND b.work_level = 'V') b,
                 chlp_incentive_calculate_st a
           WHERE b.vcn = a.vcn
        GROUP BY b.vcn,
                 b.employee_roll,
                 b.desig_id_actual,
                 b.desig_id_in_operation,
                 a.shift_id,
                 a.stevedor_agent,
                 a.cargo_cd,
                 TRUNC (a.date_of_allotment);*/
      COMMIT;
      f_from_date := l_from_dt;
      f_to_date := l_to_dt;
   END gen_incentive_for_gang;

   PROCEDURE gen_confirm_incentive_gang (
      f_monthyear     VARCHAR2,
      f_action_flag   VARCHAR
   )                                                              --subhabrata
   IS
      l_from_date   VARCHAR2 (20);
      l_to_date     VARCHAR2 (20);
      l_month       VARCHAR2 (2);
      l_year        VARCHAR2 (4);
      l_temp_date   DATE;
      l_from_dt     DATE;
      l_to_dt       DATE;
   BEGIN
      l_month := SUBSTR (f_monthyear, 1, 2);
      l_year := SUBSTR (f_monthyear, 3, 4);
      l_from_date := '21/' || l_month || '/' || l_year;

      IF l_month = '12'
      THEN
         l_to_date :=
               '20/'
            || TO_CHAR (TO_NUMBER (l_month) + 1)
            || '/'
            || TO_CHAR (TO_NUMBER (l_year) + 1);
      ELSE
         l_to_date :=
                    '20/' || TO_CHAR (TO_NUMBER (l_month) + 1) || '/'
                    || l_year;
      END IF;

      l_from_dt := TO_DATE (l_from_date, 'dd/mm/rrrr');
      l_to_dt := TO_DATE (l_to_date, 'dd/mm/rrrr');

      IF f_action_flag = 'C'
      THEN
         DELETE FROM chlp_t_incentive_allowance
               WHERE incentive_dt BETWEEN l_from_dt AND l_to_dt;

         INSERT INTO chlp_t_incentive_allowance
         (VCN             , 
  EMP_NO          , 
  ACTUAL_DESG     , 
  OPERATOIN_DESG  , 
  INCENTIVE_DT    , 
  SHIFT           , 
  TOT_TON_HANDLED , 
  INCENTIVE_AMT   , 
  DUST_ALLOW      , 
  CRANE_ALLOW     , 
  CREATED_BY      , 
  CREATED_ON      , 
  MODIFIED_BY     , 
  MODIFIED_ON     , 
  STEVEDOR_AGENT  , 
  CARGO)
            SELECT 
            VCN             , 
  EMP_NO          , 
  ACTUAL_DESG     , 
  OPERATOIN_DESG  , 
  INCENTIVE_DT    , 
  SHIFT           , 
  TOT_TON_HANDLED , 
  INCENTIVE_AMT   , 
  DUST_ALLOW      , 
  CRANE_ALLOW     , 
  CREATED_BY      , 
  CREATED_ON      , 
  MODIFIED_BY     , 
  MODIFIED_ON     , 
  STEVEDOR_AGENT  , 
  CARGO
              FROM chlp_t_incentive_allowance_st;

         DELETE FROM chlp_t_incentive_allowance_st;
      ELSE
         DELETE FROM chlp_t_incentive_allowance_st;
      END IF;
   EXCEPTION
      WHEN OTHERS
      THEN
         raise_application_error (-20000, 'Error in incentive generation');
   END;
/*procedure incentive_for_gang_test(f_trans_date date) --subhabrata
is
begin
   insert into
   CHLP_T_INCENTIVE_ALLOWANCE_ST
   select * from CHLP_T_INCENTIVE_ALLOWANCE;
end;*/
function gn_auto_cnt_gen(f_srno number)
return number
is
l_srno number;
pragma autonomous_transaction;

begin
  select counter+incrementer
  into l_srno
  from gn_auto_counter
  where srno =f_srno;

  update gn_auto_counter
  set counter=l_srno
  where srno =f_srno;
commit;  
  return l_srno;
exception when others then 
return 1;
rollback;   
end;  
END; 
/

