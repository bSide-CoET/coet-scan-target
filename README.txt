CoET benchmark corpus v1.2.0 — scan package

Point the tools at these trees:

  sast/<language>/      source trees. Java builds with sast/java/pom.xml;
                        C# with every project file under sast/csharp/;
                        Dart with sast/dart/pubspec.yaml.
  sca/<ecosystem>/      dependency manifests and lockfiles.
  iac/<kind>/           container, compose and Kubernetes definitions.

Export the results as SARIF (or the tool's native JSON) and return the file
unmodified. Scoring happens on our side.
