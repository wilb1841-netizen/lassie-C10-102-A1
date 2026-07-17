package com.example.lassie_c10_102_a1

class User(
    val username: String,
    val verified: Boolean
) {
    fun showProfile() {
        println("Username: $username")
        println("Verified: $verified")
    }
}
class Employee(
    val name: String,
    val position: String,
    val salary: Double
) {

    fun showSummary() {
        println("Name: $name")
        println("Position: $position")
        println("Salary: $salary")
        println("------")

    }
    }

fun main() {
    val user1 = User(username = "@ana_dev", verified = true)
    user1.showProfile()

    //CHALLENGE 1 SESSION 1
    // Create 2 employee objects
    val emp1 = Employee(name = "Ana", position = "Software Engineer", salary = 50000.0)
    val emp2 = Employee(name = "Luis", position = "Project Manager", salary = 65000.0)

    // Call the function
    println("-------- CHALLENGE 1 ---------")
    emp1.showSummary()
    emp2.showSummary()

    // NULLABILITY EXAMPLE
    var middleName: String? = null
    println(middleName)
    //SAFE CALL OPERATOR EXAMPLE
    var nickname: String? = null
    println(nickname?.length)
    //ELVIS OPERATOR EXAMPLE
    val displayName = nickname ?: "No nickname"
    println(displayName)

    //CHALLENGE 2 SESSION 1
    //Create:
    // - nullable string for a middle name
    // - A nullable double for GPA
    // - Print each one safely
    val gpa: Double? = null
    println("GPA: ${gpa ?: "No GPA available"}")

    //CHALLENGE 3 SESSION 1
    //Create a nullable variable called favoriteStreamingApp.
    // If it is null, print "No streaming membership"
    // Otherwise, print the name of the streaming app.
    println("--------- Challenge 3---------")
    val favoriteStreamingApp: String? = null
    val result = favoriteStreamingApp ?: "No streaming membership"
    println(result)

}