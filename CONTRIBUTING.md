# Contributing to Shhh Fullbright Toggle

## Choose the right branch

Use the [version guide](docs/versions.md) to find the source branch for your Minecraft version **and** loader. Open a pull request against that branch for a fix. For example, a Forge 1.19.2 fix belongs on `mc/1.19.2-forge`, while Fabric 1.19.2 uses `mc/1.19.2`.

`main` contains the Fabric 26.3 source and the project-wide documentation. Send updates to the download table, version guide and changelog here.

## Build Fabric 26.3 on main

Point `JAVA_HOME` to JDK 25. Check `java -version`, then run the wrapper from the repository root.

| Environment | Build | Launch the development client |
| --- | --- | --- |
| Windows PowerShell | `.\gradlew.bat build` | `.\gradlew.bat runClient` |
| macOS or Linux | `sh gradlew build` | `sh gradlew runClient` |

The runtime JAR lands in `build/libs/`. Use the file without a `-sources` or `-dev` suffix. The [build workflow](.github/workflows/build.yml) runs the Gradle build on JDK 25.

For other branches, check that branch’s build files and workflow before choosing a JDK. The Java version used to run the game can differ from the JDK that Gradle needs.

## Test a change

Keep the mod client-side. On `main`, put client code in `src/client/java`. Keep rendering hooks narrow and avoid adding server dependencies or network traffic.

1. Enter a dark area, press **B** twice and check that the original brightness returns.
2. Step through 10% to 100% with the arrow keys. Check both limits, key rebinding and colored feedback.
3. Save a level, leave the world and relaunch. Check that settings persist and normal brightness returns when fullbright is off.
4. For rendering changes, enter a world with fullbright active and no Night Vision. Then try real Night Vision and Conduit Power.
5. For settings changes, try Fabric with and without Mod Menu. On Forge or NeoForge, test the Mods screen, `/shhh` and `/shhh toggle`.

In the pull request, list the Minecraft version, loader, Java version, build command and client checks you ran. Include screenshots for visible changes and call out anything you could not test.

## Document a release

- Link the published GitHub release in the [download table](README.md#supported-versions). Check that its Assets include the matching runtime JAR.
- Update the [version guide](docs/versions.md) with the branch, Java runtime, loader and applicable Fabric API version. Record the change in the [changelog](CHANGELOG.md).
- Count each Minecraft version and loader pair once. A patch replaces the existing link for that pair. A new port may increase the build count without adding a new Minecraft version.

## Feedback

[Report a bug](https://github.com/rafayshhh/shhh-brightness-toggle/issues/new?template=bug_report.yml) with steps to reproduce it, or [request a feature or port](https://github.com/rafayshhh/shhh-brightness-toggle/issues/new?template=feature_request.yml). Remove personal information and credentials from any logs you share.
