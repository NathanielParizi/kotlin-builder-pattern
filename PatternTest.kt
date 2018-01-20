object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val builder = Request.Builder("/books").header("Accept", "text/plain")
        val first = builder.build()
        builder.header("Accept", "application/json")
        check(first.headers["Accept"] == "text/plain")
        check(runCatching { Request.Builder("bad") }.exceptionOrNull() is IllegalArgumentException)
        println("Tests passed")
    }
}
