# Clause map

XHTML Modularization 1.1 (Second Edition), W3C Recommendation 29 July 2010.
Pin: `references/xhtml-modularization-1.1-second-edition.html`, the single-file recommendation at `https://www.w3.org/TR/2010/REC-xhtml-modularization-20100729/`.
The diff-marked form is not a second edition. No separate erratum is in force.
This edition supersedes the 8 October 2008 edition. It does not amend that edition.
There are no grammar productions. Leaf ids are the extractor section ids. Parents are not entries.
Section 3 is a parent and a leaf, because its opening carries requirement keywords.
Definitions in the Turtle are original wording. `xhtmlmod:specQuote` is unused.

## Reference rows

These rows are fixed before any axiom. The same rows are in the spine comment.

| Construct | Relation | Where it is written |
|---|---|---|
| gUFO | Import | The spine |
| markup | Import | The spine. Publication, formal language, constraint, violation, amends, and alignsWith stay there |
| XML 1.0 (Fourth Edition), 16 August 2006 | T2 citation, alignment | `ontology/references.ttl`, `ontology/alignment.ttl`. Not an import of the Fifth Edition ontology |
| Namespaces in XML (Second Edition), 17 August 2006 | T2 citation | `ontology/references.ttl`. Not an import of the Third Edition ontology |
| XML Schema Part 1 and Part 2, Second Edition, 28 October 2004 | T2 citation | `ontology/references.ttl`. Not an import of XSD 1.1 |
| XHTML 1.0 (Second Edition), 1 August 2002 | T4 citation | `ontology/references.ttl`. No ontology |
| HTML 4.01, 24 December 1999 | T4 citation | gufo-html is not on main. Not imported |
| CSS2, 12 May 1998 | T4 citation | gufo-css-core is not on main. Not imported |
| DOM Level 1, 1 October 1998 | T4 citation | gufo-dom is not on main. Not imported |
| RFC 3986, January 2005 | T4 citation | No URI class here, so the URI ontology is not imported |
| RFC 3987, January 2005 | T4 citation | No IRI class here, so the IRI ontology is not imported |
| BCP 47 (RFC 5646) | T4 citation | No language-tag class here, so the BCP 47 ontology is not imported |
| RFC 2119, RFC 2045, RFC 2616, RFC 1738, RFC 1808 | T4 citation | No ontology |
| ISO/IEC 10646:2003 as amended, Unicode 4.1 as updated | T4 citation | No single modeled edition, and no character-code class |
| sRGB, 5 November 1996 | T4 citation | No ontology |
| ISO 8879:1986, informative | T2 citation | Not an import of the SGML ontology |
| XLink 1.0, 27 June 2001, informative | T2 citation | Not an import of the XLink 1.1 ontology |
| Associating Style Sheets, 29 June 1999, informative | T2 citation | Not an import of the 28 October 2010 ontology |
| Modularization 1.1, 8 October 2008, and Modularization 1.0, 10 April 2001 | T4 citation | Not markup:amends. No ontology of those editions |
| MathML 2.0, SMIL, XHTML Basic, XHTML 1.1 of 31 May 2001, informative | T4 citation | A latest-version link does not select an edition. Not imported |

## Phases

| Phase | What it covers |
|---|---|
| P1 | Spine only. No leaves. |
| P2 | Front matter and sections 1 to 3. |
| P3 | Sections 4 and 5: notation, datatypes, and abstract modules. |
| P4 | Annexes A to F: schema and DTD implementations, and the steps that build them. |
| P5 | Annexes G to J: references, design goals, changes, and acknowledgements. |

Recorded leaves are `toc`, `contents`, and `a_acks`. They are navigation or contributor lists.
Every other leaf is encoded. A requirement section is not recorded.
Implementation grammars are individuals of the DTD-module or schema-module class.
The expansion is not an OWL sequence. Character-entity tables are one document each, not one class per character.

## Leaves

