//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite um número: ")
    val numero = readln().toDouble()

    if (numero > 0 ){
    println("O seu número é positivo!")

    }

    else if (numero < 0){
    println("O seu número é negativo!")
    }

    else {
    println("O seu número é 0!")
    }


}