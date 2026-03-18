//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite o seu primeiro número: ")
    var num1 = readln().toDouble()

    println("Digite o seu segundo número: ")
    var num2 = readln().toDouble()

    println("Digite o seu terceiro número: ")
    var num3 = readln().toDouble()

    println("Digite o seu quarto número: ")
    var num4 = readln().toDouble()


    var maior = 0.0

    if (num1 > num2 || num1 > num3 || num1 > num4) {

         maior = num1

    }

    else if (num2 > num1 || num2 > num3 || num2 > num4) {

     maior = num2

    }

    else if (num3 > num1 || num3 > num2 || num3 > num4) {

         maior = num3

    }

    else  {

         maior = num4

    }

    println("O primeiro número é: ${num1}")
    println("O último número é: ${num4}")
    println("O maior número é: ${maior}")



}