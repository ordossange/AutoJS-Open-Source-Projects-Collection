package org.shanling.richauto.runtime.api.augment.cryptyo

import org.shanling.richauto.runtime.api.augment.Augmentable
import kotlin.reflect.KClass
import org.shanling.richauto.core.crypto.Crypto as CoreCrypto

object Crypto : Augmentable() {

    override val selfAssignmentJavaClasses = listOf<Pair<String, KClass<*>>>(
        "Key" to CoreCrypto.Key::class,
        "KeyPair" to CoreCrypto.KeyPair::class,
    )

}