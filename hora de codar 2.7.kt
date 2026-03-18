//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite o primeiro número: ")
    var num1 = readln().toDouble()

    println("Digite o segundo número: ")
    var num2 = readln().toDouble()

    println("Digite o terceiro número: ")
    var num3 = readln().toDouble()

    println("Digite o quarto número: ")
    var num4 = readln().toDouble()

    println("Digite o quinto número: ")
    var num5 = readln().toDouble()

    println("Digite o sexto número: ")
    var num6 = readln().toDouble()

    if (num1 >= 72) {
        num1 = 0.0
    }

    if (num2 >= 72) {
        num2 = 0.0
    }

    if (num3 >= 72) {
        num3 = 0.0
    }

    if (num4 >= 72) {
        num4 = 0.0
    }

    if (num5 >= 72) {
        num5 = 0.0
    }

    if (num6 >= 72) {
        num6 = 0.0
    }

    val resultado = num1 + num2 + num3 + num4 + num5 + num6

    println("O resultado da soma dos números informados menores que 72 é: $resultado")
}