package com.rockthejvm

object PatternMatching extends App{

  //switch expression
  val anInteger = 55
  val order = anInteger match {
    case 1 =>"first"
    case 2 =>"second"
    case 3 =>"third"
    case _ => anInteger + "th"
  }
//Case class decomposition
  case class Person(name:String, age:Int)
  val bob = Person("Bob",43)

  val personGreeting = bob match {
    case Person(n,a) => s"Hi, my name is $n and I am $a years old"
    case _ => "Something else"
  }

  //deconstructing tuples
  val aTuple = ("Bon Jovi","Rock")
  val bandDescription = aTuple match {
    case (band,genre) => s"$band belongs to the genre $genre"
    case _ => "NA"
  }

  val aList = List(1,2,3)
  val listDescription = aList match{
    case List(_,2,_) => "List has a 2 in the second position"
    case _ => "NA"
  }

  //pattern matching matches all cases in sequence, ie tries lines by line

}
