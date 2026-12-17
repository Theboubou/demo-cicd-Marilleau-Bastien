## TP 07

### Étapes 4 et 5 — Cache Maven

| Run     | Heure | Durée | Lien du run |
| ------- | ----- | ----- | ----------- |
| prévu   | 11:28 | 1min ?|             |
| 1er run | 11h29 |  24s  |https://github.com/Theboubou/demo-cicd-Marilleau-Bastien/actions/runs/49519020881       |
| 2e run  |11h40  |  22s  |https://github.com/Theboubou/demo-cicd-Marilleau-Bastien/actions/runs/49519020881             |


- **Cache 1er run :** `maven cache is not found`
- **Cache 2eme run :** `Cache hit for: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f`
- **Diagnostic :** Le 2e run est plus rapide car le cache Maven restauré évite de retélécharger toutes les dépendances du projet depuis Maven Central.


### Étape 7 — Matrice JDK
- **Prédiction :** Seule la branche `build (25)` compilera. Cela est dù au fait qu'on ne connait pas la cible : `--release 25`.

![On voit bien que le run a échoué](image.png)![IDEM](image-1.png)![](image-2.png)
On voit que le build 25 à réussi et que le 21 a échoué, c'est cohérent par rapport aux modifications qu'on a faite dans le ci.yml dans le dernier commit.

erreur indiqué dans github : [ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]

On refait la même chose pour le build 21 et on voit que les deux build fonctionnent grâce à la rétrocompatibilité  : 
![alt text](image-3.png)


### Étape 9 (partie 4) — upload du fichier et test local


Ouverture de l'app en local :
![alt text](image-4.png)

### Étape 10 — Upload sans fichier
- **Prédiction :** Le job restera vert et aucun artifact ne sera généré.
Après retrait de la ligne if not found, on voit que le build passe malgré un path incorrect.

![alt text](image-5.png)

en revanche on a bien la ligne d'avertissement 
 Warning: No files were found with the provided path: camarcherapas/demo-cicd-*.jar. No artifacts will be uploaded.


 ### TP8

 Partie 1 : 

 exemple d'analyse d'un test AAA.

 Par exemple, pour le test parse_reads_the_three_numbers(),
 le Arrange correspond à la chaine "1.4.2",
 le Act au Version.parse("1.4.2"),
 et le assert à assertEquals(...)


 Partie 2 : 

