# Infosys / Indian IT services: Managerial + HR rounds, project presentation, process questions and compensation (API Automation Tester, 2-5 yrs, India)

Research date: 6 December 2026. Target interview: Saturday 12 December 2026.

**Reliability warning applied throughout:** almost all public material on Infosys interview internals and pay is self-reported, anonymous, and undated or stale (AmbitionBox/Glassdoor/Fishbowl). There is no official Infosys publication of interview formats, job-level pay bands, bench policy, or lateral hike norms. Every figure below is labelled with its source and date. Where I could not find a source, the item sits in **Gaps** rather than being asserted.

Content in **Inferences** sections that consists of scripts, STAR skeletons and process answers is *authored guidance* written for this candidate, grounded in the cited findings plus standard testing practice (ISTQB-style terminology, Scrum Guide ceremonies). It is explicitly not a web-sourced claim and the report writer should not present it as such.

---

## Q1. What does the Infosys managerial round assess for experienced QA hires? Who runs it, how long, what format?

### Takeaway
Public reports show the Infosys managerial round for experienced QA hires is usually a 30-45 minute mixed conversation — part scenario-based technical, part project/behavioural — not a pure HR chat; at Infosys it is frequently merged with a technical round, and it sits between the technical round(s) and a final HR round. There is no official Infosys description of who conducts it; candidate reports describe a project/delivery-side interviewer rather than a recruiter.

