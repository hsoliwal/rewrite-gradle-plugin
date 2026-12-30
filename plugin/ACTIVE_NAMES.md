# Selecting recipes and styles

Gradle accepts comma-separated names in its active recipe and active style system properties. A space after a comma is optional. Empty entries are ignored. For example, the following command selects two recipes in order.

```sh
./gradlew rewriteDryRun -Drewrite.activeRecipes="org.openrewrite.java.RemoveUnusedImports, org.openrewrite.java.format.AutoFormat"
```

The same list can be supplied to Maven with `-Drewrite.activeRecipes`. Both tools trim surrounding whitespace and ignore empty entries. Gradle retains repeated names and their order. A present but blank override selects an empty list. Leaving the override unset preserves the existing extension fallback and property precedence. This list syntax has no quoting or escaping within individual names.
