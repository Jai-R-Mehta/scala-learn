package com.rockthejvm

object Basics extends App{

  //values - not changeable
  //vars - changable  not functional

  val Life: Int = 42  // const

  val Bool: Boolean = false  // typing is optional most of the time

  val bool = false

  // Int, Boolean, Char, Double, Float, String
  val aString = "Scala Exists"
  val aComposedString =  "Scala" + " " + "Exists"
  val anInerpolatedString = s"Life is $Life"  // Interpolation

  //expressions = structures that can be reduced to a value
  val anExpression = 2+3

  //if-expression

  val ifExpression = if (Life > 43) 56 else 999;

  val chainedIf =
    if (Life > 43) 56
    else if (Life < 0) -2
    else if (Life > 999) 78
    else 0

  //code Blocks
  //value of block is the value of the last expression

  val aCodeBlock = {
    val dummy = "Banana"

    dummy + " I Like"
  }

  //functions use def

  def myFunction(x:Int, y:String): String = y + " " + x

  // can use codeblaock for non single line functions

  def myFunc (x:Int, y:Int) = {
    x + y
  }

  //can do without code blocks as well but harder to read

  def factorial(n: Int):Int =
    if (n<=1) 1
    else n* factorial(n-1)


  //Unit return type = null  SIDE EFFECTS

  val unit =()

  def UnitFunc() : Unit ={
    println("Unit Func")
  }
  // printing
  println(unit)


}
