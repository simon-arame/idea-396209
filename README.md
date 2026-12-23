# IDEA-396209: TestNG test methods missing from the Run tree, serial suite

Minimal reproduction for [IDEA-396209](https://youtrack.jetbrains.com/issue/IDEA-396209).
The issue was reported for a suite with `parallel="tests"`. This project shows the same
result in a suite that runs on a single thread.

## What triggers it

`@BeforeSuite` methods declared in more than one class hierarchy. TestNG runs every
`@BeforeSuite` method before the first test, and each one is reported under the class
that owns it. The class node is finished right after it, then started again with the same
id when the tests of the class begin. The Run tree rejects the second start and drops
everything reported under it.

## Content

| File | Role |
|---|---|
| `serial-suite.xml` | The problem: `ATest` and `BTest`, whose base classes each declare a `@BeforeSuite` method |
| `single-hierarchy-suite.xml` | The control: `ATest` and `A2Test` share one base class |
| `src/test/java/repro` | `BaseA`, `BaseB` and the three test classes; every method prints its name |

## Steps

1. Open the project in IntelliJ IDEA.
2. Right-click `serial-suite.xml` and run it.
3. Run `single-hierarchy-suite.xml` for comparison.

## Result with `serial-suite.xml`

The Run tree says "2 total, 2 passed" and contains only:

```
All
    ATest
        ATest.initA
    BTest
        BTest.initB
```

The console prints `Total tests run: 4, Passes: 4, Failures: 0, Skips: 0`. The two
`@BeforeClass` methods and the four `@Test` methods are missing from the tree.

`idea.log` has these warnings for each dropped method:

```
[TestNG]: TestSuiteStartedEvent{name='ATest', id='repro.ATest', parentId='All', ...}
    has been already started: {id=repro.ATest, parentId=All, name='ATest', isSuite=true, state=FINISHED}
[TestNG]: Parent node should be registered or running: {id=repro.ATest, ... state=FINISHED},
    TestStartedEvent{name='ATest.a1', id='repro.ATest/a1', ...}
[TestNG]: Trying to finish nonexistent node: TestFinishedEvent{name='ATest.a1', id='repro.ATest/a1', duration=3}
[TestNG]: Illegal state change [FINISHED -> FINISHED]: {id=repro.ATest, ...}
```

## Result with `single-hierarchy-suite.xml`

The tree is complete: `ATest.initA`, `ATest.setUp`, `ATest.a1`, `ATest.a2`, `A2Test.a3`.

## Seen on

- IntelliJ IDEA 2026.3 (IU-263.7307.200)
- IntelliJ IDEA 2026.3.2 (IU-263.9005.84)
- TestNG 7.12.0, JDK 25

`mvn test` runs `serial-suite.xml` and reports the four tests as passed: only the IDE's
tree is affected.
