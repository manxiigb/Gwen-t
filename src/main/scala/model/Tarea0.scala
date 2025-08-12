package model // Declares that this file is in the 'model' package

// Function that returns true if a number is odd, false otherwise
def is0dd(n: Int): Boolean =
  if n % 2 != 0 then   // Check if the remainder when dividing by 2 is NOT zero → odd number
    true               // Return true if odd
  else
    false              // Return false if even

object Tarea0 {
  // Main method that runs when the program starts
  @main def is0ddinteractive(): Unit = {
    println("Please enter a number:")         // Ask the user for a number
    val number = scala.io.StdIn.readLine().toInt // Read input as String, convert to Int

    // Use is0dd to decide what to print
    if is0dd(number) then
      println("Your number is odd")           // If true, the number is odd
    else
      println("Your number is even")          // If false, the number is even
  }
}
