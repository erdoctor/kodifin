/*
 * Stubs no-op de l'API datatransport utilisée par le SDK Google Cast.
 *
 * Le SDK Cast initialise son analytics via datatransport dès `CastContext`. Kodifin exclut
 * volontairement cette bibliothèque (aucune télémétrie) : ces classes remplacent les
 * implémentations manquantes par des no-ops. Le SDK s'initialise, rien n'est envoyé.
 *
 * Les noms et signatures doivent rester compatibles avec les références du SDK Cast ;
 * voir `feature/cast/src/main/kotlin/com/google/android/datatransport/runtime/TransportRuntime.kt`.
 */
package com.google.android.datatransport

/** Transforme un événement en octets ; jamais appelé par les stubs. */
fun interface Transformer<T, R> {
    fun apply(input: T): R
}

/** Transport d'événements ; le stub ignore tout. */
interface Transport<T> {
    fun send(event: Event<T>)
}

/** Événement de données ou de télémétrie, conservé uniquement pour satisfaire le SDK. */
class Event<T> private constructor(val code: Int, val payload: T) {
    companion object {
        @JvmStatic
        fun <T> ofData(code: Int, data: T): Event<T> = Event(code, data)

        @JvmStatic
        fun <T> ofTelemetry(code: Int, data: T): Event<T> = Event(code, data)
    }
}

/** Encodage déclaré par le SDK Cast (« proto »). */
class Encoding private constructor(val name: String) {
    companion object {
        @JvmStatic
        fun of(name: String): Encoding = Encoding(name)
    }
}

/** Fabrique de transports ; le stub renvoie toujours un transport inerte. */
interface TransportFactory {
    fun <T> getTransport(
        name: String,
        payloadType: Class<T>,
        payloadEncoding: Encoding,
        transformer: Transformer<T, ByteArray>,
    ): Transport<T>
}
