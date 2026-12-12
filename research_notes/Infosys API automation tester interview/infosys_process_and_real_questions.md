# Infosys Interview Process & Actually-Reported Questions — API Automation Tester / QA Automation Engineer (India, late 2026)

**Scope note for the report writer:** This file covers Infosys-SPECIFIC intelligence only. Generic "top N API questions" are deliberately excluded.

**Source-reliability key used throughout:**
- **[A] First-hand candidate report** — named/dated candidate account (Glassdoor interview entry, LinkedIn/Medium write-up, SoftwareTestingo submission attributed to a named candidate, Naukri Code360 experience).
- **[B] Aggregator of candidate reports** — site that republishes candidate submissions (SoftwareTestingo). Content is plausibly real but undated/unverifiable in places.
- **[C] SEO content farm / likely AI-generated** — writes in a confident first person ("I've debriefed dozens of candidates") with no named author or verifiable sourcing. Treat all numbers from these as unverified. CareerLens, Testleaf, Payilagam, 4achievers, Internshala, mysticmoondust, techsarvam, prepnplaced, interviewstorm, goodspace, intervue, ophyai, getjobwithabu all fall here.

**Biggest honest caveat up front:** I found **no first-hand Infosys candidate report dated 2026 that is specifically about an API-automation / REST Assured role.** The richest Infosys-specific question corpus is 2021–2025 and is Selenium-centric with API topics bolted on. Everything below is labelled with its date so the writer can age-discount it.

---

## Q1. What is the Infosys interview funnel for experienced QA/automation hires? Rounds, names, duration, mode?

### Takeaway
Infosys laterals in QA/automation most commonly report **2–3 rounds: one or two technical rounds (45–60 min each), sometimes a combined managerial+technical round, then a short HR/salary round.** There is no single fixed funnel — it varies by business unit and account, and candidate reports contradict each other on round count. Technical rounds are now predominantly virtual (Teams/Skype), with some accounts still running an in-person second round.

