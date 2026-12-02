package com.google.android.datatransport.runtime

import android.content.Context
import com.google.android.datatransport.Encoding
import com.google.android.datatransport.Event
import com.google.android.datatransport.Transport
import com.google.android.datatransport.TransportFactory
import com.google.android.datatransport.Transformer

/** Destination d'envoi ; marqueur, jamais utilisée par le stub. */
interface Destination

/**
 * Remplace le runtime datatransport exclu du build. Toutes les opérations sont des no-ops :
 * le SDK Cast peut initialiser son analytics sans qu'aucune donnée ne quitte l'appareil.
 */
class TransportRuntime private constructor() : TransportFactory {
    override fun <T> getTransport(
        name: String,
        payloadType: Class<T>,
        payloadEncoding: Encoding,
        transformer: Transformer<T, ByteArray>,
    ): Transport<T> = NoopTransport()

    /** Le SDK Cast demande une fabrique ; on renvoie ce stub. */
    fun newFactory(destination: Destination): TransportFactory = this

    private class NoopTransport<T> : Transport<T> {
        override fun send(event: Event<T>) = Unit
    }

    companion object {
        private val instance = TransportRuntime()

        /** Aucune initialisation : ni base locale, ni planification d'envoi. */
        @JvmStatic
        fun initialize(context: Context) = Unit

        @JvmStatic
        fun getInstance(): TransportRuntime = instance
    }
}
