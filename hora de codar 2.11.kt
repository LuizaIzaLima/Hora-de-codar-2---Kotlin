//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite seu primeiro número: ")
    var num1 = readln().toDouble()

    println("Digite seu segundo número: ")
    var num2 = readln().toDouble()

    println("Escolha uma operação: 1. Adição - 2. Subtração - 3. Divisão - 4. Multiplicação)")
    var equacao = readln().toInt()

    if (equacao == 1){

        var resultado1 = num1 + num2
        println("A soma dos números informados é: ${resultado1}")
    }

    else if(equacao == 2) {
       var resultado2 = num1 - num2
       println("A subtração dos números informados é: ${resultado2}")
    }

        else if (equacao == 3){
            var  resultado3 = num1 / num2
        println("A divisão dos números informados é: ${resultado3}")
    }

    else if (equacao == 4 ){
        var resultado4 = num1 * num2
        println("A multiplicação dos números informados é: ${resultado4}")
    }










}