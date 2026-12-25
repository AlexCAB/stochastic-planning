/*|||||||||||||||||||||||||||||||||
|| 0 * * * * * * * * * ▲ * * * * ||
|| * ||||||||||| * ||||||||||| * ||
|| * ||  * * * * * ||       || 0 ||
|| * ||||||||||| * ||||||||||| * ||
|| * * ▲ * * 0|| * ||   (< * * * ||
|| * ||||||||||| * ||  ||||||||||||
|| * * * * * * * * *   ||||||||||||
| author: CAB |||||||||||||||||||||
| website: github.com/alexcab |||||
| created: 2025-03-10 |||||||||||*/

//  Versions

val scalaFxVersion = "27.0.0-R39"
val smartGraphVersion = "2.3.0"
val scoptVersion = "4.1.0"

// Subprojects settings

name := "pe-tools-and-it"
description := "Tools, utils and integration tests"
version := "0.0.0-SNAPSHOT"


libraryDependencies ++= Seq(
  "org.scalafx" %% "scalafx" % scalaFxVersion,
  "com.brunomnsilva" % "smartgraph" % smartGraphVersion,
  "com.github.scopt" %% "scopt" % scoptVersion,
)

// JavaFX is taken from the JDK itself, so this module needs a JDK that bundles JavaFX (BellSoft Liberica "Full" JDK).
// The native DLLs shipped in the `org.openjfx` Maven artifacts are unsigned and get blocked by
// Windows Smart App Control, so those artifacts are kept off the classpath.
excludeDependencies += ExclusionRule(organization = "org.openjfx")

val checkJdkJavaFx = taskKey[Unit]("Fails if the JDK running sbt does not bundle JavaFX")

checkJdkJavaFx := {
  val hasJavaFx = java.lang.module.ModuleFinder.ofSystem().find("javafx.graphics").isPresent
  if (!hasJavaFx) throw new MessageOnlyException(
    s"pe-tools-and-it needs a JDK that bundles JavaFX (BellSoft Liberica Full JDK), " +
      s"but sbt is running on ${sys.props("java.home")}. Point JAVA_HOME at a Liberica Full JDK."
  )
}

Compile / compileIncremental := Def.uncached((Compile / compileIncremental).dependsOn(checkJdkJavaFx).value)

