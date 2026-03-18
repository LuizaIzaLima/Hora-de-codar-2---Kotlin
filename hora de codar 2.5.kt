//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite o primeiro valor: ")
    var num1 = readln().toDouble()

    println("Digite o segundo valor: ")
    var num2 = readln().toDouble()

    println("Digite o terceiro valor: ")
    var num3 = readln().toDouble()

    println("Digite o quarto valor: ")
    var num4 = readln().toDouble()

    println("Digite o quinto valor: ")
    var num5 = readln().toDouble()

    println("Digite o sexto valor: ")
    var num6 = readln().toDouble()

   var resultado = (num1 + num2 + num3 + num4 + num5 + num6) / 6

    println("A média aritmética dos valores: ${num1} , ${num2} , ${num3} , ${num4} " +
            ", ${num5} , ${num6} = ${resultado}  ")


}