package com.example.studyhub;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

@AnalyzeClasses(packages = "com.example.studyhub")
public class ArchitekturTests {

    @ArchTest
    static final ArchRule notizenNurOeffentlicheKursApi =
            noClasses()
                    .that()
                    .resideInAPackage("..notizen..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAnyPackage(
                            "..kurse.application..",
                            "..kurse.domain..",
                            "..kurse.infrastructure.."
                    );

    @ArchTest
    static final ArchRule domainOhneInfrastructure =
            noClasses()
                    .that()
                    .resideInAPackage("..domain..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule domainOhneSpring =
            noClasses()
                    .that()
                    .resideInAPackage("..domain..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAPackage("org.springframework..");


    @ArchTest
    static final ArchRule keineZyklen =
            slices()
                    .matching("com.example.studyhub.(*)..")
                    .should()
                    .beFreeOfCycles();

    @ArchTest
    static final ArchRule applicationOhneThymeleaf =
            noClasses()
                    .that()
                    .resideInAPackage("..application..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAPackage("org.thymeleaf..");

    @ArchTest
    static final ArchRule domainOhneServlet =
            noClasses()
                    .that()
                    .resideInAPackage("..domain..")
                    .should()
                    .dependOnClassesThat()
                    .resideInAPackage("jakarta.servlet..");
    @ArchTest
    static final ArchRule applicationOhneInfrastructure =
        noClasses()
                .that()
                .resideInAPackage("..application..")
                .should()
                .dependOnClassesThat()
                .resideInAPackage("..infrastructure..");
    @ArchTest
    static final ArchRule kurseOhneNotizen =
            noClasses().that().resideInAPackage("..kurse..")
                    .should().
                    dependOnClassesThat().resideInAPackage("..notizen..");
    @ArchTest
    static final ArchRule notizDomainOhneKurse =
            noClasses().that().resideInAPackage("..notizen.domain..")
                    .should().
                    dependOnClassesThat().resideInAnyPackage("..kurse..");
}
