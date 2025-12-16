fun main() {
    print("Введите карту (VK Pay, MasterCard/Maestro, Visa/Мир): ")
    val cardType = readLine() ?: "VK Pay"

    print("Введите общую сумму переводов: ")
    val totalAmountStr = readLine() ?: "0"
    val totalAmount = totalAmountStr.toDoubleOrNull() ?: 0.0

    print("Введите сумму текущего перевода: ")
    val currentTransferStr = readLine() ?: "0"
    val currentTransfer = currentTransferStr.toDoubleOrNull() ?: 0.0

    if (!isValidInput(cardType, totalAmount, currentTransfer)) {
        println("Некорректные данные. Проверьте ввод и повторите попытку.")
        return
    }

    val commission = calculateCommission(cardType, totalAmount, currentTransfer)
    println("Комиссия: $commission ₽")
}

fun isValidInput(cardType: String, totalAmount: Double, currentTransfer: Double): Boolean =
    when (cardType) {
        "VK Pay" -> totalAmount <= 40000 && currentTransfer <= 15000
        "MasterCard/Maestro" -> totalAmount <= 600000 && currentTransfer <= 150000
        "Visa/Мир" -> totalAmount <= 600000 && currentTransfer <= 150000
        else -> false
    }

fun calculateCommission(cardType: String, totalAmount: Double, currentTransfer: Double): Double =
    when (cardType) {
        "VK Pay" -> currentTransfer
        "MasterCard/Maestro" -> when {
            currentTransfer >= 300 && currentTransfer <= 75000 -> currentTransfer
            else -> currentTransfer * 0.06 + 20
        }
        "Visa/Мир" -> when {
            currentTransfer >= 35 -> currentTransfer * 0.075
            else -> 0.0
        }
        else -> {
            println("Неизвестный тип карты")
            0.0
        }
    }