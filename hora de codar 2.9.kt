//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite seu ano de nascimento: ")
    var ano = readln().toDouble()

    if (ano <= 2010){
        println("Você pode votar esse ano!")

    }

    else {
        println("Você não pode votar esse ano! :(")
    }


}