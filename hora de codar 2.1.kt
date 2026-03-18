//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {


    println("Digite o primeiro número: ")
    var numero1 = readln().toDouble()

    println("Digite o segundo número: ")
    var numero2 = readln().toDouble()

    if (numero1 > numero2) {
     println("O maior número é: ${numero1}")
    }
    else{
     println("O maior número é: ${numero2}")

    }

}