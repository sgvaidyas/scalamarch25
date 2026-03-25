import scala.io.StdIn
object Pg9 {
  def main(args: Array[String]): Unit = {

      for(i<-0 to 5)
      {
        print(i+"\t")
      }
      println()
      for(i<-10 until 20)
      {
        print(i+"\t")
      }
      println()
      for(i<-10 until 20 by 2)
      {
        print(i+"\t")
      }
      println()
      for(i<-20 until 10 by -2)
      {
        print(i+"\t")
      }

    }
}
