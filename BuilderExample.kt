import java.util.Collections

class Request private constructor(val path: String, val headers: Map<String, String>) {
    class Builder(private val path: String) {
        private val headers = mutableMapOf<String, String>()

        init { require(path.startsWith("/")) { "Expected an absolute path" } }

        fun header(name: String, value: String) = apply { headers[name] = value }

        fun build(): Request = Request(path, Collections.unmodifiableMap(HashMap(headers)))
    }
}

fun main() {
    println(Request.Builder("/books").header("Accept", "text/plain").build().headers)
}
