CREATE OR REPLACE TRIGGER EPISVOC."POPULATE_PILOT_M_TGR" 
   AFTER INSERT OR UPDATE
   ON chlp_m_employee
   FOR EACH ROW
DECLARE
   l_desg   VARCHAR2 (20);
BEGIN
   SELECT pval
     INTO l_desg
     FROM tc_gn_m_systemparams
    WHERE UPPER (pkey) = 'VS.PILOTINCENTIVE.DESIGNATION';

   IF INSERTING AND :NEW.designation_id = l_desg
   THEN
      INSERT INTO vs_m_pilot
                  (pilot_cd, pilot_nm,
                   del_flag, created_by, created_on, man_code
                  )
           VALUES (:NEW.employee_roll, :NEW.employee_name,
                   :NEW.act_deact_flag, 'SAP', SYSDATE, 'P'
                  );
   ELSIF     UPDATING
         AND :NEW.designation_id = l_desg
         AND :NEW.designation_id <> :OLD.designation_id
   THEN
      INSERT INTO vs_m_pilot
                  (pilot_cd, pilot_nm,
                   del_flag, created_by, created_on, man_code
                  )
           VALUES (:NEW.employee_roll, :NEW.employee_name,
                   :NEW.act_deact_flag, 'SAP', SYSDATE, 'P'
                  );
   ELSIF     UPDATING
         AND :OLD.designation_id = l_desg
         AND :NEW.designation_id <> :OLD.designation_id
   THEN
      UPDATE vs_m_pilot
         SET del_flag = 'Y',
             modified_by = 'SAP',
             modified_on = SYSDATE
       WHERE pilot_cd = :NEW.employee_roll;
   ELSIF UPDATING AND :NEW.designation_id = l_desg
   THEN
      UPDATE vs_m_pilot
         SET pilot_nm = :NEW.employee_name,
             del_flag = :NEW.act_deact_flag,
             modified_by = 'SAP',
             modified_on = SYSDATE
       WHERE pilot_cd = :NEW.employee_roll;
   END IF;
END populate_pilot_m_tgr;
/




