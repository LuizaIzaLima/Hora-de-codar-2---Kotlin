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


    if (num1 > 10 || num1 < 0 ) {
        num1 = 0.0
    }

    if (num2 > 10 || num2 < 0 ) {
        num2 = 0.0
    }

    if (num3 > 10 || num3 < 0 ) {
        num3 = 0.0
    }

    if (num4 > 10 || num4 < 0 ) {
        num4 = 0.0
    }


    val resultado = (num1 + num2 + num3 + num4) / 4

    if (resultado > 5) {
        println("Você passou no teste!!")
    }

    else {
        println("Você não passou no teste! Tente novamente!")
    }
}