object HelloWorld{
  def main (args: Array[String]): Unit = {

    val Oswald:Cat = new Cat("Oswald", "White", "chips")
    val Henderson:Cat = new Cat("Henderson", "Black", "Ginger")
    val Quentin:Cat = new Cat("Quentin", "Tabby and white", "Milk")

    val Sherlock = Cat("Sherlock", "White", "Meat")
    /*
    val eastwood = new Director("Clint", "Eastwood", 1930)
    val mcTiernan = new Director("John", "McTiernan", 1951)
    val nolan = new Director("Christopher", "Nolan", 1970)
    val someBody = new Director("Just", "Some Body", 1990)

    val memento = new Film("Memento", 2000, 8.5, nolan)
    val darkKnight = new Film("Dark Knight", 2008, 9.0, nolan)
    val inception = new Film("Inception", 2010, 8.8, nolan)

    val highPlainsDrifter = new Film("High Plains Drifter", 1973, 7.7, eastwood)
    val outlawJoseyWales = new Film("The Outlaw Josey Wales", 1976, 7.9, eastwood)
    val unforgiven = new Film("Unforgiven", 1992, 8.3, eastwood)
    val granTorino = new Film("Gran Torino", 2008, 8.2, eastwood)
    val invictus = new Film("Invictus", 2009, 7.4, eastwood)

    val predator = new Film("Predator", 1987, 7.9, mcTiernan)
    val dieHard = new Film("Die Hard", 1988, 8.3, mcTiernan)
    val huntForRedOctober = new Film("The Hunt for Red October", 1990, 7.6, mcTiernan)
    val thomasCrownAffair = new Film("The Thomas Crown Affair", 1999, 6.8, mcTiernan)

    println(eastwood.yearOfBirth)


    println(dieHard.director.nameReturn())
    // res17: String = John McTiernan

    println(invictus.isDirectedBy(nolan))
    // res18: Boolean = false

    val resi = new Counter(10).inc.dec.inc.inc.count
    println(resi)*/
    val numbers = Array(1, 2, 3, 4)

    numbers.foreach { number =>
      println(number)
    }

    for(i <- 0 to numbers.length - 1){
      print(numbers(i))
    }

    for(i <- 2 to 6 by 2 if i % 2 == 0){
      print(i)
    }
    print(ChipShop willServe(Sherlock))
  }


}

object ChipShop {
  def willServe(cat: Cat): Boolean = {
    cat match {
      case Cat(_, _, food) if food == "chips" => true
      case Cat(_, _, food) if food != "chips" => false
    }
  }
}