### Cited Findings
- **[A] Glassdoor, Bengaluru, Nov 2025 — three rounds:** a virtual technical round, an **in-person coding round**, and an HR call. Technical round covered Selenium, Java/OOP and a login-screen automation task; the in-person round included a coding question, writing XPath, and **some API testing questions** — [Glassdoor Infosys Test Automation Engineer](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[A] Glassdoor, Pune, Sept 2026 — two rounds:** one technical (Core Java, Selenium, reverse string, palindrome, TestNG execution) + one HR — [Glassdoor Infosys Test Automation Engineer](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[A] Glassdoor, Bangalore Rural, Mar 2026 — three rounds:** a **~30-minute** first round on Java + Agile scenario questions; a **combined managerial-plus-technical** round on Selenium locators and scenarios; then HR — [Glassdoor Infosys Test Automation Engineer](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[A] Glassdoor, Test Automation Engineer, updated Feb 2026:** candidate describes the process as "structured" — **online technical assessment → technical interview → managerial/HR round.** Technical interview covered real-time framework implementation, core Java (OOP, collections), Selenium (locators, waits, actions), TestNG annotations, and CI/CD (Jenkins, Git) — [Glassdoor Infosys Test Automation Engineer](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[B] SoftwareTestingo, Automation Tester, 4–6 yrs exp, submission dated 27.03.2025, sourced from LinkedIn posts — three rounds:** Round 1 Technical, Round 2 Technical, **Round 3 (HR) = "Salary Negotiations" only** — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] SoftwareTestingo, Test Analyst, Pune, 3.7 yrs, Aditi Kumari, 03.10.2022:** 2 rounds; technical round had **a 2-person panel** of "2 Technical people" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] SoftwareTestingo, Bangalore, 3–5 yrs, 24.02.2021:** "2nd Round was managerial, So they asked me some scenario-based questions" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] SoftwareTestingo, 04.01.2021:** round explicitly labelled **"Skype Round"** — evidence of long-standing remote delivery of Infosys technical rounds — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[A] Glassdoor community post (QA/dev, undated but recent):** candidate waited **20 days between round 1 and round 2**, round 2 was "also Technical like the first round, I thought it'd be a Manager Round," the interview "started with a 1hr delay which seemed normal for them," candidate solved 3–4 medium coding questions with all test cases passing — **and was still rejected** — [Glassdoor Community](https://www.glassdoor.com/Community/interview-experience/oh-man-gave-2nd-round-interviewtook-them-20-days-after-1st-round-at-infosys-shockly-it-was-also-technical-like-the-first-round)
- **[C] CareerLens (Oct 2026) lateral flow table:** Recruiter Screening 15 min → Technical Round 1 60 min → Technical Round 2 60 min (described as "code pairing + architecture") → Managerial Round 45 min → HR Discussion 30 min — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]:** no sourcing; this 5-round flow is *longer* than every first-hand report I found. Do not present as fact.
- **[C] Testleaf:** "typically 2–3 rounds including technical interview, managerial discussion, and HR round" — [Testleaf](https://www.testleaf.com/blog/2025-top-automation-testing-infosys-interview-questions-with-expert-answers-from-testleaf-for-2-to-5-years-experience/)
- **[C] insightcrunch (2021, dated):** claims the experienced process is "normally two rounds — a Technical round and an HR round" — [Insight Crunch](https://insightcrunch.com/2021/07/05/infosys-lateral-hiring-guide/). Contradicted by the 2025–2026 first-hand reports above, which more often show two technical rounds.

### Inferences
- The modal lateral QA funnel is **Tech 1 → Tech 2 (or managerial+tech) → HR**, with HR frequently reduced to compensation and joining date. A candidate should plan for the possibility that round 2 is *another* deep technical round rather than a soft managerial chat.
- Saturday scheduling is consistent with how Infosys runs lateral/drive hiring — Infosys BPM ran dated Saturday walk-in drives through 2026 (e.g. Mysore 11 Jul 2026, Kolkata 22 Aug 2026) — [Frontlines Media](https://frontlinesmedia.in/infosys-bpm-walk-in-drives-for-experienced-people-for-multile-roles/). A Saturday slot therefore likely means a **batch/drive-style day where multiple candidates are interviewed back-to-back**, which implies: expect delays (the Glassdoor report of a 1-hour late start), a tired interviewer, and a shorter, more checklist-driven round.
- Round length for the first round can be as short as ~30 minutes (Bangalore Rural, Mar 2026) — so the candidate must front-load their strongest material.

### Gaps
- No reliable data on whether an API-automation-specific role at Infosys uses a different funnel than a Selenium role.
- Could not retrieve AmbitionBox Infosys interview pages at all (fetch timed out on `https://www.ambitionbox.com/interviews/infosys-interview-questions/automation-test-engineer`; AmbitionBox also never surfaced in any search result set, including a domain-targeted query). AmbitionBox was the single strongest suggested source and is **unrepresented in this file** — worth flagging to the user as a manual-check item.
- Glassdoor interview pages could not be fetched directly (`CLIENT_ERROR` / bot-block); all Glassdoor detail above comes via search-result extracts, so individual wordings are paraphrased, not verbatim.

---

## Q2. Is there an aptitude / online assessment for experienced lateral hires?

### Takeaway
**Mostly no, but not never.** The heavy 195-minute aptitude test (InfyTQ / HackWithInfy pattern) is a *fresher* instrument. Laterals usually go straight to technical interviews, but at least one 2026 automation-tester candidate reports an "online technical assessment" as the first stage, and it was Java/Selenium/TestNG + logic coding — not aptitude.

### Cited Findings
- **[A] Glassdoor Test Automation Engineer (updated Feb 2026):** process included an **"Online Technical Assessment — Java programming basics, Selenium automation scenarios, TestNG, and a few logic-based coding questions."** No aptitude/verbal/reasoning component mentioned — [Glassdoor Infosys Test Automation Engineer](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[C] ccbp.in:** "experienced lateral hires with roughly two or more years of experience usually go straight to technical L1 and L2 interviews instead of the mass assessment" — [CCBP](https://www.ccbp.in/blog/articles/infosys-recruitment-process)
- **[C] insightcrunch:** "Lateral hires are assessed differently — through direct interview rounds rather than the standardised aptitude test," but also notes Infosys "has been reported to add technical tests for lateral roles too, so some roles start with an online assessment" — [Insight Crunch](https://insightcrunch.com/2024/04/16/infosys-hiring-process-complete-guide/)
- **Fresher test pattern, for contrast (so the candidate does not over-prepare for it): [C]** 195 minutes total — Reasoning 15Q/25min, Mathematical 10Q/35min, Verbal 20Q/20min, Pseudocode 5Q/10min, Puzzle Solving 4Q/35min, Coding 2 problems/60min — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C], unverified.**
- **Platform:** HackerRank use at Infosys is documented for **campus** programs (HackWithInfy: "The first two rounds are Online coding round on HackerRank followed by an interview for Power Programmer Role") — [GeeksforGeeks HackWithInfy](https://www.geeksforgeeks.org/interview-experiences/infosys-interview-experience-through-hackwithinfy/). A separate Glassdoor entry reports an "Online hackerrank aptitude challenge — no coding questions, just math/basic stat" — [Glassdoor question entry](https://www.glassdoor.com/Interview/Online-hackerrank-aptitude-challenge-no-coding-questions-It-was-just-math-basic-stat-questions-testing-your-ability-to-QTN_2643785.htm)
- **Counter-signal on platform:** an Infosys Wingspan marketing PDF quotes "We no longer depend on external tools such as HackerRank, and it's great to have a platform like IAP available internally" — i.e. an internal **Infosys Assessment Platform (IAP)** exists — [Infosys Wingspan PDF](https://www.infosys.com/products-and-platforms/wingspan/insights/documents/navigating-skills-assessment.pdf). This is a client-facing product document about *skills assessment*, **not** a statement about recruitment tooling; do not over-read it.
- **[C] 4achievers** claims "3 core selection rounds conducted on Infosys Springboard" — [4achievers](https://4achievers.com/infosys-selenium-automation-tester-interview-questions-2026/). **This is not corroborated by any first-hand report and Springboard is Infosys's learning platform, not an interview platform. Treat as fabricated.**

### Inferences
- A 2–5 yr lateral should assume **no aptitude round**, but should be ready for a possible short online Java/Selenium/TestNG MCQ+coding screen if the recruiter mentions one.
- Because reports conflict on platform, the only safe statement is: "the invitation email names the platform; candidates have reported HackerRank for campus tracks and an unnamed internal assessment for others."

### Gaps
- **No source — first-hand or otherwise — confirms the platform used for a 2026 lateral QA online assessment.** Do not name a platform in the report.

---

## Q3. What specific API testing / REST Assured questions do candidates report being asked BY INFOSYS?

### Takeaway
There is a **real, recurring, Infosys-specific API question cluster**, but it is **API-fundamentals and API-security oriented, not REST Assured-library oriented.** The single most-reproduced Infosys API block (appearing verbatim in three separate submissions across 2022–2024) is HTTP methods/CRUD → OAuth 2.0 → JWT → status codes (with 429 called out) → REST vs SOAP → "can POST update a resource?" → Bearer tokens. **I found zero verbatim Infosys questions about REST Assured's API itself** (no `given/when/then`, no RequestSpecification, no serialization/POJO questions attributed to an Infosys interviewer).

### Cited Findings — the recurring Infosys API block (verbatim)
Same list independently attributed to (a) Arpit Choubey, QA/SDET 6+ yrs, published **Dec 6 2024**, and (b) a SoftwareTestingo "Automation Tester — Java, Selenium, API" submission dated **30.04.2024**, and (c) Aditi Kumari, **Test Analyst, Pune, 3.7 yrs, 03.10.2022**:

- "**HTTP methods explain CRUD operations with example**"
- "**Why do we use Kibana if we have a Postman console to check logs?**"
- "**Api security-associated questions like O auth 2.0**"
- "**JWT explain this clearly**"
- "**Different status codes and he asked me about 429**" — Aditi Kumari adds: "*I was not able to and that point in time*" (i.e. she could not answer 429)
- "**Rest vs SOAP**"
- "**Can we use the Post method to update the resource?**"
- "**What do you mean by Bearer tokens**"

— [Arpit Choubey, Medium, Dec 2024](https://medium.com/@ArpitChoubey9/infosys-interview-questions-for-automation-testing-selenium-java-e8b98308eaed); [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)

**Important integrity note:** the fact that this identical 27-item list appears under three different attributions (2022 Pune Test Analyst, 2024 Automation Tester, and a 2024 Medium post) means **it has been copied between sources.** It is most likely one genuine candidate account that propagated. Report it as "one widely-circulated Infosys question set," not as three independent confirmations.

### Cited Findings — other Infosys API items
- **[B] SoftwareTestingo, Automation Tester 4–6 yrs, 27.03.2025, Round 1 (Technical)** — the most recent and most API-relevant Infosys report found:
  - "**How to perform data driven testing in postman?**"
  - "**What are the important validation you will put on API?**"
  — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] SoftwareTestingo, Technology Analyst position, "Typical SDET requirements in JD, Selenium, API Testing, Appium, Jenkins, Agile", interviewed by "Testing architects", 4 yrs exp, 20.01.2021:**
  - "**How do web services work**" — candidate notes: "*he was not happy with the 2-3 points explanation of API architecture*"
  - "**How does microservices are built?**"
  - Candidate's own closing remark: "*I was surprised to see Java and API-related questions like those for a tester with a selenium skill set.*"
  — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[A] Glassdoor, Bengaluru Nov 2025:** the in-person second round "included a coding question, writing XPath, and some API testing questions" (no detail given) — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **Authentication depth is an Infosys pattern across non-QA roles too [A]:** a second-round Infosys technical interview asked the candidate to "explain the concept of authentication and describe its complete flow" — [Medium, preetjit82](https://medium.com/@preetjit82/infosys-second-round-technical-interview-questions-i-was-asked-4042d2f3bed2). Infosys DSE candidates were asked "what they had used for authentication, the difference between authentication and authorization, and whether they knew any other authentication technique" — [GeeksforGeeks Infosys DSE 2022](https://www.geeksforgeeks.org/interview-experiences/infosys-interview-experience-for-dse-2022-3/); [GeeksforGeeks Infosys DSE 2021](https://www.geeksforgeeks.org/interview-experiences/infosys-dse-interview-experience-2021-6/)

### Cited Findings — what Infosys API Tester JDs demand (useful as a proxy for interview scope)
Infosys's own current API-tester postings centre on:
- Building/maintaining automated API testing frameworks **using Rest Assured or similar**; TestNG or JUnit; Maven or Gradle; Git
- Authentication: **OAuth 2.0, JWT, API Keys, Basic Authentication**
- JSON and XML validation; **SQL backend checks**; **Swagger/OpenAPI**
- CI/CD: **Jenkins and Azure DevOps**
- Postings span ~3 to ~15 years of experience, including one explicitly titled "Api Automation Testing- 3-5 yrs"
— [freehire Infosys API Tester listings](https://freehire.me/jobs/api-automation-testing-3-5-yrs-infosys-xlxxf6hy); [QATestingJobs Infosys API Test engineer](https://qatestingjobs.com/jobs/551439-api-test-engineer)

### Inferences
- The JD→interview gap is the actionable insight: **Infosys JDs ask for REST Assured, but reported Infosys interviewers test API *concepts* and *auth mechanics* rather than REST Assured syntax.** A candidate who recently learned REST Assured is therefore less exposed than they fear on library trivia, but more exposed on: OAuth 2.0 grant flows, JWT structure/signing/validation, bearer-token handling, 429 and the full status-code map, REST vs SOAP, and idempotency (which is the real subject of "can POST update a resource?").
- "Why Kibana if you have the Postman console?" is an observability/log-aggregation question disguised as a tooling question — it tests whether the candidate has debugged a real distributed system, not whether they know Postman.
- "What are the important validations you will put on an API?" (2025) is the highest-probability open-ended API question and should be answered as a structured checklist: status code, response time/SLA, response body field-level assertions, JSON schema validation, headers/content-type, auth negative cases, error-code contract, data persistence verified against DB, boundary/pagination.
- Swagger/OpenAPI and SQL backend validation appear in JDs but in **no** candidate report — likely under-tested but cheap to prepare.

### Gaps
- **No Infosys-attributed question found on:** REST Assured `given().when().then()`, RequestSpecification/ResponseSpecification, POJO serialization/deserialization with Jackson/Gson, JSONPath vs JsonPath assertions, REST Assured + TestNG data providers, JSON schema validator, OAuth token-refresh automation, WireMock/mocking, or contract testing. If the report needs these, they must be labelled as "inferred from the JD, not reported by a candidate."
- No Infosys-attributed Playwright API-testing question found at all (see Q9).

---

## Q4. What Java questions do Infosys interviewers ask QA candidates?

### Takeaway
Infosys QA interviewers ask **genuine core-Java depth, not tester-grade Java** — collections internals, access modifiers, method hiding, Comparable vs Comparator, static-block execution order, String interning, Integer caching, and exception-handling compile errors. Multiple candidates specifically express surprise at how developer-like the Java questioning is. This is the highest-leverage prep area.

### Cited Findings — most recent (27.03.2025, Automation Tester 4–6 yrs, LinkedIn-sourced)
Round 1: "**Difference between Comparable and Comparator?**"; "**What are cases where you will use finally block?**"
Round 2: "**What is null pointer exception?**"; "**Difference between default and public access modifier?**"; "**What is method hiding in Java?**"; "**Write a java code to print all the array elements that appears at least 2 times (means 2 or greater than two)**"
— [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)

### Cited Findings — output-prediction questions (Infosys favours these)
A SoftwareTestingo Infosys submission (30.04.2024) reproduces four "what is the output of this code" snippets, which is an unusually specific and credible detail:
1. `Integer num1=10, num2=10, num3=550, num4=550;` then `num1==num2` and `num3==num4` — **tests the Integer cache (-128..127)**
2. A class with `static int a = m1();` plus a `static {}` block and a `static int m1()` that prints — **tests static initialiser execution order**
3. A `try { int div = 2/0; }` with `catch(Exception e)` **followed by** `catch(ArithmeticException e1)` — **tests that this is a compile error (unreachable catch / subclass after superclass)**
4. `String s1="HELLO"; String s2="HELLO"; String s3=new String("HELLO");` then `s1==s2`, `s1==s3`, `s1.equals(s2)`, `s1.equals(s3)` — **tests String pool vs heap**
— [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)

### Cited Findings — recurring Java themes across Infosys reports
- Collections: "difference between an ArrayList and a LinkedList", "difference between a HashMap and a HashSet", "What is List and LinkedList and ArrayList", "Hashmap HashSet and programs", "What is collection / How to iterate the list", "difference between a List and a Set" — appear in Infosys reports dated 08.11.2021, 16.08.2022, 24.03.2020 and 30.04.2024 — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- OOP: "Difference between method overloading and method overriding", "Can we override static methods", "Can we override private methods", "Can we override the main method, and why?", "Can we create a constructor as private?", "What abstract class, interface — **not definition, the concept behind it**", "What is binding (Early and Late binding)", "Suppose three classes A, B, C where C extends B and B extends A — can we call the constructor of A from C by writing `super.super()`? Is it correct?" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- Keywords/exceptions: "difference between Final, Finally, and Finalize?", "Explain throw and throws", "Can try with multiple catches possible? Can multiple try blocks with a single catch be possible?", "What are the exceptions and types of exceptions?", "Explain static keyword", "Wrapper class in Java", "Difference between primitive and non-primitive data types", "Difference between local and instance variables", "The string is immutable or mutable" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- JVM-level (Technology Analyst SDET round, 20.01.2021): "**What is Java, how does JVM work, and how is Java platform-independent?**"; "**What is the Java classloader!!**"; "**When do we use Java for selenium? Why not other languages**" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- Self-rating probe: "**How much do you rate yourself in Java out of 5?**" (30.04.2024) and "How will you rate yourself in Selenium?" (multiple) — Infosys interviewers use the self-rating as a calibration device and then interrogate to that level — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[A] Glassdoor Pune Sept 2026:** technical round included Core Java plus "reverse string, palindrome string" — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[A] Glassdoor Bangalore Rural Mar 2026:** ~30-min first round was "Java programming and scenario-based questions in an Agile setting" — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)

### Inferences
- The Java bar at Infosys for a QA lateral is closer to a junior-developer bar than to a typical services-company tester bar. The `super.super()`, method-hiding, Integer-cache and unreachable-catch questions are all "gotcha" questions that reward having actually read the language spec rather than framework experience.
- Java 8+ streams/lambdas/Optional are **conspicuously absent** from every Infosys QA report I found — the corpus is pre-streams in flavour. This is either a genuine gap in Infosys QA interviewing or an artefact of the corpus's age. Flag as uncertain rather than asserting Infosys doesn't ask streams.

### Gaps
- No Infosys-attributed question found on Java 8 streams, lambdas, functional interfaces, Optional, or concurrency beyond one stray "Thread synchronization in Java" item in older (2019, 6-yr-exp) reports.

---

## Q5. Does Infosys do live coding / screen-share coding for SDET roles? Platform? Problem types?

### Takeaway
**Yes — and it is the most commonly cited rejection cause.** Candidates report being asked to write code live, including in an online Java compiler and on a shared editor, and one report explicitly describes an **in-person coding round**. Problems are easy-to-medium string/array/collections problems plus "write the Selenium/automation code for X" — not LeetCode-hard DSA.

### Cited Findings
- **[A] Glassdoor:** candidate was "asked to find xpath from a web application and asked to solve second largest number array problem in an **online java compiler**" — [Glassdoor Infosys Automation Engineer](https://www.glassdoor.com/Interview/Infosys-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,27.htm)
- **[A] Glassdoor, Bengaluru Nov 2025:** round 2 was an **in-person coding round** with a coding question + writing XPath + API questions — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[A] Glassdoor (automation engineer listing):** "Find first non-repeating character from a given word" — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,27.htm)
- **[A] Naukri Code360, Jul 2025:** candidate reported **a single round with one coding problem**, focused on XPath and locator strategy for multiple links — and **was not selected because of weak hands-on coding** — [Naukri Code360 Infosys, Jul 2025](https://www.naukri.com/code360/interview-experiences/infosys-private-limited/infosys-interview-experience-jul-2025-exp-0-2-years)
- **[A] Glassdoor community:** candidate was given "3–4 coding questions, they were medium level, did all of them with ease, **all test cases passed**" — and was rejected anyway. "All test cases passed" implies an **auto-graded online judge**, not just a shared doc — [Glassdoor Community](https://www.glassdoor.com/Community/interview-experience/oh-man-gave-2nd-round-interviewtook-them-20-days-after-1st-round-at-infosys-shockly-it-was-also-technical-like-the-first-round)
- **[B] Reported "write the code" asks, Infosys QA rounds:** "Write code to find broken links in Selenium"; "You have 10 links how will you print title of each link using selenium? **Give optimal approach**"; "Write a java code to print all the array elements that appears at least 2 times"; "Write xpath using contains"; "Write screen shot syntax"; "Write down the code for scroll a page"; "Write a program to reverse a string"; "Write a program to swap 2 numbers without using the 3rd variable"; "Leap Year Program"; "Program for reverse sentence (spaces should not change)"; "Write a program to find duplicate words"; "Write a program to remove the duplicate character from a string"; "Write a Java program to count the occurrence of characters from a string"; "Write a code to fetch data from Excel and display it"; "Write a used Case (Any test case) of your project and Automate (Write a Selenium Code)" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **SQL also appears live:** "SQL query to fetch the second-highest salary from a set of records" (Skype round, 04.01.2021); "How to do database connection in selenium" (Bangalore, 16.08.2022) — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[C] CareerLens** claims live coding is "a medium LeetCode problem on a shared editor (CodePair or similar)" — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]: "CodePair or similar" is a hedge; no first-hand report names CodePair. Do not state the platform.**

### Inferences
- Likely coding setup for a 12 Dec 2026 virtual lateral round: **screen-share into an online compiler/notepad, or the interviewer asks the candidate to share screen and type into their own IDE.** The candidate should have a scratch Java project open and ready before the call, and be able to write a `main()` + solve a string/array problem without IDE autocomplete crutches.
- "Give optimal approach" (2025 report) signals Infosys interviewers do push past the first working answer — complexity discussion matters.
- Because the Glassdoor community candidate passed all test cases and was still rejected, **coding is necessary but not sufficient**; the project/framework explanation carries equal or greater weight.

### Gaps
- **No source confirms the coding platform for a 2026 lateral QA round.** State it as unknown.

---

## Q6. Infosys job-level structure and which level maps to 2–5 years API automation

### Takeaway
2–5 years maps to **JL3A / Senior Systems Engineer**; 4–8 years maps to **JL4 / Technology Analyst**. **JL5 is Technology Lead at 6–11 years — the candidate's assumption that JL5 = Technology Analyst is wrong.** A 2–5 yr candidate is realistically interviewing for JL3A, with JL4 as the stretch outcome if the interview goes well, because Infosys levels laterals on the interview rather than on tenure.

### Cited Findings
Full engineering ladder (assembled from Infosys offer letters, job postings, levels.fyi and employee reports; Infosys publishes no level matrix):

| Job Level | Common Title | Typical Years | Stage |
|---|---|---|---|
| JL3B | Systems Engineer | 0–3 | entry |
| **JL3A** | **Senior Systems Engineer** | **2–5** | **early career** |
| **JL4** | **Technology Analyst** | **4–8** | **mid level** |
| JL5 | Technology Lead | 6–11 | senior |
| JL6B | Technology Architect / Project Manager | 9–14 | lead |
| JL6A | Senior Technology Architect | 12–18 | principal |
| JL7 | Delivery Manager / Principal Technology Architect | 16–22 | director |
| JL8 | AVP and above | 20+ | executive |

— [Design Gurus, Infosys Job Levels, 1 Oct 2026](https://www.designgurus.io/blog/infosys-job-levels)

- "Inside one level, **B is the lower half and A is the upper half**, so JL3B sits below JL3A" — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- "**Treat the years of experience as a central band rather than a rule, because a lateral hire is leveled on the interview rather than on tenure.**" — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- "Infosys does not publish this level system on its careers site. It appears in your offer letter, in internal tools, and on public pay aggregators, which is why much of what circulates about it is guesswork." — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- Scope distinctions: JL3A "completes a module end to end without someone checking each step"; JL4 "owns a feature or a part of an application end to end: the design, the code, the testing, and the handover to the client's own team"; the JL3A→JL4 difference "is scope rather than coding skill" — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- "Infosys hires into JL4 and JL5 from outside as well, and **those interviews still include a coding round**" — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- "**The managerial and HR rounds also carry weight in an Infosys level decision**" — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- Cross-company mapping: JL3A ≈ TCS C1 Systems Engineer ≈ Wipro B2 ≈ Cognizant Programmer Analyst ≈ Accenture Level 12 Associate; JL4 ≈ TCS C2 IT Analyst ≈ Wipro B3 ≈ Cognizant Associate ≈ Accenture Level 11 Analyst — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- **Conflicting experience bands:** search-surfaced sources variously put JL5 at "6+", "6 to 11" and "6 to 10" years, and JL4 at "4 to 8" or "minimum 5 years" — [Hirecade Infosys levels](https://www.hirecade.com/career-levels/infosys/software-engineer); [Network Interview Infosys hierarchy](https://networkinterview.com/technical-hierarchy-infosys-careers/)
- Note Infosys also runs a separate **Infosys BPM** entity whose testing walk-ins (e.g. "ETL Testing with Java Selenium", Chennai-MCITY) use different titles and a different pay scale than Infosys Limited — [Infosys BPM walkin listing](https://bebee.com/in/jobs/walkin-for-etl-testing-with-java-selenium-on-16th-july-at-chennai-infosys-bpm-chennai--t7xk-746303154). Worth the candidate confirming which legal entity the role sits in.

### Inferences
- Practical consequence for the candidate: **do not anchor on "JL5" in the HR conversation.** Asking for JL5 at 2–5 years will read as miscalibrated. The right play is to target JL4 and argue for it on *scope* evidence (owned the Playwright framework end-to-end, designed POM architecture, owned CI pipeline) rather than on years.
- Design Gurus is a commercial interview-prep vendor (it upsells Grokking courses throughout the article), so it has an incentive to publish a confident ladder. However, its level/title mapping is internally consistent, dated Oct 2026, and matches the independently-reported JL4/JL5 titles — I rate it **[B+] reliable-for-structure, treat-with-care-for-pay.**

### Gaps
- No official Infosys source for the level ladder exists; everything is reconstruction. Say so in the report.

---

## Q7. Managerial round and HR round at Infosys specifically

### Takeaway
The Infosys managerial round for QA laterals is reported as **scenario-based, often fused with the technical round, and heavy on Agile ceremonies, defect-process judgement and delivery conflict.** The HR round for laterals is frequently reduced to a single topic: **salary, notice period, joining date and location** — several candidates report literally nothing else.

### Cited Findings — managerial
- **[B] SoftwareTestingo, Bangalore 3–5 yrs, 24.02.2021:** "2nd Round was managerial, So they asked me some **scenario-based questions**" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[A] Glassdoor Bangalore Rural, Mar 2026:** the second round was a **"managerial-plus-technical" round on Selenium locators and scenarios** — i.e. the managerial round was not a separate soft round — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[A] Glassdoor (Feb 2026 Test Automation Engineer):** the final round was a combined **"managerial/HR round"** — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- **[B] Process/Agile questions Infosys QA candidates report (these are the managerial-round substance):** "Difference between Scrum and Kanban?"; "Smoke vs Sanity testing, Regression vs Retesting?"; "Explain how do you pick which test cases to automate?"; "Explain Agile ceremonies"; "Retrospective meeting"; "Scrum master"; "Sprint duration plan"; "What challenges did you face in the project?"; "How do you use Jira in your project?"; "Traceability matrix"; "What are the Estimation and estimation tools used in your project?"; "What do you do in a Defect Triage call"; "What will you do when a defect is rejected?"; "Can we defer high-critical defects?"; "Defect leakage"; "Difference between critical and high priority"; "When will you stop testing?"; "How is the code review done for your code?" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] Technology Analyst SDET round (20.01.2021):** "**15 minutes on typical Agile questions**" out of a round that had "only 1 question on selenium" — a striking ratio — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] Stability probing:** "Why did you switch three companies in 3 years?" (asked twice across two Infosys reports) — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[C] CareerLens** says the lateral managerial round tests "project leadership, client handling" and that lateral candidates face system-design questions (URL shortener, notification system, monolith→microservices) — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]. No first-hand QA report mentions system design; the closest real signal is "How does microservices are built?" from the 2021 Technology Analyst round. Do not tell a QA candidate to prep URL-shortener design on this basis.**

### Cited Findings — HR
- **[B] SoftwareTestingo, Automation Tester 4–6 yrs, 27.03.2025 — Round 3 (HR) content listed in full as:** "**Salary Negotiations**" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] SoftwareTestingo, 5-yr Technical Round report:** "Infosys 2nd Round was HR Round. They didn't ask anything asking only **When u will join, about ur Expected Salary, which domain u can Work** like that only and **Why are u looking for a Job Change?**" — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[A] Glassdoor Bengaluru Nov 2025:** round 3 was simply "an **HR call**" — [Glassdoor](https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm)
- Multiple sources agree HR covers "the final salary discussion and joining date, along with notice period and background verification" — [CCBP](https://www.ccbp.in/blog/articles/infosys-recruitment-process)
- **[C] CareerLens** claims "roughly 15–20% of candidates who clear technical get rejected in HR" with reasons including negative attitude about relocation and unrealistic salary expectations — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]: the 15–20% figure is unsourced and the surrounding section is about freshers/Mysore training, which does not apply to a lateral. Do not cite the percentage.**

### Inferences
- For a lateral QA hire the managerial round is best prepared as **"defend your delivery judgement with specific stories"** — automation ROI/test-selection, flaky-test ownership, defect triage calls, sprint-level regression strategy, and why you'd leave something manual. Infosys asks "how do you pick which test cases to automate" explicitly.
- The Infosys-specific HR trap is **not** the fresher-style bond/Mysore question (that's a fresher artefact). For a lateral it is: location/relocation flexibility, notice-period length, and whether the quoted expectation is inside the band for the level they've decided on.

### Gaps
- No first-hand 2026 lateral QA account of the HR round's actual dialogue was found. The HR detail above is 2025-and-older aggregator material.
- Infosys-specific behavioural/values framing (e.g. whether Infosys probes against a named competency model for laterals) — no source found.

---

## Q8. Salary bands for this profile in India, and how the compensation discussion goes

### Takeaway
levels.fyi-derived medians put **JL3A near ₹6.4 LPA and JL4 near ₹8.8 LPA** — which is low for a market-rate API automation engineer and is the central negotiation problem. AmbitionBox/Glassdoor employee-reported ranges are materially higher (₹9–15 LPA for Technology Analyst). The spread between these two is the single most important thing for the candidate to understand before the HR call. **All figures are self-reported crowdsourced data; there is no official Infosys band.**

### Cited Findings
- **levelsfyi-derived medians by level, India:** ~**5.8 LPA at JL3B**, ~**6.4 LPA at JL3A**, ~**8.8 LPA at JL4**, ~**15.3 LPA at JL5**. "Sample sizes above JL5 are small enough that the senior figures stop being meaningful." — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- **Employee-reported ranges (higher):** JL4 Technology Analyst ~**₹9–15 LPA**; JL5 ~**₹14.5–20 LPA**, with one older source giving JL5 as only ₹10–12 LPA (likely dated) — [Hirecade](https://www.hirecade.com/career-levels/infosys/software-engineer); [6figr Infosys Technology Analyst](https://6figr.com/us/salary/infosys--technology-analyst)
- 6figr puts the **Infosys India average across all roles at ₹17 lakhs** — [6figr Infosys India](https://6figr.com/in/salary/infosys). Note this average is inflated by senior/architect roles and is not a reference point for a 2–5 yr QA hire.
- **Pay structure mechanics (important for reading the offer):** "Infosys pay has a fixed part and a variable part... The variable part depends on company performance, unit performance, and your own rating, and **Infosys pays it quarterly rather than monthly**... your monthly credit sits below CTC divided by twelve." — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- **Negotiation guidance:** "If you have an offer letter with a job level on it and want to argue for the next one" is treated as a real lever — i.e. **level and pay are negotiated together** — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)
- **Hike expectations [C]:** CareerLens claims "Infosys lateral hikes in 2026 are averaging **40–60% over current CTC**, which is lower than Capgemini (50–70%)" and that "for lateral hires with 3+ years experience, aggressive negotiation is both possible and expected — target 50–60% hike minimum and use competing offers as leverage" — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]: entirely unsourced, from a likely AI-generated page. The direction (laterals negotiate, freshers don't) is consistent with other sources, but the 40–60% number should NOT be presented as data.**
- **Caveat worth quoting:** "two Technology Analysts with the same years of experience can be four or five lakh apart" — [Hirecade](https://www.hirecade.com/career-levels/infosys/software-engineer)
- Both Design Gurus and Hirecade explicitly tell readers to "check levels.fyi and AmbitionBox for current numbers before any offer conversation, because both are self-reported and both move" — [Design Gurus](https://www.designgurus.io/blog/infosys-job-levels)

### Inferences
- The conflict between levels.fyi medians (JL4 ≈ 8.8) and employee-reported ranges (JL4 ≈ 9–15) is probably a **fixed-vs-total and old-joiner-vs-new-lateral artefact**: levels.fyi medians are dominated by internally-promoted employees on years of 6–8% increments, while a fresh lateral negotiating against a market offer lands at the top of the range. The report should present both numbers and this explanation rather than picking one.
- Mechanically, the candidate should ask HR for three things explicitly: **(1) the job level on the offer, (2) the fixed/variable split, (3) the variable payout frequency and what percentage historically pays out.** The quarterly-variable structure means a headline CTC overstates monthly cash.

### Gaps
- **No API-automation- or QA-specific Infosys salary data found at any level.** All figures above are generic engineering. Whether Infosys pays a QA/SDET at the same level as a developer at the same JL is unknown — flag as a gap.
- Could not access AmbitionBox or levels.fyi directly; all pay figures above are second-hand summaries of those platforms.

---

## Q9. Common reported reasons for rejection at Infosys for QA automation roles

### Takeaway
The dominant reported cause is **weak hands-on coding under observation** — not weak theory. The second is **inability to defend one's own project/framework in depth.** A striking number of candidates report being rejected *despite* answering well, and despite solving all coding problems, which suggests headcount/level-fit filtering also plays a role.

### Cited Findings
- **[A] Naukri Code360, Jul 2025, QA Automation candidate — the single most on-point report:** rejected for **weak hands-on coding**; had "good theory and project discussion, but low confidence in practical tasks." Their own advice: strengthen **Java, OOP and SQL basics** and practise **Selenium, XPath and API testing scenarios** — [Naukri Code360 Infosys, Jul 2025](https://www.naukri.com/code360/interview-experiences/infosys-private-limited/infosys-interview-experience-jul-2025-exp-0-2-years)
- **[A] Glassdoor community:** candidate answered medium questions and solved 3–4 medium coding problems with **all test cases passing**, and was still **REJECTED**; also notes a 20-day gap between rounds and a 1-hour late start — [Glassdoor Community](https://www.glassdoor.com/Community/interview-experience/oh-man-gave-2nd-round-interviewtook-them-20-days-after-1st-round-at-infosys-shockly-it-was-also-technical-like-the-first-round)
- **[A] Medium, Jan 2026 (Associate Consultant lateral, non-QA but process-relevant):** "My Infosys Interview Experience (2026): Associate Consultant Round, Rejection, and a Surprise Downgrade Offer" — describes a **combined techno-managerial round covering resume deep-dives and low-level design**, rejection, and then being offered a **lower level than applied for** — [Medium, apkc4545](https://medium.com/@apkc4545/my-infosys-interview-experience-2026-associate-consultant-round-rejection-and-a-surprise-6ae34a5a3e44) (**fetch blocked — CLIENT_ERROR; detail is from the search-result summary and title only, so treat the body as unverified**)
- **[B] Depth-of-explanation failure, documented verbatim:** on "How do web services work", the candidate records "*he was not happy with the 2-3 points explanation of API architecture*" — i.e. a surface-level API answer was explicitly marked down by an Infosys testing architect — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **[B] Depth probe on framework ownership:** "**Have you created framework from scratch? Explain architecture?**" and "**Have you been involved in the Design of FrameWork or used Existing FrameWork?**" and "**Are you able to design a framework from scratch?**" and "Draw a diagram of whatever framework you explained / Show the connection between all the packages u explained" — Infosys repeatedly tries to separate framework *authors* from framework *users* — [SoftwareTestingo Infosys](https://www.softwaretestingo.com/infosys-selenium-interview-questions/)
- **Process-side rejections:** a Glassdoor QA-related post describes a **document-verification rejection** and complaints about **experience-based filtering** rather than coding feedback — [Glassdoor Infosys QA Engineer](https://www.glassdoor.ca/Interview/Infosys-QA-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,19.htm)
- **Feedback policy:** Infosys "generally doesn't share detailed individual feedback with rejected candidates... beyond a status update through the application portal" — [Goodspace Infosys](https://goodspace.ai/interview-questions/infosys)
- **[C] CareerLens "common rejection reasons from actual Infosys interviewers":** can't explain own project ("I just followed a tutorial is a death sentence"); zero clarifying questions in the coding round; **lies on resume** — "if you say you know Angular and can't explain two-way binding, you're done"; rote-learned OOP answers with no example; asking about leaves/WFH in round 1; no questions for the interviewer at the end — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]: the "I've spoken to Infosys interviewers across Pune and Bangalore DCs" claim is unverifiable and the page is likely AI-generated. However the "can't explain own project" and "resume overclaim" items are independently corroborated by [B] and [A] sources above, so those two are safe; the rest is opinion.**

### Inferences
- **Highest-risk item for this specific candidate:** having "recently learned REST Assured" on the resume for an API-automation role. The documented Infosys pattern — the self-rating question ("rate yourself in Java out of 5"), the resume deep-dive, and the architect who was "not happy with the 2-3 points explanation" — means a thin REST Assured claim will be probed and penalised. The safer play is to volunteer the recency ("I've built X with REST Assured over the last N months; my depth is in Playwright/Java") rather than let the interviewer discover it.
- A second, structural risk: the candidate's framework is **Playwright**, and the entire Infosys QA question corpus I found is **Selenium**. I found **zero** Infosys-attributed Playwright questions. Infosys interviewers will very likely translate their Selenium script onto Playwright ("how do you do explicit wait / handle frames / handle multiple windows / run in parallel / Selenium Grid equivalent"), and the candidate must be able to answer the Selenium *question* in Playwright *terms* and ideally know the Selenium answer too. This is an inference, not a cited finding, but it is well supported by the corpus's composition.

### Gaps
- No Infosys source gives an actual pass rate or rejection rate for lateral QA roles. The only percentages available are from flagged [C] pages about freshers.
- No Infosys-attributed Playwright question found anywhere.

---

## Q10. Infosys-specific process notes: notice period, BGV, offer timelines, bench/allocation

### Takeaway
The best-documented Infosys-specific process fact is that **Infosys clears background verification BEFORE releasing the offer letter**, which is why candidates report multi-week "Decision Pending" limbo. Reported post-HR-to-offer times cluster at **~2 weeks to ~50 days**, with one month being the most commonly cited figure.

### Cited Findings
- **BGV precedes the offer:** "Usually Infosys take **1 month to release offer because they clear BGV before releasing the offer**" — [Glassdoor Community, offer negotiations](https://www.glassdoor.ie/Community/offer-negotiations/infosys-offer-letter-delay-anyone-facing-the-samef2f-interview-13-june-2026bgv-15-june-2026documentsphoto-submitted)
- **Same-thread longer datapoint:** "**Infosys took 50 [days] for me after HR to release offer**" — [Glassdoor Community](https://www.glassdoor.ie/Community/offer-negotiations/infosys-offer-letter-delay-anyone-facing-the-samef2f-interview-13-june-2026bgv-15-june-2026documentsphoto-submitted)
- **A dated 2026 lateral sequence posted by a candidate:** F2F interview **13 June 2026** → BGV **15 June 2026** → documents/photo submitted **17 June 2026** → still no offer "several weeks" later, with the Infosys recruitment portal showing **"Decision Pending"** — [Glassdoor Community](https://www.glassdoor.ie/Community/offer-negotiations/infosys-offer-letter-delay-anyone-facing-the-samef2f-interview-13-june-2026bgv-15-june-2026documentsphoto-submitted). **Note the gap of only 2 days between interview and BGV initiation — a useful signal that BGV kickoff is effectively the "you're through" indicator at Infosys.**
- **Portal-status hack reported by candidates:** checking the browser network tab, where a response field showing `offerReleased = N` means the offer isn't out, and the absence of a rejection status means still live — [Glassdoor Community](https://www.glassdoor.ie/Community/offer-negotiations/infosys-offer-letter-delay-anyone-facing-the-samef2f-interview-13-june-2026bgv-15-june-2026documentsphoto-submitted)
- **Shorter estimate (older):** a lateral hire on Grapevine says the post-HR process "might take around **14-20 days** after your HR round depending on the approvals" — [Grapevine](https://www.grapevine.in/post/infosys-offer-letter-and-bgv-b085e3e7-f201-4d1c-a604-6cda0d603fbd). That post is ~641 days old — **label as potentially dated.**
- **Notice period:** candidates with Infosys offers report wrestling with mandatory **90-day notice periods** at their current employer, and uncertainty about whether to resign before or after BGV completes. "I have received the offer letter, I haven't resigned from my current company and need to serve a 90 days notice period mandatorily" — [Glassdoor Community](https://www.glassdoor.ie/Community/offer-negotiations/infosys-offer-letter-delay-anyone-facing-the-samef2f-interview-13-june-2026bgv-15-june-2026documentsphoto-submitted). **No official Infosys position on acceptable notice-period length was found in any source.** Notice period is confirmed as a standard recruiter-screening and HR-round topic — [CCBP](https://www.ccbp.in/blog/articles/infosys-recruitment-process)
- **Practical advice from the same threads:** "you can try to drop email to your HR recruiter and keep following up with them" — [Grapevine](https://www.grapevine.in/post/infosys-offer-letter-and-bgv-b085e3e7-f201-4d1c-a604-6cda0d603fbd)
- **[C] Timeline claim:** CareerLens says end-to-end is "**2–4 weeks for lateral candidates**", that online-test results come in 7–10 days, that offer letters take 1–2 weeks after HR clearance, that peak hiring windows are **September–November and February–April**, and that "silence beyond 4 weeks post-interview usually means a soft rejection" — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C]: the 2–4 week lateral figure directly contradicts the first-hand 1-month-to-50-day reports above. Prefer the candidate reports.**
- **Bench / project allocation:** I found **no reliable first-hand reporting** on how a lateral QA hire is allocated to a project or how long bench time runs. The only adjacent signal is a [C] page asserting "the bench was costing them money — too many SEs who couldn't code past Hello World sat idle for 6+ months" — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions), which is about **freshers**, is unsourced, and should not be used.
- **Not applicable to laterals (do not confuse in the report):** the ₹1 lakh / 2-year service agreement and the 4–5 month Mysore training are **fresher** instruments — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). No source indicates these apply to experienced lateral hires.
- Infosys hired "around **16,000 freshers in FY26**, down from the 50,000+ sprees of the pandemic years" — [CareerLens](https://www.carrerlens.com/blog/infosys-interview-process-2026-all-rounds-explained-with-real-questions). **Flagged [C], unverified; do not cite this number without independent confirmation.**

### Inferences
- The candidate should expect, after a 12 Dec 2026 interview: a result signal within ~1–3 weeks (possibly via BGV initiation rather than a verbal yes), then **4–7 weeks to the physical offer letter**, then their own notice period on top. If they are on 90-day notice, realistic joining is **March–April 2027**. They should say their notice period plainly in the HR round rather than hedge, since it is asked directly.
- BGV-before-offer means **do not resign on a verbal yes** — the documented failure mode is candidates sitting in "Decision Pending" for weeks after BGV with no offer.

### Gaps
- **No information found on Infosys lateral bench/project-allocation practice for QA hires.** Explicitly state this as unknown rather than substituting generic IT-services commentary.
- No official Infosys documentation of BGV scope (which vendor, how many years of employment history, education verification depth) was found.
- No source on whether Infosys negotiates buyout of a candidate's notice period.

---

## Cross-cutting notes for the report writer

### Source-quality verdict (please carry this into the report)
- **Use freely:** Glassdoor interview entries (dated 2025–2026), Naukri Code360 experiences, Design Gurus levels article (for structure), Glassdoor/Grapevine community threads on offers, Infosys's own JD text via freehire/QATestingJobs.
- **Use with the date attached:** SoftwareTestingo's Infosys page. It is an aggregator of real candidate submissions (some named: Aditi Kumari, Achal Kumar — the latter also left a corroborating blog comment dated 17 Aug 2022 repeating his own questions, which is a genuine authenticity signal). But it is a **mixed bag spanning 2017–2025**, several entries carry impossible dates (one says "29.09.2028", another "15.05.2028" — clearly typos), and at least one 27-question block is duplicated across three different attributions. Its single most valuable entry is the **27.03.2025, 4–6 yrs Automation Tester, LinkedIn-sourced** report.
- **Flag as low-reliability / likely AI-generated content farms — do not cite their numbers:** CareerLens, Testleaf, Payilagam, 4achievers, Internshala, mysticmoondust, techsarvam, prepnplaced, interviewstorm, goodspace, intervue, ophyai, getjobwithabu. CareerLens is the most seductive of these (dated Oct 2026, confident first-person, specific percentages) and therefore the most dangerous.

### Access failures to disclose
- `https://www.ambitionbox.com/interviews/infosys-interview-questions/automation-test-engineer` — **fetch timed out**; AmbitionBox also failed to appear in any search result including a domain-targeted query. The strongest suggested source for Indian IT interview data is entirely missing from this file.
- `https://www.glassdoor.com/Interview/Infosys-Test-Automation-Engineer-Interview-Questions-EI_IE7927.0,7_KO8,32.htm` — **fetch returned CLIENT_ERROR** (bot-blocked). All Glassdoor content here is via search-result extracts, so wordings are paraphrased.
- `https://medium.com/@apkc4545/my-infosys-interview-experience-2026-...` — **fetch returned CLIENT_ERROR.** Title and summary only.
- No Reddit (r/developersIndia, r/QualityAssurance) thread on Infosys QA interviews surfaced in any of my queries. **I found no Reddit evidence at all** — do not imply otherwise in the report.
- No YouTube Infosys API-testing interview-experience content was retrievable; the one hit ("Infosys API Automation Interview questions & Answers - 2024") returned no accessible content and is ~2 years old.

### The three things most worth telling this candidate (inference, clearly labelled as such)
1. **The level assumption is wrong.** JL5 = Technology Lead at 6–11 years. At 2–5 years they are a JL3A/JL4 candidate. Anchoring on JL5 in the HR conversation will hurt them.
2. **The corpus is Selenium, their framework is Playwright.** Every Infosys QA question list found is Selenium-shaped. They must be able to answer Selenium-framed questions (waits, frames, window handles, Grid, parallel execution, XPath) in Playwright terms, and should expect at least one "why Playwright over Selenium" probe. There is no Infosys-reported Playwright question to study, which is itself the finding.
3. **Infosys tests API *concepts and auth*, not REST Assured *syntax*.** The highest-yield prep is OAuth 2.0 flows, JWT structure, bearer tokens, the status-code map including 429, REST vs SOAP, idempotency (the real content of "can POST update a resource?"), "what validations do you put on an API", Postman data-driven testing, and log aggregation (the Kibana-vs-Postman-console question). Core Java depth — collections, Comparable/Comparator, access modifiers, method hiding, String pool, Integer cache, static-block order, unreachable catch — is the second-highest yield and is where the gotchas live.
