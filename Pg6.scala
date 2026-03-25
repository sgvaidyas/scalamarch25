import scala.io.StdIn
object Pg6 {
  def main(args: Array[String]): Unit = {

    val arr = Array(11,22,33,44,55)

//    println(arr(0))

    // for(x <-0 until arr.length)
    // {
    //     //println(s"$x=> ${arr(x)}")
    //     println(arr(x))
    // }

    arr.foreach(println)

    println(arr.max)
    println(arr.min)
    print(arr.sum)
  }
}
