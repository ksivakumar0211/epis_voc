CREATE OR REPLACE TRIGGER EPISVOC.chlp_rec_updation_status_tgr
   BEFORE INSERT OR UPDATE
   ON EPISVOC.CHLP_M_EMPLOYEE    FOR EACH ROW
DECLARE
BEGIN
   IF INSERTING
   THEN
      IF :new.department_id = '00001000'
         AND:new.designation_id IN
                  ('00005000',
                   '00005001',
                   '00005002',
                   '00005003',
                   '00005004',
                   '00005005')
      THEN
         :new.record_status := 'I';
      END IF;
   ELSIF UPDATING
   THEN
      IF :new.department_id = '00001000'
         AND:new.designation_id IN
                  ('00005000',
                   '00005001',
                   '00005002',
                   '00005003',
                   '00005004',
                   '00005005')
         AND:new.designation_id <> :old.designation_id
      THEN
         :new.record_status := 'U';
      END IF;
   END IF;
END;
/




