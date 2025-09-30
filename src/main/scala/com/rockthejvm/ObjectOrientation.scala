package com.rockthejvm

//object
object ObjectOrientation extends App{
  //class
  class Animal {
    //feilds
    val age: Int =0  // by defualt public, can use protected for descendants and curr or private for just curr
    //methods
    def eat() = println("Im eating")
  }
  //in mempry instance of class (concrete)
  val anAnimal = new Animal

  //inheritence
  class Dog(name:String) extends Animal // constructore definition
  val aDog = new Dog("Lassie")

  //constructor methods are not feilds
  // aDog.name  ERROR (cannot resolve symbol name

  //to promote the argumanet to a feild you add a val
  class Dog2(val name: String) extends Animal
  val aDog2 = new Dog2("Lassie")

  aDog2.name

  //subtype polymorphism

  val aDeclaredAnimal: Animal = new Dog2("Hachi")
  aDeclaredAnimal.eat() // the most derived method will be call at runtime

  //abstact class

  abstract class WalkingAnimel {
    val hasLegs = true
    def walk(): Unit
  }

  //interface
  trait Carnivore {
    def eat(animal:Animal): Unit
  }

  trait Philosopher {
    def ?!(thought: String):Unit
  }
  // scala does single class extension but multip trait(interface) extension
  class Crocodile extends Animal with Carnivore with Philosopher {
    override def eat(ani:Animal): Unit = {
      println("I am eating you, animal!")
    }
    override def ?!(thought:String): Unit = {
      println(s"I was thinking $thought")
    }
  }

  val aCroc = new Crocodile
  aCroc.eat(aDog2)
  aCroc eat aDog2  // infix notation = pbject method argument, only available for methods with ONE arguemnt
  aCroc ?! "What if I could fly"

  // operators in Scala are actually methods
  val basicMath = 1+2
  val anotherBasicMath =1.+(2)  // equivalent

  //anonymous class carnivore is a strait so it creates a anonymous class like Carnivore_Anonymous_34521 extends Carnivore
  val dinosour = new Carnivore {
    override def eat(animal: Animal): Unit = {
      println("I can eat anything")
    }
  }

  //singleton object
  object MySingleton { // the only instance if the MySingleton Type
    val myValue = 435
    def myMethod():Int = 234
    def apply(x:Int):Int = x+1  // apply methods

  }
  MySingleton.myMethod()

  MySingleton.apply(65)
  MySingleton(65 )//equivalent

  // in this case animal class an object are companions and can acess each other private feilds and methods
  // can be used with traits and objecvts as well
  // singleton Animal and instances of animal are different things
  object Animal {
    val canLiveIndefinitely = false
  }

  val animalsCanLiveForever = Animal.canLiveIndefinitely

  /*
  case clases = lightweight data structures with some boiler plate
  -sensible equals and hash code
  -serialization
  -companion with apply
   */
  case class Person(name:String, age:Int)

  val bob = Person("Bob",54) //constructed without new as they have in built aply
  val bob2 = Person.apply("Bob2",54)

  //exception
  try{
    val x: String = null
    x.length
  }
  catch{
    case e: Exception => "some faulty expression"
  }
  finally{
    //execute code no matter what
  }

  //generics
  abstract class MyList[T] {
    def head: T
    def tail: MyList[T]
  }

  val aList : List[Int] = List(1,2,3) // List.apply(1,2,3)
  val first = aList.head //int
  val res = aList.tail
  val aStringList = List("hello","Scala")
  val firstString = aStringList.head //string

}