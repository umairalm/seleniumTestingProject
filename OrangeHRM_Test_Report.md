# OrangeHRM Test Execution Report

| Field | Details |
|---|---|
| Project | OrangeHRM Starter UI testing |
| Course | SENG6265 |
| Project team | Umair Mallick and Aamir Mallick |
| Execution date | December 9, 2026, Pacific time |
| Basis | OrangeHRM Software Testing Project Proposal and OrangeHRM Test Plan v1.0 |
| Target | Hosted OrangeHRM Starter demo |
| Environment | Windows 11, Google Chrome 158, Java 17.0.20.1 |
| Tools | Selenium 4.50.0, JUnit Jupiter 5.14.4, Maven 3.9.9, Surefire 3.5.5 |
| Source | Branch `aamir`, base commit `4f0057d`, with local test changes included |
| OrangeHRM build | Unknown |

## Execution summary

**Automation passed.** The full Chrome run finished at 7:02 p.m. Pacific in 2 minutes 52 seconds. All 13 automated tests passed, with zero failures, errors, or skips.

| Coverage | Total | Passed | Failed or errored | Not run |
|---|---:|---:|---:|---:|
| Login tests | 7 | 7 | 0 | 0 |
| PIM tests | 6 | 6 | 0 | 0 |
| Revised test plan cases | 16 | 14 | 0 | 2 |

The pass rate was **100% for executed plan cases**. **14 of 16 planned cases** have passing evidence. Plan cases and automated test methods have different totals because some methods cover multiple cases, TC-07 uses two methods, and the delete test is outside the plan.

The proposal's TC-09, search for a nonexistent employee ID, was removed from the revised plan and has no direct execution result. The suite separately checks that a newly created employee disappears from search after deletion.

## Results by test plan case

| Case | Test and expected outcome | Observed result | Status |
|---|---|---|---|
| TC-01 | Submit valid credentials. The dashboard and signed-in controls should be available. | The dashboard opened and the account menu supported logout. | Pass |
| TC-02 | Submit an invalid username and valid password. The login should be rejected. | The invalid-credentials message appeared and the login page remained visible. | Pass |
| TC-03 | Submit a valid username and invalid password. The login should be rejected. | The invalid-credentials message appeared and the login page remained visible. | Pass |
| TC-04 | Leave the username blank and enter a valid password. Only the username should show required feedback. | The username warning appeared, the password warning was absent, and the login page remained visible. | Pass |
| TC-05 | Enter a valid username and leave the password blank. Only the password should show required feedback. | The password warning appeared, the username warning was absent, and the login page remained visible. | Pass |
| TC-06 | Save an employee with synthetic names and search by the assigned ID. The profile and saved employee data should be available. | The profile opened and the search returned the assigned ID and all three submitted names. | Pass |
| TC-07 | Leave each required name blank in a separate Add Employee attempt. The form should stay open with field-specific feedback and no record should be created. | Both attempts showed the relevant required message. The form stayed open and each pending ID returned no results. | Pass |
| TC-08 | Search for a known employee by exact ID. The result should contain the expected employee and exclude other IDs. | The search returned one row with the expected ID and submitted name. | Pass |
| TC-10 | Edit the employee’s last name, save, and reopen the profile. The new name should persist and the ID and first name should remain the same. | The reopened profile showed the updated last name, original ID, and original first name. | Pass |
| TC-11 | Run a search using an employee ID, then click Reset. Search controls should return to their defaults. | The test found the employee, reset the search, and compared all filter values with the original defaults. | Pass |
| TC-12 | Sign out and revisit the same PIM URL. The application should require authentication. | Logout returned to the login page, and reopening the employee list showed the login page again. | Pass |
| TC-14 | Sign in, add an employee, search, edit the last name, search again, reopen, and sign out. The same ID and saved name should be visible through the workflow. | The updated name appeared in the list and reopened profile with the original ID. Logout returned to login. | Pass |
| TC-18 | Attempt to create a second employee with a duplicate ID. The original record should remain unchanged. | Manual execution pending. | Not Run |
| TC-19 | Attempt to use an employee ID one character above the confirmed maximum. The invalid value should be prevented or rejected. | Confirm the allowed limit and execute the manual case. | Not Run |
| TC-20 | Submit both login fields blank. Both fields should show required feedback. | Both warnings appeared and the login page remained visible. | Pass |
| TC-21 | Submit an unused username and an incorrect password together. Authentication should be rejected. | The invalid-credentials message appeared and the login page remained visible. | Pass |

The suite also ran `deletedEmployeeDisappearsFromSearch`, which creates an employee, selects the matching record, confirms deletion, and checks that the filtered search shows no records. Result: **Pass**.

## Issues and follow-up

- The earlier full run timed out waiting for the single-row delete confirmation. The test now selects the one matching employee and uses **Delete Selected**. The earlier timeout was recorded as an automation error.
- Chrome reported a DevTools protocol version mismatch with Selenium during execution. The suite result below reflects the WebDriver test outcomes.
- Manual acceptance and exploratory sessions, Jira defect records, and macOS execution are outside the evidence summarized here. TC-18 and TC-19 still need manual results before plan sign-off.

## Reproduction and evidence

Run from the project root. The local Java 17 compiler overrides apply to this run. The project POM declares Java 25.

```powershell
mvn -B -ntp '-Dmaven.repo.local=target/maven-cache' '-Dmaven.compiler.source=17' '-Dmaven.compiler.target=17' test
```

- Login evidence. [Surefire text report](target/surefire-reports/orangeHrm.loginTest.txt) · [JUnit XML](target/surefire-reports/TEST-orangeHrm.loginTest.xml) · [Test source](src/test/java/orangeHrm/loginTest.java)
- Employee management evidence. [Surefire text report](target/surefire-reports/orangeHrm.PimTest.txt) · [JUnit XML](target/surefire-reports/TEST-orangeHrm.PimTest.xml) · [Test source](src/test/java/orangeHrm/PimTest.java)
