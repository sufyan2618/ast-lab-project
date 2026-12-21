# Task 3 - DVWA SQL Injection (High security)

CSE482 Automated Software Testing lab, Part C.

Module: SQL Injection. Security level: High. Target was a DVWA instance (digininja/DVWA) installed and run locally (Apache + PHP 8.3 + MariaDB), reachable only at 127.0.0.1. Nothing here touched anything outside that local copy.

One compatibility fix was needed to run DVWA on PHP 8.3: newer PHP makes mysqli throw an exception on a bad query instead of returning false, so a deliberately broken injection crashed the page with a generic server error instead of DVWA's own "Something went wrong" message. Adding `mysqli_report(MYSQLI_REPORT_OFF);` to `dvwa/includes/dvwaPage.inc.php` (inside `dvwaDatabaseConnect()`) fixes that. It's a known fix for running old DVWA on newer PHP and doesn't change anything about the actual vulnerability.

## Files

```
pentest.py              drives the whole attack through a real browser (Playwright)
crack_hashes.py         stage 8, offline dictionary attack on the extracted hashes
screenshots/            3 screenshots (view source, full dump, cracked hashes)
logs/query_log.json     every query used, with its result
logs/full_dump.txt      raw text of the full user/hash dump
logs/crack_hashes_output.txt
```

The full stage-by-stage write-up with every query and the answers to the six questions is in the report at the repo root (`CSE482_Lab_Project_Submission.docx`), this README just covers the files.

## Stages

1. Looked at the source for the SQLi page at High (View Source button) to see how the input is handled differently from Low/Medium.
2. Confirmed the field is injectable with a quote probe and a true/false pair.
3. Found the column count with ORDER BY instead of guessing UNION SELECT 1,2,3 one by one.
4. Got the DB version and current database name with UNION SELECT @@version, database().
5. Listed every table and then every column of `users` through information_schema.
6. Pulled the password hash length and the first character of admin's hash using only true/false queries, no data or errors shown.
7. Dumped every user and password hash in one UNION query.
8. Cracked all 5 hashes locally with a small dictionary script (they're all unsalted MD5 of common words).
