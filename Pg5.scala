import scala.io.StdIn
object Pg5 {
  def main(args: Array[String]): Unit = {

    print("Enter the choice = ")
    val ch=StdIn.readInt()

    ch match{
        case 1 => println("You chose case 1")
        case 2 => println("You chose case 2")
        case 3 => println("You chose case 3")
        case 4 => println("You chose case 4")
        case _ => println("Invalid choice")
    }
  }
}
