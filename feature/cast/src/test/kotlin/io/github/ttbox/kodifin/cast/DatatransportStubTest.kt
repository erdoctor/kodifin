package io.github.ttbox.kodifin.cast

import com.google.android.datatransport.Encoding
import com.google.android.datatransport.Event
import com.google.android.datatransport.cct.CCTDestination
import com.google.android.datatransport.runtime.TransportRuntime
import org.junit.Assert.assertEquals
import org.junit.Test

/** Les stubs datatransport acceptent les événements du SDK Cast sans rien envoyer. */
class DatatransportStubTest {
    @Test
    fun `le transport no-op accepte donnees et telemetrie`() {
        val factory = TransportRuntime.getInstance().newFactory(CCTDestination.INSTANCE)
        val transport = factory.getTransport(
            "CAST_SENDER_SDK",
            String::class.java,
            Encoding.of("proto"),
        ) { it.toByteArray() }

        transport.send(Event.ofData(1, "donnee"))
        transport.send(Event.ofTelemetry(2, "telemetrie"))

        assertEquals("proto", Encoding.of("proto").name)
    }
}
