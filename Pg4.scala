import scala.io.StdIn
object Pg4 {
  def main(args: Array[String]): Unit = {

    print("Enter the marks = ")
    val marks=StdIn.readInt()

    if(marks<=35 && marks >=0 )
        println("Fail class")
    else if (marks>35 && marks <60)
        println("Pass class")
    else if(marks>=60 && marks <=100)
        println("Distinction")
    else
        println("invalid marks")
  }

}
