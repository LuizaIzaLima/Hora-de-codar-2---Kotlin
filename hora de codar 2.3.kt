//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite o seu primeiro número: ")
    var num1 = readln().toDouble()

    println("Digite o seu segundo número: ")
    var num2 = readln().toDouble()

    println("Digite o seu terceiro número: ")
    var num3 = readln().toDouble()

    if(num1 > num2 || num1 > num3) {
        println("O maior número é: ${num1}")
    }

    if (num2 > num1 || num2 > num3){
        println("O maior número é: ${num2}")
    }

    if (num3 > num1 || num3 > num2) {
        println("O maior número é: ${num3}")
    }



}