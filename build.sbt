scalaVersion     := "2.13.18"
version          := "0.1.0-SNAPSHOT"
organization     := "io.github.manuzhang"

libraryDependencies ++= Seq(
  "com.lihaoyi" %% "os-lib" % "0.11.10",
  "com.lihaoyi" %% "scalatags" % "0.13.1",
  "com.vladsch.flexmark" % "flexmark-all" % "0.64.8",
  "org.rogach" %% "scallop" % "6.0.1",
  "com.typesafe.scala-logging" %% "scala-logging" % "3.9.6",
  "ch.qos.logback" % "logback-classic" % "1.6.10"
)

