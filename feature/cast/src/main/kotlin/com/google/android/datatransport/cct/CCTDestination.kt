package com.google.android.datatransport.cct

import com.google.android.datatransport.runtime.Destination

/** Destination CCT du SDK Cast ; le stub ne l'utilise jamais pour envoyer quoi que ce soit. */
class CCTDestination private constructor() : Destination {
    companion object {
        @JvmField
        val INSTANCE: CCTDestination = CCTDestination()
    }
}
