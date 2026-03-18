//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("Digite sua altura em metros: ")
    val altura = readln().toDouble()

    println("Digite seu gênero designado ao nascer ( 1: feminino - 2: masculino )")
    val genero = readln().toInt()

    if (genero == 1) {
        val peso1 = (62.1 * altura) - 44.7
        println("O seu peso ideal é: ${peso1} kg.")
    }
    else if (genero == 2) {
        val peso2 = (72.7 * altura) - 58
        println("O seu peso ideal é: ${peso2} kg.")
    }

}