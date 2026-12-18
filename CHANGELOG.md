# Changelog

## [17.0.5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v17.0.4...v17.0.5) (2026-12-18)


### Bug Fixes

* return 400 for a request body that exceeds a Jackson read limit ([#819](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/819)) ([80c2517](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/80c25176697a7119fc6909d46bc825688703466e)), closes [#818](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/818)


### Documentation

* explain why HiveMind classes are not exported ([#815](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/815)) ([1a752a1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1a752a11034bec61175ca18f4357d8b9c234f0ae))

## [17.0.4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v17.0.3...v17.0.4) (2026-12-10)


### Bug Fixes

* scan the class loader of the extension ([#812](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/812)) ([80d74e6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/80d74e66fdf0dad9e318119a7c528be48c962b29))

## [17.0.3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v17.0.2...v17.0.3) (2026-12-10)


### Bug Fixes

* **deps:** update dependency io.github.classgraph:classgraph to v4.8.201 ([#795](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/795)) ([e8e2075](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e8e2075bc5dd3749f73c7856d2431d0247e04ed0))
* keep webapp class loader out of job threads ([#807](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/807)) ([e6fbdeb](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e6fbdeb0244ca44d0a41048faa8da3fb73422a94))
* let extensions enable named settings endpoints ([#809](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/809)) ([2853c1a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2853c1af7635dcb9a9e6cb14bc0666da11a55b2d))
* stop bundling slf4j-api ([#810](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/810)) ([c0e8b69](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/c0e8b69fe688fef33ad9cef93cbce7330a21715a))
* stop readiness probe from logging Guice WARN stack traces on start ([#806](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/806)) ([c1e7e61](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/c1e7e619cbbdbd7633cbf6da9a93366cdf8dadf2)), closes [#805](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/805)

## [17.0.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v17.0.1...v17.0.2) (2026-12-10)


### Bug Fixes

* declare the Apache License 2.0 in the parent POM ([#797](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/797)) ([a275119](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a2751197da1cd86af5c88de72d9f7b9c695e6f39))
* take jackson and snakeyaml from Polarion bundles ([#802](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/802)) ([90678c9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/90678c995d7c7d4af6c829e8d14291acfbc7e50d))

## [17.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v17.0.0...v17.0.1) (2026-12-03)


### Bug Fixes

* **deps:** update mockito monorepo to v5.25.0 ([#790](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/790)) ([7c9111c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/7c9111c44b9a6343db1c07dc6693788a1f5f3c5a))
* manage the commons-logging version of Polarion ([5e1c16b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5e1c16bc4a65ba96d262b64d4c4b2261e55b3f54)), closes [#792](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/792)
* manage the commons-logging version of Polarion 2612 ([#793](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/793)) ([5e1c16b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5e1c16bc4a65ba96d262b64d4c4b2261e55b3f54))
* upload release assets only from main and release-v* ([#789](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/789)) ([6b60de7](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6b60de74057aba951443e8d759d9f73206f61feb)), closes [#788](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/788)

## [17.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.6.0...v17.0.0) (2026-12-02)


### ⚠ BREAKING CHANGES

* the profile gpg-sign is now release-sign-artifacts-with-gpg. Pass -P release-sign-artifacts-with-gpg instead of -P gpg-sign.
* extensions build against Polarion 2612 and no longer run on 2606. 2606 stays on a release-v* branch.
* generic no longer provides the central-publishing profile, and its distributionManagement points at the public JFrog repository. An extension that publishes to Maven Central declares central-publishing-maven-plugin in its own POM (see the README). Extensions resolve generic from

### Features

* build against Polarion 2612 ([#779](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/779)) ([4408de5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/4408de533d09699eec32123c4df0bdcb2cc4f18a)), closes [#775](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/775)
* build against Polarion 2612 ([#786](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/786)) ([0b70612](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0b7061212e379eca461bf7f4c486925e2f3428af)), closes [#775](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/775)
* rename the release profile and skipJsTests ([#784](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/784)) ([9bd943d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9bd943d48b01b599e6abd8633a7a9f02f6e40065)), closes [#682](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/682)


### Build System

* clean up the POM after the move to JFrog ([#778](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/778)) ([39ffb4e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/39ffb4e6c8e11fd643a0426690a69d56bcde2c37)), closes [#777](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/777)

## [16.6.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.5.0...v16.6.0) (2026-12-02)


### Features

* **ci:** release to the public JFrog repository instead of Maven Central ([#770](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/770)) ([b99b533](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b99b533055e490b1754eae5d71c2cff8505f273e))

## [16.5.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.4.0...v16.5.0) (2026-12-01)


### Features

* add PolarionCollectionExecutor to read a document the way a colection shows it ([#756](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/756)) ([de36eb0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/de36eb039a5388c722a41759b688361fa633729a)), closes [#755](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/755)
* map PermissionDeniedException to HTTP 403 ([#748](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/748)) ([cf0b6e8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/cf0b6e8b5c17e37dd2ee724c6612ee8052fe91bf)), closes [#747](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/747)


### Bug Fixes

* **deps:** update dependency com.fasterxml.jackson.module:jackson-module-jaxb-annotations to v2.22.4 ([#742](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/742)) ([2a6e15d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2a6e15ddb1c39bf06404b27890e54ae8fd6861af))
* **deps:** update dependency com.fasterxml.jackson.module:jackson-module-jaxb-annotations to v2.23.0 ([#753](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/753)) ([b81dbc8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b81dbc860a5c642d0ef9005fb86eb720ad010ec0))
* **deps:** update dependency com.google.re2j:re2j to v1.9 ([#773](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/773)) ([03951d9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/03951d9d362de7ffdd601f6085bcf2bf6dc3d929))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.200 ([#752](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/752)) ([b0488e6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b0488e6c5996af2285c88e086fa3f38e2f89bb84))
* **deps:** update dependency io.swagger.core.v3:swagger-maven-plugin-jakarta to v2.2.56 ([#761](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/761)) ([906beaf](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/906beaf2667d5f08e946ce74e4aafafcd84b6a78))
* **deps:** update dependency org.apache.maven.plugins:maven-surefire-plugin to v3.6.1 ([#743](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/743)) ([7a1ddd0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/7a1ddd0f339f0722d9e0c0a744d62f2289adb2e4))
* **deps:** update dependency org.jacoco:jacoco-maven-plugin to v0.8.16 ([#749](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/749)) ([7850730](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/785073065f2c15a2dadd70b9baabe77917d8f673))
* **deps:** update dependency org.sonarsource.scanner.maven:sonar-maven-plugin to v5.9.0.7382 ([#760](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/760)) ([26114f6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/26114f6635874873948a54fd49b9ba0401d988a4))
* **deps:** update swagger.version to v2.2.56 ([#762](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/762)) ([6fdbcce](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6fdbcce339bf05e4ef2131ec878689a3b777ee7b))
* fix CodeQL findings ([#764](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/764)) ([bae3f1c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/bae3f1cce2313f400dcc3ea12ed136cdefe0d02b))
* keep the class loader of execute() open ([#766](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/766)) ([8bee0e1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8bee0e19ca39c0331c5a188a768dbb6ba73fa9b4)), closes [#765](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/765)
* rethrow the runnable's own exception from BundleJarsPrioritizingRunnable ([#758](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/758)) ([e5ee6be](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e5ee6be57c746d93cc78abc6321f2eeba63284e7)), closes [#757](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/757)

## [16.4.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.3.0...v16.4.0) (2026-10-26)


### Features

* add a shared bulk export widget ([#740](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/740)) ([2f45c59](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2f45c594576a9d26ef091156ddbd3bb192709c8f)), closes [#739](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/739)


### Bug Fixes

* **deps:** update dependency io.github.classgraph:classgraph to v4.8.199 ([#732](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/732)) ([1db142c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1db142c5c19e8b88990aa924aaccec8a2399ba89))
* **deps:** update mockito monorepo to v5.24.0 ([#735](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/735)) ([f2fa9e0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f2fa9e0380363b37fcf7ed9df7afff39d1144a8d))

## [16.3.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.2.0...v16.3.0) (2026-10-16)


### Features

* run workflow action for a directly written status ([#724](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/724)) ([a3b12ff](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a3b12ff681c2d5eb171198d407f97e5b561f7a8c)), closes [#720](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/720)
* validate dependencies between enum fields ([#723](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/723)) ([5a2e17c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5a2e17c0ca33cae66d3df19b34484aa6ddc23d7c)), closes [#719](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/719)


### Bug Fixes

* **deps:** update dependency ch.sbb.maven.plugins:markdown2html-maven-plugin to v1.8.0 ([#728](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/728)) ([05b117b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/05b117b000228bc4cdcbe76b993e854cc44fe8ea))
* **deps:** update dependency com.fasterxml.jackson.module:jackson-module-jaxb-annotations to v2.22.3 ([#711](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/711)) ([0ecd54d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0ecd54d366fb05f984fb36ddd8c6c28594236378))
* **deps:** update dependency com.intechcore:polarion-compatibility-maven-plugin to v0.1.3 ([#714](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/714)) ([9d8ea01](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9d8ea01372c95ec9e9bc2c90f1aa83b843160b1f))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.196 ([#712](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/712)) ([ae43e6d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/ae43e6d82a3fa444b3bc742da4e284dc0005a12f))
* **deps:** update dependency io.github.grigoriev:pre-commit-run-maven-plugin to v1.1.0 ([#729](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/729)) ([5ba7aa0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5ba7aa098c1ff09e878ac31b29754a01e2187b24))
* keep the sign of a currency value ([#722](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/722)) ([deefd8b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/deefd8bb173202cf47e4767b7fdf1f1f8510dbf9))
* publish to Maven Central with Maven 3.10 ([#725](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/725)) ([99f163c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/99f163cb46d618a2ab3b949cc2c321824ab04628))

## [16.2.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.1.0...v16.2.0) (2026-09-30)


### Features

* Add asynchronous job handling framework ([#709](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/709)) ([7c8256c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/7c8256c1b6479f267a0567d1ccea149786d3da6d))


### Bug Fixes

* **deps:** update dependency io.github.classgraph:classgraph to v4.8.195 ([#702](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/702)) ([dd7e440](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/dd7e4401c4e3e9508b65109f369341a25b63d33e))
* **deps:** update dependency org.apache.maven.plugins:maven-compiler-plugin to v3.16.0 ([#697](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/697)) ([53d498c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/53d498c740ef3a7f0cebe27e8b686b445119faa2))
* **deps:** update dependency org.apache.maven.plugins:maven-install-plugin to v3.2.0 ([#704](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/704)) ([a07ee71](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a07ee7112c938634f9447c73098849df2bd5e636))
* **deps:** update dependency org.apache.maven.plugins:maven-surefire-plugin to v3.6.0 ([#705](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/705)) ([135fb00](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/135fb00fe1d8f17d651c60e73c38ec8adc2a7458))
* **deps:** update dependency org.sonarsource.scanner.maven:sonar-maven-plugin to v5.8.0.7211 ([#706](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/706)) ([a52425e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a52425ecfdcd6b93fd4dd319b73a406ab27a5b52))
* silence two build warnings from the parent pom ([#708](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/708)) ([2706ab3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2706ab34f4a5d9119566bd1ea7878a04e8f568f5)), closes [#707](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/707)

## [16.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v16.0.0...v16.1.0) (2026-09-04)


### Features

* add LuceneUtils for assembling Lucene queries ([#691](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/691)) ([ebb0aa3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/ebb0aa3d30e84ad8ed58255c4bbe16f3dc7c9e2b)), closes [#690](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/690)
* manage the polarion compatibility plugin ([#688](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/688)) ([de8437c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/de8437cb8eef83f99864eb78127ed56a08b28b3c))


### Bug Fixes

* **deps:** update dependency com.intechcore:polarion-compatibility-maven-plugin to v0.1.2 ([#694](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/694)) ([fbccdd4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/fbccdd4932cb82bd899d124b36edac066ec5da0f))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.193 ([#685](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/685)) ([e192218](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e192218302720494a7a50a8b8a3cc2ad5e18fb97))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.194 ([#686](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/686)) ([2af9c5c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2af9c5c44f5ab68dc01ce8a43540f9fa4c7ae315))
* **deps:** update dependency io.swagger.core.v3:swagger-maven-plugin-jakarta to v2.2.55 ([#692](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/692)) ([6a71220](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6a7122091a46c146991865a089c88db104f7911c))
* **deps:** update swagger.version to v2.2.54 ([#679](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/679)) ([39dd880](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/39dd880ed89ea536fe5790dece2f69012ce904b8))
* **deps:** update swagger.version to v2.2.55 ([#693](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/693)) ([995d746](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/995d746e0be48d762b26bd01ccf246ec5376f9f8))

## [16.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.11.0...v16.0.0) (2026-08-21)


### ⚠ BREAKING CHANGES

* /polarion/<extension>/ui/generic/* is no longer a route into generic.app.jar. Such a request is answered from the extension's own webapp, which is a 404 for these paths.
* /ui/generic/{js,css}/* no longer serves the dropdown chain or the control stylesheets. A consumer that still fetches them gets a 404 at runtime, not a build failure.
* css/tables.css and css/configurations.css are gone. A page that links either from /polarion/<ext>/ui/generic/css/ 404s; import react-sbb-polarion's style.css instead, which carries both.
* an extension built against this version can no longer fetch /polarion/<ext>/ui/generic/js/dle-toolbar-starter.js, /ui/generic/css/dle-toolbar.css or /ui/generic/js/modules/BreadcrumbBridge.js. Deployed extensions are unaffected, since each serves the generic.app jar it was built with; only a rebuild against this version needs the RSP-based replacements.
* the pages under /polarion/<ext>/common/jsp/ are gone.
* remove deprecated UI components ([#655](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/655))
* a consumer that does not override markdown2html-maven-plugin.failOnError starts failing its build on a conversion error that was silent before.
* the polarion2606 profile no longer exists. Consumers should drop `-P polarion2606` from .mvn/maven.config; a leftover flag produces a Maven warning, not an error.

### Features

* drop the polarion2606 profile ([#623](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/623)) ([7894940](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/7894940a8e2ce8a716f876f715ea85910ae0d41a)), closes [#621](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/621)
* remove breadcrumbs and toolbars ([#664](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/664)) ([a05c872](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a05c8724525e23fe27e6636a9d55c2a0de520e30))
* remove deprecated UI components ([#655](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/655)) ([8426869](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8426869f0c756ff98f7177e7e19255993409c90a))
* remove every front-end asset from the webapp ([#671](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/671)) ([d3892b3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d3892b380831449c17ef0dd3cf6ee44ebdda3591))
* remove tables.css and configurations.css ([#670](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/670)) ([9351112](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/93511124ea37de13725800c1d2b75fb0aa069b71))


### Bug Fixes

* **deps:** update dependency io.github.classgraph:classgraph to v4.8.190 ([#665](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/665)) ([698d0a5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/698d0a56c9d3bf008bb0adaf55a13d18a8446966))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.191 ([#666](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/666)) ([2d48baa](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2d48baac369f7b76c9d3a9dbd47752f283c86fbc))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.192 ([#668](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/668)) ([c9cf114](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/c9cf114d262b7aac8af516cbed4a46c949050920))
* **deps:** update jersey monorepo to v3.1.12 ([#659](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/659)) ([d06bf85](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d06bf8553298312395f5ad91097f24f0dcd964d3))
* require bundle jakarta servlet api ([#660](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/660)) ([98a4194](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/98a4194960eba115b963319114ec847f19a23194)), closes [#650](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/650)


### Miscellaneous Chores

* default markdown2html failOnError to true ([#658](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/658)) ([300e5a5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/300e5a54b0a866e15b3087def252aaab6ce435bb)), closes [#654](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/654)


### Code Refactoring

* drop the generic/ path from GenericUiServlet ([#676](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/676)) ([184c598](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/184c598367c832487859291624ba286fcabc6304))

## [15.11.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.10.1...v15.11.0) (2026-08-12)


### Features

* add /internal/disclaimer endpoint ([#640](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/640)) ([b3db990](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b3db99009c057f37c68876cc5e68dbacf2be83af))
* expose rich text detection on FieldMetadata ([#644](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/644)) ([9b9d3ea](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9b9d3eacc4cdd466aba2c929980c7c054fae8f12)), closes [#643](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/643)


### Bug Fixes

* **deps:** update dependency io.github.classgraph:classgraph to v4.8.186 ([#625](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/625)) ([d98494e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d98494e38c6d92cc52b4df6ea8962c7a4257b69c))
* **deps:** update dependency io.github.classgraph:classgraph to v4.8.189 ([#645](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/645)) ([6eb61f4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6eb61f4a0a99bc4f3a8caaeb391387f1c4bbff23))
* **deps:** update swagger.version to v2.2.53 ([#637](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/637)) ([89aa877](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/89aa877e83d0b19a6e1c8e5151e46f0ca11b7de8))
* ensure deterministic authentication-before-authorization filter … ([#647](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/647)) ([30d4254](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/30d42547b86cf190a6e7c58f9a847f08cb212ba0)), closes [#646](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/646)
* GenericUiServlet returns 500 instead of 404 for a missing generi… ([#649](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/649)) ([8318672](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8318672f61e40c551db9360f8d7c200f041a6be4))
* GenericUiServlet returns 500 instead of 404 for a missing generic resource ([8318672](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8318672f61e40c551db9360f8d7c200f041a6be4)), closes [#648](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/648)
* pin jakarta.annotation so filter @Priority takes effect ([#651](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/651)) ([fe223ed](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/fe223ed14db5811ab76812c6916c09a09cba2937))

## [15.10.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.10.0...v15.10.1) (2026-07-30)


### Bug Fixes

* hide internal roles endpoint from the OpenAPI spec ([#617](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/617)) ([a043137](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a043137389d3a1cfb1ef554324043f32b7cd9f9e))

## [15.10.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.9.0...v15.10.0) (2026-07-28)


### Features

* share the role-based authorization pieces ([#614](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/614)) ([55ecfb7](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/55ecfb7e1db5d05bb60d0451d832d8db84b2d37b))

## [15.9.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.8.1...v15.9.0) (2026-07-28)


### Features

* let a build ignore an npm user config it cannot fix ([#611](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/611)) ([1ec01d0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1ec01d0463f58dee55c9c7d76a92933aaf0803c2))

## [15.8.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.8.0...v15.8.1) (2026-07-27)


### Bug Fixes

* **deps:** update dependency io.github.classgraph:classgraph to v4.8.185 ([#608](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/608)) ([c2a1790](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/c2a179084305254c600ed0c1c1ab85ac151c84a4))
* move jsdom to 30 and the undici override to 8.7.0 ([#606](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/606)) ([945a8ca](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/945a8ca2df11bb2ef30bebb2728a43b734435f09))

## [15.8.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.7.0...v15.8.0) (2026-07-27)


### Features

* share the Vite/React UI build and free extensions from the -admin webapp ([#601](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/601)) ([6c9d270](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6c9d270d429530509f5438b82f8ad3b3208b034f))

## [15.7.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.6.0...v15.7.0) (2026-07-24)


### Features

* add rich page toolbar target to DLE engine ([#587](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/587)) ([37b99fc](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/37b99fccca680620ab45727f19f357b7d8c8c1c0)), closes [#582](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/582)
* move shared DLE toolbar CSS into generic, fix button symmetry ([#594](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/594)) ([8f51e0a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8f51e0abf44bfe7afb64b84f7f229df70125d71e)), closes [#593](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/593)
* support disabling injected toolbar buttons (permission-gated) ([#596](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/596)) ([9ef836b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9ef836b7ea21f68b250c861ade695ab73fc9f258)), closes [#595](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/595)


### Bug Fixes

* keep injected DLE toolbar buttons in configured order ([#592](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/592)) ([9eb65db](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9eb65db2124ef4d32a69648ebc576e492d06a7c5)), closes [#591](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/591)

## [15.6.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.5.0...v15.6.0) (2026-07-23)


### Features

* new extension information endpoints ([#584](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/584)) ([b68552d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b68552d13c3b26558fd6e5f21e06a6cd0a4e836c)), closes [#583](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/583)

## [15.5.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.4.2...v15.5.0) (2026-07-15)


### Features

* add icons to chips of selected options in multiselection dropdown ([#572](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/572)) ([bd5ce0e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/bd5ce0ee3bda6943f2e148aa81a819fbbe00d1b1))
* add shared StylePackageWeights admin component ([#569](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/569)) ([a329f08](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a329f08751f175e388491cc7c7e3f25602057f0d))


### Bug Fixes

* defer form extension registration until Guice platform is ready ([#573](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/573)) ([3788c84](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3788c8489fa44e03922bf1f78cb099c77363b05b)), closes [#571](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/571)

## [15.4.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.4.1...v15.4.2) (2026-07-14)


### Bug Fixes

* ensure admin action buttons and alerts render with correct tokens ([#565](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/565)) ([0474131](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0474131a3ca323f8a57d2849814f429850582f29)), closes [#564](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/564)

## [15.4.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.4.0...v15.4.1) (2026-07-13)


### Bug Fixes

* align XSRF token validation with Polarion 2606 layout([#559](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/559)) ([d3e885c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d3e885c60b0e667a0b0cb052327bb6cc19ffa4ab)), closes [#558](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/558)

## [15.4.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.3.3...v15.4.0) (2026-07-13)


### Features

* add shared tabs component with styling and icons ([#554](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/554)) ([f72eead](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f72eead8a779934c6a44ad09ecbaf1537d4d6c9f)), closes [#536](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/536)

## [15.3.3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.3.2...v15.3.3) (2026-07-13)


### Bug Fixes

* extract alert styles into injectable alerts.css ([#550](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/550)) ([0599ada](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0599adac1705f85b9c28d9efd8e9dbf82e4c8ca6)), closes [#549](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/549)

## [15.3.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.3.1...v15.3.2) (2026-07-10)


### Bug Fixes

* unify color input styling with shared control system ([#544](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/544)) ([089c4b0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/089c4b0756b07b8e1641faa7fd428f8915f3b6e6)), closes [#543](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/543)
* update button icon alignment for consistency ([#541](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/541)) ([ead967b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/ead967be3ebebed3931766076828029c4692164a)), closes [#540](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/540)

## [15.3.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.3.0...v15.3.1) (2026-07-10)


### Bug Fixes

* enhance checkbox styles for indeterminate and disabled states ([#511](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/511)) ([adcae0a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/adcae0a158e745eacb6fd6b121e96e5a297be5b6)), closes [#510](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/510)
* prevent lingering focus ring on dropdown trigger after selection ([#533](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/533)) ([cb72313](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/cb7231384941bd767fa3588b0a5d0d93cd7619af))
* replace checkbox images with inline SVG data URIs ([#514](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/514)) ([5edb517](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5edb5170f0527fb073288848da46f11a3d96cea6)), closes [#513](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/513)
* replace remaining raster gif button icons with token driven SVGs ([#538](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/538)) ([1561875](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1561875afe4d36644d71f54fe0c0857d3ef46bb1)), closes [#529](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/529)
* unify button styles into a shared token-driven system ([#521](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/521)) ([f9eda7e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f9eda7e37704203e23a35e817872ceea81354ae8)), closes [#520](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/520)

## [15.3.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.2.1...v15.3.0) (2026-07-07)


### Features

* add editable free-text mode to searchable dropdown ([#502](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/502)) ([2d44404](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2d44404d1ac6bbd38bf84eea6144aa254e543045)), closes [#501](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/501)
* add optional icon background support in searchable dropdown ([#500](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/500)) ([8ea1034](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8ea103451101ab23ad34dcaa41dd48adda97ca49)), closes [#499](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/499)
* add shared BreadcrumbBridge module ([#506](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/506)) ([f0f25d6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f0f25d625548f2279e222b1f5ddc6ea0a17fc7da)), closes [#503](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/503)
* add shared styling for data tables and loading spinner ([#508](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/508)) ([7bddd3e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/7bddd3e8830d3d00ca5e34d827a3eee4828d6f54)), closes [#505](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/505)
* introduce control design tokens for consistent styling ([#498](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/498)) ([9796014](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9796014d62239cc03f2c9ac91489855471548574)), closes [#497](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/497)
* unify duplicated form controls across extensions ([#507](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/507)) ([f635c04](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f635c04564b4cedd656f0197d712bb1d3c18f8f8)), closes [#504](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/504)


### Bug Fixes

* admin-page UI polish (row centering, role pickers, shared modal) ([#493](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/493)) ([59bfb76](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/59bfb760d79aba4af17b166ec953b0ce3e2ab880)), closes [#492](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/492)
* soft hover/focus shadow to inputs and comboboxes ([#495](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/495)) ([08a7709](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/08a7709c4b4fde93c63c90f25d1b90e5d3030499))

## [15.2.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.2.0...v15.2.1) (2026-07-03)


### Bug Fixes

* inject shared control CSS for consistent styling across components ([#490](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/490)) ([53d907b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/53d907b8ff99dd6e16bdd8fc1906075351b1e691)), closes [#489](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/489)
* reflect native select state on searchabledropdown disabled options a11y ([#486](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/486)) ([2d8a618](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2d8a6182774e82bfdb6852d42b29208be0d0b392)), closes [#485](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/485)

## [15.2.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.1.0...v15.2.0) (2026-07-02)


### Features

* single shared dropdown component ([#479](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/479)) ([08257c6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/08257c6b2946b85bb744dc91c2e55b2576399433)), closes [#478](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/478)


### Bug Fixes

* add allowEmpty option to SearchableDropdown ([#482](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/482)) ([b461aa5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b461aa5e753bf0132a0b2ffecfa09090b630a672)), closes [#478](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/478)
* **deps:** update swagger.version to v2.2.52 ([#473](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/473)) ([e947169](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e947169549a3b4885b6e439f842a7f9c7ee4b118))

## [15.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.0.1...v15.1.0) (2026-06-23)


### Features

* add universal self-healing DLE-toolbar button injector ([#467](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/467)) ([cf55a98](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/cf55a981537bc39792278c1f9206f52256c8a51e)), closes [#466](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/466)
* implement Polarion 2606 themed checkbox styles ([#465](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/465)) ([fcf3cc5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/fcf3cc570ecc58cc1d4b2ff9dcdf773ffbb69d3d)), closes [#464](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/464)


### Bug Fixes

* **deps:** update swagger.version to v2.2.51 ([#458](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/458)) ([fcb87ef](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/fcb87ef34b677380db6df73f4639f41843fd22a9))
* ensure stable button ordering in DLE-toolbar injector ([#468](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/468)) ([d4889b7](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d4889b7660b5af5224ccb4fabb664069cc844b9b)), closes [#466](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/466)

## [15.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v15.0.0...v15.0.1) (2026-06-08)


### Bug Fixes

* update commons-logging version to 1.3.6 ([#452](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/452)) ([0c1628e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0c1628e68b03c71fe1b7d6252e1e1882a3071aa7)), closes [#428](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/428)

## [15.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.6...v15.0.0) (2026-06-08)


### ⚠ BREAKING CHANGES

* Polarion 2606 support ([#437](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/437))

### Features

* Polarion 2606 support ([#437](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/437)) ([6729e77](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6729e77ca1223805d065e32e3b9c4192abb2c65c)), closes [#428](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/428)

## [14.1.6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.5...v14.1.6) (2026-06-08)


### Bug Fixes

* make CodeQL recognize path-traversal sanitizer in GenericUiServlet ([#444](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/444)) ([3bc53f6](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3bc53f653bb4eec1499475c306d9f8408ba39d19))
* SAXParseException: An invalid XML character (Unicode: 0x0) was f… ([#442](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/442)) ([3fc88d1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3fc88d166cb38f26561688c9bae28accf9522d59))
* SAXParseException: An invalid XML character (Unicode: 0x0) was found in the element content ([3fc88d1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3fc88d166cb38f26561688c9bae28accf9522d59)), closes [#441](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/441)

## [14.1.5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.4...v14.1.5) (2026-06-02)


### Bug Fixes

* fix logic checking if path traversal exists in resource request ([#433](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/433)) ([46b1ee9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/46b1ee9674760c62681b6df1baf653b77d6e8c22))

## [14.1.4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.3...v14.1.4) (2026-05-19)


### Bug Fixes

* **ci:** deploy test-jar to Maven Central ([#423](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/423)) ([da8e1d4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/da8e1d482af583d140bc9d6a95f22075c43bfc17))

## [14.1.3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.2...v14.1.3) (2026-05-18)


### Bug Fixes

* align deploy job and RELEASE.md with actual no-GH-Packages behavior ([#407](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/407)) ([36881ec](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/36881ecd2a1e21f53a571c6008a62823558391ed))
* **deps:** update swagger.version to v2.2.46 ([837a849](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/837a849999d313b1b9d791ad32a23cee5779166d))
* **deps:** update swagger.version to v2.2.47 ([1bac0e4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1bac0e4124c39b5f29c108ef26a260aff7d9fce7))
* **deps:** update swagger.version to v2.2.48 ([2f9c794](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2f9c7945667c0355054f62e6b32c9cfd60a9ad1a))
* **deps:** update swagger.version to v2.2.49 ([616e786](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/616e786b5799b47d1f6b49da816a3ccde3d795a4))
* **deps:** update swagger.version to v2.2.50 ([#417](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/417)) ([60f75e4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/60f75e42cba9586bdb757aad27633c82b93069d8))
* fix NPE in StringCSVToListConverter ([#414](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/414)) ([4f1e56a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/4f1e56ae18835ba23d1301ea1acbc826f5d15f91))
* resolve jar file paths with unencoded characters in GenericUiServlet ([#413](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/413)) ([413265e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/413265e701492563831a362bc64d3b088190aa70)), closes [#412](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/412)
* **security:** reject path traversal in GenericUiServlet ([#408](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/408)) ([e475b47](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e475b471d424ee7f43bd7ede8733e4d18d12c1ce))


### Documentation

* update README to clarify REST architecture and security models for internal and API endpoints ([#402](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/402)) ([1c59f47](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1c59f470663c45570910aa560894687ecc03818e)), closes [#400](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/400)

## [14.1.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.1...v14.1.2) (2026-04-01)


### Bug Fixes

* methods getGeneralFields/getCustomFields return items containing wrong enum options list ([11c835d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/11c835de305e1ddbcf152604b6fe2d052ab786a8)), closes [#395](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/395)
* methods getGeneralFields/getCustomFields return items containing… ([#396](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/396)) ([11c835d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/11c835de305e1ddbcf152604b6fe2d052ab786a8))

## [14.1.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.1.0...v14.1.1) (2026-03-27)


### Bug Fixes

* add support for `.txt` file content type handling in `GenericUiServlet` ([#392](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/392)) ([13acdd1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/13acdd1ac4982e5521aaff19b3b025c82e78671d)), closes [#391](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/391)
* **deps:** update swagger.version to v2.2.43 ([0a12d34](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0a12d345a52d191fc6abcc01842113a071e0166e))
* **deps:** update swagger.version to v2.2.44 ([696f79a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/696f79a63b05b23571a6d257e141669102803a3e))
* **deps:** update swagger.version to v2.2.45 ([592d0a0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/592d0a0c4b3896f9025dc8f9a4582e3e7779e9d8))
* move error logging inside exception handling to ensure it runs reliably ([#390](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/390)) ([476fbf2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/476fbf207839141d1a06d1c4876b52896498ead4)), closes [#389](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/389)

## [14.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v14.0.0...v14.1.0) (2026-02-19)


### Features

* add support for OSGi manifest generation and extend `pom.xml` configuration ([#384](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/384)) ([6242c62](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6242c62ef517c3131b876e680f5b025b60026e26)), closes [#383](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/383)


### Bug Fixes

* add SingletonBindingFeature to support @Singleton annotations in generic REST app ([#381](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/381)) ([b53fbc8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b53fbc8a746ad93b51e19554e337ad0fcf9f67ba)), closes [#380](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/380)

## [14.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v13.2.1...v14.0.0) (2026-02-16)


### ⚠ BREAKING CHANGES

* move controller singleton creation to class registration and add `@Singleton` annotations ([#377](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/377))

### Features

* move controller singleton creation to class registration and add `@Singleton` annotations ([#377](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/377)) ([6658fef](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6658fef560d75027aa84175fe7f1210b47812a31)), closes [#366](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/366)

## [13.2.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v13.2.0...v13.2.1) (2026-02-02)


### Bug Fixes

* Add searchable dropdown CSS and fix events race condition ([#373](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/373)) ([14c1879](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/14c18797c6c850003604749ca57a35272c37cc46)), closes [#370](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/370)

## [13.2.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v13.1.0...v13.2.0) (2026-01-30)


### Features

* add onStart lifecycle method to the bundle activator ([#364](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/364)) ([6235c75](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6235c75eca627ead56f00c2b49a7af44e6a5c75e)), closes [#363](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/363)
* Add searchable dropdown JS-component ([#371](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/371)) ([61950b9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/61950b93b30fcac0828d99b49ff26253ec670115))
* exception mapper for UnauthorizedException ([#369](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/369)) ([0b13e17](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0b13e1751aa99328dfdf30967c96394971ca1185)), closes [#367](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/367)


### Bug Fixes

* **deps:** update swagger.version to v2.2.42 ([25ad644](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/25ad64409f77f955d9f39c31e48870502c88ec10))

## [13.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v13.0.0...v13.1.0) (2026-01-08)


### Features

* add duplicate setting name detection and conflict handling ([#359](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/359)) ([85d79f3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/85d79f3e4a9aedfba377e5c0acde5e44e8eef871)), closes [#358](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/358)

## [13.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v12.1.0...v13.0.0) (2026-01-01)


### ⚠ BREAKING CHANGES

* polarion 2512 support ([#346](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/346))

### Features

* polarion 2512 support ([#346](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/346)) ([9f7d62b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9f7d62b029b33596ab147f1ce92110d12537e9b1)), closes [#344](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/344)


### Bug Fixes

* settings contain extra newlines when deserialized from imported … ([#354](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/354)) ([57ea9a8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/57ea9a89434d0c594581fdf383578f66df83e9ee))
* settings contain extra newlines when deserialized from imported SVN data ([57ea9a8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/57ea9a89434d0c594581fdf383578f66df83e9ee)), closes [#353](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/353)

## [12.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v12.0.0...v12.1.0) (2025-12-16)


### Features

* add caching mechanism for `BundleJarsPrioritizingRunnable` execution ([#349](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/349)) ([bdcfcfe](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/bdcfcfe4f6b7bcb1d14edd11ac006101e002af41)), closes [#347](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/347)
* add ExecutionProfiler utility with timing and reporting capabilities ([#350](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/350)) ([28eefbc](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/28eefbc6bc2fc1dfcf91f4772f0ee50d1d7e72d5)), closes [#348](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/348)
* add groovy-maven-plugin for openapi.json formatting ([#342](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/342)) ([cd1be67](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/cd1be677f1f46f0417a6736b2e273b981b2a7022)), closes [#341](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/341)

## [12.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v11.3.0...v12.0.0) (2025-11-25)


### ⚠ BREAKING CHANGES

* remove scope-agnostic settings and related controller ([#337](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/337))

### Code Refactoring

* remove scope-agnostic settings and related controller ([#337](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/337)) ([b9fce9b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b9fce9b03f553d43c352c009a0db88fcd9cb2581)), closes [#336](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/336)

## [11.3.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v11.2.0...v11.3.0) (2025-10-24)


### Features

* introduce OpenApiController extending SwaggerDefinitionController ([#331](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/331)) ([5a1f969](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5a1f969e8675212a310aa21b094822c33360da77)), closes [#330](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/330)

## [11.2.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v11.1.0...v11.2.0) (2025-09-30)


### Features

* utility for isolated libraries execution ([#325](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/325)) ([5cf5d6b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5cf5d6b7d67c13c5c517a03c6b62d676066a4585)), closes [#324](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/324)

## [11.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v11.0.2...v11.1.0) (2025-09-23)


### Features

* add PolarionBaselineExecutor with baseline execution handling and tests ([#322](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/322)) ([9e083e3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9e083e3052bf4b64f2a6793c1ff1602a810c6724))
* allow GenericNamedSettings to overwrite handleMissingValue ([#320](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/320)) ([2a5d217](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2a5d21742f247dfd8dcfc9790e222175113f15c7))

## [11.0.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v11.0.1...v11.0.2) (2025-07-24)


### Bug Fixes

* cannot find subclasses using ContextUtils.findSubTypes ([#312](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/312)) ([8089692](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8089692dcbf210438ac27c2b5a4911da00d74285)), closes [#311](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/311)

## [11.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v11.0.0...v11.0.1) (2025-07-01)


### Bug Fixes

* remove test skipping from Maven deploy command ([#307](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/307)) ([127ba93](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/127ba9312e61706a59e1327cdd0dd31e682e9972)), closes [#306](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/306)

## [11.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v10.1.0...v11.0.0) (2025-07-01)


### ⚠ BREAKING CHANGES

* polarion 2506 support ([#298](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/298))

### Features

* do not implicitly persist Default settings during read operations ([#303](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/303)) ([15d7f8d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/15d7f8d553cfa2cf13c1875b8c0b361711cd0581)), closes [#302](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/302)
* enhance Maven build workflow with caching and artefact management ([#301](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/301)) ([90257f9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/90257f9639632ab0f8804bf40e14bd4f3bf9c500))
* polarion 2506 support ([#298](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/298)) ([1df9eb8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1df9eb8ed42bcf9f0177f3a3d5c3409cacf55dd3))


### Bug Fixes

* sonarcloud quality gate ([#296](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/296)) ([380aaf9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/380aaf97a3f112076cbe1ad0201c6473134736aa))

## [10.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v10.0.0...v10.1.0) (2025-06-02)


### Features

* pull read-only attribute of a field ([#291](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/291)) ([19ffa8f](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/19ffa8fc575c6d95da305fc013d3beb49fccb5ff))


### Bug Fixes

* ContextUtils search only for files skipping bundleresource:// paths ([#293](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/293)) ([29004a0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/29004a0adf70c1f89aadeecda3052ef2f49c6627)), closes [#286](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/286)

## [10.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v9.1.1...v10.0.0) (2025-06-02)


### ⚠ BREAKING CHANGES

* **deps:** update Maven distribution management to use central repository ([#288](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/288))

### Miscellaneous Chores

* **deps:** update Maven distribution management to use central repository ([#288](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/288)) ([d33ec18](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d33ec1857183dd449965aa9f134bfada6167dc27))

## [9.1.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v9.1.0...v9.1.1) (2025-05-22)


### Bug Fixes

* fix transaction mocks for TransactionalExecutor ([#282](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/282)) ([fb40581](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/fb40581234b07498dff98b7efb97cee3e1147cd7))
* fixed downloading blob file inside iframe ([#284](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/284)) ([e5ba3e5](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e5ba3e53d7a2f86d79c23d274f90d8eee9655ead)), closes [#281](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/281)

## [9.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v9.0.1...v9.1.0) (2025-05-19)


### Features

* Introduced new annotation based property mapping scanner ([#273](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/273)) ([8ca0cf3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8ca0cf3718a7f43f26e7cc90cd12da881c6eca10))
* Introduced new annotation based property mapping scanner that uses annotations to detect value, defaultValue, and description getter methods in extensions. The old method naming convention is still supported, but now treated with lower priority. ([8ca0cf3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8ca0cf3718a7f43f26e7cc90cd12da881c6eca10)), closes [#266](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/266)
* Provide icon URLs for enum options ([#275](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/275)) ([bf7eb72](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/bf7eb72b00aab6ff1a2cf8b81958b9ac05735a15))

## [9.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v9.0.0...v9.0.1) (2025-05-08)


### Bug Fixes

* unable to initialize extension without declared ExtensionBundleA… ([#268](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/268)) ([791c0d3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/791c0d3304399c4acf2917775872352267618645))
* unable to initialize extension without declared ExtensionBundleActivator ([791c0d3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/791c0d3304399c4acf2917775872352267618645)), closes [#267](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/267)

## [9.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v8.1.1...v9.0.0) (2025-05-06)


### ⚠ BREAKING CHANGES

* change the way of form-extensions registering ([#262](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/262))

### Features

* change the way of form-extensions registering ([#262](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/262)) ([d6b4345](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d6b4345ea00bdc11a0bf2e205c88a8803297a878)), closes [#261](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/261)

## [8.1.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v8.1.0...v8.1.1) (2025-04-15)


### Bug Fixes

* **deps:** update dependency com.google.re2j:re2j to v1.8 ([#250](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/250)) ([1656844](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/1656844a01b82e019e8f7abd0a1066c45bf104ad))
* Link color to simulate Polarion style ([#247](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/247)) ([3eb9155](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3eb9155403c09ef2661283368859d52fb86c3666))

## [8.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v8.0.0...v8.1.0) (2025-03-04)


### Features

* Add Polarion status provider and maven resource filtering  ([#241](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/241)) ([17808c2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/17808c28e1e1f8f1e5e23cc6d1d3c0e1474bdaa7))
* JS modules alternatives for currently existing JS entities ([#245](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/245)) ([6f7a17b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6f7a17b51c29916cbdb65cfd562ef494bdcccf7a))

## [8.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.7.0...v8.0.0) (2024-12-19)


### ⚠ BREAKING CHANGES

* polarion2410 support ([#211](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/211))

### Features

* extensions for unit tests ([#231](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/231)) ([66cbed7](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/66cbed71e8fec42abf65734399bf14d2d0303138)), closes [#220](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/220)
* polarion2410 support ([#211](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/211)) ([e3d2617](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e3d2617f23f1b23cd59e3a5cad02bee19636cc15)), closes [#206](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/206)
* README.md updated ([#234](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/234)) ([6dea086](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6dea0861dc15c41c6ab541ec1107aae41173fca6)), closes [#232](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/232)
* splitting REST API controllers to different packages ([91591af](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/91591af0570ed318a1260d8b7e892e5f99f1787c))
* splitting REST API controllers to different packages ([#233](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/233)) ([91591af](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/91591af0570ed318a1260d8b7e892e5f99f1787c)), closes [#232](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/232)

## [7.7.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.6.0...v7.7.0) (2024-10-31)


### Features

* javax.transaction-api for test scope ([#213](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/213)) ([25930c2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/25930c22d32b02e089ddfea188a7969300f10bec))
* polarion2404 profile as default using .mvn/maven.config ([#208](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/208)) ([3e99966](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3e9996654cef68319478be0254b562dae7bf6560)), closes [#207](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/207)
* polarion2404 profile as default using .mvn/maven.config ([#210](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/210)) ([5bc9f73](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5bc9f732d91427cc94a17f9e14565369a898419d)), closes [#207](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/207)


### Bug Fixes

* proper error message on attempt to set single value into multi-v… ([#214](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/214)) ([e18543d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e18543dadd27469775e3e16fed3da2b7a91bf796))
* proper error message on attempt to set single value into multi-value field and vice-versa ([e18543d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e18543dadd27469775e3e16fed3da2b7a91bf796))

## [7.6.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.5.0...v7.6.0) (2024-10-25)


### Features

* polarion 2410 support ([#203](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/203)) ([64f8a06](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/64f8a064411d2f0aa824ee06052766e26e694409)), closes [#202](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/202)
* removing sonarcloud badges from about page of extensions ([#200](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/200)) ([80f3f85](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/80f3f859c041c2859bafb225abebbf17975100ff)), closes [#199](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/199)

## [7.5.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.4.1...v7.5.0) (2024-10-22)


### Features

* "default" and "description" columns added to configuration properties table in About page ([#191](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/191)) ([94daaba](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/94daaba55689f3265037d7e21a5d8a15fc392240)), closes [#190](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/190)
* default value for "debug" configuration option ([#194](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/194)) ([8de1d51](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/8de1d5164b9296655f2195d79ef612c5956d0ed1)), closes [#190](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/190)
* getting configured but obsolete/non-valid options for extension ([#196](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/196)) ([79e1f9c](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/79e1f9c99a95d499e302414bd0be4b0aa26a7073)), closes [#190](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/190)
* refactoring after adding "default" and "description" columns ([#193](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/193)) ([45a0ab1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/45a0ab1d55d66db05441d828edd9346abbb29815)), closes [#190](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/190)


### Bug Fixes

* regexp changed to catch all urls and u/e-numbers ([#189](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/189)) ([aff0166](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/aff0166487bc2c6b8519f92be92623f8feded347))

## [7.4.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.4.0...v7.4.1) (2024-10-15)


### Bug Fixes

* fields data ignored on new style package creation ([#184](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/184)) ([f934104](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f934104c3d9655c51908c62df7cababab1a8093d))
* wrong configuration properties if no Configuration-Properties-Prefix provided in manifest ([#187](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/187)) ([473af1a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/473af1a8dd7bcccf0415206e8c762a83ef127f53)), closes [#186](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/186)

## [7.4.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.3.1...v7.4.0) (2024-10-08)


### Features

* current context for test classes ([#180](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/180)) ([244de95](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/244de95898488926f2171478b366213446dcd6e3))

## [7.3.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.3.0...v7.3.1) (2024-10-02)


### Bug Fixes

* options mapping refactoring ([#176](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/176)) ([243f4f9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/243f4f937ef2f347b0f0d1f86f6c01fbd1b21572))
* sonarqube code smells ([#178](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/178)) ([cc0cfc8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/cc0cfc81cf3facc26e62fb901fc5d2187f9e1591))

## [7.3.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.2.0...v7.3.0) (2024-10-02)


### Features

* extension context should not be null or blank ([#173](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/173)) ([ae54c17](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/ae54c17afa589d6a7a7004f96f30e648d1001a72))

## [7.2.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.1.0...v7.2.0) (2024-09-30)


### Features

* Configuration-Properties-Prefix added to manifest ([#164](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/164)) ([d2eec01](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d2eec018359284c72cea77e8e6816c0e638d9d61)), closes [#163](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/163)


### Bug Fixes

* SonarQube code smells ([#170](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/170)) ([837a95a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/837a95ad293861368472594aedc1287a806b2aba))

## [7.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.0.2...v7.1.0) (2024-09-09)


### Features

* deserialize methods with defaultValue parameter ([#159](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/159)) ([91e4c61](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/91e4c615c8cbd0ab767618d32368eca3e2df51fa)), closes [#158](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/158)
* deserialize methods with defaultValue parameter ([#160](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/160)) ([3c8f10f](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/3c8f10fecc75126abbb33d9b7839af9c291aed9b))
* Extended REST APi annotation ([#155](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/155)) ([2cd1808](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2cd1808e4a6191bef17d8ce2e40e207f8d3552a5)), closes [#154](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/154)

## [7.0.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.0.1...v7.0.2) (2024-09-02)


### Bug Fixes

* exclude extra mappers registration in JacksonFeature ([#146](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/146)) ([c681097](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/c6810979201adaee82061d7a6a44b59c3efbf7d3)), closes [#173](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/173)
* processing URLs in About page ([#151](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/151)) ([9ba2966](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9ba2966b26d801e0241e66cc0576b98a9cc97b4d))
* Sort rows in Extension configuration status table by configuration name ([#150](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/150)) ([75550d4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/75550d45b85924bc9675f523698b1127e60fa536)), closes [#148](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/148)

## [7.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v7.0.0...v7.0.1) (2024-09-02)


### Bug Fixes

* use separate attribute for XSRF token in LogoutFilter ([#143](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/143)) ([37e3364](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/37e33644b2aa0a5f708fcc0c5ebc736aa2faf57a))

## [7.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.7.0...v7.0.0) (2024-09-02)


### ⚠ BREAKING CHANGES

* additional block for internal extension information on the abo… ([#139](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/139))

### Features

* additional block for internal extension information on the abo… ([#139](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/139)) ([d27c5cd](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d27c5cd4840395463e29f5aeb06b9121b4896b50)), closes [#138](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/138)


### Bug Fixes

* jacoco "can't add different class with same name" issue introduced in v6.7.0 ([#141](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/141)) ([c46bb87](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/c46bb87aee8b4743abe58e5605f6b8c60d76eaf5))

## [6.7.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.6.3...v6.7.0) (2024-08-26)


### Features

* sonarcloud with coverage support added ([#125](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/125)) ([7f50d15](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/7f50d15e1f503c3fe62e272dfef4239f8c5b5d1f))


### Bug Fixes

* sonar configuration ([#135](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/135)) ([d783261](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d783261add5de1cce254a64cd9739e62d106883e))
* sonarqube quality issues ([#134](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/134)) ([f7873d3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f7873d30abedb71ba213540057aa44245f8fd8a2))

## [6.6.3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.6.2...v6.6.3) (2024-08-22)


### Bug Fixes

* show revision in the exception message if it was provided as a p… ([#128](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/128)) ([107e96e](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/107e96e91a80ccbe96b971b358cb6ad524ef8fcb))

## [6.6.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.6.1...v6.6.2) (2024-08-09)


### Bug Fixes

* upload tests jar to maven central and github packages ([#121](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/121)) ([89dd429](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/89dd429717318ce9d7de1ad288ae46d0cf74b078))

## [6.6.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.6.0...v6.6.1) (2024-08-07)


### Bug Fixes

* update markdown2html maven plugin to v1.3.0 to generate heading IDs ([#116](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/116)) ([2b195ff](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2b195ffabe5d8b423ddf9a33633202b1c0570228))

## [6.6.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.5.2...v6.6.0) (2024-08-07)


### Features

* jersey-client added as test dependency ([#113](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/113)) ([d0c48eb](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/d0c48eb9cbcfc1394c1b18a5ca04466facb7edee)), closes [#112](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/112)

## [6.5.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.5.1...v6.5.2) (2024-08-01)


### Bug Fixes

* JavaScript error 'getStringIfTextResponse not a function' fixed ([#108](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/108)) ([046195d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/046195d70ac95826066d205f1e17c906425d5bee))

## [6.5.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.5.0...v6.5.1) (2024-07-31)


### Bug Fixes

* cannot insert csv with spaces next to comma into multi-enum field ([#105](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/105)) ([426fd74](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/426fd74a1ca09b865370191f8f19815a0e1c97a1)), closes [#104](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/104)

## [6.5.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.4.0...v6.5.0) (2024-07-30)


### Features

* swagger-maven-plugin added for OpenAPl spec generation ([#101](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/101)) ([e907109](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e9071096c20d85e3c7cb8dd2cb3271efe7120e48)), closes [#100](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/100)


### Bug Fixes

* check polarion configuration whether XSRF Token is enabled ([#98](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/98)) ([6549a95](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6549a95a4e79632e787c2138f9a803556ab31aea)), closes [#93](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/93)

## [6.4.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.3.0...v6.4.0) (2024-07-24)


### Features

* allowed resource file types set expanded (woff/woff2/ico) ([#91](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/91)) ([47de7c7](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/47de7c7bb8b4eb65cb62c1c729031d1c7037fb7d)), closes [#90](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/90)
* exclude "## Build", "## Installation to Polarion" and "## Changelog" sections from About page ([#96](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/96)) ([2822842](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/2822842ceee56aca0b7a107b3176605a552fcafb)), closes [#94](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/94)
* XSRF Token support ([#95](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/95)) ([f7df6f3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f7df6f347786b2c9571fb097809b4acdc9cbb3aa)), closes [#93](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/93)

## [6.3.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.2.0...v6.3.0) (2024-07-16)


### Features

* by default markdown2html-maven-plugin stops building on error ([#87](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/87)) ([9c57c49](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9c57c499fc4b3102973df31f7fdcfa2f13168cef))

## [6.2.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.1.0...v6.2.0) (2024-07-10)


### Features

* use markdown2html-maven-plugin for making generation of about.html based on README.md cross-platform ([#82](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/82)) ([e78475b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/e78475b8ac112ecc3206d2c1dc0fa6770d3a7c4c)), closes [#81](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/81)


### Documentation

* README.md updated according to the latest changes ([#84](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/84)) ([09042ba](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/09042baa02d22a373bed8be2b1bc7b1e8f2857d4)), closes [#81](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/81)

## [6.1.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.0.3...v6.1.0) (2024-07-09)


### Features

* default about page changed to display help, if help is was not included link to README.md will be displayed ([#79](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/79)) ([030fc3f](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/030fc3fd49c3d2dfe9129b26c81f1891355483af))


### Bug Fixes

* Changed logic for exception handling ([#76](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/76)) ([9b17f32](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/9b17f32163bc8766faedfb5c5e0a7e190a755192))

## [6.0.3](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.0.2...v6.0.3) (2024-07-05)


### Miscellaneous Chores

* release 6.0.3 ([#73](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/73)) ([35a441b](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/35a441bd046c6295c23c33b32a32e9db3d94607d))

## [6.0.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.0.1...v6.0.2) (2024-07-03)


### Bug Fixes

* Changed exception mapping logic. ([#69](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/69)) ([a5290cd](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a5290cd310bc146acbf0fc8ad7ced6569c39cce7))

## [6.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v6.0.0...v6.0.1) (2024-07-01)


### Bug Fixes

* mvn central deployment ([#58](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/58)) ([b187ed0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/b187ed08debd6da4f4e936a5b0d216b93dc87f5b))

## [6.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v5.0.1...v6.0.0) (2024-07-01)


### ⚠ BREAKING CHANGES

* maven central deployment ([#55](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/55))

### Features

* maven central deployment ([#55](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/55)) ([a891203](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a89120341a0cab3906c18a95dd452d75af0dcf9c))

## [5.0.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v5.0.0...v5.0.1) (2024-06-29)


### Bug Fixes

* Fixed loading named settings ([#50](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/50)) ([23a96ed](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/23a96edebb890914507642e3e7f3403daf1963eb)), closes [#51](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/51)

## [5.0.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v4.11.0...v5.0.0) (2024-06-26)


### ⚠ BREAKING CHANGES

* Configured jax-rs controllers, filters and exception-mappers a… ([#44](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/44))

### Features

* Configured jax-rs controllers, filters and exception-mappers a… ([#44](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/44)) ([382c97d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/382c97d121c06eed7961c51fbf06ffc3a885406a))

## [4.11.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v4.10.0...v4.11.0) (2024-06-24)


### Features

* maven profile for auto generation of about page based on readme.md added ([#40](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/40)) ([11c8baf](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/11c8baf4d9e23cff3ae6c4f73be2dc2bb24dd132))


### Bug Fixes

* security alerts fix ([#30](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/30)) ([f75403a](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/f75403af7435251324532ddd94afa0c5fda9b70b))

## [4.10.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v4.9.2...v4.10.0) (2024-06-05)


### Features

* do not return default settings if requested name does not exist  ([#25](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/25)) ([defe5f0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/defe5f098a95b5c319454d0a5717560f5cbfc0ea))
* do not return default settings if requested name is not exist ([#23](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/23)) ([18905bb](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/18905bbd6b40e46c7e797797c39de2a34763124b))


### Documentation

* changelog history moved from README.md to CHANGELOG.md ([#27](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/27)) ([a635528](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/a635528852f77c4eb91887fb12816b60c8186004))

## [4.9.2](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v4.9.1...v4.9.2) (2024-06-03)


### Bug Fixes

* exceptions are refactored not to use JAX-RS exceptions in services ([#20](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/20)) ([0e8e0df](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/0e8e0df77554bf947e0aaa06fe728a5f503b830c))

## [4.9.1](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v4.9.0...v4.9.1) (2024-05-29)


### Bug Fixes

* deprecation in GitHub actions for maven-release  ([#14](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/14)) ([dc2ee7d](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/dc2ee7d0bf06c71003e1e1300008387901de1398))
* exceptions are refactored not to use JAX-RS exceptions in services ([#18](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/18)) ([6c7de85](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/6c7de855b40cb72cdda677a98c5311a930079eda))

## [4.9.0](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/compare/v4.8.1...v4.9.0) (2024-05-28)


### Features

* GenericModule added. ([#9](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/9)) ([25ca190](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/25ca190e3361de90e1bc96b550929a3293132617))


### Bug Fixes

* add missing profiles in settings.xml ([#8](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/8)) ([295e052](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/295e052cbe6329368464514cf24fe7aec736b06c))
* use altDeploymentRepository instead of altReleaseDeploymentRepository ([#12](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/12)) ([314ce47](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/314ce4707628b0ece0e1f6f880a1c3e0dcf58348))

## 4.8.1 (2024-05-27)


### Miscellaneous Chores

* release 4.8.1 ([#4](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/issues/4)) ([5fc3c1f](https://github.com/SchweizerischeBundesbahnen/ch.sbb.polarion.extension.generic/commit/5fc3c1f52be9b43ed20c4e5a71f189d3dc995c89))


# Changelog before migration to conventional commits

| Version | Changes                                                                                                                                   |
|---------|-------------------------------------------------------------------------------------------------------------------------------------------|
| v4.8.0  | Polarion 2404 is supported                                                                                                                |
| v4.7.0  | * Added/Improved logging.<br/>* Display baseline in the revisions table                                                                   |
| v4.6.0  | Utility class HtmlUtils is introduced                                                                                                     |
| v4.5.0  | * User-friendly message about deactivated configuration properties on the Swagger UI page.<br/> * Logging in ExceptionMappers             |
| v4.4.0  | About page refactored and support email added                                                                                             |
| v4.3.0  | About page supports configuration help and icon                                                                                           |
| v4.2.5  | dummy delivery-sbb and delivery-external maven profiles added                                                                             |
| v4.2.4  | Methods for getting entities by revision now properly return objects for already deleted entities                                         |
| v4.2.3  | Fix saving default settings in read only transaction                                                                                      |
| v4.2.2  | Extended LogoutFilter with async skip request property                                                                                    |
| v4.2.1  | Fix exception during save operation in nested transaction                                                                                 |
| v4.2.0  | Added methods for getting fields values<br/> Proper users/assignee fields processing                                                      |
| v4.1.0  | CORS filter for REST application implemented                                                                                              |
| v4.0.7  | Made timed hiding of alert messages optional                                                                                              |
| v4.0.6  | Update maven dependencies                                                                                                                 |
| v4.0.5  | * Fixed scope agnostic controller<br/> * Added display config properties in "about page"                                                  |
| v4.0.4  | Added ability to set nulls to fields<br/> * Multi-value enum support                                                                      |
| v4.0.3  | Added boolean field converter                                                                                                             |
| v4.0.2  | Changed CSS tweaks                                                                                                                        |
| v4.0.1  | Removed 8px margin from code-input                                                                                                        |
| v4.0.0  | * Upgrade code-input component to v2.1.0<br/> * Reworking and polishing JS code<br/> * Refactoring                                        |
| v3.0.7  | Converters generic types improvement                                                                                                      |
| v3.0.6  | Moved generic methods/converters for settings fields                                                                                      |
| v3.0.5  | Fix for default-settings                                                                                                                  |
| v3.0.4  | Changed configuration pre-delete callback                                                                                                 |
| v3.0.3  | Added configuration delete callback into JS component                                                                                     |
| v3.0.2  | Added API to save directly byte array                                                                                                     |
| v3.0.1  | Refactored polarion 2310 profile                                                                                                          |
| v3.0.0  | * Settings id/name usage improvement<br/> * Fixed messages clearing<br/> * Refactoring                                                    |
| v2.2.0  | * Fixed revisions list in case when setting renamed<br/> * Fixed UI of custom select<br/> * Refactoring                                   |
| v2.1.1  | * Fixed reading setting and revert to revision urls<br/> * Unified reading revisions calls                                                |
| v2.1.0  | * Extended custom select element<br/> * Added function to check if it contains certain option                                             |
| v2.0.0  | * Changed polarion version to 2310<br/> * Update maven dependencies<br/> * Refactoring                                                    |
| v1.1.20 | Extend functionality                                                                                                                      |
| v1.1.19 | * Added custom select<br/> * Added getters for PolarionService                                                                            |
| v1.1.18 | * Refactoring<br/> * Update maven dependencies                                                                                            |
| v1.1.17 | * Added GenericSettings afterSave action call<br/> * Update log4j.version to v2.21.0                                                      |
| v1.1.16 | * PolarionService has been introduced<br/> * Added unit tests for PolarionService                                                         |
| v1.1.15 | Added settings move logic                                                                                                                 |
| v1.1.14 | Refactoring                                                                                                                               |
| v1.1.13 | Added SBB extension config using polarion.properties                                                                                      |
| v1.1.12 | Added utils of getting system parameters                                                                                                  |
| v1.1.11 | * Added generic method for deserialization<br/> * Added unit tests for serialization and deserialization<br/> * Update maven dependencies |
| v1.1.10 | * Fixed maven dependencies versions<br/> * Fixed CSS                                                                                      |
| v1.1.9  | Added jobs logger                                                                                                                         |
| v1.1.8  | Added API to delete location from repository                                                                                              |
| v1.1.7  | * Added CRUD for cookies<br/> * Added validate projectId for context before using<br/> * Added font for option                            |
| v1.1.6  | * Added Readme<br/> * Refactoring settings                                                                                                |
| v1.1.5  | * Added NotAuthorizedExceptionMapper<br/> * Refactoring settings                                                                          |
| v1.1.4  | * Added OpenAPI annotations<br/> * Added settings-related java classes<br/> * Added generic settings controllers                          |
| v1.1.3  | * Multiple web apps fix<br/> * Bundle symbolic name                                                                                       |
| v1.1.2  | Sonarqube fixes                                                                                                                           |
| v1.1.1  | Hide context from swagger                                                                                                                 |
| v1.1.0  | Context has been introduced                                                                                                               |
| v1.0.0  | Initial release                                                                                                                           |
