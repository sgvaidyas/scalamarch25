import scala.io.StdIn
object Pg7 {
  def main(args: Array[String]): Unit = {
    print("Enter the val of n = ")
    val n=StdIn.readInt()
    val arr = new Array[Int](n)
    for(x <-0 until n)
    {
        print(s"Enter the val for ind = [$x] = ")
        arr(x)= StdIn.readInt()

    }
    println("Array ele  = ")
    arr.foreach(println)
    }
}
