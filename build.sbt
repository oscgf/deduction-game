ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.0"

ThisBuild / libraryDependencies += "org.scalameta" %% "munit" % "1.2.2" % Test

lazy val root = project in file(".")
