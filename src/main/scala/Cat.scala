case class Cat(name: String, color: String, food: String) {
  
  val total: String = getInfo(name, color, food)
  println(total)

  def getInfo(name: String, color: String, food: String): String = {
    val info: String = s"Вашего кота зовут $name, его цвет $color и он любит есть $food"
    info
  }
}
