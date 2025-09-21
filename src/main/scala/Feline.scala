trait Feline {
  def color: String
  def sound: String
}

case class Tiger (color: String, maneSize: Int) extends Feline {
  val sound = "roar"

}


case class Lion(color: String) extends Feline {
  val sound = "roar"
}


case class Panther (color: String) extends Feline {
  val sound = "roar"
}

case class ACat (color: String, favouritefood: String) extends Feline {
  val sound = "roar"
}