package first_project

import java.util.Scanner

fun main() {

    val scanner = Scanner(System.`in`)

    println("Earned amount:")
    println("Bubblegum: $202")
    println("Toffee: $118")
    println("Ice cream: $2250")
    println("Milk chocolate: $1680")
    println("Doughnut: $1075")
    println("Pancake: $80")

    val total = 202 + 118 + 2250 + 1680 + 1075 + 80
    println("Income: $$total")

    print("Staff expenses: ")
    val staffExpenses = scanner.nextInt()

    print("Other expenses: ")
    val otherExpenses = scanner.nextInt()

    val netIncome = total - staffExpenses - otherExpenses
    print("Net income: $$netIncome")
}
