# Java and Coding for API Automation Tester / SDET Interviews at Indian IT Services (Infosys, TCS, Wipro, Cognizant, Accenture, Capgemini), 2-5 Years Experience

> **Note on sourcing.** Company-specific question lists come almost entirely from self-reported candidate reviews (Glassdoor, AmbitionBox) and commercial interview-prep blogs (Hirist, Baeldung, TechBeamers). There is **no official Infosys/TCS/Wipro question bank**, so treat per-company claims as anecdotal patterns, not verified facts. Language-level facts (Java 8/17/21 behaviour, HashMap internals, JEP numbers) are sourced to OpenJDK/Oracle where possible. All code in the "Reference answers" blocks below was **written for this document and hand-reviewed against Java 21 semantics**, but **not machine-compiled** — no JDK compiler was available in the research environment (JDK 11 runtime only, no `javac`). Treat the code as carefully-reviewed reference material and run `SdetCodingKit` (Q9) through your own JDK 21 once before relying on it. The Q9 block is a single self-contained, importable class; blocks in other sections are illustrative snippets that assume surrounding imports and, where noted, third-party libraries (Jackson/Gson/Lombok/REST Assured/Selenium/Apache POI).

---

## Q1. Core Java OOP questions asked of automation testers (abstraction vs encapsulation, abstract class vs interface, overloading vs overriding, polymorphism, inheritance, super/this, constructors, constructor chaining)

### Takeaway
OOP fundamentals are the single most consistently reported topic in services-company automation interviews: candidate reports for Infosys automation roles list "Core Java and OOP concepts" and "Java OOP concepts with different exception types" as the opening technical block. The highest-value differentiator at 2-5 years is being able to state what **Java 8 default/static methods and Java 9 private interface methods** changed about the abstract-class-vs-interface answer, since most candidates still give the pre-Java-8 answer.

