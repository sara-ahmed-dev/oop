class BankAccount(
    val accountID: String,
    balance: Double = 0.0
){
    var balance: Double = balance
        private set
    fun deposit(amount: Double) {
        if (amount > 0){
            balance += amount
            println("Deposited $amount -> New balance: $balance")
        }
    }
    fun withdraw(amount: Double) {
        if (amount > 0 && balance >= amount) {
            balance -= amount
            println("Withdrew $amount -> New balance: $balance")
        } else {
            println("Error: Insufficient balance to withdraw $amount")
        }
    }
}
fun main(){
    val account = BankAccount("Sara")
    println("Account ${account.accountID} created with balance: ${account.balance}")
    account.deposit(500.50)
    account.withdraw(400.0)
    account.withdraw(2000.0)


}
