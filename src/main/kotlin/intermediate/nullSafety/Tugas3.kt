data class User5(val username: String, val isActive: Boolean)

fun getActiveUsernames(users: List<User5>): List<String> =
    users.mapNotNull { user -> user.username.takeIf { user.isActive } }

fun main() {
    val allUsers = listOf(
        User5("alice123", true),
        User5("bob_the_builder", false),
        User5("charlie99", true)
    )

    println(getActiveUsernames(allUsers))
    // [alice123, charlie99]
}