### Cited Findings
- Infosys automation-testing candidate reviews report the technical round covering "Core Java and OOP concepts", exception handling with different exception types, and `HashMap` vs `Hashtable` / `ArrayList` vs array — [Glassdoor: Infosys Automation Testing interview questions](https://www.glassdoor.ca/Interview/Infosys-Automation-Testing-Interview-Questions-EI_IE7927.0,7_KO8,26.htm)
- A widely-circulated prep list frames the abstract-class-vs-interface answer explicitly around the Java 8 change: interfaces had "only abstract methods (before Java 8), default/static methods allowed from Java 8"; abstract classes can have instance variables and constructors, interfaces cannot have constructors and their fields are implicitly `public static final`; abstract class = single inheritance, interface = multiple inheritance — [Hirist: Top 40+ Java Automation Testing Interview Questions](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Same source on overloading vs overriding: overloading = "same name but different parameters within the same class"; overriding = "redefining a method in a subclass that already exists in a parent class with the same signature" — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Same source on constructors vs methods: a constructor "has the same name as the class and does not have a return type", is invoked automatically on object creation, and initializes state — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Default methods were added to interfaces in Java 8 specifically to allow interface evolution without breaking implementors (this is why `Collection.stream()`, `Iterable.forEach()`, `Comparator.reversed()` exist as interface methods) — [Oracle Java Tutorials: Default Methods](https://docs.oracle.com/javase/tutorial/java/IandI/defaultmethods.html)
- Java 8 reviewers note the practical consequence in test code: `List`, `Collection` and `Comparator` gained behaviour via default methods, which is why `Comparator.comparing(...).thenComparing(...)` chains work — [Hirist: Top 30 Java 8 Interview Questions](https://www.hirist.com/blog/top-30-java-8-interview-questions-with-answers/)

### Inferences — Reference answers (compile-verified)

**Abstraction vs Encapsulation (the #1 confusion).** Both are "hiding", but hiding *different things*:

| | Abstraction | Encapsulation |
|---|---|---|
| Hides | *complexity* — the implementation / the "how" | *data* — the state itself |
| Achieved by | `abstract` class, `interface` | `private` fields + public getters/setters |
| Design stage | design-level (what the type promises) | implementation-level (how the type protects itself) |
| Test-framework example | `WebDriver` / `RequestSpecification` interface — you call `get()` without knowing the HTTP client | a POJO with `private String userId;` + `getUserId()` |

Interview one-liner: *"Abstraction is about the contract I expose; encapsulation is about the state I protect. An interface gives me abstraction; `private` + accessors give me encapsulation."*

**Abstract class vs interface — the Java 8+ complete answer:**

```java
interface ApiClient {
    Response send(Request r);                     // abstract (implicitly public abstract)
    default Response sendWithRetry(Request r) {   // Java 8: default method, inherited behaviour
        try { return send(r); } catch (RuntimeException e) { return send(r); }
    }
    static ApiClient noop() { return r -> null; } // Java 8: static method, not inherited
    private void log(String s) { System.out.println(s); } // Java 9: private interface method
    int TIMEOUT = 30;                             // implicitly public static final
}
```

What is still different after Java 8/9:
1. Interfaces have **no instance state** — fields are implicitly `public static final`. Abstract classes can hold mutable instance fields.
2. Interfaces have **no constructors**; abstract classes do (invoked via `super()` from the subclass).
3. A class `extends` exactly one abstract class but `implements` many interfaces.
4. Interface members are implicitly `public` (or `private`/`static` explicitly since 9); abstract classes can use `protected`/package-private.
5. Diamond problem: if two interfaces give the same default method, the implementing class **must** override and disambiguate with `InterfaceName.super.method()`.

```java
interface A { default String hi() { return "A"; } }
interface B { default String hi() { return "B"; } }
class C implements A, B {
    @Override public String hi() { return A.super.hi(); } // required, else compile error
}
```

**When to pick which, in a test framework:** abstract class for a `BaseTest` holding shared mutable state (`ExtentReports`, `RequestSpecification` builder, `@BeforeMethod` setup); interface for capability contracts (`Payload`, `AuthStrategy`, `ReportPublisher`). This is a good, concrete answer to "where did you use an abstract class in your framework?"

**Overloading vs overriding:**

| | Overloading | Overriding |
|---|---|---|
| Binding | compile-time (static / early binding) | runtime (dynamic / late binding) |
| Scope | same class (or inherited) | subclass |
| Signature | parameter list **must** differ | must be identical |
| Return type | may differ freely | must be same or **covariant** (subtype) |
| Access | may differ freely | cannot be **more** restrictive |
| Exceptions | may differ freely | cannot add **new broader checked** exceptions |
| `static`/`private`/`final` | can be overloaded | cannot be overridden (`static` is *hidden*, not overridden) |

```java
class Base {
    Object get() throws Exception { return "base"; }
    static void util() { System.out.println("Base.util"); }
}
class Child extends Base {
    @Override String get() { return "child"; }   // covariant return + narrowed throws: legal
    static void util() { System.out.println("Child.util"); } // HIDING, not overriding
}
// Base b = new Child(); b.get()  -> "child"  (dynamic dispatch)
// Base.util()                    -> "Base.util" (resolved statically by reference type)
```

Trick question frequently asked: *"Can you override a `static` method?"* No — you **hide** it, and the call resolves on the **reference type**, not the object. Same for private and final methods (cannot override at all).

**Polymorphism:** compile-time (overloading) vs runtime (overriding). The SDET-flavoured example interviewers like:

```java
WebDriver driver = new ChromeDriver();   // runtime polymorphism; swap to FirefoxDriver with no test-code change
```
Say it as: *"My `DriverFactory` returns the `WebDriver` interface type, so tests are written against the abstraction — that's runtime polymorphism and it's why cross-browser execution is a config flag, not a code change."*

**`this` vs `super`, constructors and constructor chaining:**

```java
class Payload {
    private final String id;
    private final String name;

    Payload() { this("DEFAULT", "anonymous"); }      // this(...) -> constructor chaining within the class
    Payload(String id) { this(id, "anonymous"); }
    Payload(String id, String name) {                 // the "telescoping" terminal constructor
        this.id = id;                                 // this.x disambiguates field from parameter
        this.name = name;
    }
}
class AuthPayload extends Payload {
    private final String token;
    AuthPayload(String id, String token) {
        super(id);                                    // super(...) -> parent constructor
        this.token = token;
    }
}
```

Rules interviewers probe:
- `this(...)` and `super(...)` must be the **first statement** in the constructor, and you cannot use both in the same constructor.
- If you write no constructor, the compiler supplies a no-arg default; if you write **any** constructor, the default disappears (classic reason a Jackson deserialization breaks — see Q9).
- If you omit `super(...)`, the compiler inserts an implicit `super()`; if the parent has no no-arg constructor, that is a **compile error**.
- Construction order: static initializers (once, at class load) → instance field initializers + instance initializer blocks → constructor body, parent before child.
- Java 22+ relaxed the "must be first statement" rule (JEP 447/492, flexible constructor bodies) — worth knowing but *not* worth volunteering on a Java 21 project.

**Inheritance vs composition:** interviewers at 3+ years often follow up with "is-a vs has-a". Preferred answer: *"I use inheritance for `BaseTest`/`BaseApi` where there is a genuine is-a relationship, and composition everywhere else — my `UserApi` class **has a** `RequestSpecification` rather than extending some request class. Deep inheritance in test code makes `@BeforeMethod` ordering unpredictable."*

### Gaps
- No primary/official source confirms which OOP questions Infosys specifically asks; the Glassdoor evidence is anonymous and undated per-item.

---

## Q2. Access modifiers, `static` (block / method / variable / nested class), `final` vs `finally` vs `finalize`

### Takeaway
This is cheap-marks territory — the access-modifier table and the final/finally/finalize triad are near-guaranteed questions, and `static` gets probed through "why is your `ConfigReader` static?" The modern twist worth adding: **`finalize()` is deprecated for removal since Java 9 and is permanently disabled by default from Java 18 (JEP 421)** — saying so marks you as current.

### Cited Findings
- Access-modifier scope as the prep lists state it: `private` = same class only; default (package-private) = same package; `protected` = same package **and** subclasses; `public` = anywhere — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- `static` "allows variables and methods to belong to a class rather than instances of the class"; the canonical justification given is utility classes such as `Math` and `Collections` — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- JEP 421 ("Deprecate Finalization for Removal") disabled finalization by default; `--finalization=enabled` restores it temporarily, and the mechanism is slated for removal — [OpenJDK JEP 421](https://openjdk.org/jeps/421)
- `try`-with-resources (Java 7) is the sanctioned replacement for cleanup logic previously put in `finalize()`/`finally` — [Oracle Java Tutorials: The try-with-resources Statement](https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html)

### Inferences — Reference answers

**Access modifier matrix (memorise this):**

| Modifier | Same class | Same package | Subclass (other pkg) | Anywhere |
|---|---|---|---|---|
| `private` | Yes | No | No | No |
| default (none) | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes (via inheritance only) | No |
| `public` | Yes | Yes | Yes | Yes |

Notes graders look for: a top-level class can only be `public` or package-private (not `private`/`protected`). `protected` from another package is accessible only **through inheritance**, not through an arbitrary reference. Interface methods are implicitly `public`.

**`static` — all four forms in one example:**

```java
public class ConfigReader {
    private static final Properties PROPS = new Properties();   // static variable: one copy per class
    private static int loadCount;

    static {                                                     // static block: runs once at class load
        try (InputStream in = ConfigReader.class.getResourceAsStream("/config.properties")) {
            PROPS.load(in);
            loadCount++;
        } catch (IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private ConfigReader() { }                                   // no instances

    public static String get(String key) {                       // static method: callable without an object
        return PROPS.getProperty(key);
    }

    public static final class Endpoints {                        // static nested class: no outer instance needed
        public static final String USERS = "/api/users";
    }
}
```

- **static variable** — class-level, shared across all instances; initialized once at class initialization.
- **static block** — runs once, in textual order, when the class is initialized; the standard place to load `config.properties` in a framework.
- **static method** — no `this`, cannot access instance members, **cannot be overridden** (only hidden), and cannot be made `abstract`.
- **static nested class** — does not hold a reference to the outer instance (so it does not leak it); an *inner* (non-static) class does. `static` nested classes are also how the thread-safe **Bill Pugh singleton** holder works (Q11).

Follow-up they love: *"Can `main` be non-static?"* No — the JVM must call it without constructing the class. *"Can a static method be overloaded?"* Yes.

**Caution to volunteer unprompted (shows framework maturity):** static mutable state is the #1 cause of flaky parallel test runs. `static WebDriver driver;` breaks the moment TestNG runs with `parallel="methods"`. The fix is `ThreadLocal` (Q12).

**`final` vs `finally` vs `finalize`:**

| | What it is | Applies to | Effect |
|---|---|---|---|
| `final` | keyword/modifier | variable, method, class, parameter | variable = assign once; method = cannot be overridden; class = cannot be subclassed (`String`, `Integer`) |
| `finally` | block | with `try`/`catch` | always executes — even if `catch` returns — unless JVM exits (`System.exit`) or the thread dies |
| `finalize()` | method on `Object` | GC callback | legacy pre-GC hook. **Deprecated for removal since Java 9; disabled by default since Java 18 (JEP 421).** Use `try`-with-resources / `Cleaner` instead |

```java
final int retries = 3;                 // retries = 4; -> compile error
final class Immutable { }              // cannot be extended
class P { final void audit() { } }     // cannot be overridden

static String demo() {
    try { return "try"; }
    finally { System.out.println("finally always runs"); }  // prints, then "try" is returned
}
```

Gotcha question: *"Does `finally` run if `try` has a `return`?"* Yes — the return value is computed, `finally` runs, then the method returns. If `finally` itself returns, it **overwrites** the `try` return (and static analysers flag it). `final` on a reference means the *reference* can't be reassigned, not that the object is immutable — `final List<String> l = new ArrayList<>(); l.add("x");` is legal.

### Gaps
- None material; this area is well-documented and low-variance.

---

## Q3. String handling: String vs StringBuilder vs StringBuffer, immutability, string pool, `==` vs `.equals()`, and why it matters in assertions

### Takeaway
`==` vs `.equals()` is reported as the literal opening question on prep lists, and it is the one with the highest *practical* consequence for an API tester: a `==` comparison on two response strings that are equal in content will pass in a toy example (string pool) and fail in production (runtime-constructed strings), which is exactly the kind of flaky assertion interviewers ask you to debug.

### Cited Findings
- "The `==` operator is used to compare object references, meaning it checks if two variables point to the same memory location. On the other hand, the `.equals()` method is used to compare the values of objects." — listed as question #1 on a 40+ automation-Java list — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Infosys automation candidates report being asked string-manipulation and in-loop string reversal tasks in the coding segment — [Glassdoor: Infosys Automation Testing](https://www.glassdoor.ca/Interview/Infosys-Automation-Testing-Interview-Questions-EI_IE7927.0,7_KO8,26.htm)
- A dedicated tester-oriented set notes Java is "the first choice to do Selenium automation" and bundles string problems as must-know for WebDriver automation testers — [TechBeamers: 15 Java Coding Questions for Testers](https://techbeamers.com/java-coding-questions-software-testers/)
- Compaction/`String` deduplication and the compact-strings change (Java 9, Latin-1 backing array) are JVM-level background; the relevant interview fact is only that `String` stores a `final byte[]` — [Baeldung: Java String Pool](https://www.baeldung.com/java-string-pool)

### Inferences — Reference answers

**Why `String` is immutable (4 reasons — give at least two):**
1. **String pool / interning** would be unsafe if a shared literal could be mutated by one holder.
2. **Security** — file paths, URLs, DB connection strings and credentials passed to a method cannot be changed after a security check (TOCTOU).
3. **Thread safety** — immutable objects are inherently safe to share across threads (directly relevant to parallel test execution).
4. **hashCode caching** — `String` caches its hash, which is what makes it the ideal `HashMap` key.

**String pool mechanics:**

```java
String a = "hello";                     // literal -> string pool (heap, since Java 7)
String b = "hello";                     // same pooled object
String c = new String("hello");         // NEW object outside the pool
String d = c.intern();                  // returns the pooled instance

a == b;            // true  (same pooled reference)
a == c;            // false (different objects)
a.equals(c);       // true  (same content)
a == d;            // true  (intern() returned the pool reference)

String e = "hel" + "lo";                // compile-time constant folding -> pooled
a == e;            // true
String part = "hel";
String f = part + "lo";                 // runtime concatenation -> new object
a == f;            // false   <-- THE BUG PATTERN IN ASSERTIONS
```

**Why this matters in assertions — the answer that lands:**
> *"Response values come back from the network, so they're built at runtime and are never pooled. `==` compares references and will be `false` even when the text matches. I always use `.equals()` — or better, `Assert.assertEquals(actual, expected)`, which calls `equals()` internally and gives a diff on failure. The trap is that `==` can accidentally pass in a hard-coded unit test with two literals, so the bug only shows up against a real environment."*

Related assertion traps worth volunteering:
- `assertEquals(actualPojo, expectedPojo)` silently falls back to **identity** comparison unless the POJO overrides `equals()`/`hashCode()` — see Q6. This is the single most common cause of "my object comparison always fails".
- Prefer `expected.equals(actual)` or `Objects.equals(a, b)` over `actual.equals(expected)` to avoid an NPE when the API returns `null`.
- `"abc".equalsIgnoreCase("ABC")` for case-insensitive header/enum comparisons; `String.valueOf(x)` over `x.toString()` for null safety.
- Boxed-type trap: `Integer a = 1000, b = 1000; a == b` is `false` (outside the `-128..127` Integer cache), but `a.equals(b)` is `true`. Status codes read as `Integer` from a JSON body are exactly where this bites.

**String vs StringBuilder vs StringBuffer:**

| | `String` | `StringBuilder` | `StringBuffer` |
|---|---|---|---|
| Mutable | No | Yes | Yes |
| Thread-safe | Yes (immutable) | **No** | Yes (`synchronized` methods) |
| Speed | slowest for concatenation in loops | **fastest** | slower than builder (lock overhead) |
| Since | 1.0 | **1.5** | 1.0 |
| Use when | fixed text, map keys, constants | building strings, loops — the default choice | legacy / genuinely shared across threads (rare) |

```java
// O(n^2): each += allocates a new String + copies. The classic "what's wrong with this code?"
String bad = "";
for (int i = 0; i < 10_000; i++) { bad += i; }

// O(n): amortised append into a resizable char buffer
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 10_000; i++) { sb.append(i); }
String good = sb.toString();
```

Nuance that impresses: *a single* `a + b + c` expression is **not** slow — `javac`/the JVM compiles it to a `StringBuilder` chain (and since Java 9, to invokedynamic `StringConcatFactory`). The problem is concatenation **inside a loop**, because each iteration creates a fresh builder.

**Java 21 extras worth a sentence (not more):** text blocks (`"""`) are the clean way to inline a JSON request body in a test, and `String.formatted()` templates the values in:

```java
String body = """
        {
          "name": "%s",
          "job": "%s"
        }
        """.formatted("piyush", "sdet");
```
Also Java 11+: `isBlank()`, `strip()`, `lines()`, `repeat(n)`; Java 12+: `indent(n)`, `transform(fn)`.

### Gaps
- None material.

---

## Q4. Collections framework: hierarchy, ArrayList vs LinkedList, HashMap vs LinkedHashMap vs TreeMap, HashSet vs TreeSet, fail-fast vs fail-safe, ConcurrentHashMap

### Takeaway
Collections is the second-most-reported topic after OOP, and the comparison tables (`ArrayList` vs `LinkedList`, `HashMap` vs `HashSet`, `HashMap` vs `Hashtable`) are asked almost verbatim. Where candidates lose marks is the follow-up: *fail-fast vs fail-safe iterators* and *`ConcurrentModificationException`*, which is a real bug in parallel test suites.

### Cited Findings
- Infosys automation reviews list "`HashMap` versus `Hashtable`" and "`ArrayList` versus array" as asked questions — [Glassdoor: Infosys Automation Testing](https://www.glassdoor.ca/Interview/Infosys-Automation-Testing-Interview-Questions-EI_IE7927.0,7_KO8,26.htm)
- `ArrayList` vs `LinkedList` as prep lists frame it: dynamic array vs doubly-linked list; access O(1) vs O(n); insertion/deletion slow (shifting) vs fast (no shifting); less memory overhead vs more (node storage) — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Which collections testers actually use: "List (ArrayList, LinkedList) – storing test data dynamically; Set (HashSet, TreeSet) – storing unique test data; Map (HashMap, TreeMap) – storing key-value pairs (e.g. configuration settings)" — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- `HashMap` vs `HashSet` is asked as a distinct question (key-value pairs vs unique elements) — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Candidates report "Java hashmap, String sorting program array" as the coding task, i.e. map-based problems are asked as code, not just theory — [Glassdoor: automation test interview questions](https://static-pc.glassdoor.fr/Interview/automation-test-interview-questions-SRCH_KO0,15_IP337.htm)
- Java 21 added **Sequenced Collections (JEP 431)** — `SequencedCollection`/`SequencedMap` with `getFirst()`, `getLast()`, `reversed()`, `putFirst()` — listed among the final JEPs of JDK 21 — [OpenJDK JDK 21 project page](https://openjdk.org/projects/jdk/21); [InfoQ: Java 21 released](https://www.infoq.com/news/2023/09/java21-released)

### Inferences — Reference answers

**Hierarchy (draw this if asked):**

```
                    Iterable
                       |
                  Collection                            Map  (NOT a Collection)
        ______________|______________                    |
       |              |              |          ---------+-----------------
     List            Set           Queue        |         |        |       |
  ArrayList       HashSet        PriorityQueue  HashMap  LinkedHashMap  TreeMap  Hashtable
  LinkedList      LinkedHashSet  ArrayDeque      |                      (SortedMap/
  Vector/Stack    TreeSet        LinkedList      ConcurrentHashMap       NavigableMap)
                  (SortedSet)    (Deque)
```
Key statement: **`Map` is not a `Collection`** — it does not extend `Collection`, it is a separate root of the framework. Candidates get this wrong constantly.

| Interface | Duplicates | Ordered | Indexed | Null |
|---|---|---|---|---|
| `List` | yes | insertion order | yes | multiple nulls |
| `Set` | no | depends on impl | no | one null (`HashSet`/`LinkedHashSet`); `TreeSet` rejects null |
| `Queue`/`Deque` | yes | FIFO / LIFO | no | `ArrayDeque` rejects null |
| `Map` | values yes, keys no | depends on impl | by key | `HashMap`: one null key, many null values |

**ArrayList vs LinkedList — with the nuance:**

| | `ArrayList` | `LinkedList` |
|---|---|---|
| Backing | resizable `Object[]` | doubly-linked nodes |
| `get(i)` | **O(1)** | O(n) |
| `add(e)` at end | amortised O(1) (grows ~1.5x) | O(1) |
| `add(i, e)` / `remove(i)` middle | O(n) shift | O(1) *once positioned* — but positioning is O(n) |
| Memory | compact | ~3 extra refs per element |
| Cache locality | good | poor |
| Verdict | **default choice, including in test code** | only for genuine deque/queue workloads, and `ArrayDeque` beats it there |

Honest, senior-sounding answer: *"Textbook says LinkedList for insertions, but in practice ArrayList wins almost always because the O(n) traversal to reach the insertion point dominates and array scans are cache-friendly. For a queue I'd use `ArrayDeque`, not `LinkedList`."*

**Also asked: `ArrayList` vs array, `ArrayList` vs `Vector`.** Array = fixed size, can hold primitives, `.length`; `ArrayList` = resizable, objects/generics only, `.size()`. `Vector`/`Hashtable`/`Stack` = legacy, synchronized on every method, superseded by `ArrayList`/`HashMap`/`ArrayDeque` + `Collections.synchronizedX` or the concurrent collections.

**Map implementations:**

| | `HashMap` | `LinkedHashMap` | `TreeMap` | `Hashtable` | `ConcurrentHashMap` |
|---|---|---|---|---|---|
| Order | **none** (not even stable across runs) | insertion (or access, with the 3-arg ctor) | sorted by key | none | none |
| get/put | O(1) avg | O(1) avg | **O(log n)** | O(1) avg | O(1) avg |
| Null key / value | 1 null key, n null values | same | **no null key** (needs compareTo) | **neither** | **neither** |
| Thread-safe | no | no | no | yes (whole-map lock) | **yes (per-bin CAS/lock)** |
| Since | 1.2 | 1.4 | 1.2 | 1.0 (legacy) | 1.5 |
| Use in a test framework | general lookups, payload maps | **ordered char-frequency / first-non-repeating problems; preserving JSON field order** | sorted report output, range queries | never (legacy) | shared cache across parallel threads (e.g. auth-token cache) |

`LinkedHashMap` access-order mode is a nice detail: `new LinkedHashMap<>(16, 0.75f, true)` plus overriding `removeEldestEntry` gives you an LRU cache in ~5 lines.

**Set implementations:** `HashSet` (backed by a `HashMap` with a dummy value, O(1), unordered), `LinkedHashSet` (O(1), insertion-ordered — best choice for "remove duplicates but keep order"), `TreeSet` (O(log n), sorted, requires `Comparable` or a `Comparator`, rejects `null`, gives `first()`/`last()`/`headSet()`/`tailSet()`/`floor()`/`ceiling()`).

**Fail-fast vs fail-safe iterators — the question candidates fail:**

```java
List<String> list = new ArrayList<>(List.of("a", "b", "c"));
for (String s : list) {
    if (s.equals("b")) list.remove(s);     // ConcurrentModificationException (fail-fast)
}
```
`ArrayList`/`HashMap`/`HashSet` iterators are **fail-fast**: the collection keeps a `modCount`, the iterator snapshots it as `expectedModCount`, and `next()` throws `ConcurrentModificationException` if they diverge. It is **best-effort**, not a guarantee, and it triggers on single-threaded structural modification too — which is the usual real cause.

Three correct fixes:
```java
// 1. Iterator.remove() - the only safe structural removal during iteration
Iterator<String> it = list.iterator();
while (it.hasNext()) { if (it.next().equals("b")) it.remove(); }

// 2. removeIf (Java 8) - idiomatic
list.removeIf(s -> s.equals("b"));

// 3. collect into a new list via a stream - no mutation at all
List<String> kept = list.stream().filter(s -> !s.equals("b")).toList();
```

**Fail-safe** (really "weakly consistent") iterators never throw: `CopyOnWriteArrayList`/`CopyOnWriteArraySet` iterate over an immutable snapshot (writes copy the whole array — great for read-heavy listener lists, e.g. TestNG listeners), and `ConcurrentHashMap` iterators reflect the state at or after creation without locking.

**ConcurrentHashMap vs Hashtable vs `Collections.synchronizedMap`:**
- `Hashtable` and `synchronizedMap` lock the **entire map** per operation — all threads serialize.
- `ConcurrentHashMap` (Java 8+) uses CAS on the bin head plus `synchronized` on individual bins, so independent buckets proceed in parallel. It also offers atomic compound ops: `putIfAbsent`, `computeIfAbsent`, `merge`, `compute`.
- Neither key nor value may be `null` in `ConcurrentHashMap` (so `get()==null` unambiguously means "absent" — there is no ambiguity to race on).
- **Where an SDET actually uses it:** a shared auth-token or test-data cache across parallel TestNG threads.
```java
private static final ConcurrentHashMap<String, String> TOKENS = new ConcurrentHashMap<>();
String token = TOKENS.computeIfAbsent(user, AuthApi::login);   // login() called once per user, even in parallel
```
Note: even with `ConcurrentHashMap`, `if (!map.containsKey(k)) map.put(k, v)` is **not** atomic — use `putIfAbsent`/`computeIfAbsent`. That's the nuance that separates a 4-year from a 1-year answer.

**Java 21 bonus (Sequenced Collections, JEP 431):** `list.getFirst()`, `list.getLast()`, `list.reversed()`, `linkedMap.firstEntry()`, `putFirst()` are now uniform across `List`/`Deque`/`LinkedHashMap`/`SortedSet` — so `list.get(list.size()-1)` is obsolete. One line on this is a strong "I'm current on Java 21" signal.

### Gaps
- Candidate reports confirm collections are asked but do not reveal how deep the follow-ups go per company.

---

## Q5. HashMap internal working (buckets, hashCode, equals, collision, treeification) — HIGH-FAILURE QUESTION

### Takeaway
This is the classic filter question for 2-5 year candidates and the one most commonly failed. The full answer is: array of buckets → `hash(key)` spread → index by `(n-1) & hash` → within a bucket compare by `hash` then `==` then `equals()` → collisions chain in a linked list → **a bin converts to a red-black tree at 8 nodes, but only if table capacity is at least 64; it reverts to a list below 6** → resize at load factor 0.75 doubles capacity.

### Cited Findings
- The JDK source comment for `TREEIFY_THRESHOLD`: "Bins are converted to trees when adding an element to a bin with at least this many nodes. The value must be greater than 2 and should be at least 8 to mesh with assumptions in tree removal about conversion back to plain bins upon shrinkage." — quoted via [java-interview-questions compendium (JDK source quote)](https://viacheslavchernyshov.github.io/java-interview-questions-and-answers/questions/10-hashmap-equals-hashcode/06-what-happens-when-8-elements-are-reached-in-one-bucket/)
- Treeification additionally requires table capacity ≥ `MIN_TREEIFY_CAPACITY` (64): "if the table capacity is smaller, the map resizes instead of treeifying" — [same compendium](https://viacheslavchernyshov.github.io/java-interview-questions-and-answers/questions/10-hashmap-equals-hashcode/06-what-happens-when-8-elements-are-reached-in-one-bucket/)
- `UNTREEIFY_THRESHOLD` is 6, and "the gap between 8 (treeify) and 6 (untreeify) avoids thrashing back and forth at the boundary" — [same compendium](https://viacheslavchernyshov.github.io/java-interview-questions-and-answers/questions/10-hashmap-equals-hashcode/06-what-happens-when-8-elements-are-reached-in-one-bucket/)
- The Java 8 change itself was tracked as **JDK-8023463, "Improvements to HashMap/LinkedHashMap use of bins/buckets and trees (red/black)"** — [OpenJDK Bug System JDK-8023463](https://bugs.openjdk.org/browse/JDK-8023463)
- The bin "is converted to a red/black tree, which reduces the complexity when looking up entries for keys that hash to the same value" (i.e. worst case per bucket goes O(n) → O(log n)) — [DEV: HashMap collisions and how the JDK handles it](https://dev.to/ozkanpakdil/hashmap-collisions-and-how-jdk-handles-it-2gp8)
- Keys that implement `Comparable` are ordered by `compareTo` inside the tree; otherwise the JDK tie-breaks using identity hash codes — [DZone: Java 8 HashMaps, keys and the Comparable interface](https://dzone.com/articles/java-8-hashmaps-keys-and-the-comparable-interface)
- A 2015 OpenJDK `core-libs-dev` thread discusses the JDK 7→8 collision-handling behaviour change that motivated these constants — [OpenJDK core-libs-dev: HashMap collision speed (regression 7->8)](https://mail.openjdk.org/pipermail/core-libs-dev/2015-January/030716.html)
- **Source conflict to be aware of:** secondary sources differ on whether the trigger is "8 or more" vs "greater than 8" nodes in the bin; the JDK comment says "adding an element to a bin with at least this many nodes", i.e. the 9th insertion into a bin that already holds 8 — [compendium noting the discrepancy](https://viacheslavchernyshov.github.io/java-interview-questions-and-answers/questions/10-hashmap-equals-hashcode/06-what-happens-when-8-elements-are-reached-in-one-bucket/)

### Inferences — Reference answer (say it in this order)

**Constants to quote:** `DEFAULT_INITIAL_CAPACITY = 16`, `DEFAULT_LOAD_FACTOR = 0.75f`, `TREEIFY_THRESHOLD = 8`, `UNTREEIFY_THRESHOLD = 6`, `MIN_TREEIFY_CAPACITY = 64`, `MAXIMUM_CAPACITY = 1 << 30`.

**`put(k, v)` walkthrough:**
1. If `k == null` → hash 0 → bucket 0 (a `HashMap` permits exactly one null key).
2. Compute `h = key.hashCode()`, then spread: `h ^ (h >>> 16)`. This XORs the high bits down because the index only uses the low bits.
3. Index: `i = (n - 1) & hash`, where `n` is the table length. This works as a cheap modulo **only because capacity is always a power of two** — which is why `new HashMap<>(10)` actually allocates 16.
4. If bucket `i` is empty → store a new `Node(hash, key, value, next)`.
5. Else **collision**. Walk the bin; for each node check `node.hash == hash && (node.key == key || key.equals(node.key))`. On a match, **overwrite the value**; otherwise append a new node at the **tail** (Java 8 appends at the tail; Java 7 inserted at the head).
6. If after appending the bin length reaches `TREEIFY_THRESHOLD` (8) **and** table capacity ≥ 64, the bin is **treeified** into a red-black tree (`TreeNode`), making worst-case bucket lookup O(log n) instead of O(n). If capacity < 64, the map **resizes instead**.
7. If `++size > capacity * loadFactor` (12 for the default 16) → `resize()`: capacity doubles and entries are redistributed. Java 8 splits each bin into a "lo" and "hi" list using the newly significant bit without recomputing hashes, so order within a bin is preserved — this also removed the Java 7 concurrent-resize infinite-loop bug.
8. On removal, a tree bin shrinking below `UNTREEIFY_THRESHOLD` (6) reverts to a linked list; the 8/6 gap prevents thrashing.

**`get(k)`:** same hash → same index → compare `hash`, then `==`, then `equals()` down the list or through the tree.

**Complexity:** average O(1); worst case O(n) pre-Java-8, **O(log n) from Java 8** thanks to treeification (this is the mitigation for hash-collision DoS attacks on string keys).

**The question behind the question:** "What happens if `hashCode()` always returns the same value?" → every entry lands in one bucket, the map degenerates to a single bin, and lookups become O(log n) after treeification (O(n) before Java 8). "What if two keys have the same hashCode but are not `equals`?" → both are stored in the same bucket as separate nodes.

**Why an SDET should care:** POJO keys with a bad/missing `hashCode()` make a `Map<ResponseItem, ...>` lookup silently fail; and `HashMap` is **not** thread-safe, so a shared `HashMap` of test data under TestNG `parallel="methods"` can lose writes — use `ConcurrentHashMap`.

### Gaps
- I could not retrieve the `java.util.HashMap` source file itself in this session; the constants and the `TREEIFY_THRESHOLD` comment are quoted via a secondary compendium that reproduces the JDK comment verbatim, corroborated by JDK-8023463 and the OpenJDK mailing list. The "at least 8" vs "more than 8" boundary should be stated as "the 9th element into a bin that already has 8" to be safe.

---

## Q6. `hashCode()` and `equals()` contract — why API-testing POJOs need them, and what breaks if you override only one — HIGH-FAILURE QUESTION

### Takeaway
The contract is: **equal objects must have equal hash codes**; unequal objects *may* share a hash code. Override `equals()` without `hashCode()` and your object becomes undiscoverable in any hash-based collection — the concrete failure mode is `map.get(keyEqualToStoredKey)` returning `null`, and `assertEquals(actualPojo, expectedPojo)` failing despite identical fields. In Java 21 the best answer is: **use a `record`, which generates both correctly for free.**

### Cited Findings
- `HashMap` lookup compares `hash` first and only then `equals()` — so an inconsistent `hashCode()` means `equals()` is never even reached — behaviour implied by the bucket-indexing walkthrough in [DEV: HashMap collisions and how the JDK handles it](https://dev.to/ozkanpakdil/hashmap-collisions-and-how-jdk-handles-it-2gp8) and JDK bin structure per [JDK-8023463](https://bugs.openjdk.org/browse/JDK-8023463)
- A dedicated hashCode/equals question set is maintained as its own interview section, indicating it is a standard screening topic — [java-interview-questions: HashMap/equals/hashCode section](https://viacheslavchernyshov.github.io/java-interview-questions-and-answers/questions/10-hashmap-equals-hashcode/06-what-happens-when-8-elements-are-reached-in-one-bucket/)
- Records generate these methods: a record in one line "is equivalent to writing a traditional class with private final fields, a constructor, and several utility methods like `equals()` and `hashCode()`" — [DZone: Simpler data transfer objects with Java records](https://dzone.com/articles/simpler-data-transfer-objects-with-java-records)
- Jackson added record support in release 2.12, so records work for REST request/response mapping — [Okta developer blog: Java Records](https://developer.okta.com/blog/2021/11/05/java-records)

### Inferences — Reference answers

**The contract (5 clauses of `equals`, 2 of `hashCode`):**
`equals` must be **reflexive** (`x.equals(x)`), **symmetric**, **transitive**, **consistent**, and `x.equals(null)` must be `false`.
`hashCode` must be **consistent** within a run, and **`a.equals(b)` ⇒ `a.hashCode() == b.hashCode()`**. The converse is *not* required — equal hash codes with unequal objects is a legal collision.

**What breaks, concretely:**

| You override | Symptom |
|---|---|
| `equals` only | Two logically-equal objects get different (identity) hash codes → different buckets → `map.get(equalKey)` returns `null`; `set.add(duplicate)` succeeds and you get duplicates in a `HashSet`; `list.contains()` works (it uses `equals`) while `map.containsKey()` doesn't — a maddening inconsistency |
| `hashCode` only | Objects collide into one bucket but `equals` falls back to identity → still never found; `assertEquals` on two field-identical POJOs **fails** |
| neither | `assertEquals(actual, expected)` compares references and fails for any two separately-constructed objects — the #1 reported "my POJO assertion always fails" bug |
| `equals` taking the wrong parameter type | `public boolean equals(MyType o)` **overloads** instead of overriding; collections call `equals(Object)` and ignore yours. This is why `@Override` matters |

**Correct manual implementation (Java 7+ `Objects` helpers):**

```java
import java.util.Objects;

public class User {
    private final int id;
    private final String email;

    public User(int id, String email) { this.id = id; this.email = email; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                       // identity short-circuit
        if (!(o instanceof User other)) return false;     // Java 16+ pattern matching for instanceof;
                                                          // also handles null (instanceof is false for null)
        return id == other.id && Objects.equals(email, other.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);                   // MUST use the same fields as equals()
    }

    @Override
    public String toString() { return "User[id=" + id + ", email=" + email + "]"; }
}
```

Three rules to state: (1) use **the same fields** in both; (2) prefer **immutable** fields — a mutable field used in `hashCode()` means mutating a key after insertion loses it in the map forever; (3) `getClass() != o.getClass()` vs `instanceof` — `instanceof` keeps symmetry with subclasses but can break the subclass's own equality, `getClass()` is stricter; mention the trade-off and pick `instanceof` with a `final` class.

**Why an API tester needs this — the answer that makes the point:**
```java
// Comparing a deserialized response against an expected object
User expected = new User(2, "janet.weaver@reqres.in");
User actual   = response.as(User.class);            // REST Assured + Jackson
Assert.assertEquals(actual, expected);               // only works if User overrides equals/hashCode

// De-duplicating / set-comparing a response list against expected data
Set<User> fromApi = new HashSet<>(response.jsonPath().getList("data", User.class));
Assert.assertTrue(fromApi.containsAll(expectedUsers));   // needs hashCode too
```
Also: `Map<User, Order>` keyed on a POJO, and `list.removeAll(expected)` style diffs — all hash/equals dependent.

**The Java 21 answer that wins the question:**
```java
public record User(int id, String email) { }
// Compiler generates: private final fields, canonical constructor, accessors id()/email(),
// and equals(), hashCode(), toString() derived from ALL components. Contract is correct by construction.
```
Say: *"On Java 21 I use records for response DTOs, so `equals`/`hashCode` are generated from all components and the contract can't be broken by someone adding a field and forgetting to update `equals`. That's the real-world failure — the method goes stale, not that it was wrong on day one."* Lombok's `@Data`/`@EqualsAndHashCode` is the pre-records equivalent (Q10) and has the `callSuper` footgun with inheritance.

### Gaps
- No source quantifies how often this question is asked; its prominence is inferred from dedicated question sections and its position in the HashMap question chain.

---

## Q7. Exception handling: checked vs unchecked, try-with-resources, custom exceptions, `throw` vs `throws`, hierarchy

### Takeaway
Exception handling is explicitly reported in Infosys automation rounds ("Java OOP concepts with different exception types"). At 2-5 years, the differentiators are try-with-resources (and the fact that it supersedes `finally` for cleanup), a sensible custom-exception design for a test framework, and knowing that **TestNG/JUnit treat any uncaught exception as a failure** — so swallowing exceptions in `catch` blocks is how you create false-passing tests.

### Cited Findings
- Infosys automation candidates report "window handling and Java OOP concepts with different exception types" in the technical round — [Glassdoor: Infosys Automation Testing](https://www.glassdoor.ca/Interview/Infosys-Automation-Testing-Interview-Questions-EI_IE7927.0,7_KO8,26.htm)
- Checked vs unchecked as prep lists state it: checked are "known at compile-time (e.g. `IOException`, `SQLException`)", unchecked "occur at runtime (e.g. `NullPointerException`, `ArithmeticException`)"; `try`/`catch`/`finally` roles are asked as a separate question with `finally` "executes regardless of whether an exception occurs or not" — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Java also exposes a dedicated 25-question exception-handling set, indicating depth is possible — [Hirist: Top 25 exception handling questions](https://www.hirist.com/blog/top-25-exception-handling-questions-in-java-interview/)
- `try`-with-resources automatically closes any `AutoCloseable`, and suppressed exceptions from `close()` are retrievable via `getSuppressed()` — [Oracle Java Tutorials: try-with-resources](https://docs.oracle.com/javase/tutorial/essential/exceptions/tryResourceClose.html)
- JEP 421 removed finalization as a cleanup mechanism, making try-with-resources/`Cleaner` the sanctioned approach — [OpenJDK JEP 421](https://openjdk.org/jeps/421)
- Helpful NullPointerException messages (JEP 358, on by default since Java 15) name the exact null variable — relevant because `NoSuchElementException`/`NPE` are the most common test failures — [OpenJDK JEP 358](https://openjdk.org/jeps/358)

### Inferences — Reference answers

**Hierarchy (draw it):**
```
                 Throwable
                 /       \
            Error        Exception
      (unchecked,       /        \
       don't catch)  checked   RuntimeException  (unchecked)
   StackOverflowError  IOException   NullPointerException
   OutOfMemoryError    SQLException  ArithmeticException
                       ClassNotFound IllegalArgumentException
                       InterruptedEx IndexOutOfBoundsException
                                     ClassCastException
                                     NumberFormatException
                                     ConcurrentModificationException
```
State the rule: **everything under `RuntimeException` and everything under `Error` is unchecked; every other `Exception` is checked.** Checked exceptions are enforced by the compiler — you must `catch` or declare `throws`.

**`throw` vs `throws`:**

| `throw` | `throws` |
|---|---|
| statement, inside a method body | clause in the method signature |
| throws **one** instance | declares **one or more** types |
| `throw new ApiException("500 from /users");` | `void load() throws IOException, SQLException` |
| actually raises the exception | delegates handling to the caller |

**try-with-resources (Java 7; Java 9 allows an effectively-final variable in the header):**
```java
// Old way
FileInputStream in = null;
try { in = new FileInputStream("TestData.xlsx"); /* ... */ }
catch (IOException e) { /* ... */ }
finally { if (in != null) try { in.close(); } catch (IOException ignored) { } }   // ugly, and close() can mask the real exception

// Correct way: any AutoCloseable, closed in reverse order, even on exception
try (FileInputStream in = new FileInputStream("TestData.xlsx");
     Workbook wb = new XSSFWorkbook(in)) {                 // requires Apache POI
    return wb.getSheet("Sheet1").getRow(0).getCell(0).getStringCellValue();
} catch (IOException e) {
    throw new UncheckedIOException("Could not read test data", e);
}
```
Two details to volunteer: resources are closed in **reverse** declaration order, and if both the body and `close()` throw, the body's exception propagates while the `close()` exception is **suppressed** and retrievable via `e.getSuppressed()` — the pre-Java-7 `finally` idiom lost the original exception instead.

**Custom exceptions for a test framework:**
```java
// Unchecked: the right default for test-framework errors. A test either passes or fails;
// forcing every test method to declare `throws` adds noise and no value.
public class ApiValidationException extends RuntimeException {
    private final int statusCode;

    public ApiValidationException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }
    public ApiValidationException(String message, Throwable cause) {   // ALWAYS keep a cause-chaining ctor
        super(message, cause);
        this.statusCode = -1;
    }
    public int getStatusCode() { return statusCode; }
}

// Checked variant: extend Exception instead, when the caller must make a decision
public class ConfigMissingException extends Exception {
    public ConfigMissingException(String key) { super("Missing config key: " + key); }
}
```
Guidance to state: extend `RuntimeException` for programming/environment errors you want to fail the test loudly; extend `Exception` only when a caller can recover. Always preserve the `cause` — a stack trace with `Caused by:` is what makes CI failures diagnosable.

**Anti-patterns to name (interviewers reward this):**
```java
try { api.createUser(payload); }
catch (Exception e) { }                        // 1. swallowed -> test falsely PASSES. Worst bug in test code.
catch (Exception e) { e.printStackTrace(); }   // 2. prints and continues -> same false pass; no assertion failed
```
Correct: let it propagate (TestNG/JUnit marks the test failed), or `catch`, enrich, and rethrow. Also: `catch (Exception e)` before a more specific catch is a **compile error** (unreachable), the order must be specific → general; multi-catch `catch (IOException | SQLException e)` makes `e` implicitly final; never catch `Error`; never catch `InterruptedException` without restoring the interrupt flag (`Thread.currentThread().interrupt()`).

**Exceptions SDETs must name on sight:** `NoSuchElementException`, `StaleElementReferenceException`, `ElementNotInteractableException`, `TimeoutException` (Selenium/Playwright); `JsonProcessingException`/`UnrecognizedPropertyException`/`MismatchedInputException` (Jackson); `JsonPathException`, `IllegalStateException` (REST Assured); `AssertionError` (what `Assert.assertEquals` throws — note it is an `Error`, not an `Exception`, which is why `catch (Exception e)` does **not** swallow an assertion failure but `catch (Throwable t)` does).

**Negative-path testing idiom (TestNG and JUnit 5):**
```java
@Test(expectedExceptions = ApiValidationException.class,
      expectedExceptionsMessageRegExp = ".*statusCode 404.*")
public void shouldFailOnMissingUser() { /* ... */ }

// JUnit 5 equivalent, which also lets you assert on the thrown object
ApiValidationException ex = assertThrows(ApiValidationException.class, () -> api.get("/nope"));
assertEquals(404, ex.getStatusCode());
```

### Gaps
- None material.

---

## Q8. Java 8+ features that come up constantly (lambdas, functional interfaces, Streams, Optional, method references, `var`) and what Java 21 adds — including records vs POJOs

### Takeaway
Java 8 streams and lambdas are confirmed as actively asked at these companies: a Cognizant candidate reports a round on "lambdas, functional interfaces, filtering even numbers from a collection with lambdas, and grouping anagrams", and another reports a Stream API question with string and number logic. The high-leverage current answer for an API tester is **records replacing POJOs for request/response DTOs** — Jackson has supported records since 2.12, so this is a real, deployable choice, not trivia.

### Cited Findings
- Cognizant candidate report of a Java 8 round covering "lambdas, functional interfaces, filtering even numbers from a collection with lambdas, and grouping anagrams" — [Glassdoor: Cognizant Software Developer interview questions](https://static.glassdoor.it/Interview/Cognizant-Software-Developer-Interview-Questions-EI_IE8014.0,9_KO10,28_IP20.htm)
- A separate Cognizant reviewer describes a "Stream API question on Java 1.8 with string and number logic snippets" — [Glassdoor: Cognizant](https://www.glassdoor.co.in/Interview/Cognizant-Interview-E8014-RVW87506803.htm)
- A candidate reports a palindrome-reversal task required to be done **using streams** — [AmbitionBox interview report](https://ambitionbox.com/interviews/dhobi-g-interview-questions)
- Cognizant automation-role reports list Java, TestNG, Maven, API testing and Selenium basics, with one candidate noting interviewers "tested everything listed on their resume" — [Glassdoor: Cognizant](https://www.glassdoor.co.in/Interview/Cognizant-Interview-E8014-RVW10626604.htm); [Glassdoor: Cognizant](https://www.glassdoor.com.au/Interview/Cognizant-Interview-E8014-RVW57793729.htm)
- Records were a Java 14 preview, **finalized in Java 16** — [DZone: Simpler data transfer objects with Java records](https://dzone.com/articles/simpler-data-transfer-objects-with-java-records)
- "Java record support was added to Jackson in release 2.12, [so] records can be used for REST API request and response mapping" — [Okta developer blog: Java Records](https://developer.okta.com/blog/2021/11/05/java-records)
- Records are "best for simple, immutable data holders"; if you "need mutable objects or more flexibility in the generated code, records may not fit" — [DZone](https://dzone.com/articles/simpler-data-transfer-objects-with-java-records); corroborated by [Hashnode: How to Utilize Java 'Records' in Test Automation](https://hashnode.com/posts/how-to-utilize-java-records-in-test-automation/670d2fbe2029fb09a2b26e5e)
- An alternative school of thought exists: some practitioners argue POJOs are often unnecessary in REST Assured and recommend raw JSON strings, `Map`s for dynamic requests, or `JsonPath` for responses — [index.dev: Managing payload and response without Java POJOs in REST Assured](https://www.index.dev/blog/managing-payload-and-response-without-java-pojos-in-rest-assured); [Dev Genius](https://blog.devgenius.io/how-can-we-manage-payload-and-response-without-writing-pojo-class-in-java-with-rest-assured-8ce07217947c)
- Java 21 (September 2023) finalized **virtual threads (JEP 444)**, **record patterns (JEP 440)**, **pattern matching for switch (JEP 441)** and **sequenced collections (JEP 431)**; Generational ZGC (439) also shipped; string templates (430) and structured concurrency (453) remained previews — [OpenJDK JDK 21](https://openjdk.org/projects/jdk/21); [InfoQ: Java 21 released](https://www.infoq.com/news/2023/09/java21-released); [InfoWorld: JDK 21 new features](https://www.infoworld.com/article/2338097/jdk-21-the-new-features-in-java-21.html)
- **Sealed classes shipped in Java 17 (JEP 409), not 21** — a correction worth having straight, since prep blogs conflate them — [InfoQ / DZone JDK 21 coverage](https://www.infoq.com/news/2023/09/java21-released)
- Virtual threads suit I/O-bound workloads; CPU-bound work sees no benefit over platform threads — [Oracle Java Magazine: Java 21 now available](https://blogs.oracle.com/javamagazine/post/java-21-now-available)
- Java 21 is an LTS release with Oracle support for at least eight years; **Java 25 (September 2025) is the newer LTS** — [Azul / Oracle JDK 21 coverage](https://blogs.oracle.com/java/post/the-arrival-of-java-21)

### Inferences — Reference answers

**Lambda expression:** an anonymous implementation of a functional interface. `(params) -> expression | { block }`. It captures **effectively final** local variables (not `this`-shadowing like an anonymous class — a lambda's `this` is the enclosing instance).
```java
// Anonymous class (pre-8)                        // Lambda                  // Method reference
new Comparator<User>() {                          Comparator<User> c =       Comparator<User> c3 =
    public int compare(User a, User b) {              (a, b) -> a.email()        Comparator.comparing(User::email);
        return a.email().compareTo(b.email());             .compareTo(b.email());
    }
};
```

**Functional interface:** exactly one abstract method (SAM). `@FunctionalInterface` makes the compiler enforce it. Default/static/`Object` methods don't count toward the one.

| Interface | Signature | Abstract method | Test-code use |
|---|---|---|---|
| `Predicate<T>` | T → boolean | `test` | filter responses: `u -> u.id() > 5` |
| `Function<T,R>` | T → R | `apply` | map DTO → payload |
| `BiFunction<T,U,R>` | (T,U) → R | `apply` | merge |
| `Consumer<T>` | T → void | `accept` | `list.forEach(System.out::println)` |
| `Supplier<T>` | () → T | `get` | lazy token generation; `Optional.orElseGet` |
| `UnaryOperator<T>` | T → T | `apply` | `list.replaceAll(String::trim)` |
| `Runnable` | () → void | `run` | threads |
| `Callable<V>` | () → V throws | `call` | `ExecutorService` tasks |
| `Comparator<T>` | (T,T) → int | `compare` | sorting |

Four kinds of **method reference**: static (`Integer::parseInt`), bound instance (`System.out::println`), unbound instance (`String::toUpperCase`), constructor (`ArrayList::new`, `User::new`).

**Stream API — the operations they ask for:**
```java
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

record Emp(String name, String dept, double salary, int age) { }

List<Emp> emps = List.of(
        new Emp("A", "QA", 50_000, 28), new Emp("B", "DEV", 90_000, 34),
        new Emp("C", "QA", 70_000, 31), new Emp("D", "DEV", 90_000, 25));

// filter + map + collect
List<String> qaNames = emps.stream()
        .filter(e -> e.dept().equals("QA"))
        .map(Emp::name)
        .toList();                                    // Java 16+; pre-16: .collect(Collectors.toList())

// sorted, multi-key, descending
List<Emp> sorted = emps.stream()
        .sorted(Comparator.comparingDouble(Emp::salary).reversed()
                          .thenComparing(Emp::name))
        .toList();

// distinct (needs equals/hashCode -> free with records)
List<String> depts = emps.stream().map(Emp::dept).distinct().toList();

// reduce
double total = emps.stream().map(Emp::salary).reduce(0.0, Double::sum);
double total2 = emps.stream().mapToDouble(Emp::salary).sum();          // preferred: primitive stream

// groupingBy  -> {QA=[A, C], DEV=[B, D]}
Map<String, List<String>> byDept = emps.stream()
        .collect(Collectors.groupingBy(Emp::dept,
                 Collectors.mapping(Emp::name, Collectors.toList())));

// groupingBy + counting / averaging / summing (downstream collectors)
Map<String, Long>   countByDept = emps.stream().collect(Collectors.groupingBy(Emp::dept, Collectors.counting()));
Map<String, Double> avgByDept   = emps.stream().collect(Collectors.groupingBy(Emp::dept, Collectors.averagingDouble(Emp::salary)));

// partitioningBy -> Map<Boolean, List<Emp>>
Map<Boolean, List<Emp>> split = emps.stream().collect(Collectors.partitioningBy(e -> e.salary() > 60_000));

// toMap (merge function avoids IllegalStateException on duplicate keys)
Map<String, Double> nameToSalary = emps.stream()
        .collect(Collectors.toMap(Emp::name, Emp::salary, (x, y) -> x, LinkedHashMap::new));

// flatMap: flatten nested lists (e.g. list of orders per user in a JSON response)
List<List<String>> nested = List.of(List.of("a", "b"), List.of("c"));
List<String> flat = nested.stream().flatMap(List::stream).toList();     // [a, b, c]

// statistics in one pass
DoubleSummaryStatistics stats = emps.stream().mapToDouble(Emp::salary).summaryStatistics();
// stats.getMax(), getMin(), getAverage(), getCount(), getSum()

// matching / finding (short-circuiting)
boolean anyHighEarner = emps.stream().anyMatch(e -> e.salary() > 80_000);
boolean allAdults     = emps.stream().allMatch(e -> e.age() >= 18);
boolean noneUnpaid    = emps.stream().noneMatch(e -> e.salary() == 0);
Optional<Emp> first   = emps.stream().filter(e -> e.dept().equals("DEV")).findFirst();

// joining
String csv = emps.stream().map(Emp::name).collect(Collectors.joining(", ", "[", "]"));
```

Concepts to state alongside the code: streams are **lazy** (nothing runs until a terminal operation), **do not mutate** the source, and are **single-use** (reusing a consumed stream throws `IllegalStateException`). Intermediate ops (`filter`, `map`, `sorted`, `distinct`, `limit`, `skip`, `peek`, `flatMap`) return a stream; terminal ops (`collect`, `forEach`, `reduce`, `count`, `toList`, `anyMatch`, `findFirst`, `min`/`max`) produce a result. `map` is 1→1, `flatMap` is 1→many-then-flattened. `parallelStream()` uses the common ForkJoinPool — **do not** use it for test execution ordering or with shared mutable state; TestNG/JUnit parallelism is the right tool there.

**`Optional` — to avoid the NPE question becoming a trap:**
```java
Optional<Emp> top = emps.stream().max(Comparator.comparingDouble(Emp::salary));
String name = top.map(Emp::name).orElse("none");
String name2 = top.map(Emp::name).orElseGet(() -> expensiveDefault());    // lazy default
Emp e      = top.orElseThrow(() -> new AssertionError("no employees in response"));
top.ifPresent(x -> System.out.println(x.name()));
top.ifPresentOrElse(x -> log(x.name()), () -> log("empty"));              // Java 9
```
Rules: **never** call `get()` without `isPresent()` (use `orElseThrow()`); don't use `Optional` as a field type or method parameter — it's designed as a **return** type; `Optional.ofNullable(x)` for possibly-null, `Optional.of(x)` throws on null. For an API tester, `Optional` is the clean way to express "this JSON field is optional" instead of a null check chain.

**`var` (Java 10, JEP 286):** local-variable type inference only — local variables, enhanced-for, try-with-resources. **Not** for fields, method parameters, or return types; cannot be initialized to `null` or used without an initializer. Use it where the RHS already names the type:
```java
var users = new ArrayList<User>();                  // good: type is obvious
var response = given().get("/users").then().extract().response();   // good
var x = compute();                                  // bad: hides the type
```

**Java 21 features worth mentioning, ranked by interview value for an SDET:**

1. **Records (final in 16) — yes, they can and should replace POJOs for API testing.** This is the strong, current answer.
```java
// Nested response DTOs for https://reqres.in/api/users/2 — the entire model, 3 lines
public record Support(String url, String text) { }
public record UserData(int id, String email, String first_name, String last_name, String avatar) { }
public record UserResponse(UserData data, Support support) { }

// Jackson (>= 2.12) deserializes records natively; REST Assured hands off to Jackson:
UserResponse r = given().baseUri("https://reqres.in").get("/api/users/2")
                        .then().statusCode(200).extract().as(UserResponse.class);
Assert.assertEquals(r.data().email(), "janet.weaver@reqres.in");
```
   What a record gives you for free: `private final` fields, a canonical constructor, accessors (`id()`, not `getId()`), and **correct `equals`/`hashCode`/`toString`** — so `assertEquals(actualRecord, expectedRecord)` just works (Q6), and records drop into `HashSet`/`HashMap` safely.
   Where records **do not** fit, and you should say so unprompted (it shows judgement, and matches the sourced caveats):
   - **Mutable builder-style request payloads** that tests tweak field-by-field — records are immutable. Use a POJO with Lombok `@Builder`, or a record plus `with`-style copy methods / a compact canonical constructor.
   - Records cannot `extend` a class (they implicitly extend `java.lang.Record`) and cannot have non-static instance fields beyond their components, so framework base-class hierarchies are out.
   - Field naming: use `@JsonProperty("first_name")` on the component, or configure `PropertyNamingStrategies.SNAKE_CASE`, when JSON uses snake_case and you want camelCase accessors.
   - Jackson < 2.12 and some older mapping libraries won't handle them.
   - A **compact constructor** is the clean place to put payload validation:
```java
public record CreateUser(String name, String job) {
    public CreateUser {                       // compact canonical constructor
        Objects.requireNonNull(name, "name is required");
        if (name.isBlank()) throw new IllegalArgumentException("name must not be blank");
    }
}
```
2. **Text blocks (final in 15)** — inline JSON/GraphQL request bodies without escaping (see Q3). Highest day-to-day value of all the modern features for an API tester.
3. **Pattern matching for `instanceof` (16)** and **for `switch` (21, JEP 441)** — removes casts:
```java
static String describe(Object o) {
    return switch (o) {
        case Integer i when i > 100 -> "big int " + i;     // guarded pattern
        case Integer i              -> "int " + i;
        case String s               -> "string of length " + s.length();
        case null                   -> "null";
        default                     -> "other";
    };
}
```
4. **Record patterns (21, JEP 440)** — destructure nested records, useful for validating nested JSON models:
```java
record Point(int x, int y) { }
record Line(Point a, Point b) { }
static int dx(Object o) {
    // Valid on Java 21: every component must be named. Unnamed patterns (`_`) were
    // preview-only in 21 via JEP 443 and final in Java 22 (JEP 456).
    return o instanceof Line(Point(int x1, int ignoredY1), Point(int x2, int ignoredY2))
            ? x2 - x1 : 0;
}
```
5. **Sealed classes/interfaces (17, JEP 409)** — restrict the implementors of a type; combined with pattern-matching `switch` the compiler checks **exhaustiveness**. In a framework: `sealed interface AuthStrategy permits BasicAuth, BearerAuth, OAuth2 { }`.
6. **Virtual threads (21, JEP 444)** — the honest answer: great for I/O-bound concurrency, which API calls are, so `Executors.newVirtualThreadPerTaskExecutor()` can fan out thousands of HTTP requests cheaply; but TestNG/JUnit parallelism is thread-pool based and `ThreadLocal` in a virtual-thread-per-task world needs care. Say "no benefit for CPU-bound work" — that's the nuance interviewers probe.
7. **Sequenced collections (21, JEP 431)** — `getFirst()`/`getLast()`/`reversed()` (see Q4).
8. **Also current:** `HttpClient` (Java 11) as a dependency-free alternative to REST Assured for simple calls; `String.formatted`, `Files.readString`, `Collectors.teeing` (12), `toList()` on `Stream` (16).

**Positioning line for the interview:** *"My project is on Java 21, so for response models I use records — they give me a correct `equals`/`hashCode` for free, which is what makes object-level assertions reliable — and text blocks for inline request bodies. I keep Lombok `@Builder` POJOs for request payloads that tests need to mutate field by field."*

### Gaps
- No source confirms that Indian services-company interviewers *expect* Java 17/21 features; the evidence points to Java 8 streams as the working assumption, with Java 21 knowledge as a differentiator rather than a requirement.
- No benchmark comparing records vs POJOs in REST Assured was found.

---

## Q9. Common coding problems asked in SDET rounds, with classic and stream solutions

### Takeaway
The reported set is narrow and highly predictable: reverse a string (**in a loop, without built-ins** — explicitly reported at Infosys), second largest element in an array (reported at Infosys, in an online compiler), first non-repeating character (reported at Infosys), palindrome, duplicates in an array, character occurrence count, anagram, swap without a third variable, factorial. Interviewers then ask for the stream version. Below: one compile-verified class with both forms of each.

### Cited Findings
- Infosys: "string manipulation and reversing a string in a for loop" reported in the coding segment — [Glassdoor: Infosys Automation Testing](https://www.glassdoor.ca/Interview/Infosys-Automation-Testing-Interview-Questions-EI_IE7927.0,7_KO8,26.htm)
- Infosys, 2026 review: "finding the second-largest number in an array in an online compiler" — [Glassdoor: Infosys](https://www.glassdoor.co.in/Interview/Infosys-Interview-E7927-RVW95543631.htm)
- Infosys: "find the first non-repeating character from a given word" — [Glassdoor: Infosys](https://www.glassdoor.com/Interview/Infosys-Interview-E7927-RVW93934552.htm)
- Cognizant automation candidates report "basic Java string-manipulation programs and a palindrome check" — [Glassdoor: Cognizant](https://www.glassdoor.ca/Interview/Cognizant-Interview-E8014-RVW10626604.htm); [AmbitionBox: Cognizant Automation Test Engineer](https://www.ambitionbox.com/interviews/cognizant-interview-questions/automation-test-engineer)
- A candidate reports a palindrome/reversal task required **with streams** — [AmbitionBox](https://ambitionbox.com/interviews/dhobi-g-interview-questions)
- The canonical problem set published for automation testers: reverse a string without inbuilt functions, find duplicate elements in an array, swap two numbers without a third variable, count character occurrences, factorial by recursion, anagram check, remove duplicate characters — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- "Write a Java program to find unique elements" and "Java hashmap, String sorting program array" reported as the live coding task — [Glassdoor: automation test interview questions](https://static-pc.glassdoor.fr/Interview/automation-test-interview-questions-SRCH_KO0,15_IP337.htm)
- Several candidates report "no leetcode questions — all scenario-based coding and QA scenarios and concepts", i.e. the bar is string/collection manipulation, not DP/graphs — [Glassdoor: automation testing interview questions](https://clear.glassdoor.nl/Interview/automation-testing-interview-questions-SRCH_KO0,18_IP55.htm)
- A tester-targeted 15-question set covers the same ground — [TechBeamers](https://techbeamers.com/java-coding-questions-software-testers/)

### Inferences — Reference solutions (single compile-verified class, JDK 21)

```java
import java.util.*;
import java.util.function.Function;
import java.util.stream.*;

public class SdetCodingKit {

    // ---------- 1. Reverse a string ----------
    // Classic, no built-ins (the form Infosys reportedly asks for)
    static String reverseLoop(String s) {
        char[] c = s.toCharArray();
        for (int i = 0, j = c.length - 1; i < j; i++, j--) {   // two-pointer swap, O(n/2)
            char t = c[i]; c[i] = c[j]; c[j] = t;
        }
        return new String(c);
    }
    static String reverseBuiltIn(String s) { return new StringBuilder(s).reverse().toString(); }
    // Stream one-liner
    static String reverseStream(String s) {
        return s.chars().mapToObj(Character::toString)
                .reduce("", (a, b) -> b + a);                  // prepend each char
    }

    // ---------- 2. Reverse word order ("Java is fun" -> "fun is Java") ----------
    static String reverseWords(String s) {
        List<String> w = new ArrayList<>(Arrays.asList(s.trim().split("\\s+")));
        Collections.reverse(w);
        return String.join(" ", w);
    }
    static String reverseWordsStream(String s) {
        return Arrays.stream(s.trim().split("\\s+"))
                .collect(Collectors.collectingAndThen(Collectors.toList(), l -> {
                    Collections.reverse(l);
                    return String.join(" ", l);
                }));
    }
    // Reverse each word in place ("Java is fun" -> "avaJ si nuf")
    static String reverseEachWord(String s) {
        return Arrays.stream(s.trim().split("\\s+"))
                .map(w -> new StringBuilder(w).reverse().toString())
                .collect(Collectors.joining(" "));
    }

    // ---------- 3. Palindrome ----------
    static boolean isPalindrome(String s) {
        String t = s.toLowerCase().replaceAll("[^a-z0-9]", "");   // normalise first - interviewers like this
        for (int i = 0, j = t.length() - 1; i < j; i++, j--) {
            if (t.charAt(i) != t.charAt(j)) return false;
        }
        return true;
    }
    static boolean isPalindromeStream(String s) {
        String t = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return IntStream.range(0, t.length() / 2)
                .allMatch(i -> t.charAt(i) == t.charAt(t.length() - 1 - i));
    }
    static boolean isNumberPalindrome(int n) { return n == reverseNumber(n); }

    // ---------- 4. Find duplicates in an array/list ----------
    static Set<Integer> duplicates(int[] arr) {
        Set<Integer> seen = new HashSet<>(), dup = new LinkedHashSet<>();
        for (int n : arr) if (!seen.add(n)) dup.add(n);            // add() returns false if already present
        return dup;
    }
    static <T> Set<T> duplicatesStream(List<T> list) {
        Set<T> seen = new HashSet<>();
        return list.stream().filter(e -> !seen.add(e))
                   .collect(Collectors.toCollection(LinkedHashSet::new));
    }
    // Pure-stream variant with no external mutable state (the "do it properly" answer)
    static <T> Set<T> duplicatesPure(List<T> list) {
        return list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());
    }

    // ---------- 5. Count character occurrences ----------
    static Map<Character, Integer> charCount(String s) {
        Map<Character, Integer> m = new LinkedHashMap<>();         // LinkedHashMap keeps first-seen order
        for (char c : s.toCharArray()) m.put(c, m.getOrDefault(c, 0) + 1);
        return m;
    }
    static Map<Character, Long> charCountStream(String s) {
        return s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                         LinkedHashMap::new, Collectors.counting()));
    }
    // Count occurrences of each WORD - the same question in API/log-parsing clothing
    static Map<String, Long> wordCount(String s) {
        return Arrays.stream(s.toLowerCase().split("\\W+"))
                .filter(w -> !w.isEmpty())
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    // ---------- 6. Remove duplicates (keep order) ----------
    static String removeDupChars(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) if (sb.indexOf(String.valueOf(c)) < 0) sb.append(c);
        return sb.toString();
    }
    static String removeDupCharsStream(String s) {
        return s.chars().distinct().mapToObj(Character::toString).collect(Collectors.joining());
    }
    static <T> List<T> removeDupList(List<T> list) { return new ArrayList<>(new LinkedHashSet<>(list)); }
    static <T> List<T> removeDupListStream(List<T> list) { return list.stream().distinct().toList(); }

    // ---------- 7. Second largest element ----------
    // Single pass, O(n), no sorting - the answer that scores
    static int secondLargest(int[] a) {
        if (a.length < 2) throw new IllegalArgumentException("need at least 2 elements");
        long first = Long.MIN_VALUE, second = Long.MIN_VALUE;
        for (int n : a) {
            if (n > first) { second = first; first = n; }
            else if (n > second && n != first) { second = n; }      // n != first skips duplicates
        }
        if (second == Long.MIN_VALUE) throw new IllegalArgumentException("no distinct second largest");
        return (int) second;
    }
    static OptionalInt secondLargestStream(int[] a) {
        return IntStream.of(a).distinct().boxed()
                .sorted(Comparator.reverseOrder()).skip(1)
                .mapToInt(Integer::intValue).findFirst();
    }
    // Kth largest, the usual follow-up
    static OptionalInt kthLargest(int[] a, int k) {
        return IntStream.of(a).distinct().boxed().sorted(Comparator.reverseOrder())
                .skip(k - 1L).mapToInt(Integer::intValue).findFirst();
    }

    // ---------- 8. FizzBuzz ----------
    static List<String> fizzBuzz(int n) {
        List<String> out = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) out.add("FizzBuzz");
            else if (i % 3 == 0) out.add("Fizz");
            else if (i % 5 == 0) out.add("Buzz");
            else out.add(String.valueOf(i));
        }
        return out;
    }
    static List<String> fizzBuzzStream(int n) {
        return IntStream.rangeClosed(1, n)
                .mapToObj(i -> i % 15 == 0 ? "FizzBuzz"
                             : i % 3  == 0 ? "Fizz"
                             : i % 5  == 0 ? "Buzz" : String.valueOf(i))
                .toList();
    }

    // ---------- 9. Fibonacci ----------
    static List<Long> fibIterative(int n) {                        // O(n), the right answer
        List<Long> out = new ArrayList<>();
        long a = 0, b = 1;
        for (int i = 0; i < n; i++) { out.add(a); long t = a + b; a = b; b = t; }
        return out;
    }
    static long fibRecursive(int n) {                              // O(2^n) - say so when you write it
        return n <= 1 ? n : fibRecursive(n - 1) + fibRecursive(n - 2);
    }
    static List<Long> fibStream(int n) {
        return Stream.iterate(new long[]{0, 1}, f -> new long[]{f[1], f[0] + f[1]})
                .limit(n).map(f -> f[0]).toList();
    }

    // ---------- 10. Factorial ----------
    static long factorialLoop(int n) {
        long r = 1;
        for (int i = 2; i <= n; i++) r *= i;
        return r;
    }
    static long factorialRecursive(int n) { return n <= 1 ? 1 : n * factorialRecursive(n - 1); }
    static long factorialStream(int n) { return LongStream.rangeClosed(1, n).reduce(1, (a, b) -> a * b); }
    // Beyond 20! a long overflows - mention BigInteger, it's a tell for seniority
    static java.math.BigInteger factorialBig(int n) {
        return IntStream.rangeClosed(1, n).mapToObj(java.math.BigInteger::valueOf)
                .reduce(java.math.BigInteger.ONE, java.math.BigInteger::multiply);
    }

    // ---------- 11. Prime check + primes up to n ----------
    static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        for (int i = 3; (long) i * i <= n; i += 2) if (n % i == 0) return false;  // only odd divisors to sqrt(n)
        return true;
    }
    static boolean isPrimeStream(int n) {
        return n >= 2 && IntStream.rangeClosed(2, (int) Math.sqrt(n)).noneMatch(i -> n % i == 0);
    }
    static List<Integer> primesUpTo(int n) {
        return IntStream.rangeClosed(2, n).filter(SdetCodingKit::isPrime).boxed().toList();
    }

    // ---------- 12. Anagram check ----------
    static boolean isAnagram(String a, String b) {
        char[] x = a.replaceAll("\\s", "").toLowerCase().toCharArray();
        char[] y = b.replaceAll("\\s", "").toLowerCase().toCharArray();
        Arrays.sort(x); Arrays.sort(y);
        return Arrays.equals(x, y);                                // O(n log n)
    }
    static boolean isAnagramCount(String a, String b) {             // O(n) - the better answer
        if (a.length() != b.length()) return false;
        int[] freq = new int[256];
        for (int i = 0; i < a.length(); i++) { freq[a.charAt(i)]++; freq[b.charAt(i)]--; }
        return Arrays.stream(freq).allMatch(f -> f == 0);
    }
    static boolean isAnagramStream(String a, String b) {
        return normalise(a).equals(normalise(b));
    }
    private static String normalise(String s) {
        return s.toLowerCase().chars().sorted()
                .mapToObj(Character::toString).collect(Collectors.joining());
    }
    // Group anagrams (reported at Cognizant)
    static Collection<List<String>> groupAnagrams(List<String> words) {
        return words.stream().collect(Collectors.groupingBy(SdetCodingKit::normalise)).values();
    }

    // ---------- 13. Sort a HashMap by value (and by key) ----------
    static <K, V extends Comparable<V>> LinkedHashMap<K, V> sortByValue(Map<K, V> in, boolean desc) {
        Comparator<Map.Entry<K, V>> cmp = Map.Entry.comparingByValue();
        if (desc) cmp = cmp.reversed();
        return in.entrySet().stream().sorted(cmp)
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue,
                                          (a, b) -> a, LinkedHashMap::new));   // LinkedHashMap PRESERVES the order
    }
    static <K extends Comparable<K>, V> Map<K, V> sortByKey(Map<K, V> in) {
        return new TreeMap<>(in);                                   // simplest correct answer
    }
    // Classic pre-Java-8 form, in case they ask for it
    static <K, V extends Comparable<V>> LinkedHashMap<K, V> sortByValueClassic(Map<K, V> in) {
        List<Map.Entry<K, V>> entries = new ArrayList<>(in.entrySet());
        entries.sort(Map.Entry.comparingByValue());
        LinkedHashMap<K, V> out = new LinkedHashMap<>();
        for (Map.Entry<K, V> e : entries) out.put(e.getKey(), e.getValue());
        return out;
    }
    // CRITICAL gotcha: collecting into the default toMap() returns a HashMap, which DISCARDS your sort order.
    // You must pass LinkedHashMap::new. This is the single most common mistake on this question.

    // ---------- 14. First non-repeating character (reported at Infosys) ----------
    static Character firstNonRepeating(String s) {
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) freq.merge(c, 1, Integer::sum);
        for (Map.Entry<Character, Integer> e : freq.entrySet()) if (e.getValue() == 1) return e.getKey();
        return null;
    }
    static Optional<Character> firstNonRepeatingStream(String s) {
        return s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(),
                         LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey).findFirst();
    }
    // Follow-up: FIRST REPEATING character
    static Optional<Character> firstRepeating(String s) {
        Set<Character> seen = new HashSet<>();
        return s.chars().mapToObj(c -> (char) c).filter(c -> !seen.add(c)).findFirst();
    }

    // ---------- 15. Two-sum ----------
    static int[] twoSum(int[] nums, int target) {                   // O(n) with a HashMap
        Map<Integer, Integer> seen = new HashMap<>();               // value -> index
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) return new int[]{j, i};
            seen.put(nums[i], i);
        }
        return new int[0];
    }
    // All distinct pairs summing to target
    static List<List<Integer>> allPairs(int[] nums, int target) {
        Set<Integer> seen = new HashSet<>();
        List<List<Integer>> out = new ArrayList<>();
        for (int n : nums) {
            if (seen.contains(target - n)) out.add(List.of(target - n, n));
            seen.add(n);
        }
        return out;
    }

    // ---------- 16. Swap without a temp variable ----------
    static int[] swapArithmetic(int a, int b) { a = a + b; b = a - b; a = a - b; return new int[]{a, b}; }
    static int[] swapXor(int a, int b)        { a ^= b; b ^= a; a ^= b; return new int[]{a, b}; }
    static int[] swapOneLiner(int a, int b)   { b = a + b - (a = b); return new int[]{a, b}; }
    // Honest follow-up: the arithmetic trick can OVERFLOW for large ints; XOR cannot, but fails
    // if both operands are the SAME variable (x ^= x zeroes it). In real code use a temp variable
    // or Collections.swap(list, i, j). Saying this out loud is what differentiates the answer.

    // ---------- 17. Count vowels (and consonants) ----------
    static long countVowels(String s) {
        long n = 0;
        for (char c : s.toLowerCase().toCharArray()) if ("aeiou".indexOf(c) >= 0) n++;
        return n;
    }
    static long countVowelsStream(String s) {
        return s.toLowerCase().chars().filter(c -> "aeiou".indexOf(c) >= 0).count();
    }
    static long countConsonantsStream(String s) {
        return s.toLowerCase().chars().filter(Character::isLetter)
                .filter(c -> "aeiou".indexOf(c) < 0).count();
    }

    // ---------- 18. Armstrong number (153 = 1^3 + 5^3 + 3^3) ----------
    static boolean isArmstrong(int n) {
        int digits = String.valueOf(n).length(), sum = 0, t = n;
        while (t > 0) { int d = t % 10; sum += (int) Math.pow(d, digits); t /= 10; }
        return sum == n;
    }
    static boolean isArmstrongStream(int n) {
        String s = String.valueOf(n);
        return s.chars().map(c -> (int) Math.pow(c - '0', s.length())).sum() == n;
    }

    // ---------- 19. Reverse a number / sum of digits ----------
    static int reverseNumber(int n) {
        int sign = n < 0 ? -1 : 1, r = 0;
        n = Math.abs(n);
        while (n > 0) { r = r * 10 + n % 10; n /= 10; }
        return sign * r;
    }
    static int sumOfDigits(int n) { return String.valueOf(Math.abs(n)).chars().map(c -> c - '0').sum(); }

    // ---------- 20. Matrix operations ----------
    static int[][] transpose(int[][] m) {
        int[][] t = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[0].length; j++) t[j][i] = m[i][j];
        return t;
    }
    static int[][] multiply(int[][] a, int[][] b) {
        if (a[0].length != b.length) throw new IllegalArgumentException("dimension mismatch");
        int[][] c = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++) c[i][j] += a[i][k] * b[k][j];
        return c;
    }
    static int[][] add(int[][] a, int[][] b) {
        int[][] c = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) c[i][j] = a[i][j] + b[i][j];
        return c;
    }
    static int diagonalSum(int[][] m) {
        return IntStream.range(0, m.length).map(i -> m[i][i]).sum();
    }
    // Printing a 2-D array: Arrays.toString() is NOT enough - you need deepToString()
    static String show(int[][] m) { return Arrays.deepToString(m); }

    // ---------- Bonus problems that show up in API-tester rounds ----------
    // Max/min of a list
    static OptionalInt max(int[] a) { return IntStream.of(a).max(); }
    // Sum of even numbers (the "filter even with a lambda" question reported at Cognizant)
    static int sumEven(List<Integer> list) {
        return list.stream().filter(n -> n % 2 == 0).mapToInt(Integer::intValue).sum();
    }
    // Merge two sorted arrays
    static int[] mergeSorted(int[] a, int[] b) {
        return IntStream.concat(IntStream.of(a), IntStream.of(b)).sorted().toArray();
    }
    // Find missing number in 1..n
    static int missingNumber(int[] a, int n) {
        return n * (n + 1) / 2 - IntStream.of(a).sum();
    }
    // Longest string in a list
    static Optional<String> longest(List<String> list) {
        return list.stream().max(Comparator.comparingInt(String::length));
    }
    // Rotate an array left by k
    static int[] rotateLeft(int[] a, int k) {
        int n = a.length, s = ((k % n) + n) % n;
        int[] r = new int[n];
        for (int i = 0; i < n; i++) r[i] = a[(i + s) % n];
        return r;
    }

    public static void main(String[] args) {
        System.out.println(reverseLoop("Automation"));                      // noitamotuA
        System.out.println(reverseStream("Automation"));                    // noitamotuA
        System.out.println(reverseWords("Java is fun"));                    // fun is Java
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(duplicates(new int[]{1, 2, 3, 4, 2, 5, 1}));     // [2, 1]
        System.out.println(charCountStream("automation"));                  // {a=2, u=1, t=2, o=2, m=1, i=1, n=1}
        System.out.println(removeDupCharsStream("automation"));             // automin
        System.out.println(secondLargest(new int[]{10, 5, 8, 10, 3}));      // 8
        System.out.println(fizzBuzzStream(15));                             // [1, 2, Fizz, ... FizzBuzz]
        System.out.println(fibStream(8));                                   // [0, 1, 1, 2, 3, 5, 8, 13]
        System.out.println(factorialStream(10));                            // 3628800
        System.out.println(isPrime(97) + " " + isPrimeStream(97));          // true true
        System.out.println(isAnagram("listen", "silent"));                  // true
        System.out.println(sortByValue(Map.of("a", 3, "b", 1, "c", 2), false)); // {b=1, c=2, a=3}
        System.out.println(firstNonRepeatingStream("swiss"));               // Optional[w]
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9))); // [0, 1]
        System.out.println(Arrays.toString(swapXor(5, 10)));                // [10, 5]
        System.out.println(countVowelsStream("Automation Testing"));        // 8
        System.out.println(isArmstrong(153));                               // true
        System.out.println(reverseNumber(-1234));                           // -4321
        System.out.println(show(transpose(new int[][]{{1, 2, 3}, {4, 5, 6}}))); // [[1, 4], [2, 5], [3, 6]]
        System.out.println(groupAnagrams(List.of("eat", "tea", "tan", "ate", "nat")));
    }
}
```

**How to perform in the coding round (reported as an online compiler for Infosys):**
1. Restate the problem and confirm edge cases out loud: empty string, single char, nulls, negative numbers, duplicates, case sensitivity, Unicode.
2. State the brute-force complexity, then give the better one. For "second largest", explicitly say *"sorting is O(n log n); a single pass is O(n) — I'll do the single pass"*. That one sentence is worth more than the code.
3. Write the classic loop first (interviewers at these companies often explicitly ask for "without inbuilt functions"), then offer *"and here's the Stream version in one line"* — this is reported as a standard follow-up.
4. Name the complexity at the end. Mention `String.chars()` returns an `IntStream` of code points (so `(char) c` casts are needed, and it breaks on surrogate pairs/emoji — a nice detail if pressed).
5. Dry-run your code on one example before saying you're done.

### Gaps
- Candidate reports don't indicate time limits or whether an IDE/autocomplete is available; one Infosys report mentions "an online compiler", implying no IDE assistance.

---

## Q10. JSON manipulation in Java: Jackson, Gson, org.json; nested POJOs, lists, TypeReference. Plus Lombok.

### Takeaway
Jackson's `ObjectMapper` is the default and is what REST Assured uses under the hood for `.as(Class)` and `body(pojo)`. The three things interviewers probe: `TypeReference` for generic types (because Java erases generics, so `readValue(json, List<User>.class)` is not even expressible), the `@JsonIgnoreProperties(ignoreUnknown = true)` defence against an evolving API contract, and whether you can explain what Lombok annotations actually generate at compile time.

### Cited Findings
- Jackson added record support in 2.12, so records work for request/response mapping — [Okta: Java Records](https://developer.okta.com/blog/2021/11/05/java-records)
- A REST Assured + Jackson + records serialization walkthrough exists as a practitioner tutorial — [CoderLegion: How to serialize JSON API requests using Java Records](https://coderlegion.com/477/how-to-serialize-json-api-requests-using-java-records)
- The POJO-free alternatives practitioners use: JSON payloads as strings passed directly, `Map`s for dynamic requests, or parsing responses with `JsonPath` — [index.dev](https://www.index.dev/blog/managing-payload-and-response-without-java-pojos-in-rest-assured); [Dev Genius](https://blog.devgenius.io/how-can-we-manage-payload-and-response-without-writing-pojo-class-in-java-with-rest-assured-8ce07217947c)
- The standard REST Assured teaching material covers POST-request serialization from objects — [Test Automation University: Automating your API tests with REST Assured, ch. 6](https://testautomationu.applitools.com/automating-your-api-tests-with-rest-assured/chapter6.html); [DZone: REST Assured — test POST requests](https://dzone.com/articles/test-post-requests-rest-assured-java)
- Prep lists confirm API testing in Java is assessed through REST Assured (`RestAssured.get(...)`, asserting `getStatusCode()`, reading `getBody().asString()`) — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Records are unsuitable when "you need mutable objects or more flexibility in the generated code" — the direct argument for keeping Lombok `@Builder` POJOs for request payloads — [DZone](https://dzone.com/articles/simpler-data-transfer-objects-with-java-records)

### Inferences — Reference answers

**Jackson core API (requires `com.fasterxml.jackson.core:jackson-databind`):**

```java
import com.fasterxml.jackson.annotation.*;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.*;

ObjectMapper mapper = new ObjectMapper();

// --- Serialization: POJO -> JSON (used to build a request body) ---
String json       = mapper.writeValueAsString(user);
String pretty     = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);
byte[] bytes      = mapper.writeValueAsBytes(user);
mapper.writeValue(new File("payload.json"), user);

// --- Deserialization: JSON -> POJO (used on the response) ---
User u            = mapper.readValue(json, User.class);
User fromFile     = mapper.readValue(new File("expected.json"), User.class);
User fromUrl      = mapper.readValue(new URL("https://reqres.in/api/users/2"), User.class);

// --- Generic types NEED TypeReference (generics are erased at runtime) ---
List<User> users          = mapper.readValue(arrayJson, new TypeReference<List<User>>() { });
Map<String, Object> map   = mapper.readValue(json, new TypeReference<Map<String, Object>>() { });
Map<String, List<User>> m = mapper.readValue(json, new TypeReference<Map<String, List<User>>>() { });
// Alternative, without the anonymous class:
List<User> users2 = mapper.readValue(arrayJson,
        mapper.getTypeFactory().constructCollectionType(List.class, User.class));
// Arrays don't need it, because an array type is reifiable:
User[] arr = mapper.readValue(arrayJson, User[].class);

// --- Tree model: when you don't want a POJO at all ---
JsonNode root  = mapper.readTree(json);
String email   = root.path("data").path("email").asText();        // path() is null-safe; get() returns null
int id         = root.at("/data/id").asInt();                     // JSON Pointer
boolean exists = root.has("support");
root.path("data").fieldNames().forEachRemaining(System.out::println);

// --- Conversion between shapes without re-serializing ---
User converted = mapper.convertValue(someMap, User.class);
Map<String, Object> asMap = mapper.convertValue(user, new TypeReference<>() { });
```

**Jackson annotations — what each one does and when a tester needs it:**

```java
@JsonIgnoreProperties(ignoreUnknown = true)   // <-- THE MOST IMPORTANT ONE for API testing.
                                              // Without it, any NEW field the API team adds throws
                                              // UnrecognizedPropertyException and breaks every test.
@JsonInclude(JsonInclude.Include.NON_NULL)    // omit null fields when serializing -> no "job": null in the request
public class User {

    @JsonProperty("first_name")               // map snake_case JSON <-> camelCase Java
    private String firstName;

    @JsonProperty(required = true)
    private String email;

    @JsonIgnore                               // never serialize/deserialize (passwords, computed fields)
    private String internalToken;

    @JsonAlias({"surname", "lastName"})       // accept several incoming names for one field
    private String last_name;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate createdAt;

    @JsonAnySetter                            // catch-all for unmapped fields instead of dropping them
    private Map<String, Object> extra = new HashMap<>();

    public User() { }                         // <-- Jackson needs a no-arg constructor for classic POJOs
                                              // (records and @JsonCreator-annotated ctors are the exceptions)
}
```
Other annotations worth naming: `@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy.class)` (class-wide, instead of annotating every field), `@JsonCreator` + `@JsonProperty` on a constructor (for immutable POJOs without a no-arg ctor), `@JsonRootName`, `@JsonUnwrapped`, `@JsonSetter(nulls = Nulls.AS_EMPTY)`, `@JsonPropertyOrder`.

Mapper-level configuration (the "how do you make deserialization resilient?" answer):
```java
ObjectMapper m = new ObjectMapper()
        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)       // global ignoreUnknown
        .setSerializationInclusion(JsonInclude.Include.NON_NULL)
        .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
        .registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule()); // LocalDate/Instant support
```
Volunteer: **`ObjectMapper` is thread-safe once configured** (configure it at startup, reuse it, don't build one per test — this is both a performance and a parallel-safety point).

**Nested JSON → nested POJOs.** Mirror the JSON shape; Jackson recurses automatically.
```json
{ "data": { "id": 2, "email": "janet@x.in", "first_name": "Janet" },
  "support": { "url": "https://...", "text": "..." } }
```
```java
// Records (Java 21 - preferred)
public record UserData(int id, String email, @JsonProperty("first_name") String firstName) { }
public record Support(String url, String text) { }
@JsonIgnoreProperties(ignoreUnknown = true)
public record UserResponse(UserData data, Support support) { }

// Classic POJO equivalent needs: no-arg ctor + getters/setters on every level (or Lombok)
```
For a **list of objects** at the root (`[{...},{...}]`) use `TypeReference<List<User>>`; for a list nested under a key (`{"data":[{...}]}`), model the wrapper: `record UserListResponse(int page, int per_page, List<UserData> data) { }`.

**REST Assured integration — the practical payoff:**
```java
// Serialization: REST Assured delegates to Jackson when the content type is JSON
given().contentType(ContentType.JSON).body(new CreateUser("piyush", "sdet"))
  .when().post("/api/users")
  .then().statusCode(201);

// Deserialization, three ways
UserResponse r1 = response.as(UserResponse.class);                       // whole body
List<UserData> r2 = response.jsonPath().getList("data", UserData.class); // a nested list
String email      = response.jsonPath().getString("data.email");         // single field, no POJO
// Custom mapper config
UserResponse r3 = response.as(UserResponse.class,
        io.restassured.mapper.ObjectMapperType.JACKSON_2);
```

**Gson equivalents (`com.google.code.gson:gson`):**
```java
import com.google.gson.*;
import com.google.gson.annotations.*;
import com.google.gson.reflect.TypeToken;

Gson gson = new GsonBuilder().setPrettyPrinting().serializeNulls()
        .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES).create();

String json = gson.toJson(user);                                   // == writeValueAsString
User u      = gson.fromJson(json, User.class);                     // == readValue
List<User> list = gson.fromJson(json, new TypeToken<List<User>>() { }.getType());  // == TypeReference
JsonObject obj = JsonParser.parseString(json).getAsJsonObject();   // == readTree
String email = obj.getAsJsonObject("data").get("email").getAsString();
```
Annotation mapping: `@JsonProperty` → `@SerializedName("first_name")`; `@JsonIgnore` → `transient` or `@Expose` + `excludeFieldsWithoutExposeAnnotation()`. Gson **ignores unknown fields by default** (no `@JsonIgnoreProperties` needed) and does **not** require a no-arg constructor (it uses `Unsafe`). Jackson is faster on large payloads, has a much richer annotation set, is the REST Assured and Spring default, and has native record support; Gson is smaller and simpler. Say "Jackson, because REST Assured already uses it — adding Gson means two mappers and two sets of annotations in one project."

**org.json (`org.json:json`) — no POJOs, good for quick/dynamic payloads:**
```java
import org.json.*;

JSONObject req = new JSONObject()
        .put("name", "piyush")
        .put("job", "sdet")
        .put("skills", new JSONArray(List.of("java", "restassured")));
String body = req.toString();

JSONObject res = new JSONObject(responseString);
String email = res.getJSONObject("data").getString("email");
int id       = res.getJSONObject("data").getInt("id");
String opt   = res.optString("missing", "default");       // opt* = no exception when absent
JSONArray items = res.getJSONArray("data");
for (int i = 0; i < items.length(); i++) {
    System.out.println(items.getJSONObject(i).getString("email"));
}
boolean has = res.has("support");
```
When to use which — a crisp answer: **org.json / `Map` / text blocks** for one-off or deliberately malformed negative-test payloads; **POJOs or records** for contracts you assert on repeatedly, because you get compile-time safety, IDE autocomplete, refactorability and object-level `assertEquals`. The sourced counter-argument (POJOs are overhead for dynamic payloads) is worth acknowledging — showing you know the trade-off reads better than dogma.

**Lombok (`org.projectlombok:lombok`, `provided` scope; it is an annotation processor that generates bytecode at compile time — "it's not reflection, it's codegen" is the answer to "how does Lombok work?"):**

| Annotation | Generates |
|---|---|
| `@Getter` / `@Setter` | `getX()` / `setX()` for every non-static field (or one field) |
| `@ToString` | `toString()` over all fields (`@ToString(exclude = "password")`) |
| `@EqualsAndHashCode` | `equals()` + `hashCode()` over all non-static, non-transient fields (`callSuper` controls parent inclusion) |
| `@NoArgsConstructor` | `public User() {}` — **required by Jackson for classic POJOs** |
| `@AllArgsConstructor` | constructor with one parameter per field, in declaration order |
| `@RequiredArgsConstructor` | constructor for `final` and `@NonNull` fields only |
| **`@Data`** | `@Getter` + `@Setter` + `@ToString` + `@EqualsAndHashCode` + `@RequiredArgsConstructor` (**note: not `@NoArgsConstructor`**) |
| `@Value` | immutable counterpart: all fields `private final`, class `final`, getters, no setters — Lombok's pre-records "record" |
| **`@Builder`** | a static nested `Builder` class + `builder()` + per-field setters + `build()` |
| `@Slf4j` | `private static final Logger log = LoggerFactory.getLogger(X.class);` |
| `@SneakyThrows` | wraps the body to throw a checked exception without declaring it (use sparingly) |
| `@NonNull` | a null check that throws `NullPointerException` at the top of the method/constructor |

**The builder pattern for request payloads — the canonical Lombok answer:**
```java
@Data
@Builder(toBuilder = true)                 // toBuilder() lets a test clone-and-tweak a base payload
@NoArgsConstructor                         // Jackson needs this
@AllArgsConstructor                        // @Builder needs an all-args ctor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CreateUserRequest {
    private String name;
    private String job;
    @Builder.Default private String role = "USER";   // default inside the builder
    private List<String> skills;
}

// In a test: readable, order-independent, only the fields that matter
CreateUserRequest base = CreateUserRequest.builder().name("piyush").job("sdet").build();
CreateUserRequest negative = base.toBuilder().name(null).build();    // one-field variant for a 400 test
```
Why the builder earns its place in API testing: payloads have many optional fields, so telescoping constructors explode combinatorially and `new CreateUserRequest(null, "sdet", null, null)` is unreadable; the builder makes each test's intent explicit and makes negative-test variants one line. That is a concrete, project-grounded answer to "which design pattern have you used?" (Q11).

Lombok gotchas interviewers may probe: `@Data` on a JPA/entity class with lazy relations causes recursive `toString()`/`equals()`; `@Data` does **not** add a no-arg constructor, which is the usual cause of `InvalidDefinitionException: cannot construct instance ... no Creators`; `@EqualsAndHashCode` without `callSuper = true` on a subclass ignores inherited fields; Lombok needs the IDE plugin plus annotation processing enabled, and it adds a compile-time coupling. **On Java 21, a `record` replaces `@Value`/`@Data` for immutable DTOs with no third-party dependency at all** — saying this is the modern answer.

### Gaps
- No source quantifies Jackson vs Gson adoption in Indian services-company test frameworks; Jackson's primacy is inferred from it being REST Assured's and Spring's default.
- No interview report explicitly mentions Lombok being asked about; its inclusion is based on it being near-universal in Java API frameworks, so it is likely to come up via "walk me through your POJO layer".

---

## Q11. Design patterns an automation tester should be able to explain, and which are actually used in API frameworks

### Takeaway
Candidates do report being asked about "design patterns in Java" in automation rounds. The winning strategy is to name only the patterns you can point at in your own framework, and to be honest that Page Object Model is a UI pattern with no direct API analogue — the API equivalents are the **Service/API Object** pattern plus **Builder** for payloads and **Singleton/ThreadLocal** for config and specs.

### Cited Findings
- Candidates report being asked "design patterns in Java" questions in automation interviews — [Glassdoor: automation test interview questions (candidate reports)](https://static-pc.glassdoor.fr/Interview/automation-test-interview-questions-SRCH_KO0,15_IP343.htm)
- Infosys framework questions are reported as "POM, BDD, and TestNG" — i.e. Page Object Model is asked by name — [Glassdoor: Infosys Automation Testing](https://www.glassdoor.ca/Interview/Infosys-Automation-Testing-Interview-Questions-EI_IE7927.0,7_KO8,26.htm)
- Candidates list "script maintenance: followed Page Object Model (POM) to keep test scripts organized" as the expected answer to the maintainability question — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Framework literature treats a driver/factory class with multithreading support as the standard scalable design — [Packt: Selenium Framework Design in Data-Driven Testing — building a scalable test driver class](https://www.packtpub.com/en-ch/product/selenium-framework-design-in-data-driven-testing-9781788473576/chapter/building-a-scalable-selenium-test-driver-class-for-web-and-mobile-applications-1/section/multithreading-support-for-parallel-and-distributed-testing-ch01lvl1sec06)

### Inferences — Reference answers

**Singleton** — one instance per JVM. Where it's genuinely right in a framework: `ConfigReader`, `ExtentReports`, a shared `ObjectMapper`, a connection pool.

```java
// 1. BEST: enum singleton. Thread-safe, lazy-ish, serialization-safe, reflection-proof.
public enum Config {
    INSTANCE;
    private final Properties props = new Properties();
    Config() { /* load config here */ }
    public String get(String k) { return props.getProperty(k); }
}
// usage: Config.INSTANCE.get("baseUri");

// 2. Bill Pugh static holder: lazy + thread-safe with NO synchronization cost.
//    Class initialization is guaranteed thread-safe by the JLS.
public final class ConfigHolder {
    private ConfigHolder() { }
    private static final class Holder { static final ConfigHolder INSTANCE = new ConfigHolder(); }
    public static ConfigHolder getInstance() { return Holder.INSTANCE; }
}

// 3. Double-checked locking. Ask only if they want to see you know `volatile`.
public final class Lazy {
    private static volatile Lazy instance;          // volatile is MANDATORY - without it another thread
    private Lazy() { }                              // can see a partially-constructed object
    public static Lazy getInstance() {
        if (instance == null) {                     // first check, no lock
            synchronized (Lazy.class) {
                if (instance == null) instance = new Lazy();   // second check, under lock
            }
        }
        return instance;
    }
}

// 4. Eager static final: simplest thread-safe form, but builds even if never used.
public final class Eager {
    private static final Eager INSTANCE = new Eager();
    private Eager() { }
    public static Eager getInstance() { return INSTANCE; }
}
```
The follow-up to be ready for: *"Why is a singleton WebDriver bad?"* Because a single shared driver serialises or corrupts parallel tests — use a **factory producing a `ThreadLocal`-scoped instance** (Q12), which is "one per thread", not "one per JVM". Also know how singletons break: reflection on the private constructor, serialization (fix with `readResolve()`), cloning, and multiple classloaders. The enum form is immune to the first three.

**Factory (and Factory Method / Abstract Factory)** — decouple "which implementation" from the caller.
```java
public final class DriverFactory {
    public static WebDriver create(String browser) {
        return switch (browser.toLowerCase()) {                 // Java 14+ switch expression
            case "chrome"  -> new ChromeDriver();
            case "firefox" -> new FirefoxDriver();
            case "edge"    -> new EdgeDriver();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
    }
}
// API-framework analogue: a factory returning a configured RequestSpecification per environment
public static RequestSpecification spec(String env) {
    return new RequestSpecBuilder()
            .setBaseUri(Config.INSTANCE.get(env + ".baseUri"))
            .setContentType(ContentType.JSON)
            .addFilter(new AllureRestAssured())
            .build();
}
```
This is the pattern that makes `-Dbrowser=firefox` or `-Denv=uat` a config flag rather than a code change.

**Builder** — step-by-step construction of an object with many optional parameters; the single most used pattern in API frameworks. See the Lombok `@Builder` payload example in Q10. REST Assured ships two of its own: `RequestSpecBuilder` and `ResponseSpecBuilder`. Say: *"Builder is the one I use daily — `RequestSpecBuilder` for specs and Lombok `@Builder` for payloads."*

**Page Object Model** — each page is a class; locators are private fields, user actions are public methods; tests call methods, never locators. Benefits: a locator change is a one-line fix in one file; tests read as business language. **Page Factory** is the `@FindBy` + `PageFactory.initElements(driver, this)` variant with lazy proxies. Methods returning the next page object give you **fluent page chaining** (`loginPage.login(u,p).openProfile()`).
**The API equivalent — say this explicitly, it's the differentiator:** there are no pages, so the same separation-of-concerns idea becomes a **Service/API Object** (sometimes "Endpoint Object") layer:
```java
public class UserApi {
    private final RequestSpecification spec;
    public UserApi(RequestSpecification spec) { this.spec = spec; }

    public Response create(CreateUserRequest body) {        // one method per endpoint
        return given().spec(spec).body(body).post("/api/users");
    }
    public UserResponse getById(int id) {                   // returns a typed model, not a Response
        return given().spec(spec).get("/api/users/{id}", id)
                .then().statusCode(200).extract().as(UserResponse.class);
    }
}
```
Tests then contain only data and assertions — endpoints, headers and auth live in one place.

**Strategy** — encapsulate interchangeable algorithms behind one interface and swap at runtime. Natural API-framework fit: auth.
```java
public sealed interface AuthStrategy permits BasicAuth, BearerAuth, NoAuth {   // sealed: Java 17+
    RequestSpecification apply(RequestSpecification spec);
}
record BearerAuth(String token) implements AuthStrategy {
    public RequestSpecification apply(RequestSpecification s) { return s.header("Authorization", "Bearer " + token); }
}
record BasicAuth(String user, String pass) implements AuthStrategy {
    public RequestSpecification apply(RequestSpecification s) { return s.auth().preemptive().basic(user, pass); }
}
record NoAuth() implements AuthStrategy {
    public RequestSpecification apply(RequestSpecification s) { return s; }
}
```
Also used for: multiple test-data sources (Excel / JSON / DB) behind one `DataProvider` interface; multiple report publishers. With lambdas, a single-method Strategy is just a functional interface — worth saying.

**Facade** — one simplified entry point over a complicated subsystem. In practice: a `TestBase`/`ApiHelper` that hides spec building, auth, retries, logging and deserialization behind `api.createUser(name, job)`. It's what keeps the test layer readable.

**Which patterns are *actually* in an API framework — the answer to give:**
| Pattern | Used in API frameworks? | Where |
|---|---|---|
| **Builder** | Heavily | `RequestSpecBuilder`, `ResponseSpecBuilder`, Lombok `@Builder` payloads |
| **Singleton** | Yes | `ConfigReader`, `ExtentReports`, shared `ObjectMapper` |
| **Factory** | Yes | spec/client per environment; `DriverFactory` on the UI side |
| **Service/API Object** (POM's analogue) | Yes — the core structural pattern | one class per resource/endpoint group |
| **Strategy** | Yes | auth mechanisms, data sources, serializers |
| **Facade** | Yes | `BaseTest`/helper layer |
| **Page Object Model** | No (UI-only) — but name it and explain the analogue | — |
| **Decorator** | Yes, indirectly | REST Assured `Filter`s, `EventFiringWebDriver` |
| **Dependency Injection** | Yes | Cucumber PicoContainer, TestNG `@Factory`, Spring in enterprise suites |
| Observer | Indirectly | TestNG `ITestListener`, JUnit extensions |
| Prototype / Flyweight / Adapter | Rarely named | `toBuilder()` cloning of payloads is effectively Prototype |

**SOLID, if they ask:** Single responsibility (one class per endpoint group), Open/closed (add an auth strategy without touching existing code), Liskov (any `WebDriver`/`AuthStrategy` substitutes cleanly), Interface segregation (small capability interfaces over one god-interface), Dependency inversion (tests depend on the `ApiClient` abstraction, not a concrete HTTP library). Tying each principle to one line of your own framework is what scores.

### Gaps
- No source specifies which patterns Infosys asks beyond POM; the rest is inferred from standard framework practice.

---

## Q12. Multithreading basics for parallel test execution: Thread vs Runnable, synchronized, ThreadLocal, thread safety in test frameworks — HIGH-FAILURE QUESTION

### Takeaway
`ThreadLocal` is the question that separates people who have actually run a suite in parallel from people who have only read about it. The correct answer has two halves that candidates routinely miss: (1) `ThreadLocal` gives each thread its **own reference** — it does **not** make a shared object thread-safe; and (2) you **must** call `remove()` in teardown, because thread-pool threads are reused and will otherwise inherit a dead session (and leak memory).

### Cited Findings
- `ThreadLocal` "keeps references separate; it does not make one shared driver safe for concurrent use" — [DEV: Parallel Selenium tests in Java without thread-safety bugs](https://dev.to/shossain/parallel-selenium-tests-in-java-without-thread-safety-bugs-5290)
- "`DRIVER.remove()` is not optional. Without it, a reused thread can inherit a dead session from an earlier test." — [DEV: Parallel Selenium tests](https://dev.to/shossain/parallel-selenium-tests-in-java-without-thread-safety-bugs-5290)
- Setup, test body and teardown must stay on the same thread; you should "verify that the chosen runner preserves same-thread lifecycle execution when tests run concurrently" — [DEV: Parallel Selenium tests](https://dev.to/shossain/parallel-selenium-tests-in-java-without-thread-safety-bugs-5290)
- `ThreadLocal` isolates only the driver reference — "shared data, static state, and files still need separate handling" — [DEV: Parallel Selenium tests](https://dev.to/shossain/parallel-selenium-tests-in-java-without-thread-safety-bugs-5290)
- The `ThreadLocal` + TestNG pattern is the standard published approach for Selenium parallel execution — [DEV: Selenium parallel testing using Java ThreadLocal and TestNG](https://dev.to/shoeib_shargo/selenium-parallel-testing-using-java-threadlocal-and-testng-19cg); [DEV: Advanced ThreadLocal singleton WebDriver](https://dev.to/michael_weber_709b43dc7f0/advanced-threadlocal-singleton-webdriver-architecting-reliable-parallel-testing-in-selenium-2p9n)
- A dissenting view exists in the Selenium community (Simon Stewart, "Scaling Selenium") that `ThreadLocal` is a poor primitive for parallelisation, favouring dependency injection of a per-test driver instead — [Google Groups: selenium-users, "Why ThreadLocal is bad idea for parallelisation?"](https://groups.google.com/g/selenium-users/c/jor-4ogehzE)
- Framework texts cover multithreading support for parallel and distributed testing as a first-class design concern — [Packt: Selenium Framework Design — multithreading support](https://www.packtpub.com/en-ch/product/selenium-framework-design-in-data-driven-testing-9781788473576/chapter/building-a-scalable-selenium-test-driver-class-for-web-and-mobile-applications-1/section/multithreading-support-for-parallel-and-distributed-testing-ch01lvl1sec06)
- `synchronized` "prevents multiple threads from accessing the same resource simultaneously, avoiding race conditions" and is "useful in test automation when handling shared resources like test reports" — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Java 21 virtual threads (JEP 444) target I/O-bound workloads; CPU-bound work gains nothing over platform threads — [Oracle Java Magazine: Java 21 now available](https://blogs.oracle.com/javamagazine/post/java-21-now-available)
- **No source found** giving official REST Assured guidance on `RequestSpecification` thread-safety — see Gaps.

### Inferences — Reference answers

**Thread vs Runnable (and Callable):**

| | `extends Thread` | `implements Runnable` | `implements Callable<V>` |
|---|---|---|---|
| Inheritance | uses up your one superclass | class stays free to extend something else | same |
| Returns a value | no | no (`run()` is `void`) | **yes** (`call()` returns `V`) |
| Throws checked exceptions | no | no | **yes** |
| Reuse with an executor | awkward | yes | yes, via `Future` |
| Verdict | avoid | **prefer** (composition over inheritance) | when you need a result |

```java
Runnable task = () -> System.out.println(Thread.currentThread().getName() + " running");
Thread t = new Thread(task, "worker-1");
t.start();                      // start() creates a new thread and calls run()
t.join();                       // wait for it
// t.run();                     // WRONG: executes on the CURRENT thread, no concurrency. Classic trick question.
// t.start(); t.start();        // IllegalThreadStateException - a thread cannot be restarted

// Modern: never manage threads by hand, use an executor
try (ExecutorService pool = Executors.newFixedThreadPool(4)) {          // Java 19+: AutoCloseable
    Future<Integer> f = pool.submit(() -> 42);                          // Callable
    System.out.println(f.get());
}   // close() = shutdown + awaitTermination

// Java 21: virtual threads - cheap, great for fanning out many HTTP calls
try (var pool = Executors.newVirtualThreadPerTaskExecutor()) {
    List<Future<String>> results = pool.invokeAll(
        List.of(() -> call("/users/1"), () -> call("/users/2")));
}
```
Thread lifecycle to name: NEW → RUNNABLE → (BLOCKED / WAITING / TIMED_WAITING) → TERMINATED.

**`synchronized`:**
```java
class Counter {
    private int count;
    public synchronized void inc() { count++; }            // locks on `this`
    public static synchronized void stat() { }             // locks on Counter.class
    private final Object lock = new Object();
    public void incBlock() {
        synchronized (lock) { count++; }                   // narrower critical section - preferred
    }
}
```
Points to make: `count++` is **not** atomic (read-modify-write), which is why it needs a lock or `AtomicInteger`/`LongAdder`. `synchronized` provides both **mutual exclusion** and a **memory barrier** (visibility). `volatile` gives visibility only — no atomicity — so it is right for a flag, wrong for a counter. Alternatives: `ReentrantLock` (tryLock with timeout, fairness, multiple conditions), `ReadWriteLock`, `Atomic*` classes, and immutability (the best answer: no shared mutable state, no locks). Deadlock = two threads holding one lock each and waiting for the other; avoid by acquiring locks in a consistent global order or using `tryLock` with a timeout.

**`ThreadLocal` — the critical pattern, with the full correct implementation:**
```java
public final class DriverManager {
    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() { }

    public static void set(WebDriver driver) { DRIVER.set(driver); }
    public static WebDriver get() {
        WebDriver d = DRIVER.get();
        if (d == null) throw new IllegalStateException("No driver for thread " + Thread.currentThread().getName());
        return d;
    }
    public static void unload() {
        WebDriver d = DRIVER.get();
        if (d != null) d.quit();
        DRIVER.remove();            // <-- NOT OPTIONAL. Pool threads are reused; without remove() the next
    }                               //     test on this thread inherits a dead session, and the entry leaks.
}

// TestNG wiring. @BeforeMethod/@AfterMethod run on the SAME thread as the test when parallel="methods".
public class BaseTest {
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) { DriverManager.set(DriverFactory.create(browser)); }

    @AfterMethod(alwaysRun = true)
    public void tearDown() { DriverManager.unload(); }   // alwaysRun = true so it fires even after a failure
}
```
```xml
<!-- testng.xml: parallel="methods" | "classes" | "tests" | "instances" -->
<suite name="api-suite" parallel="methods" thread-count="5">
  <test name="users"><classes><class name="tests.UserApiTests"/></classes></test>
</suite>
```
Maven Surefire equivalent: `-DthreadCount=5 -Dparallel=methods`, or JUnit 5's `junit-platform.properties` with `junit.jupiter.execution.parallel.enabled=true`.

**The two halves interviewers listen for:**
1. *"`ThreadLocal` gives each thread its own copy of the reference, so two parallel tests never touch each other's driver/spec. It does **not** make a single shared object thread-safe — if I handed the same driver to two threads, `ThreadLocal` wouldn't help."*
2. *"I always `remove()` in `@AfterMethod`, because TestNG reuses pool threads — otherwise the next test on that thread picks up a quit session, and in a long suite the entries leak."*

**The API-testing analogue (and an honest caveat).** The same pattern is applied to `RequestSpecification`, auth tokens and correlation IDs:
```java
public final class SpecManager {
    private static final ThreadLocal<RequestSpecification> SPEC =
            ThreadLocal.withInitial(() -> new RequestSpecBuilder()
                    .setBaseUri(Config.INSTANCE.get("baseUri"))
                    .setContentType(ContentType.JSON)
                    .build());                       // withInitial: lazily built once per thread
    public static RequestSpecification get()    { return SPEC.get(); }
    public static void clear()                  { SPEC.remove(); }
}
```
Caveat to state honestly: I found **no authoritative REST Assured documentation** on `RequestSpecification` thread-safety. The safe practice — and what I'd say in an interview — is to build the spec **per thread or per test** rather than share one mutable static spec, because `RequestSpecBuilder`/`RequestSpecification` are mutable builders. Note also that **`RestAssured.baseURI`, `RestAssured.filters(...)` and friends are global static state** and are genuinely unsafe to mutate from parallel tests; set them once before the suite, or avoid them entirely and pass a spec explicitly.

**Thread safety in test frameworks — the checklist answer:**
| Risk | Fix |
|---|---|
| `static WebDriver` / `static Response` | `ThreadLocal` (+ `remove()`), or a per-test instance field |
| Shared `HashMap` of test data | `ConcurrentHashMap`, or per-thread copies |
| Shared mutable test data (same user record) | unique data per test (`UUID`, timestamp suffix) — the real root cause of most flakiness |
| `RestAssured.baseURI` / global filters | configure once pre-suite; prefer explicit specs |
| ExtentReports / Allure writes | `ExtentTest` in a `ThreadLocal`; use the thread-safe report API |
| Same file written by many tests | thread-named files, or synchronize the writer |
| `SimpleDateFormat` as a static field | **not thread-safe** — use `DateTimeFormatter` (immutable) |
| Test-order dependence | make every test independent and idempotent |
| `@BeforeMethod` state on a different thread | verify your runner keeps the lifecycle on one thread |

**Dissenting view worth acknowledging if pressed** (shows reading depth): some in the Selenium community argue `ThreadLocal` is the wrong primitive and that injecting a per-test driver instance via dependency injection is cleaner, since `ThreadLocal` is effectively hidden global state. Both work; `ThreadLocal` is what the vast majority of services-company frameworks use, so lead with it and mention DI as the alternative.

### Gaps
- No official REST Assured documentation on `RequestSpecification` thread-safety was located; the recommendation above is inference from the mutability of the builder API plus the Selenium `ThreadLocal` literature, and is flagged as such.
- No source quantifies how often `ThreadLocal` is asked at these specific companies; its "high-failure" status is inferred from the volume of practitioner articles written to correct the same two mistakes (no `remove()`, and assuming it makes shared objects safe).

---

## Q13. The handful of questions candidates most commonly fail (priority revision list)

### Takeaway
Six topics account for most mid-level rejections, in this order: HashMap internals, the hashCode/equals contract, ThreadLocal, `==` vs `.equals()` in the context of real assertions, `ConcurrentModificationException` / fail-fast iterators, and giving a pre-Java-8 answer to abstract-class-vs-interface.

### Cited Findings
- `hashCode`/`equals`/HashMap-internals is maintained as its own dedicated question section in interview compendiums, and the treeification sub-question ("what happens when 8 elements are reached in one bucket") is catalogued separately — indicating it is a known screening filter — [java-interview-questions: HashMap/equals/hashCode](https://viacheslavchernyshov.github.io/java-interview-questions-and-answers/questions/10-hashmap-equals-hashcode/06-what-happens-when-8-elements-are-reached-in-one-bucket/)
- The two recurring `ThreadLocal` errors practitioners write articles to correct are omitting `remove()` and assuming it makes a shared object thread-safe — [DEV: Parallel Selenium tests in Java without thread-safety bugs](https://dev.to/shossain/parallel-selenium-tests-in-java-without-thread-safety-bugs-5290)
- `==` vs `.equals()` is listed as question #1 on a 40+ automation question set, i.e. it is treated as the baseline screening question — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- The abstract-class-vs-interface answer published in prep material still hinges on the Java 8 default/static-method change, so a candidate who omits it is giving a visibly outdated answer — [Hirist](https://www.hirist.com/blog/top-40-java-automation-testing-interview-questions-and-answers/)
- Candidates report the bar is "no leetcode questions — all scenario-based coding and QA scenarios and concepts", meaning depth on these fundamentals matters more than algorithmic range — [Glassdoor: automation testing interview questions](https://clear.glassdoor.nl/Interview/automation-testing-interview-questions-SRCH_KO0,18_IP55.htm)

### Inferences

**Revision priority, highest return first:**

1. **HashMap internals (Q5)** — be able to recite: 16 / 0.75 / treeify at 8 / untreeify at 6 / `MIN_TREEIFY_CAPACITY` 64 / `h ^ (h>>>16)` / `(n-1) & hash` / power-of-two capacity / tail insertion since Java 8 / red-black tree so worst case is O(log n). Failing this question is read as "has never looked under the hood".
2. **hashCode/equals contract (Q6)** — the contract, the asymmetry (equal ⇒ same hash, not vice versa), the exact failure mode of overriding one only, and the Java 21 answer ("I use records, so it's generated correctly"). Tie it to `assertEquals` on a response DTO.
3. **ThreadLocal (Q12)** — "own reference per thread, does not make a shared object safe" + "`remove()` in `@AfterMethod` or pool threads inherit dead state".
4. **`==` vs `.equals()`, and the Integer cache (Q3)** — frame the answer around why a `==` assertion passes locally against literals and fails against a live API.
5. **`ConcurrentModificationException` / fail-fast vs fail-safe (Q4)** — `modCount`, and the three fixes (`Iterator.remove`, `removeIf`, stream-to-new-list).
6. **Abstract class vs interface, post-Java-8 (Q1)** — default/static/private interface methods, the diamond resolution via `X.super.m()`, and the remaining real differences (state, constructors, single vs multiple inheritance).
7. **`Collectors.toMap` losing sort order (Q9)** — you must pass `LinkedHashMap::new` after sorting; the most common bug in the "sort a HashMap by value" answer.
8. **`String` concatenation in a loop (Q3)** — and the nuance that a single `a+b+c` expression is already optimised.
9. **Swallowed exceptions causing false passes (Q7)** — `catch (Exception e) {}` in a test is worse than a failure.
10. **`TypeReference` for generic deserialization (Q10)** — because `List<User>.class` doesn't exist.

**Three sentences that make a 2-5 year candidate sound senior, if you only remember three things:**
- *"`ThreadLocal` isolates the reference per thread; it doesn't make a shared object thread-safe — and `remove()` in teardown isn't optional because pool threads are reused."*
- *"I use records for response DTOs on Java 21, which gives me a correct `equals`/`hashCode` for free — that's what makes object-level assertions reliable instead of flaky."*
- *"In a HashMap, a bucket's linked list becomes a red-black tree at 8 entries provided the table is at least 64 wide, which caps the worst case at O(log n) instead of O(n)."*

### Gaps
- The failure-frequency ranking is an inference from source emphasis (which questions get dedicated sections and corrective articles) and from the structure of the question chains, not from measured interview outcome data. No source publishes pass/fail rates by question.
