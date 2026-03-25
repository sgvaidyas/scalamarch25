import scala.io.StdIn
object Pg3 {
  def main(args: Array[String]): Unit = {
    print("Enter the NAME = ")
    val name = StdIn.readLine();

    print("Enter the ROLL = ")
    val roll = StdIn.readInt();

    print("Enter the FEES = ")
    val fees = StdIn.readFloat();

    println(s"ROLL = $roll NAME=$name FEES = $fees")
  }
}
