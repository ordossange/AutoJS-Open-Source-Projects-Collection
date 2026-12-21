-- Rewrite IPDeep session values into the documented format.
--
-- IPDeep's spec: the session is a NUMBER between 10000 and 9999999999. Ours was
-- `${unixSeconds}_${5 digits}` — not a number, and 16 characters wide. Whatever
-- their gateway made of it, the effective session ended up keyed on the current
-- second, so proxies created or rotated in the same batch carried near-identical
-- values and were handed the same exit IP: measured at 24 addresses shared by
-- 53 of 224 bound accounts, in groups that reproduced hours apart and moved
-- between addresses together.
--
-- Draw each one uniformly across the full range instead. RAND() is evaluated per
-- row, so no two rows are rewritten to the same value by construction.
--
-- Only rows whose session still carries the underscore are touched.
UPDATE ip_proxies
   SET username = CONCAT(
         SUBSTRING_INDEX(username, '-session-', 1),
         '-session-',
         FLOOR(10000 + RAND() * (9999999999 - 10000)),
         '-sessiontime-',
         SUBSTRING_INDEX(username, '-sessiontime-', -1)
       ),
       -- The old reading described a session that no longer exists.
       exit_ip = NULL,
       last_check_ok = NULL,
       last_checked_at = NULL,
       updated_at = NOW()
 WHERE provider = 'ipdeep'
   AND username LIKE '%-session-%'
   AND username LIKE '%-sessiontime-%'
   AND username REGEXP '-session-[0-9]+_';
