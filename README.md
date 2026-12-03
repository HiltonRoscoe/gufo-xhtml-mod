# gUFO-XHTML Modularization 1.1 (Second Edition)

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xhtmlmod#`. Turtle prefix `xhtmlmod`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary. Glossary generation, content-model automata, and infoset lowering are not part of the harness. Add them here only when this specification needs them.


Edition: XHTML Modularization 1.1 (Second Edition), W3C Recommendation 29 July 2010. Pin: `references/xhtml-modularization-1.1-second-edition.html`. No separate erratum is in force. This edition supersedes the 8 October 2008 edition and does not amend it. The clause map is `docs/clause-map.md`. The gate re-extracts each `.html`, `.htm`, `.xhtml`, `.xml`, and `.txt` file in `references/` and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. `gufo-harness-html` is a test dependency. A PDF edition adds `com.hiltonroscoe.gufo:gufo-harness-pdf` and is not part of that comparison.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xhtmlmod:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.


```
references/                    pinned Second Edition
ontology/foundational.ttl      spine. Imports gUFO and markup. No domain class
ontology/framework.ttl         language, modules, documents, elements, datatypes
ontology/conformance.ttl       host language, integration set, user agent
ontology/catalog.ttl           module, implementation, datatype, and color individuals
ontology/alignment.ttl         alignsWith for the cited XML edition. No import
ontology/references.ttl        citation records. Not loaded by the reasoned gate
ontology/examples-abox.ttl     one host-language document and two document types
ontology/clauses.ttl           one leaf per childless section, plus the opening of section 3
ontology/coverage.ttl          one Coverage- entry per leaf
ontology/extracted-manifest.txt  re-extraction of references/
ontology/provisions.tsv        requirement rows from that extraction
cq/foundational-cq.ttl         spine imports
cq/modules-cq.ttl              domain questions
docs/clause-map.md             edition, reference rows, and leaves
eventb/                        Camille machines for the behavioral sentences
tests are under src/test/java
skills/ontology-inconsistency-triage/
ci/gate.ps1
```

Event-B source is the Camille text under `eventb/`. Each directory is one context, one abstract machine, and one concrete machine. `eventb/xhtml-behavior-coverage.ttl` is the registry. It imports the Event-B coverage vocabulary and does not import the spine. The spine does not import the registry. Rodin XML is generated in CI and is not committed.

The spine declares no domain class. Domain classes live in `ontology/framework.ttl` and `ontology/conformance.ttl`. For each construct that also exists in another ontology, the reference row is in the spine comment and in `docs/clause-map.md` before the axiom. This ontology does not import a wave-10 sibling. Do not add classes to another specification's namespace.

Each later phase is one module, one A-box, one catalog, and one gate test. A normative production is encoded, or recorded with a rationale that names an expressivity limit.
