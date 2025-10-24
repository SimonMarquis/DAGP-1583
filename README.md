# [DAGP#1583](https://github.com/autonomousapps/dependency-analysis-gradle-plugin/issues/1583)

### `gradlew buildHealth`

```
Advice for :app
Existing dependencies which should be modified to be as indicated:
  implementation(project(":lib")) (was api)
```

### `gradlew :app:reason --id ":lib"`

```
------------------------------------------------------------
You asked about the dependency ':lib'.
You have been advised to change this dependency to 'implementation' from 'api'.
------------------------------------------------------------

[...]

Source: main
------------
* Uses 1 class: com.example.lib.LibBox (implies implementation).
```