### Cited Findings
- Reported Infosys sequence for experienced hires: "2 tech rounds, 1st technical round and 2nd manager[i]al + tech round and 3rd hr round" — i.e. the managerial round is commonly a *combined* managerial + technical round — [Glassdoor Infosys interview review](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW49322359.htm)
- One candidate: "Appeared for Managerial Round that was face to face interview[,] normal question asked... Virtual interview after selected in Managerial Round" — so the managerial round can precede a further virtual round, and the ordering is not fixed — [Glassdoor Infosys interview review](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm)
- Reported content in Infosys QA/automation interviews is heavily scenario-based and spans "Manual Testing, OTT/STB Testing, API Testing, Agile, Selenium, Java, Python, CI/CD, and Cloud concepts" — i.e. managerial-round technical probing is breadth-first and scenario-framed rather than coding-heavy — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm)
- A Senior QA Automation candidate reported practical tool-usage questions ("install playwright, what command[s]... what assertions do you use") — relevant because this candidate's Playwright framework will be probed at a how-do-you-actually-use-it level — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm)
- Overall Infosys process duration reported as "2-4 weeks" end to end — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)
- Third-party guide claims Infosys "filters at least 20-30% candidates after the final HR round too" — treat as an unsourced estimate from a careers blog, not a verified statistic — [hackr.io Infosys interview questions](https://hackr.io/blog/infosys-interview-questions)
- A careers-advice guide for experienced Infosys candidates frames the HR round as assessing "cultural fit and motivation for joining Infosys", with representative questions on why Infosys and how the role evolves over five years — [Foundit: what experienced candidates are asked at Infosys interviews](https://www.foundit.in/career-advice/heres-what-experienced-candidates-are-asked-at-infosys-interviews)
- Reported HR-round content at Infosys includes salary expectations and a walk-through of past experience at each previous employer — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)

### Inferences (authored guidance)
- **What the managerial round is really scoring** for a 2-5 year QA lateral, based on the combined-round pattern above: (1) can you be put in front of a client without supervision; (2) do your claimed skills survive a scenario question; (3) ownership — do you say "I" about work you did and "we" about work the team did; (4) communication clarity under mild pressure; (5) stability/joinability (notice period, relocation, willingness to work on whatever the account needs, including some manual/functional work).
- **Who conducts it:** expect a project manager / test manager / delivery manager from the account you'd be staffed to, sometimes with a senior test lead. Practical consequence: this person cares about delivery risk, not academic purity. Answers should be framed as "here is how I reduce release risk", not "here is a definition".
- **Format to prepare for:** 30-45 minutes, video call (Infosys lateral drives are often in-person or hybrid on Saturdays — a Saturday 12 Dec slot strongly suggests a weekend hiring drive, where rounds are back-to-back and same-day). Prepare for the possibility that managerial and technical are the same conversation and HR follows within minutes or days.
- **Weekend-drive specific prep:** carry printed CV copies, a photo ID, and have your framework repo open and runnable (or a short recorded run / Allure report screenshots) in case you are asked to show it.

### Gaps
- No official Infosys documentation of managerial-round structure, duration, interviewer seniority, or scoring rubric exists publicly. All of the above is anonymous self-report.
- No Infosys-specific published rubric for how heavily behavioural vs technical the managerial round is weighted.

---

## Q2. Standard behavioural questions in Indian IT services managerial rounds, with strong-answer guidance

### Takeaway
The question set is highly standardised across Infosys/TCS/Wipro/Cognizant/Accenture India and is drawn from a short canonical list; what differentiates candidates is specificity, ownership language and brevity, not originality.

### Cited Findings
- Infosys HR/managerial rounds repeatedly report the same core openers: "Tell me about yourself, why are you looking for a job change and [your] profile?" — [AmbitionBox Infosys HR Recruiter interview questions](https://www.ambitionbox.com/interviews/infosys-interview-questions/hr-recruiter)
- Reported Infosys one-on-one HR questions include self-introduction, why this company, why they should hire you, and short-term vs long-term goals — [AmbitionBox Infosys HR Manager interview questions](https://www.ambitionbox.com/interviews/infosys-interview-questions/hr-manager)
- Infosys experienced-candidate guides list "why are you interested in Infosys" and "how do you see your role evolving over five years" as standard — [Foundit](https://www.foundit.in/career-advice/heres-what-experienced-candidates-are-asked-at-infosys-interviews)
- Infosys interviews reportedly also ask candidates to walk through "past experience at each previous employer" and salary expectations in the HR round — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)
- A "Top 40 Infosys HR interview questions" compilation exists organised by basic/mid-level tiers with answer tips — useful as a question bank, but it is a content-marketing blog, not primary data — [Internshala](https://internshala.com/blog/infosys-hr-interview-questions/)
- General behavioural-interview guidance (applies across the list below): give varied examples and "don't recount the same situation over multiple questions" — [Indeed: STAR technique](https://uk.indeed.com/career-advice/interviewing/star-technique)

### Inferences (authored guidance — model answers and traps)

**1. "Tell me about yourself"** → see Q4 for a full script. Rule: 60-90 seconds, present → recent proof → why this role. Trap: narrating your CV chronologically from college.

**2. "Walk me through your project"** → see Q5. Trap: tool-listing with no business context, and overclaiming scale.

**3. "Why are you leaving / looking for a change?"**
- Say: growth/depth, not grievance. "I've been doing X for N years; the automation work in my current role has plateaued at UI regression and I want to go deeper on API-layer automation and framework ownership on a larger programme."
- Never: salary as the first reason, manager conflict, "no work", "toxic", "no WFH". If pay *is* a driver, place it third and neutrally: "compensation is a factor, but the main one is scope."
- If you have a short tenure anywhere, pre-empt it in one factual sentence with no blame.

**4. "Why Infosys?"**
- Needs three specifics: (a) scale/variety of accounts and the chance to work on enterprise-grade test estates, (b) a named relevance — Infosys' large testing/validation practice and its emphasis on reusable automation assets and quality engineering, (c) personal fit: structured career path, certification/upskilling culture (Infosys Lex/internal learning is a safe, checkable reference).
- Trap: anything that is true of any company ("good company, big brand, learning opportunity"). That reads as no preparation.

**5. "Strengths / weaknesses"**
- Strength: pick two and attach evidence. e.g. "Debugging discipline — I'm the person who takes a flaky suite and reduces it to a root cause rather than adding a retry" + one sentence of proof.
- Weakness: must be real, non-fatal and show active remediation. Safe and *honest* options for this candidate: "My API automation depth is newer than my UI depth — I learned REST Assured recently and I've been closing that by building serialization/auth/schema-validation flows myself rather than just reading" (ties directly to Q6). Another: "I used to over-automate — I'd automate low-value cases; I now prioritise by risk and frequency."
- Trap: "I'm a perfectionist", "I work too hard", or a weakness that is the core job requirement with no plan attached.

**6. "A conflict with a developer"**
- The expected arc: disagreement over whether a defect was valid/severe → you brought evidence (logs, request/response, reproducible steps, environment parity) → escalated to data not authority → outcome agreed, relationship intact, plus a process fix (e.g. a shared defect triage call or a logs-attached bug template).
- Trap: making the developer the villain, or "I escalated to my manager" as the first move.

**7. "A time you missed a deadline"**
- Do not answer "never". Answer: a sprint where regression could not be finished → you flagged it early (not on the last day), re-scoped to a risk-based subset, communicated the residual risk in writing, got sign-off on what was *not* tested.
- What's being scored: early escalation and risk transparency, not heroics.

**8. "A bug you missed that reached production"**
- Also do not answer "never" — that reads as either inexperienced or dishonest. Expected arc: what escaped, what the blind spot was (missing negative case / data condition / integration contract change), the immediate containment (hotfix verification, prod validation), then the *systemic* fix: added the case to regression, added an API contract/schema assertion, added it to the sprint's definition of done, reviewed why the test design missed it.
- Strong finish: "The reason I now assert on response schema and not just status code and a couple of fields is that incident."

**9. "How do you handle pressure / a tight release?"**
- Concrete mechanics beat adjectives: risk-based prioritisation of the regression pack, parallel execution (Selenium Grid / Playwright workers) to shrink the cycle, smoke-first then deep, status in writing twice a day, explicit "these areas are untested" list.
- Trap: "I work late and manage" — that's effort, not method.

**10. "Disagreement with your lead"**
- Arc: you disagreed on approach (e.g. lead wanted UI automation for a flow better covered at API layer), you made the case with cost/time/stability data, lead decided, you executed the decision fully, later data vindicated or informed the approach.
- What's scored: can you disagree *and* comply. Services delivery managers are specifically checking you will not be a problem on a client account.

**11. "Biggest achievement"**
- Pick one with a number. For this candidate the honest strongest candidates are: the framework build (with measurable effect — execution time, coverage, reuse), a flaky-suite stabilisation, or a CI integration that moved testing from manual-triggered to pipeline-triggered.

**12. "Where do you see yourself in 5 years?"**
- Infosys-shaped answer: "Technically, owning a test automation architecture across an account — framework strategy, API + UI + CI, and setting standards others reuse. On the way, a test lead role where I'm mentoring 3-4 engineers. I'd rather deepen in quality engineering and SDET work than move away from engineering."
- Trap: "manager", "my own startup", "abroad onsite", "MBA", or anything implying you leave in 2 years.

### Gaps
- I found no reliable, dated corpus of *verbatim* Infosys managerial-round behavioural questions specifically for QA/automation laterals; AmbitionBox HR-round entries I could retrieve are largely from HR-function roles (HR Recruiter/HR Manager) and dated 2021-2025, not QA roles. The question list above is the canonical Indian-IT-services set, cross-checked against those entries, not an Infosys-verified list.

---

## Q3. STAR method applied to QA/testing — 8 fillable skeletons

### Takeaway
STAR = Situation, Task, Action, Result; QA answers fail most often at **R** because testers describe activity ("I tested it thoroughly") rather than a measured outcome. Every skeleton below forces a number into the Result.

### Cited Findings
- STAR stands for Situation, Task, Action, Result — [Coursera: How to answer STAR interview questions](https://www.coursera.org/in/articles/star-interview-questions)
- Coursera's QA-interview guidance groups questions into behavioural, situational and technical, and recommends STAR for structuring behavioural answers about past work — [Coursera: 9 QA interview questions](https://www.coursera.org/in/articles/qa-interview-questions)
- Behavioural interview guidance: vary your examples across questions rather than reusing one situation — [Indeed: STAR technique](https://uk.indeed.com/career-advice/interviewing/star-technique)
- Advice circulating among QA professionals: STAR stories need not come from paid employment — college projects, personal projects or freelance work are legitimate STAR material when professional QA experience is thin — [LinkedIn QA professional post, surfaced via search](https://vn.linkedin.com/in/linh-nguyen-9318b3211) (low-authority single post; corroborates but does not establish)
- **Source quality note:** one widely-syndicated careers article renders the acronym as "Status, Task, Action, Result", which is incorrect — ignore that phrasing — [Jobstreet: STAR method interview questions](https://my.jobstreet.com/career-advice/article/star-method-interview-questions)

### Inferences (authored guidance — 8 QA STAR skeletons to fill in)

Format discipline: S + T = 2 sentences max. A = 4-6 sentences, first person, name the tool. R = 1-2 sentences with a number and a durable change. Total 90-120 seconds.

**STAR 1 — Stabilising a flaky suite** (best answer for "pressure", "problem solving", "initiative")
- S: Regression suite of ~___ tests failing intermittently; ___% false-failure rate meant the team stopped trusting results.
- T: I owned making the suite trustworthy before the ___ release.
- A: Triaged failures into categories (timing/sync, test data, environment, genuine defects); replaced hard waits with explicit/auto-waiting locators (Playwright web-first assertions); made test data self-provisioning via API setup instead of relying on shared records; isolated state so tests could run in parallel; quarantined genuinely unstable tests into a separate tag rather than retrying blindly; added Allure attachments (trace/screenshot) so failures were diagnosable in one click.
- R: False failures from ___% to ___%; suite runtime from ___ to ___ min; team resumed gating on the suite. Durable change: a "no new hard waits" rule in code review.

**STAR 2 — A defect caught late (or that escaped to production)** (for "a bug you missed", "biggest mistake", "quality ownership")
- S: ___ defect surfaced at UAT/production affecting ___.
- T: Contain it, then make sure that class of defect could not escape again.
- A: Reproduced with a minimal API call / UI path; established root cause as ___ (missing negative case / contract change on the provider / unvalidated response field / data boundary); verified the fix in ___ environment; then did a test-design post-mortem: why was it not covered?
- R: Fix verified in ___ hrs; added ___ regression cases including schema validation and negative/boundary cases; this class of defect has not recurred. Durable change: response-schema assertion became a framework-level default, not a per-test choice.

**STAR 3 — Building a framework from scratch** (this candidate's strongest asset — see Q5 for honest framing)
- S: Testing was manual/script-scattered with no reporting, no CI, no reusable structure.
- T: Build a maintainable hybrid framework that non-authors could extend.
- A: Java + Playwright with a hybrid Page Object Model; TestNG for grouping/parallelism/data providers; Maven for build and dependency management; externalised config and test data; Allure for reporting with attachments; Git branching + PR review; Jenkins job to run on commit/nightly with published Allure report; Selenium Grid / parallel workers for cross-browser; REST Assured layer for API-level setup, teardown and contract checks so UI tests don't do their own data creation.
- R: Suite of ___ tests; full regression in ___ min vs ___ hrs manual; a new joiner could add a test in ___ minutes using existing page/API components.

**STAR 4 — Shifting coverage from UI to API layer** (very high value for an API Automation Tester role)
- S: ___% of regression was UI-driven; slow and brittle because UI tests were validating business logic that lived behind APIs.
- T: Reduce cycle time without losing coverage.
- A: Mapped UI test cases to the services they actually exercised; moved logic/validation cases to REST Assured (status, schema, payload field assertions, error codes, auth token flows, negative cases); kept UI tests for genuine end-to-end journeys; used API calls for test-data setup/teardown and login so UI tests started in a known state.
- R: Regression time down from ___ to ___; flakiness down; defects found earlier in the sprint. Durable change: a written rule on which layer a new test belongs to.

**STAR 5 — A process improvement** (for "initiative", "going beyond your role")
- S: Defect rejection/ping-pong rate was high because bug reports lacked reproducibility detail / builds were tested without smoke gating / triage happened ad hoc.
- T: Reduce rework without adding ceremony.
- A: Introduced a bug-report template (env, build no., steps, expected vs actual, request/response or logs, severity + priority with justification, attachment); added a 15-min daily triage with dev lead and BA; added a pipeline smoke gate so builds failing smoke never reached the QA queue.
- R: Defect rejection rate ___% → ___%; average reopen count down; ___ hrs/sprint saved.

**STAR 6 — Mentoring a junior** (for "teamwork", "leadership potential" — managerial round loves this)
- S: A new/manual tester joined and needed to contribute to automation within a sprint.
- T: Get them productive without me reviewing every line.
- A: Paired on their first 3 tests; wrote a README + framework walkthrough; gave them a contained area to own (___ module); reviewed PRs with comments explaining the "why" (locator strategy, assertion granularity, no sleeps); set up a weekly 30-min doubt slot.
- R: They were committing independently in ___ weeks and authored ___ tests; I stopped being a bottleneck. (Honest variant if you have no formal mentee: say so, and use "I onboarded a colleague onto the framework" or "I ran a knowledge-transfer session" — do not invent a reporting relationship.)

**STAR 7 — Pushing back on a release / saying no** (for "disagreement with lead", "integrity")
- S: Release candidate had ___ open defects including ___ severity-1 in the payment/auth path, with ___% of regression unexecuted.
- T: Give a defensible go/no-go recommendation.
- A: Did not say "no" emotionally — produced a one-page risk note: what's tested, what isn't, open defects by severity, the specific user-facing failure mode, and two options (slip by N days, or ship with ___ feature-flagged off and these cases untested). Presented to the lead/PM, let the business decide.
- R: Decision was ___; the untested-areas list was signed off explicitly; no severity-1 escaped. Durable change: a standing exit-criteria checklist used for every release since.
- Why this answer works: it demonstrates you give decision-grade information rather than blocking, which is exactly what a delivery manager wants to hear.

**STAR 8 — CI/CD integration and making results visible** (for "ownership", "DevOps awareness")
- S: Automation ran only on a laptop, on demand, and results lived in a console log.
- T: Make quality signal continuous and visible to the whole team.
- A: Jenkins pipeline stages (build → smoke on every commit → full regression nightly), Maven profiles/TestNG groups to select suites, Allure report published per build with history and trend, failure notifications to the team channel, artefact/trace retention for debugging, parallel execution across Grid/workers to keep the gate under ___ minutes.
- R: Feedback on a commit in ___ min instead of ___ days; regression stopped being a release-week event. Durable change: broken pipeline became a team-level "stop the line" signal.

**Which skeletons map to which questions**
| Question | Primary STAR | Backup |
|---|---|---|
| Biggest achievement | 3 | 4 |
| Bug that reached production | 2 | 5 |
| Conflict with developer | 2 or 5 | 7 |
| Disagreement with lead | 7 | 4 |
| Missed a deadline | 7 | 1 |
| Handling pressure | 1 | 7 |
| Initiative / beyond your role | 5 | 8 |
| Teamwork / leadership | 6 | 5 |
| Why should we hire you | 3 + 4 | 8 |

### Gaps
- I could not retrieve a published, QA-specific STAR answer bank with model answers from a high-authority source; the Coursera QA page confirms the STAR-for-QA approach but the retrievable snippets did not include full model answers. The eight skeletons above are authored, not quoted.

---

## Q4. "Tell me about yourself" for an API automation tester — structure + script

### Takeaway
Use Present → Proof → Pivot (why this role) in 60-90 seconds; lead with the API/automation identity because that is the role title, and end by handing the interviewer a thread to pull.

### Cited Findings
- "Tell me about yourself" is the confirmed standard opener in Infosys HR/managerial rounds, usually paired immediately with "why are you looking for a change" — [AmbitionBox Infosys HR Recruiter interview questions](https://www.ambitionbox.com/interviews/infosys-interview-questions/hr-recruiter)
- Infosys HR rounds reportedly also ask candidates to walk through experience employer by employer, so the intro should set up that chronology cleanly — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)

### Inferences (authored guidance)

**Structure (4 beats, ~20 seconds each)**
1. **Headline** — years, current title, core identity in one line.
2. **Stack + what you actually own** — named tools tied to what they do, not a dump.
3. **One proof point with a number** — the single most impressive measurable thing.
4. **Pivot** — why an API automation role at Infosys, specifically, is the logical next step.

**Sample script (~85 seconds — fill the brackets, then say it aloud 10 times until it's 80 words shorter than you think it needs to be)**

> "I'm a QA engineer with [X] years of experience, working primarily on test automation in Java. Day to day I own the automation layer for [product/module] — functional and regression coverage, and increasingly the API layer.
>
> My core stack is Java with Playwright for UI, structured as a hybrid Page Object Model framework, TestNG for orchestration and parallel runs, Maven for builds, Allure for reporting, Git for version control, and Jenkins for CI. I've also run cross-browser execution on Selenium Grid. On the API side I work with REST Assured — request specifications, authentication flows, status and response-schema validation, and negative testing — and I use API calls for test data setup so my UI tests start from a known state instead of depending on shared data.
>
> The piece of work I'm proudest of is the framework itself: I designed it end to end rather than inheriting it, and it took [regression cycle] from [X] to [Y], with reporting the whole team could read without asking me.
>
> What I want next is to go deeper on the API and services side specifically, on a larger enterprise test estate — which is exactly why an API Automation Tester role at Infosys interests me. I'd rather own contract-level and service-level quality than only drive the browser."

**Variants**
- *If the interviewer is clearly technical/managerial combined:* swap beat 3 for a specific technical decision ("I moved ~40% of our UI assertions down to the API layer because…"). Managers remember decisions, not tool lists.
- *If asked "tell me about yourself" by HR rather than the manager:* shorten beats 2-3 to one sentence and spend the time on stability, notice period, location flexibility and motivation.

**Traps**
- Starting with "I was born in…" or your B.Tech college and percentage.
- Saying "I have good knowledge of X" for anything you cannot be grilled on — in a combined managerial+technical round, every noun in this script is a licence to ask a follow-up. Only name tools you will enjoy being asked about. (Reported Infosys rounds do exactly this: candidates were asked how they install Playwright and which assertions they use — [Glassdoor](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm).)

---

## Q5. "Walk me through your project" — when your strongest work is a self-built portfolio framework

### Takeaway
The credible move is to present the portfolio framework as a *portfolio framework*, labelled as such in the first sentence, and let its engineering depth do the work — then separately and honestly describe what you did on client/production work. Interviewers penalise discovered overclaiming far more harshly than they penalise thin production experience, and overclaiming is also a background-verification and reference risk.

### Cited Findings
- Infosys HR rounds reportedly ask candidates to account for "past experience at each previous employer" — meaning project claims are cross-checked against your employment chronology in the same conversation — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)
- Infosys background verification explicitly covers employment and education documents, and the offer can be withdrawn if documents are missing or checks are unsatisfactory — a structural reason not to inflate project/employment claims — [Infosys offer letter (annexure terms), hosted copy](https://mac.du.ac.in/offer_letter/AS%20Sooraj%20-%20Bsc%20Electronics%20-%202020-21.pdf)
- Lateral BGV at Infosys is reported to include EPF and ITR verification via a "digiverifier" link plus payslips and Form 16 — employment history is verified against statutory records, not just your word — [Fishbowl, Infosys lateral joiners](https://www.fishbowlapp.com/bowl/infosys-lateral-joiners/posts/7)
- One candidate reported being rejected after background verification despite clearing all interview rounds, with no feedback given — BGV failure is a real, reported outcome at Infosys — [Grapevine](https://www.grapevine.in/post/infosys-rejected-after-background-verification-despite-clearing-rounds-no-feedback-provided-bed4d1e9-9012-43e7-a3b4-fc066dd14d36)
- QA-community guidance holds that personal and college projects are legitimate interview material when professional experience in the specific area is thin — [LinkedIn QA professional post](https://vn.linkedin.com/in/linh-nguyen-9318b3211) (single low-authority post)

### Inferences (authored guidance)

**The two-track answer.** Answer "walk me through your project" in two clearly separated tracks, in this order, and never let them blur:

> **Track 1 — current client/production work (what you were paid to do).**
> "At [employer] I work on [domain — e.g. a retail order-management platform]. The team is [N] people — [x] devs, [y] QA, a BA and a scrum master, two-week sprints. My scope is [be exact: functional testing of modules A and B, authoring and maintaining the UI regression pack, defect triage, sprint sign-off]. The automation I own there is [exact truth — e.g. 'Selenium/Playwright UI regression, about 180 tests, which I extended and maintain; the framework predates me']. On the API side my production exposure is [exact truth — e.g. 'validating service responses in Postman during functional testing, and some REST Assured calls for test-data setup']."
>
> **Track 2 — the framework I built myself.**
> "Separately — and I want to be clear this is a personal project, not client work — I built a Playwright + Java hybrid POM framework from scratch to get real depth on the architecture side, because in my current project I inherited the framework rather than designing it. That's where most of my REST Assured work sits: [request specs and reusable spec builders, token/auth handling, POJO serialisation and deserialisation with Jackson, status and header assertions, JSON schema validation, negative and boundary cases, data-driven runs via TestNG data providers, chaining response values across requests]. It runs in Jenkins on commit with Allure reporting and parallel execution. It's on GitHub — happy to walk through the code or the report if that's useful."

**Why this framing is strong, not weak**
- It demonstrates self-awareness about your own gap and that you acted on it unprompted — which is a managerial positive signal.
- It converts "limited production API experience" into "deliberate, documented self-directed closure of a known gap."
- It is verifiable (repo, commit history, CI runs), which is more evidence than most candidates offer for *any* claim.
- It cannot blow up at BGV or reference-check stage.

**Phrases to use (honest, confident)**
- "This was a personal project — I built it to learn the architecture properly, and I'd rather show you the code than describe it."
- "In production I've used REST Assured for [narrow, true scope]. The breadth — schema validation, auth flows, serialisation — I built on my own framework."
- "Let me separate what the team did from what I did." (Then do it. Managers specifically probe "we" vs "I".)
- "I haven't owned that in production yet; here's the closest thing I've done, and here's how I'd approach it."

**Phrases to never use**
- "We had a project where…" to describe something you built alone on a weekend.
- Inflating team size, user counts, test counts, or claiming client names you did not work for.
- "I led" when you contributed. "I architected" when you maintained.
- Letting an interviewer's wrong assumption stand uncorrected. If they say "so you built this for your client?", correct it immediately: "No — this one's mine, personal project. The client work is the regression pack I mentioned."

**Have ready, for the framework**
1. A 30-second verbal architecture tour (layers: tests → page/service objects → base/config → utils → reporting → CI).
2. Three design *decisions* with trade-offs — e.g. hybrid POM over pure POM and why; TestNG over JUnit and why; why API-based test-data setup instead of UI setup; what you'd change now. Managers rate "can justify a decision" far above "knows the tool".
3. One honest limitation: "It has no containerised execution and no data-masking strategy — those are the next two things I'd add, and they're what I'd expect to learn properly on a production estate."
4. A working repo link, a sample Allure report, and a Jenkins run screenshot.

**Do not pad the CV.** If the CV says "3 years API automation experience" and the honest answer in the room is "I learned REST Assured this year", the contradiction will be found in a combined managerial+technical round and that is a rejection on integrity, not on skill. Fix the CV wording to match the two-track answer *before* Saturday: e.g. "API testing (Postman, REST Assured) — production: service-response validation and test-data setup; personal framework: full REST Assured suite with schema validation and auth flows."

### Gaps
- No source explicitly documents how Infosys interviewers weigh personal-project evidence vs client-project evidence. The guidance above is reasoned from the BGV/verification findings and standard services-hiring practice, not from an Infosys statement.

---

## Q6. Honestly handling the skills gap (REST Assured learned recently, limited production API automation)

### Takeaway
The credible frame is: name the gap in one sentence, show the evidence that you closed the conceptual part of it yourself, state exactly where the remaining gap is (production scale, real auth/environments, legacy contracts), and show a learning trajectory. Interviewers in services delivery penalise bluffing (because it surfaces on client calls) and reward demonstrated self-driven ramp-up.

### Cited Findings
- Infosys QA interviews are reported to be scenario-based and to probe hands-on tool usage specifics ("what commands do you know, what assertions do you use") — bluffing is likely to be exposed within two follow-ups — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm)
- Infosys reportedly also eliminates candidates at the final HR stage, per a third-party guide claiming 20-30% post-HR filtering — treat as an unverified blog estimate, but consistent with the practice of checking consistency across rounds — [hackr.io](https://hackr.io/blog/infosys-interview-questions)
- Infosys verifies employment via statutory records (EPF, ITR, Form 16, payslips) for laterals — claims about *where* you did work are checkable — [Fishbowl, Infosys lateral joiners](https://www.fishbowlapp.com/bowl/infosys-lateral-joiners/posts/7)

### Inferences (authored guidance)

**The script (use almost verbatim, ~40 seconds)**
> "I'll be straight with you about where I am on REST Assured. I picked it up this year, deliberately, because I could see my automation was UI-heavy and the valuable testing was moving to the service layer. What I've built with it is a full API suite on my own framework — reusable request specifications, auth token handling, POJO serialisation, status/header/body assertions, JSON schema validation, negative and boundary cases, and chaining values between requests. What I haven't done yet at scale is production API automation on a large enterprise estate — multiple downstream services, real environment and credential management, contract changes coming from teams I don't control. That's the specific experience I'm looking for here, and the fundamentals are in place so I'd expect to be contributing in weeks rather than months."

**Why this works**
- It volunteers the gap before the interviewer finds it. Volunteered limitations read as confidence; discovered ones read as deception.
- It is precise about *which part* is missing (scale and organisational complexity), which signals you understand what production API work actually involves.
- It ends on a ramp-up estimate, which is the manager's real question ("how long until this person is billable?").

**What interviewers respect here**
- Precision about your own level ("I can do X; I have not done Y").
- Evidence over assertion — a repo, a schema-validation test, an explanation of why you validate schema and not just status code.
- Transferable depth: Java + TestNG + Maven + CI are the same regardless of whether the client is driving a browser or an endpoint; say so.
- Fast, structured learning story: what you learned, in what order, how you verified you'd learned it.
- Knowing the adjacent concepts well, which costs nothing to prepare: REST verbs and idempotency, status-code families, path vs query vs body params, headers and content negotiation, auth (Basic, Bearer/JWT, OAuth2 client credentials), serialisation/deserialisation, JSON schema validation, contract testing concept, mocking/stubbing (WireMock) concept, Postman → REST Assured translation, how you'd test pagination, rate limits, idempotency keys, and error-handling paths.

**What gets penalised**
- "Yes I have 3 years of REST Assured experience" followed by inability to explain `RequestSpecification` reuse or how you'd assert a nested JSON array. This is the single most common rejection cause for lateral QA candidates who have padded a resume.
- Vagueness as a hiding strategy ("I have good exposure to API testing") — in a scenario-based round this invites exactly the question you fear.
- Blaming the employer for the gap ("my project didn't give me API work") without having done anything about it. With your framework, you have the opposite story — use it.
- Claiming Postman screenshot-level work as automation.

**One-line fallback for any question you genuinely cannot answer**
> "I haven't hit that in practice. My understanding is [state it honestly, flag the uncertainty]. If I were handed it on Monday I'd [concrete first step]."
This is a net-positive answer in a managerial round. Guessing confidently and being wrong is a net-negative.

---

## Q7. Agile/Scrum and testing-process questions — compact answer bank

### Takeaway
These are definitional/recall questions and the expected answers are standardised (Scrum ceremonies, ISTQB-style STLC and defect terminology). Marks are lost on severity-vs-priority examples and on test plan vs test strategy, which are the two most commonly asked discriminators. Answer in one crisp definition plus one example from your own project.

### Cited Findings
- Reported Infosys QA interview topics explicitly include "Agile" alongside manual testing, API testing, Selenium, Java and CI/CD — process questions are confirmed as in-scope for this role — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm)
- Reported Infosys QA rounds also cover "Java basics and OOP, Selenium, API testing, SQL, Agile, and manual testing" as a standard bundle — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW49322359.htm)
- Coursera's QA interview guide treats testing-process and definitional questions as a distinct third category alongside behavioural and situational — [Coursera: 9 QA interview questions](https://www.coursera.org/in/articles/qa-interview-questions)

### Inferences (authored answer bank — standard practitioner/ISTQB-aligned definitions, not web-quoted)

**Sprint ceremonies (and the QA's job in each)**
- *Sprint planning* — team selects stories, estimates, commits. QA: challenge testability and acceptance criteria, flag stories with no clear AC, call out test-data/environment dependencies, estimate test effort including automation, identify regression impact.
- *Daily scrum* (15 min) — QA: what I tested, what I'll test, blockers (build not deployed, env down, defect blocking a flow).
- *Backlog refinement/grooming* — QA: ask the "what happens if" questions early; this is where defects are cheapest to prevent.
- *Sprint review/demo* — QA: often demos the tested increment; confirm what meets AC.
- *Sprint retrospective* — QA: raise process issues with data (e.g. "60% of defects this sprint came from one module; let's add a design review there"), propose one actionable improvement, not a complaint.

**Role of QA in Agile** — whole-team quality ownership, not a gate at the end: involved from refinement; writes/reviews acceptance criteria; does in-sprint testing of stories as they're ready; automates alongside development ("automation is part of the story, not a follow-up story"); maintains the regression pack and CI health; owns defect triage participation; contributes to the definition of done. Key sentence for interviews: "In Agile I'm not a bottleneck at the end of the sprint; I shift left into refinement and right into pipeline and production monitoring."

**Story points** — a relative measure of effort/complexity/uncertainty, not time; estimated by the whole team (including test effort) via planning poker on a Fibonacci-like scale; used to compute velocity, which forecasts future capacity. Do not say "1 point = 1 day".

**Definition of Done (DoD)** — the team-wide, story-agnostic checklist that makes an increment releasable. Typical QA-relevant entries: code reviewed and merged; unit tests pass; acceptance criteria verified; functional tests executed; automation written for the new flow and added to the regression pack; no open severity-1/2 defects; CI pipeline green; documentation/test cases updated. Distinguish from **acceptance criteria**, which are per-story conditions. Also know **Definition of Ready** (story is estimable, AC clear, dependencies known) — a good thing to volunteer.

**How testing fits a sprint (the honest answer)** — testing starts on day 1 (reviewing AC, writing test conditions, preparing data), not day 8. Stories are tested as they become ready; automation for the story is written in the same sprint; a shrinking regression/smoke runs continuously in CI; the last days are for sprint-level regression and sign-off, not for first-time testing. Mention "testing debt" risk when all stories land on day 9 and how you flag it in the daily.

**JIRA workflow** — a story typically flows To Do → In Progress → In Review/Code Review → Ready for QA/In Testing → Done, with a Blocked state. Know: issue types (Epic → Story → Sub-task, plus Bug/Task), boards (Scrum vs Kanban), sprint backlog, epics/components/labels, linking a bug to its story, "is blocked by" links, JQL basics (`project = X AND status = "In Testing" AND assignee = currentUser()`), and that defect counts/reports come out of JIRA dashboards. If the project uses Zephyr/Xray/TestRail for test management, say which and how test execution links back to stories.

**Defect lifecycle (states)** — New → Assigned → Open → Fixed → Retest/Ready for Retest → Verified → Closed. Branches: Rejected / Invalid (not a defect), Duplicate, Deferred / Postponed (valid but not now), Cannot Reproduce / Not Reproducible, Reopened (failed retest, goes back to Assigned). Who moves what: QA raises (New), lead/dev-lead assigns, dev fixes, QA verifies and closes. Say "closed by the person who raised it" — that's the expected answer.

**Severity vs Priority**
- *Severity* = technical impact on the system's functionality; set by QA.
- *Priority* = business urgency of fixing; set by PM/BA/product owner (often negotiated with the dev lead).
- **High severity, low priority:** the application crashes on a legacy report that only two internal users run once a year; or a total failure on a browser version with 0.1% usage; or a crash in a module scheduled for decommissioning next quarter.
- **Low severity, high priority:** the company name or logo is misspelt on the login page or on a customer-facing invoice; a wrong currency symbol on the checkout page; a cosmetic typo in a marketing banner going live tomorrow. Cosmetic, but brand-damaging and visible to everyone.
- **High/High:** payment fails for all users. **Low/Low:** minor alignment issue on an internal admin page.
- Interview tip: have one of each from your own project, not just the textbook examples.

**Bug report anatomy** — ID/summary (one line, specific: "Order confirmation API returns 200 with empty body when discount code is expired"), environment (build no., browser/OS, env name), preconditions/test data, steps to reproduce (numbered, minimal), expected result, actual result, severity + priority, attachments (screenshot, video, console log, request/response payload, trace), reporter/date, module/component, linked story. For API defects specifically: endpoint, method, request headers and body, response status, headers and body, and correlation/trace ID. The quality bar: a developer can reproduce it without talking to you.

**Test plan vs test strategy** — *Strategy* is organisation- or programme-level, relatively static, describes the general approach to testing (levels, types, automation approach, tooling standards, entry/exit criteria principles, defect management process); often owned by a test manager/QA practice. *Plan* is project- or release-specific and dynamic: scope (in/out), objectives, approach, test environment and data, schedule and milestones, resources and roles, deliverables, entry/exit criteria, risks and mitigations, suspension/resumption criteria. One-liner: "strategy = how we test here in general; plan = how we test this release, by when, with whom."

**STLC phases** — (1) Requirement analysis (review requirements/AC for testability, raise ambiguities, derive RTM); (2) Test planning (scope, approach, estimation, resourcing, risk); (3) Test case design/development (cases, scripts, test data, automation scripts, peer review); (4) Test environment setup (often parallel with 3); (5) Test execution (run, log defects, retest, regression, report); (6) Test closure (exit criteria evaluation, metrics, test summary report, lessons learned, archive assets). Each phase has entry criteria, activities, exit criteria and deliverables — saying that sentence signals you actually know STLC rather than reciting a list.

**Entry / exit criteria**
- *Entry (to execution):* requirements signed off, test cases reviewed and approved, test environment and data ready, build deployed and smoke/sanity passed, unit testing complete.
- *Exit:* planned test cases executed to an agreed %, pass rate above the agreed threshold, no open severity-1/critical defects (and agreed limits on severity-2), all high-priority defects closed or formally deferred with sign-off, regression complete, test summary report delivered, coverage per RTM achieved, residual risk accepted by stakeholders.
- Also know *suspension criteria* (e.g. environment unavailable, smoke failure, >X% blocking defects) and *resumption criteria*.

**RTM (Requirements Traceability Matrix)** — maps each requirement/user story to its test cases and to defects, in both directions. Purposes: prove coverage (no requirement untested), find orphan tests (tests with no requirement), and support impact analysis when a requirement changes. Forward trace (requirement → test), backward trace (test → requirement), bidirectional. In Agile, the equivalent is usually story ↔ test-case links in JIRA/Zephyr rather than a spreadsheet — say that; it shows current practice.

**Other near-certain process questions, with the expected short answer**
- *Smoke vs sanity:* smoke = shallow-and-wide build-acceptance check, usually automated and in the pipeline; sanity = narrow-and-deep check of a specific fix or area, often unscripted.
- *Regression vs retesting:* retesting = verifying the specific fixed defect with the same data; regression = checking that the fix didn't break anything else; retesting cannot be fully automated ahead of time, regression should be.
- *Verification vs validation:* are we building it right (reviews, static) vs are we building the right thing (execution against user need).
- *Risk-based testing:* prioritise by probability × impact; this is the answer to almost every "not enough time" question.
- *Shift left:* testing earlier — AC review, unit/API-level coverage, static analysis, contract tests.
- *Test pyramid:* many unit, fewer API/service, fewest UI — and tie it to STAR 4 above (moving UI assertions down to the API layer).

### Gaps
- These definitions are standard practitioner/ISTQB-aligned content rather than quotations from a retrieved source; I did not fetch the ISTQB glossary or Scrum Guide in this pass. The report writer should treat them as conventional knowledge, correct but uncited, and can cite istqb.org/glossary and scrumguides.org if citations are required.

---

## Q8. Compensation: realistic bands, CTC structure, how to answer the CTC questions, negotiation norms, hike expectations

### Takeaway
As of late 2026, aggregator data puts Infosys QA/automation pay for 2-5 years at roughly **₹4-8 LPA**, with ₹8-12 LPA reachable only at the top of that experience band with strong, in-demand automation skills — but the data is thin, internally inconsistent and partly stale, so treat any single figure as unreliable. Lateral hikes at Infosys reported publicly range from ~10% to ~60% with a wide spread, and the level you are mapped to (JL) constrains the offer far more than negotiation skill does.

### Cited Findings — salary bands (every figure dated)

- **Levels.fyi, Infosys "Information Technologist", last updated 27 August 2026:** median total compensation ₹8,19,838 (₹8.2 LPA); average ₹9,93,097; reported range ₹11 LPA (JL3A) to ₹23.2 LPA (JL6); per-level medians listed as JL3A ₹1.1M, JL4 ₹913K, JL5 ₹1.43M — [Levels.fyi Infosys Information Technologist](https://www.levels.fyi/companies/infosys/salaries/information-technologist)
  - **Internal inconsistency flag:** the page simultaneously reports an overall median of ₹8.2 LPA, an "entry level JL3A" median of ₹11 LPA, and a JL4 median (₹913K) *below* JL3A. That is impossible as a pay structure and indicates very small per-level samples. Do not quote Levels.fyi Infosys level medians as a band.
- **Levels.fyi, Infosys Business Analyst, updated September 2026:** JL4 ≈ ₹1.44M, JL5 ≈ ₹2.04M — much higher than the IT-role page, confirming that Levels.fyi Infosys figures are role-mix artefacts rather than pay bands — [Levels.fyi Infosys Business Analyst](https://www.levels.fyi/companies/infosys/salaries/business-analyst)
- **Levels.fyi, Infosys Test Engineer title, updated January 2026:** median total compensation ≈ ₹5.48 LPA, highest reported ≈ ₹9.03 LPA — [Levels.fyi, Infosys test engineer](https://www.levels.fyi/hu-hu/companies/infosys/salaries/mechanical-engineer/title/test-engineer) (note: this page was served in Hungarian and sits under a "mechanical engineer" job family — treat with extra caution)
- **AmbitionBox, Infosys "Software Automation Testing Engineer", last updated April 2025:** ≈ ₹4.1-7.8 LPA for 2-5 years experience, based on only **five** reported salaries — [AmbitionBox](https://www.ambitionbox.com/salaries/infosys-salaries/software-automation-testing-engineer)
- **AmbitionBox, Infosys "Automation Test Engineer", updated August 2025:** individual self-reported figures at 3-5 years include ₹4.2L, ₹8.3L, ₹11L and ₹12L — i.e. a 3x spread within the same title and experience band — [AmbitionBox](https://www.ambitionbox.com/salaries/infosys-salaries/automation-test-engineer)
- **AmbitionBox, Infosys "Automation Tester":** ≈ ₹2.5-8 LPA at 2-4 years, described as ~33% below the all-India Automation Tester average — [AmbitionBox](https://ambitionbox.com/salaries/infosys-salaries/automation-tester)
- **AmbitionBox, Infosys "Test Engineer", updated 2025:** ≈ ₹2.4-7.8 LPA across 0-6 years; freshers ≈ ₹2.5-5.6 LPA — [AmbitionBox](https://ambitionbox.com/salaries/infosys-salaries/test-engineer)
- **Indeed India, Infosys Test Engineer, updated July 2026:** average ≈ ₹4,18,725/yr, stated as 17% below the national average, based on 45 data points — [Indeed](https://in.indeed.com/cmp/Infosys/salaries/Test-Engineer)
- **PayScale, 2026, Infosys Test Engineer:** average base ≈ ₹4,02,443; 10th-90th percentile ≈ ₹2.74L-₹5.40L; Bangalore-specific average ≈ ₹4.66L — [PayScale](https://www.payscale.com/research/IN/Job=Test_Engineer/Salary/7c0ba2ab/InfoSys-Limited-Early-Career)
- **PayScale, 2026, Infosys early-career Test Engineer (Automation):** average base ≈ ₹4.65L; with Selenium skills listed ≈ ₹4.8L — [PayScale](https://www.payscale.com/research/IN/Job=Test_Engineer%2C_Automation/Salary/31c8a93b/InfoSys-Limited-Early-Career)

### Cited Findings — CTC structure and variable pay

- Infosys pays **quarterly variable pay** to regular employees; average payout was **70% for Q1 FY27**, with "commendable"-rated employees expected near 80% and "met expectations" around 65% — the single most important structural fact for reading an Infosys offer: a chunk of your CTC is rating- and company-performance-dependent and is historically *not* paid at 100% — [People Matters](https://www.peoplematters.in/amp/news/compensation-benefits/infosys-employees-get-q1-variable-pay-average-payout-remains-at-70percent-51661)
- Infosys has previously **restructured pay to raise the fixed component and cut the variable component**, by up to 15 percentage points at senior levels and 7 at junior levels, effective 1 July (year not confirmable from the retrieved snippet) — [People Matters](https://www.peoplematters.in/?p=2999)
- Infosys compensation philosophy at the disclosed (executive) level is built on three components — base/fixed pay, performance bonus, stock incentives — with the bonus pegged to a 100% target and capped at 120% — this is the *shape* of Infosys comp design, though the figures are executive-level, not lateral-level — [Infosys executive compensation statement](https://www.infosys.com/investors/reports-filings/documents/statement-executives-compensation2018.pdf)
- Levels.fyi notes Infosys signing bonuses are one-time payments that vary by level and negotiation, and that Infosys stock options vest 25% per year over 4 years (stock is not normally part of a 2-5 year QA lateral offer) — [Levels.fyi Infosys Information Technologist](https://www.levels.fyi/companies/infosys/salaries/information-technologist)
- Appraisal/hike timing: a forum reply states Infosys releases hike details around mid-March, and lateral joiners generally get their first increment only after their first full appraisal cycle — [Fishbowl](https://www.fishbowlapp.com/post/when-do-we-get-salary-hikes-annual-increment-in-infosys)

### Cited Findings — lateral hikes and negotiation norms

- Reported Infosys lateral hikes vary enormously: one candidate reported **+55%** (offer ₹6.7 LPA) — [Fishbowl](https://www.fishbowlapp.com/post/hey-i-got-offer-in-infosys-for-6-7-lpa-55-on-my-current-ctc-recently-i-got-promotion-and-hike-as-well-so-now-the-offer-infosys); another reported **+50%** to ₹15 LPA at 7.8 years as Consultant — [Fishbowl](https://www.fishbowlapp.com/company/infosys/salary/17); another described an offer at **+30%** — [Fishbowl](https://www.fishbowlapp.com/post/just-how-bad-is-infosys-exactly-got-an-offer-a-few-weeks-back-and-need-to-understand-why-people-hate-it-there-comp-is-actually-a-30-raise); one reported an offer letter issued directly with **+60%** and *no* HR negotiation call at all — [Fishbowl](https://www.fishbowlapp.com/company/infosys/salary/14)
- **Level/experience cutoffs gate the offer:** one candidate was refused Lead Consultant because total years of experience was 8.6 against a stated 9-year minimum for the level — evidence that Infosys maps candidates to a JL by experience and the JL caps the number, which is why negotiating beyond the band usually fails — [Fishbowl](https://www.fishbowlapp.com/company/infosys/salary/17)
- A dedicated **salary negotiation round** after the technical rounds is reported by some candidates ("I was offered SSE. On Monday, there is a salary negotiation round") — but others get no such call — [Fishbowl](https://www.fishbowlapp.com/post/does-hrs-at-infosys-negotiate-is-its-a-good-idea-to-negotiate-after-or-before-they-roll-out-the-offer-letter-iymo-5)
- Internal (non-lateral) hike expectations are low: a 6-year Infosys employee at ₹9.29 LPA with a "2" rating was advised to expect around 10% — relevant because it sets the baseline you'd be inside after joining — [Fishbowl](https://www.fishbowlapp.com/post/ta-at-infosys-having-6-years-of-experience-current-package-9-29-lpa-this-year-got-2-rating-how-much-of-a-hike-should-be-expected-with)
- Salary expectation is reported as a standard HR-round question at Infosys — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)

### Inferences (authored guidance)

**Reading the data honestly.** Synthesising the 2026-dated sources (Indeed ₹4.19L avg July 2026; PayScale ₹4.0-4.65L avg 2026 with a ₹2.74-5.40L band; Levels.fyi test engineer median ₹5.48L Jan 2026) against the 2025-dated AmbitionBox ranges (₹4.1-7.8L for 2-5 yrs), a defensible statement is:
- **Likely Infosys offer band for a 2-5 year API/QA automation lateral, late 2026: ₹5-9 LPA total CTC**, clustering ₹6-8 LPA at the 3-4 year mark with good automation skills.
- ₹10-12 LPA is reported but is the exception and usually reflects 5+ years, a niche skill, or a counter-offer situation.
- The aggregator averages (~₹4-4.6 LPA) are dragged down by manual/functional testers and fresher-route Systems Engineers; a Java + framework + CI automation profile should sit above those averages.
- **Confidence: low-to-moderate.** Sample sizes are as small as five salaries; AmbitionBox pages are 2025-dated; Levels.fyi Infosys level data is internally contradictory. Do not go into the room anchored on a single number.

**How Infosys CTC is typically structured** (shape, inferred from the cited variable-pay and comp-design findings — get the actual split in writing from HR):
- **Fixed pay** — basic, HRA, conveyance/special allowance, PF (employer contribution usually counted inside CTC), gratuity (also often counted inside CTC despite not being cash).
- **Variable / performance bonus** — paid quarterly, tied to individual rating and company performance; historically paid around 65-80%, not 100% ([People Matters](https://www.peoplematters.in/amp/news/compensation-benefits/infosys-employees-get-q1-variable-pay-average-payout-remains-at-70percent-51661)). **Ask what % of the offered CTC is variable.** A ₹8 LPA offer with 15% variable paid at 70% is effectively ~₹7.16 LPA.
- **Retention / joining bonus** — one-time, discretionary, usually with a clawback if you leave inside 12-24 months; most useful as the lever when the fixed band is capped ([Levels.fyi](https://www.levels.fyi/companies/infosys/salaries/information-technologist)).
- **Non-cash** — insurance, relocation assistance, learning platforms. Do not count these as CTC when comparing offers.
- The three questions to ask HR: (1) fixed vs variable split in rupees; (2) is the variable paid quarterly and what has the recent payout % been; (3) is gratuity/PF included in the quoted CTC figure.

**Answering "what is your current CTC?"**
- Give the true figure — it is verified via payslips, Form 16 and EPF/ITR checks during BGV ([Fishbowl](https://www.fishbowlapp.com/bowl/infosys-lateral-joiners/posts/7)). Inflating it is a BGV failure, and BGV rejection after clearing all rounds is a reported Infosys outcome ([Grapevine](https://www.grapevine.in/post/infosys-rejected-after-background-verification-despite-clearing-rounds-no-feedback-provided-bed4d1e9-9012-43e7-a3b4-fc066dd14d36)).
- Script: "My current fixed is ₹X; total CTC including variable is ₹Y. I can share the latest payslip and Form 16 whenever you need them."
- Legitimately include: an increment already confirmed in writing, a retention bonus, and the full variable at target — but say which is which.

**Answering "what is your expected CTC?"** — three options, best first:
1. **Deflect once, then anchor a range.** "I'd rather be mapped to the right level and role first — but based on market data for Java + API automation with framework and CI ownership at my experience, I'm looking at ₹X-Y lakh fixed, and I'm flexible on how the package is structured." Set X at ~30-35% above your current fixed and Y ~45-50% above, then stay quiet.
2. **Percentage framing** (useful when HR insists on a number relative to current): "A 35-40% hike on fixed is what would make this a clear move for me."
3. **Never say "as per company norms"** — it hands over all the leverage and reads as having done no homework. Equally, never give a single point number; you cannot negotiate up from a point.
- Pre-compute three numbers before Saturday and write them on paper: **walk-away** (below this you decline), **target** (what you ask for), **stretch** (what you'd be delighted by). Ask in terms of **fixed**, not CTC — CTC is where variable hides.

**Negotiation norms at Indian IT services firms (Infosys specifically)**
- Negotiation happens **after** the technical/managerial rounds, in a dedicated HR/salary discussion; sometimes there is no negotiation call at all and the offer lands directly on the candidate portal ([Fishbowl](https://www.fishbowlapp.com/company/infosys/salary/14), [Fishbowl](https://www.fishbowlapp.com/post/does-hrs-at-infosys-negotiate-is-its-a-good-idea-to-negotiate-after-or-before-they-roll-out-the-offer-letter-iymo-5)). Implication: **do not save your number for a later call that may never happen.** Give your range the first time HR asks.
- Room to move is bounded by the **job level (JL)** you're mapped to, which is driven by total years of experience; candidates have been refused a level purely for being months short of the experience cutoff ([Fishbowl](https://www.fishbowlapp.com/company/infosys/salary/17)). So: negotiate the *level* first (it's worth more than the delta), the fixed second, the joining bonus third.
- A competing written offer is the only lever that reliably moves a services firm. A verbal "I'm interviewing elsewhere" moves almost nothing.
- Expect limited movement once the offer letter is generated — the effective window is between the final round and offer generation.
- After joining, internal hikes are modest (≈10% reported for a mid-rated performer, announced around March, and laterals wait for their first full appraisal cycle) — [Fishbowl](https://www.fishbowlapp.com/post/ta-at-infosys-having-6-years-of-experience-current-package-9-29-lpa-this-year-got-2-rating-how-much-of-a-hike-should-be-expected-with), [Fishbowl](https://www.fishbowlapp.com/post/when-do-we-get-salary-hikes-annual-increment-in-infosys). **Do not accept a low offer on a promise of a correction at the next cycle.**

**Typical lateral hike to expect:** the reported Infosys lateral range is ~30-60% for candidates coming from lower current packages, compressing sharply for candidates who are already well paid ([Fishbowl, +55%](https://www.fishbowlapp.com/post/hey-i-got-offer-in-infosys-for-6-7-lpa-55-on-my-current-ctc-recently-i-got-promotion-and-hike-as-well-so-now-the-offer-infosys); [+50%](https://www.fishbowlapp.com/company/infosys/salary/17); [+30%](https://www.fishbowlapp.com/post/just-how-bad-is-infosys-exactly-got-an-offer-a-few-weeks-back-and-need-to-understand-why-people-hate-it-there-comp-is-actually-a-30-raise); [+60% with no negotiation call](https://www.fishbowlapp.com/company/infosys/salary/14)). A reasonable ask is **30-40%**, with 50%+ realistic only if your current package is below market for your skills. These are individual anecdotes on a jobs forum, not a distribution — the spread is the finding, not the midpoint.

### Gaps
- **No official Infosys pay band for any job level is public.** Every band figure above is crowd-sourced.
- No source gives a fixed-vs-variable split for a typical *non-executive* Infosys offer, and no source documents a standard retention-bonus policy for regular staff. Both must be asked of HR directly.
- No source maps JL3A/JL4/JL5 to years of experience; I searched for this specifically and found nothing authoritative. The only evidence of experience-gated levels is the single anecdote about a 9-year minimum for Lead Consultant.
- No Infosys-specific salary data for the exact title "API Automation Tester" could be retrieved — the AmbitionBox page for it exists at `https://www.ambitionbox.com/salaries/infosys-salaries/api-automation-tester` but **the fetch timed out** and the figures are likely paywalled. Worth a manual check.
- The variable-pay restructuring year (fixed component raised, variable cut) could not be confirmed from the retrieved snippet.

---

## Q9. Logistics: notice period, BGV, documents, offer timelines, onboarding, project allocation and the bench

### Takeaway
Reported Infosys practice: offer within ~2-4 weeks of starting the process, documents uploaded to a candidate portal (iBegin/Launchpad), BGV covering education, employment (via EPF/ITR/Form 16), and address — which can run for weeks to months and has pushed joining dates; after joining, lateral project allocation is informal (CV circulated to managers) and a bench period of weeks to months is commonly reported.

### Cited Findings
- End-to-end Infosys interview-to-outcome duration reported as **2-4 weeks** — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)
- The Infosys offer letter states the company may conduct background checks **before or after joining**, and may withdraw the offer if documents are not furnished or the checks are unsatisfactory; candidates must furnish the documents listed in the India annexure. The same (2020-21, fresher) letter specifies a **three-month notice period** — [Infosys offer letter, hosted copy](https://mac.du.ac.in/offer_letter/AS%20Sooraj%20-%20Bsc%20Electronics%20-%202020-21.pdf)
- An Infosys candidate FAQ states the **joining date depends on business need and position criticality**, but Infosys will try to accommodate the candidate's full notice period "in the worst case", and date changes go through the recruiter — [Infosys FAQ, hosted copy](https://www.scribd.com/document/394984163/FAQ)
- Infosys BGV forms ask for a **relieving/experience letter and address details**, and warn that **police may call to verify addresses**; other listed documents include **degree certificate, final mark sheet, and passport copy** for identity — [Infosys verification form](https://www.scribd.com/document/684625659/infosys-verification-form); [Background verification form](https://www.scribd.com/document/846324219/Background-Verification-Form)
- Lateral joiners report **EPF and ITR verification via a "digiverifier" link**, and submitting **payslips and Form 16** to a verification team — [Fishbowl, Infosys lateral joiners](https://www.fishbowlapp.com/bowl/infosys-lateral-joiners/posts/7)
- Documents are submitted through an Infosys candidate portal; candidates reference both **iBegin** (offer release) and **Launchpad** (document submission, BGV status) — [Fishbowl, offer on iBegin](https://www.fishbowlapp.com/company/infosys/salary/14); [Fishbowl, Launchpad + BGV in progress](https://www.fishbowlapp.com/post/hi-all-i-have-an-offer-from-infosys-with-doj-on-29th-sept-2025-i-have-submitted-all-documents-on-launchpad-and-bgv-is-in-progress)
- **BGV delays push joining dates:** candidates report their date of joining being moved because verification was still pending after documents were submitted, in one case for about two months — [Fishbowl](https://www.fishbowlapp.com/post/hi-everyone-my-doj-in-infosys-is-3rd-of-march-but-today27th-feb-i-got-email-from-infosys-talent-acquisition-team-saying-that); [Fishbowl](https://www.fishbowlapp.com/post/how-much-time-does-infosys-takes-for-documents-verification-have-cleared-both-rounds-and-shared-documents-in-portal)
- Candidates report receiving **SCN1 and SCN2** (show-cause-type notices) in connection with background verification — i.e. discrepancies trigger a formal query process — [Fishbowl](https://www.fishbowlapp.com/post/hi-fishes-i-got-scn1-and-scn2-from-infosys-for-background-verification-what-will-happen-now-infosys-capgemini-tata-consultancy)
- **Rejection after BGV despite clearing all rounds** is a reported outcome, with no feedback provided — [Grapevine](https://www.grapevine.in/post/infosys-rejected-after-background-verification-despite-clearing-rounds-no-feedback-provided-bed4d1e9-9012-43e7-a3b4-fc066dd14d36)
- **Project allocation for laterals is informal:** if hired against a specific project you go straight onto it; otherwise you share your CV with managers and wait on the bench — [Fishbowl, lateral allocation](https://www.fishbowlapp.com/post/hi-infoscions-ex-infoscions-can-any-one-please-tell-how-the-project-allocation-will-be-done-at-infosys-for-lateral-hires)
- One user states there is **no formal bench policy** at Infosys — [Fishbowl, bench policy](https://www.fishbowlapp.com/post/how-is-the-bench-policy-in-infosys)
- Reported bench durations vary widely: a third-party guide estimates **4-16 weeks** — [PapersAdda](https://papersadda.com/article/infosys-mysore-training-2026/); a Glassdoor review describes bench periods of several months with some colleagues reportedly waiting **over two years** — [Glassdoor Infosys review](https://www.glassdoor.com/Reviews/Employee-Review-Infosys-E7927-RVW50809979.htm); multiple 2025-26 posts describe laterals on bench for months while receiving interview/TMS-mapping mails — [Fishbowl, lateral on bench since Nov 2025](https://www.fishbowlapp.com/post/i-joined-infy-november-2025-as-lateral-i-am-on-bench-since-then-i-have-experience-on-acrive-directory-l2-i-am-upskilling); [Fishbowl, JL4 Technology Analyst on bench](https://www.fishbowlapp.com/post/hello-i-joined-infosys-last-year-nov-as-lateral-my-role-is-technology-analyst-jl4-i-am-on-bench-since-then-some-project-came); [Fishbowl, bench since Aug 2025 with TMS mapping mails](https://www.fishbowlapp.com/post/i-joined-infosys-on-august-25-and-i-am-currently-on-bench-i-have-been-getting-interview-calls-and-tms-mapping-mails-but-there-have)
- Posts describe **project refusals leading to warnings** — declining an allocation carries consequences — [Fishbowl, Infosys lateral joiners bowl](https://www.fishbowlapp.com/bowl/infosys-lateral-joiners/posts/7)
- **Mysore training** is reported as mandatory for fresher Systems Engineers (~22 weeks residential; ~8-12 weeks for SP/DSE routes, with stipends of ~₹15,000-₹21,000/month) — this applies to the fresher pipeline, **not** to experienced laterals — [PapersAdda](https://papersadda.com/article/infosys-mysore-training-2026/) (low-authority careers blog; figures unverified)
- Infosys reportedly asks laterals about opening a salary account with ICICI or Axis after joining — [Fishbowl](https://www.fishbowlapp.com/post/is-it-mandatory-for-a-lateral-to-open-new-salary-account-in-icici-or-axis-after-joining-infosyscant-heshe-continue-using)

### Inferences (authored guidance)
- **Notice period:** be exact and truthful about yours in the HR round (e.g. "60 days, and I'll push for early release but can't promise it"). The Infosys FAQ position — joining date driven by business need, with the full notice accommodated in the worst case — means a 60-90 day notice is normally workable but a critical requirement may make an early joiner preferred ([Infosys FAQ](https://www.scribd.com/document/394984163/FAQ)). If you can buy out part of the notice, say that it's possible but ask whether Infosys reimburses buyout (ask; don't assume).
- **Documents to have ready before the interview even concludes** (based on the verification forms and lateral reports above): all semester mark sheets + degree/provisional certificate; 10th and 12th certificates; PAN and Aadhaar; passport (if held); offer letter, relieving letter and experience letter from **every** past employer; last 3-6 months' payslips; Form 16 for all employment years; latest increment/appraisal letter; UAN/EPF number; current and permanent address proof; passport-size photos; a gap explanation in writing for any employment or education gap.
- **BGV risk management:** reconcile your CV against your EPF/ITR record *now*. Specifically check that (a) employment dates match EPF contribution months, (b) the CTC you quote matches Form 16, (c) designations match the relieving letter, (d) any dual employment or overlap is explained. SCN notices and post-BGV rejections both exist in the reported record. Overlapping EPF contributions (e.g. a prior employer that never exited you) are the most common avoidable failure.
- **Expected timeline, as a planning assumption (not a commitment from any source):** interview 12 Dec → outcome/offer within ~1-3 weeks; documents to the portal within days of offer; BGV running in parallel over 2-8 weeks; joining date typically aligned to your notice-period end; onboarding on the candidate portal with pre-joining formalities, then induction.
- **Bench strategy if you join and are unallocated:** keep your internal profile/skills page fully updated with API automation keywords (recruiters search it), respond fast to TMS mapping mails, take internal certifications in the window, and treat any interview with an internal account as a real interview. Also understand the flip side from the cited posts: refusing an allocation can attract a warning, so if a non-automation allocation arrives, negotiate scope rather than refuse outright.
- **A fair question to ask in the round:** "Is this requirement against a specific account that's already live, or is it a pipeline/pool hire?" A specific-account hire means you start on project; a pool hire means you should plan for bench. This question is entirely legitimate and signals commercial awareness rather than suspicion.

### Gaps
- No official, current Infosys BGV turnaround time, lateral bench policy, or document checklist is published. The offer-letter terms cited are from a 2020-21 fresher letter and may differ for 2026 laterals; the FAQ and verification forms are undated Scribd uploads of Infosys materials of uncertain vintage.
- No source documents an official Infosys bench duration, what happens at the end of a long bench, or whether non-allocation can lead to termination (one post asks exactly this; the retrieved results did not answer it).
- Whether Infosys reimburses notice-period buyout for laterals: no source found.
- Whether laterals undergo any mandatory training at Mysore: no reliable source; the one source found addresses freshers only.

---

## Q10. Questions the candidate should ask the interviewer

### Takeaway
For a QA automation role, the highest-signal questions probe the account's existing automation maturity, where the role's scope actually sits, and how quality is gated in CI — these simultaneously inform the candidate and demonstrate seniority.

### Cited Findings
- Infosys experienced-candidate guidance frames the HR round around cultural fit and motivation, with "how do you see your role evolving over five years" a standard prompt — so a question about the role's trajectory is directly on-theme and expected — [Foundit](https://www.foundit.in/career-advice/heres-what-experienced-candidates-are-asked-at-infosys-interviews)
- Lateral allocation at Infosys is sometimes against a specific project and sometimes into a pool with bench time, per candidate reports — making "is this against a named account?" a materially useful question — [Fishbowl, lateral allocation](https://www.fishbowlapp.com/post/hi-infoscions-ex-infoscions-can-any-one-please-tell-how-the-project-allocation-will-be-done-at-infosys-for-lateral-hires)
- Infosys variable pay is paid quarterly at a historically sub-100% rate, making the fixed/variable split a legitimate HR-round question — [People Matters](https://www.peoplematters.in/amp/news/compensation-benefits/infosys-employees-get-q1-variable-pay-average-payout-remains-at-70percent-51661)

### Inferences (authored guidance — ask 3-4 of the manager, 2-3 of HR)

**To the managerial/technical interviewer — automation maturity**
1. "What does the automation estate look like on this account today — is there an existing framework, and is it UI-heavy or is there real API-layer coverage?"
2. "What proportion of regression is automated, and does it gate the pipeline or run as a report?" (This is the single most revealing question about a test team's maturity.)
3. "What's the current pain point you'd want this role to fix in the first 90 days — coverage, execution time, flakiness, or reporting?"
4. "Is the automation stack fixed by the client, or is there room to propose tooling? I ask because Playwright and REST Assured are where my depth is."
5. "How is test data and environment provisioning handled? That's usually the real constraint on automation."
6. "Where does this team sit on the test pyramid — are developers writing unit and component tests, or does QA carry most of the coverage?"

**Team structure and ways of working**
7. "How is the QA team structured on the account — dedicated automation engineers, or is everyone full-stack QA across manual and automation?"
8. "How many QA to how many developers, and are QA embedded in the scrum teams or in a separate test function?"
9. "Is the client onshore with an offshore delivery model, and what are the overlap hours?" (Practical, and signals delivery awareness.)
10. "What does the sprint cadence look like, and is automation written in-sprint or as follow-up work?"

**Tooling and CI**
11. "What's the CI setup — Jenkins, GitLab CI, Azure DevOps? And does a failing automated suite block a merge or a deployment?"
12. "How are results reported and who looks at them — is there a dashboard the client sees?"
13. "Are there containerised or cloud-grid execution options, or is execution on fixed VMs?"
14. "How is code review handled on test code specifically — same PR process as application code?"

**Role trajectory (good to close the managerial round on)**
15. "For someone who does well in this role, what does the next step look like — test lead, automation architect, or SDET depth?"
16. "What would success in the first six months look like to you, concretely?"

**To HR**
17. "What's the fixed versus variable split in the package, and how is the variable paid out?"
18. "Which location, and what's the current work-from-office expectation for this account?"
19. "Is this role mapped against a specific live account, or into a pool? And if a pool, what's the typical allocation timeline?"
20. "What's the expected timeline for offer, BGV and date of joining, and what documents will you need from me?"

**Do not ask in the first round:** leave policy, appraisal timing details, promotion timelines, how soon you can switch projects, or anything implying you're already planning your exit.

---

## Q11. Red flags and common rejection causes in managerial/HR rounds at Indian IT services firms

### Takeaway
At the managerial/HR stage, rejections are driven less by knowledge gaps than by inconsistency, inflated claims, communication problems and perceived flight risk — and at Infosys specifically, failure can also come *after* all rounds via background verification.

### Cited Findings
- Infosys reportedly eliminates candidates at the final HR stage, with a third-party estimate of 20-30% — unverified, but indicates the HR round is not a formality — [hackr.io](https://hackr.io/blog/infosys-interview-questions)
- Infosys rounds probe hands-on specifics (exact commands, exact assertions), so claimed-but-unheld skills surface quickly — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW96782885.htm)
- The HR round reportedly walks through each past employer, which cross-checks your narrative against your chronology — [AmbitionBox Infosys interview questions](https://ambitionbox.com/interviews/infosys-interview-questions)
- The offer can be withdrawn if documents are not furnished or background checks are unsatisfactory — [Infosys offer letter, hosted copy](https://mac.du.ac.in/offer_letter/AS%20Sooraj%20-%20Bsc%20Electronics%20-%202020-21.pdf)
- Candidates report being rejected after background verification despite clearing all rounds — [Grapevine](https://www.grapevine.in/post/infosys-rejected-after-background-verification-despite-clearing-rounds-no-feedback-provided-bed4d1e9-9012-43e7-a3b4-fc066dd14d36)
- Lateral employment is verified through EPF/ITR/Form 16 and payslips — claims about employers, dates and CTC are checkable against statutory records — [Fishbowl, Infosys lateral joiners](https://www.fishbowlapp.com/bowl/infosys-lateral-joiners/posts/7)
- Infosys interview outcomes in public reports are mixed, with some candidates reporting no offer and a negative experience despite performing — a reminder that requirement closure and account demand also drive outcomes — [Glassdoor Infosys interview reviews](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW49322359.htm)

### Inferences (authored guidance — ranked red flags)

**Fatal (integrity-related)**
1. **Inflated CTC or experience** — caught at BGV via Form 16/EPF; offer withdrawn even after all rounds pass.
2. **Claiming personal-project work as client work** — collapses under two technical follow-ups and under reference checks. This is the specific risk for this candidate; Q5 above is the mitigation.
3. **Resume/interview contradiction** — CV says 3 years of REST Assured, interview reveals 6 months. Fix the CV before Saturday.
4. **Naming clients/projects you didn't work on**, or claiming "I led/architected" for work you maintained.

**Serious (judgement/fit-related)**
5. **Badmouthing the current employer, manager or colleagues.** The single most common managerial-round self-destruct in Indian IT services. Delivery managers read it as "this person will complain about my client".
6. **Salary as the only stated reason for leaving**, especially stated first and bluntly.
7. **Blaming others in every STAR answer** — no ownership of any failure. Equally bad: claiming you've never missed a deadline or never let a bug escape.
8. **Refusing to engage with any non-automation work** ("I only do automation, I won't do manual testing"). In a services model, accounts need flexibility; absolutism reads as unstaffable. Correct framing: "My focus is automation, and I'm happy to do functional work where the account needs it — I'd just want automation to be a real part of the role."
9. **Rigidity on location, shift or work-from-office** without flexibility, in a round where the manager is assessing deployability.
10. **Perceived flight risk** — short tenures without explanation, "I see myself doing an MBA / moving abroad in 2 years", or mentioning you have multiple offers in hand as leverage too early.

**Moderate (preparation/communication-related)**
11. **No answer to "why Infosys?"** beyond generic praise.
12. **Monologuing.** 5-minute answers to 30-second questions. Managers assess client-facing communication; rambling is itself the negative signal.
13. **Only tool names, never decisions or outcomes.** "I used TestNG, Maven, Allure, Jenkins" with no reason or result.
14. **No numbers anywhere.** Prepare 5-6 metrics (test count, execution time before/after, coverage %, defect leakage, flakiness %) and honestly estimate where you don't have exact data — say "roughly" rather than inventing precision.
15. **No questions for the interviewer**, or only asking about salary and leave.
16. **Not knowing basics of your own CV** — being unable to explain why hybrid POM, what TestNG gives you over JUnit, or what your Jenkins job actually does.
17. **Poor interview logistics** — bad connection, noisy background, camera off, joining late, no CV copy on a weekend drive. On a Saturday drive, being unprepared on logistics is read as low interest.
18. **Over-negotiating too early** — naming a number before the level and role are settled, or pushing hard after the offer letter is generated, when the window has closed.

**Not your fault, but worth knowing:** reported Infosys outcomes include candidates who performed well and got no offer because requirements closed or account demand shifted ([Glassdoor](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW49322359.htm)). Keep other processes alive until the offer letter is in hand.

### Gaps
- No Infosys-published rejection criteria or interviewer scorecard exists publicly; the hackr.io 20-30% post-HR filtering figure is an unsourced blog claim and should be reported as such or omitted.

---

## Overall reliability summary for the report writer

- **Strongest-grounded items:** Infosys quarterly variable pay averaging ~70% (People Matters, named reporting); Infosys offer-letter BGV/withdrawal terms (document); Levels.fyi and Indeed/PayScale 2026-dated salary averages (dated, methodology-stated).
- **Weakly grounded, use with hedging:** everything about managerial-round format, interviewer role, bench duration, lateral hike percentages, and Infosys job-level pay bands. These rest on anonymous Glassdoor/Fishbowl/Grapevine posts, many undated.
- **Explicitly flagged contradiction:** Levels.fyi's Infosys Information Technologist page reports a JL4 median below its JL3A median and an overall median below its stated entry-level median — the level data is unusable as a band. Do not present Levels.fyi Infosys level figures as pay bands.
- **Explicitly flagged stale data:** AmbitionBox Infosys automation-testing pages are last-updated April 2025 and August 2025, and are being used in a late-2026 report.
- **Failed fetch to note:** `https://www.ambitionbox.com/salaries/infosys-salaries/api-automation-tester` timed out; no title-specific API automation tester data was obtainable.
- **Authored, not sourced:** all scripts, STAR skeletons, the Agile/process answer bank, the candidate questions list, and the ranked red-flag list. These are craft guidance consistent with the cited findings and standard testing practice, and should be presented as recommendations rather than as reported facts.
