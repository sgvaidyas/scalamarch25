import scala.io.StdIn
object Pg8 {
  def main(args: Array[String]): Unit = {
    print("Enter the val of rows = ")
    val rows=StdIn.readInt()

    print("Enter the val of cols = ")
    val cols=StdIn.readInt()

    val arr = Array.ofDim[Int](rows,cols)
    for(x <-0 until rows;y<- 0 until cols)
    {
        print(s"Enter the val for ind = [$x] [$y] = ")
        arr(x)(y)= StdIn.readInt()
    }
    println("Array ele  = ")
    for(i<-0 until rows)
    {
        for(j<-0 until cols)
        {
            print(arr(i)(j)+" ")
        }
        println()
    }
    }
}