| Id | Phase | Status | Term |
|---|---|---|---|
| `draft-type` | P2 | encoded | `ModularizationRecommendation` |
| `abstract` | P2 | encoded | `ModularizationRecommendation` |
| `status` | P2 | encoded | `ModularizationRecommendation` |
| `toc` | P2 | recorded | Quick Table of Contents |
| `contents` | P2 | recorded | Full Table of Contents |
| `s_intro_whatisxhtml` | P2 | encoded | `XhtmlFamily` |
| `s_intro_whatismod` | P2 | encoded | `ModularizationLanguage` |
| `s_intro_abstract` | P2 | encoded | `AbstractModule` |
| `s_intro_module_implementation` | P2 | encoded | `ModuleImplementation` |
| `s_intro_hybrid` | P2 | encoded | `HybridDocumentType` |
| `s_intro_validation` | P2 | encoded | `Validation` |
| `s_intro_formatting` | P2 | encoded | `FormattingSeparation` |
| `a_terms` | P2 | encoded | `DefinedTerm` |
| `s_conform` | P2 | encoded | `RequirementKeywordReading` |
| `s_conform_document_type` | P2 | encoded | `HostLanguageDocumentType` |
| `s_integration_document_type` | P2 | encoded | `IntegrationSetDocumentType` |
| `s_conform_module` | P2 | encoded | `FamilyModule` |
| `s_conform_document` | P2 | encoded | `FamilyDocument` |
| `s_conform_user_agent` | P2 | encoded | `UserAgent` |
| `s_conform_naming_rules` | P2 | encoded | `PublicIdentifier` |
| `s_conform_commitment` | P2 | encoded | `ModuleRevision` |
| `sec_4.1.` | P3 | encoded | `ContentModelNotation` |
| `s_common_types` | P3 | encoded | `ContentType` |
| `s_common_attrtypes` | P3 | encoded | `AttributeDatatype` |
| `sec_4.4.1.` | P3 | encoded | `SkiingModule` |
| `s_commonatts` | P3 | encoded | `AttributeCollection` |
| `s_structuremodule` | P3 | encoded | `StructureModule` |
| `s_textmodule` | P3 | encoded | `TextModule` |
| `s_hypertextmodule` | P3 | encoded | `HypertextModule` |
| `s_listmodule` | P3 | encoded | `ListModule` |
| `s_appletmodule` | P3 | encoded | `AppletModule` |
| `s_presentationmodule` | P3 | encoded | `PresentationModule` |
| `s_editmodule` | P3 | encoded | `EditModule` |
| `s_bdomodule` | P3 | encoded | `BidiModule` |
| `s_sformsmodule` | P3 | encoded | `BasicFormsModule` |
| `s_extformsmodule` | P3 | encoded | `FormsModule` |
| `s_simpletablemodule` | P3 | encoded | `BasicTablesModule` |
| `s_tablemodule` | P3 | encoded | `TablesModule` |
| `s_imagemodule` | P3 | encoded | `ImageModule` |
| `s_imapmodule` | P3 | encoded | `ClientSideImageMapModule` |
| `s_servermapmodule` | P3 | encoded | `ServerSideImageMapModule` |
| `s_objectmodule` | P3 | encoded | `ObjectModule` |
| `s_framesmodule` | P3 | encoded | `FramesModule` |
| `s_targetmodule` | P3 | encoded | `TargetModule` |
| `s_iframemodule` | P3 | encoded | `IframeModule` |
| `s_intrinsiceventsmodule` | P3 | encoded | `IntrinsicEventsModule` |
| `s_metamodule` | P3 | encoded | `MetainformationModule` |
| `s_scriptmodule` | P3 | encoded | `ScriptingModule` |
| `s_stylemodule` | P3 | encoded | `StyleSheetModule` |
| `s_styleattributemodule` | P3 | encoded | `StyleAttributeModule` |
| `s_linkmodule` | P3 | encoded | `LinkModule` |
| `s_basemodule` | P3 | encoded | `BaseModule` |
| `s_nameidentmodule` | P3 | encoded | `NameIdentificationModule` |
| `s_legacymodule` | P3 | encoded | `LegacyModule` |
| `s_schemarules_groups` | P4 | encoded | `Step_s_schemarules_groups` |
| `sec_A.2.1.` | P4 | encoded | `Step_sec_A.2.1.` |
| `sec_A.2.2.` | P4 | encoded | `Step_sec_A.2.2.` |
| `a_import_extschemas` | P4 | encoded | `Step_a_import_extschemas` |
| `a_schema_datatype_namespace` | P4 | encoded | `Step_a_schema_datatype_namespace` |
| `a_schema_redefinitions` | P4 | encoded | `Step_a_schema_redefinitions` |
| `s_dev_attrs` | P4 | encoded | `Step_s_dev_attrs` |
| `s_dev_elems` | P4 | encoded | `Step_s_dev_elems` |
| `sec_B.3.1.` | P4 | encoded | `Step_sec_B.3.1.` |
| `sec_B.3.2.` | P4 | encoded | `Step_sec_B.3.2.` |
| `sec_B.4.1.` | P4 | encoded | `Step_sec_B.4.1.` |
| `sec_B.4.2.` | P4 | encoded | `Step_sec_B.4.2.` |
| `sec_B.4.3.` | P4 | encoded | `Step_sec_B.4.3.` |
| `sec_B.4.4.` | P4 | encoded | `Step_sec_B.4.4.` |
| `a_character_entities` | P4 | encoded | `Impl_a_character_entities` |
| `a_smodule_XHTML_Notations` | P4 | encoded | `Impl_a_smodule_XHTML_Notations` |
| `a_smodule_XHTML_Datatypes` | P4 | encoded | `Impl_a_smodule_XHTML_Datatypes` |
| `a_smodule_XHTML_Common_Attribute_Definitions` | P4 | encoded | `Impl_a_smodule_XHTML_Common_Attribute_Definitions` |
| `a_smodule_XHTML_Character_Entities` | P4 | encoded | `Impl_a_smodule_XHTML_Character_Entities` |
| `a_smodule_Structure` | P4 | encoded | `Impl_a_smodule_Structure` |
| `a_smodule_Text` | P4 | encoded | `Impl_a_smodule_Text` |
| `a_smodule_Hypertext` | P4 | encoded | `Impl_a_smodule_Hypertext` |
| `a_smodule_Lists` | P4 | encoded | `Impl_a_smodule_Lists` |
| `a_smodule_Applet` | P4 | encoded | `Impl_a_smodule_Applet` |
| `a_smodule_Presentation` | P4 | encoded | `Impl_a_smodule_Presentation` |
| `a_smodule_Edit` | P4 | encoded | `Impl_a_smodule_Edit` |
| `a_smodule_Bi-directional_Text` | P4 | encoded | `Impl_a_smodule_Bi-directional_Text` |
| `a_smodule_Basic_Forms` | P4 | encoded | `Impl_a_smodule_Basic_Forms` |
| `a_smodule_Forms` | P4 | encoded | `Impl_a_smodule_Forms` |
| `a_smodule_Basic_Tables` | P4 | encoded | `Impl_a_smodule_Basic_Tables` |
| `a_smodule_Tables` | P4 | encoded | `Impl_a_smodule_Tables` |
| `a_smodule_Image` | P4 | encoded | `Impl_a_smodule_Image` |
| `a_smodule_Client-side_Image_Map` | P4 | encoded | `Impl_a_smodule_Client-side_Image_Map` |
| `a_smodule_Server-side_Image_Map` | P4 | encoded | `Impl_a_smodule_Server-side_Image_Map` |
| `a_smodule_Object` | P4 | encoded | `Impl_a_smodule_Object` |
| `a_smodule_Frames` | P4 | encoded | `Impl_a_smodule_Frames` |
| `a_smodule_Target` | P4 | encoded | `Impl_a_smodule_Target` |
| `a_smodule_Iframe` | P4 | encoded | `Impl_a_smodule_Iframe` |
| `a_smodule_Intrinsic_Events` | P4 | encoded | `Impl_a_smodule_Intrinsic_Events` |
| `a_smodule_Metainformation` | P4 | encoded | `Impl_a_smodule_Metainformation` |
| `a_smodule_Scripting` | P4 | encoded | `Impl_a_smodule_Scripting` |
| `a_smodule_Style_Sheet` | P4 | encoded | `Impl_a_smodule_Style_Sheet` |
| `a_smodule_Style_Attribute` | P4 | encoded | `Impl_a_smodule_Style_Attribute` |
| `a_smodule_Link` | P4 | encoded | `Impl_a_smodule_Link` |
| `a_smodule_Base` | P4 | encoded | `Impl_a_smodule_Base` |
| `a_smodule_Name_Identification` | P4 | encoded | `Impl_a_smodule_Name_Identification` |
| `a_smodule_Legacy` | P4 | encoded | `Impl_a_smodule_Legacy` |
| `a_smodule_Ruby` | P4 | encoded | `Impl_a_smodule_Ruby` |
| `a_smodule_Block_Phrasal` | P4 | encoded | `Impl_a_smodule_Block_Phrasal` |
| `a_smodule_Block_Presentational` | P4 | encoded | `Impl_a_smodule_Block_Presentational` |
| `a_smodule_Block_Structural` | P4 | encoded | `Impl_a_smodule_Block_Structural` |
| `a_smodule_Inline_Phrasal` | P4 | encoded | `Impl_a_smodule_Inline_Phrasal` |
| `a_smodule_Inline_Presentational` | P4 | encoded | `Impl_a_smodule_Inline_Presentational` |
| `a_smodule_Inline_Structural` | P4 | encoded | `Impl_a_smodule_Inline_Structural` |
| `a_smodule_Param` | P4 | encoded | `Impl_a_smodule_Param` |
| `a_smodule_Legacy_-_Miscellaneous` | P4 | encoded | `Impl_a_smodule_Legacy_-_Miscellaneous` |
| `s_dtdrules_PEs` | P4 | encoded | `Step_s_dtdrules_PEs` |
| `qnames` | P4 | encoded | `Step_qnames` |
| `declaration` | P4 | encoded | `Step_declaration` |
| `stand_alone` | P4 | encoded | `Step_stand_alone` |
| `sec_D.2.4.` | P4 | encoded | `Step_sec_D.2.4.` |
| `s_dtd_dev_attrs` | P4 | encoded | `Step_s_dtd_dev_attrs` |
| `s_dtd_dev_elems` | P4 | encoded | `Step_s_dtd_dev_elems` |
| `sec_E.3.1.` | P4 | encoded | `Step_sec_E.3.1.` |
| `sec_E.3.2.` | P4 | encoded | `Step_sec_E.3.2.` |
| `sec_E.4.1.` | P4 | encoded | `Step_sec_E.4.1.` |
| `sec_E.4.2.` | P4 | encoded | `Step_sec_E.4.2.` |
| `sec_E.4.3.` | P4 | encoded | `Step_sec_E.4.3.` |
| `sec_E.4.4.` | P4 | encoded | `Step_sec_E.4.4.` |
| `sec_E.5.` | P4 | encoded | `Step_sec_E.5.` |
| `a_module_XHTML_Latin_1_Character_Entities` | P4 | encoded | `Impl_a_module_XHTML_Latin_1_Character_Entities` |
| `a_module_XHTML_Special_Characters` | P4 | encoded | `Impl_a_module_XHTML_Special_Characters` |
| `a_module_XHTML_Mathematical__Greek__and_Symbolic_Characters` | P4 | encoded | `Impl_a_module_XHTML_Mathematical__Greek__and_Symbolic_Characters` |
| `a_module_XHTML_Base_Architecture` | P4 | encoded | `Impl_a_module_XHTML_Base_Architecture` |
| `a_module_XHTML_Notations` | P4 | encoded | `Impl_a_module_XHTML_Notations` |
| `a_module_XHTML_Datatypes` | P4 | encoded | `Impl_a_module_XHTML_Datatypes` |
| `a_module_XHTML_Common_Attribute_Definitions` | P4 | encoded | `Impl_a_module_XHTML_Common_Attribute_Definitions` |
| `a_module_XHTML_Qualified_Names` | P4 | encoded | `Impl_a_module_XHTML_Qualified_Names` |
| `a_module_XHTML_Character_Entities` | P4 | encoded | `Impl_a_module_XHTML_Character_Entities` |
| `a_module_Structure` | P4 | encoded | `Impl_a_module_Structure` |
| `a_module_Text` | P4 | encoded | `Impl_a_module_Text` |
| `a_module_Hypertext` | P4 | encoded | `Impl_a_module_Hypertext` |
| `a_module_Lists` | P4 | encoded | `Impl_a_module_Lists` |
| `a_module_Applet` | P4 | encoded | `Impl_a_module_Applet` |
| `a_module_Presentation` | P4 | encoded | `Impl_a_module_Presentation` |
| `a_module_Edit` | P4 | encoded | `Impl_a_module_Edit` |
| `a_module_Bi-directional_Text` | P4 | encoded | `Impl_a_module_Bi-directional_Text` |
| `a_module_Basic_Forms` | P4 | encoded | `Impl_a_module_Basic_Forms` |
| `a_module_Forms` | P4 | encoded | `Impl_a_module_Forms` |
| `a_module_Basic_Tables` | P4 | encoded | `Impl_a_module_Basic_Tables` |
| `a_module_Tables` | P4 | encoded | `Impl_a_module_Tables` |
| `a_module_Image` | P4 | encoded | `Impl_a_module_Image` |
| `a_module_Client-side_Image_Map` | P4 | encoded | `Impl_a_module_Client-side_Image_Map` |
| `a_module_Server-side_Image_Map` | P4 | encoded | `Impl_a_module_Server-side_Image_Map` |
| `a_module_Object` | P4 | encoded | `Impl_a_module_Object` |
| `a_module_Frames` | P4 | encoded | `Impl_a_module_Frames` |
| `a_module_Target` | P4 | encoded | `Impl_a_module_Target` |
| `a_module_Iframe` | P4 | encoded | `Impl_a_module_Iframe` |
| `a_module_Intrinsic_Events` | P4 | encoded | `Impl_a_module_Intrinsic_Events` |
| `a_module_Metainformation` | P4 | encoded | `Impl_a_module_Metainformation` |
| `a_module_Scripting` | P4 | encoded | `Impl_a_module_Scripting` |
| `a_module_Style_Sheet` | P4 | encoded | `Impl_a_module_Style_Sheet` |
| `a_module_Style_Attribute` | P4 | encoded | `Impl_a_module_Style_Attribute` |
| `a_module_Link` | P4 | encoded | `Impl_a_module_Link` |
| `a_module_Base` | P4 | encoded | `Impl_a_module_Base` |
| `a_module_Name_Identification` | P4 | encoded | `Impl_a_module_Name_Identification` |
| `a_module_Legacy` | P4 | encoded | `Impl_a_module_Legacy` |
| `a_module_Block_Phrasal` | P4 | encoded | `Impl_a_module_Block_Phrasal` |
| `a_module_Block_Presentational` | P4 | encoded | `Impl_a_module_Block_Presentational` |
| `a_module_Block_Structural` | P4 | encoded | `Impl_a_module_Block_Structural` |
| `a_module_Inline_Phrasal` | P4 | encoded | `Impl_a_module_Inline_Phrasal` |
| `a_module_Inline_Presentational` | P4 | encoded | `Impl_a_module_Inline_Presentational` |
| `a_module_Inline_Structural` | P4 | encoded | `Impl_a_module_Inline_Structural` |
| `a_module_Param` | P4 | encoded | `Impl_a_module_Param` |
| `a_module_Legacy_Redeclarations` | P4 | encoded | `Impl_a_module_Legacy_Redeclarations` |
| `a_normrefs` | P5 | encoded | `ReferenceList` |
| `a_inforefs` | P5 | encoded | `ReferenceList` |
| `s_req_granularity` | P5 | encoded | `DesignGoal` |
| `s_req_composibility` | P5 | encoded | `DesignGoal` |
| `s_req_easeofuse` | P5 | encoded | `DesignGoal` |
| `s_req_compatibility` | P5 | encoded | `DesignGoal` |
| `s_req_conformance` | P5 | encoded | `DesignGoal` |
| `a_acks` | P5 | recorded | J. Acknowledgements |
| `a_changes` | P5 | encoded | `EditionDelta` |