@Test
  @DisplayName("a breaking change resets minor and patch")
  void next_major_resets_minor_and_patch() {
    Version next = Version.parse("1.4.2").nextMajor();

    assertEquals("2.0.0", next.toString());
  }


 On écrit tout d'abord un nouveau teste avant même d'écrire la méthode. On doit avoir une erreur rouge au lancement du test, c'est bien le cas ici : 

 [INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  3.171 s
[INFO] Finished at: 2026-12-17T10:53:41+01:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.13.0:testCompile (default-testCompile) on project demo-cicd: Compilation failure
[ERROR] /C:/Users/TRUC/Documents/demo-cicd-Marilleau-Bastien/src/test/java/org/sebsy/cicd/VersionTest.java:[46,42] cannot find symbol
[ERROR]   symbol:   method nextMajor()
[ERROR]   location: class org.sebsy.cicd.Version
[ERROR] -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoFailureException


On ajoute ensuite la méthode dans le version.java, et cette fois le test passe (vert) : 

/** A breaking change: the major moves and both minor and patch go back to zero. */
  public Version nextMajor() {
    return new Version(major + 1, 0, 0);
  }

 Results:
[INFO] 
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  10.615 s
[INFO] Finished at: 2026-12-17T10:55:56+01:00
[INFO] ------------------------------------------------------------------------


On ajoute deux nouveaux tests :

@Test
  @DisplayName("parse accepts 0.0.0")
  void parse_accepts_all_zeros() {
    Version version = Version.parse("0.0.0");

    assertEquals(0, version.major());
    assertEquals(0, version.minor());
    assertEquals(0, version.patch());
  }

  @Test
  @DisplayName("major takes precedence over minor and patch")
  void compare_prioritizes_major_over_minor_and_patch() {
    Version majorBump = Version.parse("2.0.0");
    Version highMinor = Version.parse("1.99.99");

    assertTrue(majorBump.compareTo(highMinor) > 0);


Le build fonctionne : 

[INFO] --- jacoco:0.8.15:report (report) @ demo-cicd ---
[INFO] Loading execution data file C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien\target\jacoco.exec
[INFO] Analyzed bundle 'demo-cicd' with 2 classes
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  8.588 s
[INFO] Finished at: 2026-12-17T10:59:53+01:00
[INFO] ------------------------------------------------------------------------


Partie 3 : 

On modifie le POM;XML POUR activer le seuill Jacocode 80%

- **Prédiction :** Je pense que le build ne passera probablement pas les 80 % car aucun test n'appelle `nextPatch()`, et les cas d'erreur nombres négatifs et `NumberFormatException` ne sont pas testés non plus.

-**Resultat :** [INFO] Replacing original artifact with shaded artifact.
[INFO] 
[INFO] --- jacoco:0.8.15:report (report) @ demo-cicd ---
[INFO] Loading execution data file C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien\target\jacoco.exec
[INFO] Analyzed bundle 'demo-cicd' with 2 classes
[INFO] 
[INFO] --- jacoco:0.8.15:check (check) @ demo-cicd ---
[INFO] Loading execution data file C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien\target\jacoco.exec
[INFO] Analyzed bundle 'demo-cicd' with 2 classes
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.75, but expected minimum is 0.80
[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  9.799 s
[INFO] Finished at: 2026-12-17T11:18:25+01:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal org.jacoco:jacoco-maven-plugin:0.8.15:check (check) on project demo-cicd: Coverage checks have not been met. See log for details. -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException

On observe que le build a échoué comme dans notre prédiction (je suis devin en fait). Le build échoue sous les 80 % (75 %, 33 instructions manquées sur 136) à cause de `nextPatch()` à 0 %, et le rapport montre en plus les 3 branches négatives et le `throw` non couverts dans `Version(int, int, int)` (69 %, 50 % de branches), le `catch` de `parse(String)` (81 %, 2 lignes) et la branche `patch` de `compareTo(Version)` (80 %, 75 % de branches).

On voit l'erreur dans la ligne : 

[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.75, but expected minimum is 0.80

![rapport Jacoco](image-6.png)

![Rapport Jacoco 2](image-7.png)


On ajoute ensuite les tests manquants pour nextPatch() : 

@Test
  @DisplayName("a fix increments only the patch")
  void next_patch_increments_only_patch() {
    Version next = Version.parse("1.4.2").nextPatch();

    assertEquals("1.4.3", next.toString());
  }

  @Test
  @DisplayName("negative version numbers are rejected")
  void negative_numbers_are_rejected() {
    assertThrows(IllegalArgumentException.class, () -> new Version(-1, 0, 0));
  }

  @Test
  @DisplayName("non-numeric version parts are rejected")
  void parse_rejects_non_numeric_parts() {
    assertThrows(IllegalArgumentException.class, () -> Version.parse("1.a.2"));
  }

  @Test
  @DisplayName("patch breaks ties when major and minor match")
  void compare_uses_patch_when_major_and_minor_match() {
    assertTrue(Version.parse("1.4.3").compareTo(Version.parse("1.4.2")) > 0);
  }

  On voit bien qu'avec l'ajout des tests manquants, le build fonctionne 

  [INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  14.300 s
[INFO] Finished at: 2026-12-17T11:33:54+01:00
[INFO] ------------------------------------------------------------------------
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> 

On regarde aussi le rapport Jacoco et on voit effectivement que nextPatch est passé à 100%

![Rapport jacoco apres test](image-8.png)


Partie 4

On ajoute les nouveaux plugins et on effectue à nouveau le test. Le build fonctionne bien.

[INFO] --- spotbugs:4.10.4.1:check (spotbugs-check) @ demo-cicd ---
[INFO] BugInstance size is 0
[INFO] Error size is 0
[INFO] No errors/warnings found
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  43.823 s
[INFO] Finished at: 2026-12-17T13:27:06+01:00
[INFO] ------------------------------------------------------------------------
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> 


On refait le test après l'ajout de la comparaison 


[INFO] ------------------------------------------------------------------------
[INFO] BUILD FAILURE
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  21.382 s
[INFO] Finished at: 2026-12-17T13:35:19+01:00
[INFO] ------------------------------------------------------------------------
[ERROR] Failed to execute goal com.github.spotbugs:spotbugs-maven-plugin:4.10.4.1:check (spotbugs-check) on project demo-cicd: failed with 1 bugs and 0 errors -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException


On fait la nouvelle pull request et on voit bien que les deux builds échouent 
![alt text](image-9.png)

La ligne d'erreur est la suivante dans le build 25  [ERROR] High: Comparison of String parameter using == or != in org.sebsy.cicd.Version.parse(String) [org.sebsy.cicd.Version] At Version.java:[line 22] ES_COMPARING_PARAMETER_STRING_WITH_EQ
https://github.com/Theboubou/demo-cicd-Marilleau-Bastien/actions/runs/50056611365/job/154316360762?pr=2

On voit que la règle reproche d'utiliser `==` au lieu de `.equals()` pour comparer une chaîne `String`, ce qui compare les références mémoire des objets plutôt que leur contenu textuel.

On supprime ensuite les lignes qu'on a ajouté dans Version.Java et les test en local passent à nouveau

[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  26.737 s
[INFO] Finished at: 2026-12-17T13:56:31+01:00
[INFO] ------------------------------------------------------------------------
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> 



Vérification de la protectio, de la bracnhe main, on voit que ça fonctionne bien

nothing to commit, working tree clean
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> git commit --allow-empty -m "Test protection main"
[main 0c97195] Test protection main
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> git commit --allow-empty -m "Test protection main"
[main 6c22611] Test protection main
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> git push
Enumerating objects: 2, done.
Counting objects: 100% (2/2), done.
Delta compression using up to 8 threads
Compressing objects: 100% (2/2), done.
Writing objects: 100% (2/2), 259 bytes | 259.00 KiB/s, done.
Total 2 (delta 1), reused 0 (delta 0), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (1/1), done.
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: Review all repository rules at https://github.com/Theboubou/demo-cicd-Marilleau-Bastien/rules?ref=refs%2Fheads%2Fmain
remote: 
remote: - Changes must be made through a pull request.
remote: 
remote: - 2 of 2 required status checks are expected.
remote: 
To https://github.com/Theboubou/demo-cicd-Marilleau-Bastien.git
 ! [remote rejected] main -> main (push declined due to repository rule violations)
error: failed to push some refs to 'https://github.com/Theboubou/demo-cicd-Marilleau-Bastien.git'
PS C:\Users\TRUC\Documents\demo-cicd-Marilleau-Bastien> 


etape 18 : 
[WARNING] Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.75, but expected minimum is 0.80
[ERROR] Failed to execute goal org.jacoco:jacoco-maven-plugin:0.8.15:check (check) on project demo-cicd: Coverage checks have not been met. See log for details. -> [Help 1]

## TP 09

### Étape 4 — Cache Docker (local)

- **Prédiction (avant modification de `pom.xml`) :** La première instruction qui ne sera plus `CACHED` sera `COPY pom.xml .` (`[build 3/6]`), ce qui relancera en cascade toutes les étapes suivantes.
- **Écart constaté :** le cache s'est bien cassé à `[build 3/6] COPY pom.xml .`, forçant la réexécution de `dependency:go-offline` (37,4 s), `COPY src ./src` et `mvn clean package` (3,3 s), alors que la modification de `App.java` gardait `dependency:go-offline` en cache.
- **Build 1 (après modification de `App.java`) :**
```text
 => [build 1/6] FROM docker.io/library/maven:3.9-eclipse-temurin-25@sha256:93b8a14ea2f412782e4e842651273  0.0s
 => => resolve docker.io/library/maven:3.9-eclipse-temurin-25@sha256:93b8a14ea2f412782e4e842651273b4d903  0.0s
 => [stage-1 1/3] FROM docker.io/library/eclipse-temurin:25-jre-noble@sha256:4d4dcd22a86e89648ddee73ca48  0.0s
 => => resolve docker.io/library/eclipse-temurin:25-jre-noble@sha256:4d4dcd22a86e89648ddee73ca484ae307df  0.0s
 => [internal] load build context                                                                         0.0s
 => => transferring context: 3.25kB                                                                       0.0s
 => CACHED [build 2/6] WORKDIR /app                                                                       0.0s
 => CACHED [build 3/6] COPY pom.xml .                                                                     0.0s
 => CACHED [build 4/6] RUN mvn -B dependency:go-offline                                                   0.0s
 => [build 5/6] COPY src ./src                                                                            0.0s
 => [build 6/6] RUN mvn -B clean package -DskipTests
```
- **Build 2 (après modification de `pom.xml`) :**
```text
 => [build 1/6] FROM docker.io/library/maven:3.9-eclipse-temurin-25@sha256:93b8a14ea2f412782e4e842651273  0.0s
 => => resolve docker.io/library/maven:3.9-eclipse-temurin-25@sha256:93b8a14ea2f412782e4e842651273b4d903  0.0s
 => [stage-1 1/3] FROM docker.io/library/eclipse-temurin:25-jre-noble@sha256:4d4dcd22a86e89648ddee73ca48  0.0s
 => => resolve docker.io/library/eclipse-temurin:25-jre-noble@sha256:4d4dcd22a86e89648ddee73ca484ae307df  0.0s
 => [internal] load build context                                                                         0.0s
 => => transferring context: 7.38kB                                                                       0.0s
 => CACHED [build 2/6] WORKDIR /app                                                                       0.0s
 => [build 3/6] COPY pom.xml .                                                                            0.0s
 => [build 4/6] RUN mvn -B dependency:go-offline                                                         37.4s
 => [build 5/6] COPY src ./src                                                                            0.1s
 => [build 6/6] RUN mvn -B clean package -DskipTests                                                      3.3s
 => CACHED [stage-1 2/3] WORKDIR /app                                                                     0.0s
 => [stage-1 3/3] COPY --from=build /app/target/demo-cicd-*.jar app.jar                                   0.0s
```


### Étape 7 — Cache Docker en CI (2e run après modification de `App.java`)

- **Prédiction (avant le 2e run) :** Même sur une machine neuve, le build devrait réutiliser des couches `CACHED` (`WORKDIR /app`, `COPY pom.xml .` et `RUN mvn -B dependency:go-offline`) car `cache-from: type=gha` restaure le cache enregistré par le 1er run sur GitHub Actions, et seules `COPY src ./src` et la suite devraient être relancées.
- **Écart constaté :** Aucun écart : `cache-from: type=gha` a bien restauré le cache sur le runner neuf (`[build 2/6]`, `[build 3/6]` et `[build 4/6]` sont `CACHED`, seul le rapatriement des couches en cache prend ~7,5 s) et seules `COPY src ./src` et `mvn clean package` ont été réexécutées.
- **Lignes `[build ...]` du 2e run :**
```text
#8 [build 1/6] FROM docker.io/library/maven:3.9-eclipse-temurin-25@sha256:93b8a14ea2f412782e4e842651273b4d903e35cc496284f178fbbe2d67d00976
#8 resolve docker.io/library/maven:3.9-eclipse-temurin-25@sha256:93b8a14ea2f412782e4e842651273b4d903e35cc496284f178fbbe2d67d00976 done
#8 DONE 0.0s
#10 importing cache manifest from gha:17948220458640703130
#10 DONE 0.3s
#11 [build 2/6] WORKDIR /app
#11 CACHED
#12 [build 3/6] COPY pom.xml .
#12 CACHED
#13 [build 4/6] RUN mvn -B dependency:go-offline
#13 CACHED
#14 [build 5/6] COPY src ./src
#14 DONE 3.3s
#15 [build 6/6] RUN mvn -B clean package -DskipTests
#15 DONE 2.3s
```