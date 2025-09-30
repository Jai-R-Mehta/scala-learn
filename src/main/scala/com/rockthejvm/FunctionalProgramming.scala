package com.rockthejvm

object FunctionalProgramming extends App{

  // Scala is OO
  class Person(name:String) {
    def apply(age:Int) = println(s"I have aged $age years")
  }

  val bob = new Person("Bob")
  bob.apply(43)
  bob(43) //equivalent

  /*
  Scala runs on JVM
  We want to be able to:
  - compose functions
  - pass functions as args
  - return functions as results

  Conclusion : scala dev created FunctionX
   */

  //package scala
  //
  //trait Function1[-T1, +R] {
  //  def apply(v1: T1): R
  //-T1 means the argument type is contravariant (you can pass a function that accepts a more general type).
  //
  //+R means the return type is covariant (you can use a function that returns a more specific type).
  //}

  val SimpleIncrementer = new Function1[Int,Int]{
    override def apply(arg:Int):Int = arg+1
  }

  SimpleIncrementer(23)

  // ALL SCALA FUNCTIONS ARE INSTANCES OF THESE FUNCTION_X TYPES (max X =22)

  val stringCOncatenator = new Function2[String,String,String]{
    override def apply(arg1:String,arg2:String):String = arg1+arg2
  }

  stringCOncatenator("I love", "Scala")

  //syntax sugars
  val doubler: Int => Int = (x:Int) => 2 * x
  doubler(4) //8
  /*equivalent to:
  val doubler: Function1[Int,Int] = mew Function[Int,Int] {
    override def apply(x:Int) =2*x
   */

  // higher-order functions : take funcs as arguments/returns functions as results or both
  val aMappedList = List(1,2,3).map(x => x+1) //HOF
  val aFlatMappedList = List(1,2,3).flatMap(x=>List(x,2*x))
  val aFilteredList = List(1,2,3,4,5).filter(x=> x <=3)
  // val aFilteredList = List(1,2,3,4,5).filter(_ <=3) same as above

  //chaining
  val pairs = List(1,2,3).flatMap(num => List('a','b','c').map(char =>s"$num-$char" ))

    // for comprehension
  val altPairs = for {
    num <- List(1,2,3)
    char <- List('a','b','c')
  } yield s"$num-$char"

  /*
  Collections
   */

  //lists
  val aList = List(1,2,3,4,5)
  val firstELement = aList.head
  val rest = aList.tail
  val aPrependedList = 0 :: aList // (0,1,2,3,4,5)
  val anExtendedList = 0 +: aList :+ 6 //(0,1,2,3,4,5,6)

  //sequences
  val aSequence: Seq[Int] = Seq(1,2,3)
  val accessedElement = aSequence(1) // 2 -> element at index 1

  //vectors : faster seq implemetation
  val aVector = Vector(1,2,3,4,5)

    //sets = no duplicates
  val aSet = Set(1,2,3,4,1,2)
  val setHas5 = aSet.contains(5) //false
  val aAddedSet = aSet + 5
  val aRemovedSet = aSet -3

  //ranges
  val aRange = 1 to 1000
  val twoByTwo = aRange.map(x=> 2 * x).toList

  //tuples
  val aTuple =("Bon Jovi","Rock",1982)

  //maps
  val aPhoneBook:Map[String,Int] = Map(
    ("Dan",12345678),
    "Jane"->67676767 //tuple
  )



}
