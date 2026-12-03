package com.hiltonroscoe.gufo.xhtmlmod;

import com.hiltonroscoe.gufo.harness.Bundled;
import com.hiltonroscoe.gufo.harness.gate.CoverageSpec;
import com.hiltonroscoe.gufo.harness.gate.CqCatalog;
import com.hiltonroscoe.gufo.harness.gate.CqSpec;
import com.hiltonroscoe.gufo.harness.gate.Gate;
import com.hiltonroscoe.gufo.harness.gate.PublicationTransform;
import com.hiltonroscoe.gufo.harness.gate.SupportOntology;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Global gate for the domain modules. The spine stays class-free and is checked
 * on its own. This run loads every reasoned Turtle file except the citation records.
 */
class DomainGateTest {

    private static final String NS = "https://hiltonroscoe.com/ns/gufo/xhtmlmod#";
    private static final String MARKUP = "https://hiltonroscoe.com/ns/gufo/markup#";
    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();

    @Test
    void domainModulesPassTheGlobalGate() throws Exception {
        var files = reasonedFiles();
        assertEquals(0, PublicationTransform.countSpecQuotes(NS + "specQuote", files));
        assertTrue(files.stream().noneMatch(p -> p.getFileName().toString().equals("references.ttl")));

        var catalog = ROOT.resolve("cq/modules-cq.ttl");
        var cqs = CqCatalog.read(catalog);
        var openWorld = cqs.stream().filter(CqSpec::openWorldNegative).map(CqSpec::id).toList();
        assertTrue(openWorld.isEmpty(), "open-world negative does not count: " + openWorld);

        Path markup = markupFile();
        assertTrue(Files.isRegularFile(markup),
                "sibling ontology is required and was not found: " + markup);

        var coverage = new CoverageSpec(
                ROOT.resolve("ontology/clauses.ttl"),
                ROOT.resolve("ontology/coverage.ttl"),
                null, null, null,
                ROOT.resolve("ontology/provisions.tsv"));
        var gate = new Gate(NS, files, List.of(
                new SupportOntology(Bundled.GUFO_IRI, Bundled.gufoOntology()),
                new SupportOntology(MARKUP, markup)),
                List.of(Bundled.gufoShapes()), cqs, coverage);
        var result = gate.run();
        assertTrue(result.passed(), result.report());
    }

    private static List<Path> reasonedFiles() throws Exception {
        var files = new ArrayList<Path>();
        files.add(ROOT.resolve("ontology/foundational.ttl"));
        try (var stream = Files.list(ROOT.resolve("ontology"))) {
            stream.filter(p -> p.getFileName().toString().endsWith(".ttl"))
                    .filter(p -> {
                        String name = p.getFileName().toString();
                        return !name.equals("foundational.ttl")
                                && !name.equals("clauses.ttl")
                                && !name.equals("coverage.ttl")
                                && !name.equals("references.ttl");
                    })
                    .sorted()
                    .forEach(files::add);
        }
        return List.copyOf(files);
    }

    private static Path markupFile() {
        String configured = System.getProperty("gufo.markup", "");
        if (configured != null && !configured.isBlank()) {
            return Path.of(configured);
        }
        return ROOT.resolve("..").resolve("gufo-markup").resolve("ontology").resolve("foundational.ttl").normalize();
    }
}
