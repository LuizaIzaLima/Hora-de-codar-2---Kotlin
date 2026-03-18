//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite o seu primeiro número: ")
    var num1 = readln().toDouble()

    println("Digite o seu segundo número: ")
    var num2 = readln().toDouble()

    println("Digite o seu terceiro número: ")
    var num3 = readln().toDouble()

    if(num1 < num2 || num1 < num3){
        var resultado = num2 + num3
        println("A soma dos dois maiores números é: ${resultado}")
    }

    else if (num2 < num1 || num2 < num3){
        var resultado = num1 + num3
        println("A soma dos dois maiores números é: ${resultado}")
    }

    else {
        var resultado = num1 + num2
        println("A soma dos dois maiores números é: ${resultado}")
    }





}