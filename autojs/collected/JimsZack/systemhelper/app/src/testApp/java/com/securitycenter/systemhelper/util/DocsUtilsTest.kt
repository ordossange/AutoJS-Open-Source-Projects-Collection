package com.securitycenter.systemhelper.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DocsUtilsTest {

    private val online = "https://systemhelper.010124.xyz/docs"

    @Test
    fun `builds offline URLs from a normalized route`() {
        assertEquals(
            "https://offline-docs.systemhelper.local/index.html",
            DocsUtils.getUrl(DocsUtils.Source.OFFLINE, "/index.html"),
        )
        assertEquals(
            "https://offline-docs.systemhelper.local/automator.html#automator_restricted_settings",
            DocsUtils.getUrl(DocsUtils.Source.OFFLINE, "automator.html#automator_restricted_settings"),
        )
        assertEquals(
            "https://offline-docs.systemhelper.local/index.html",
            DocsUtils.getUrl(DocsUtils.Source.OFFLINE, ""),
        )
    }

    @Test
    fun `builds online URLs as Docsify hash routes`() {
        assertEquals("$online/#/upgradeTo68", DocsUtils.getUrl(DocsUtils.Source.ONLINE, "upgradeTo68.html"))
        assertEquals("$online/#/overview", DocsUtils.getUrl(DocsUtils.Source.ONLINE, "overview.html#usage"))
        assertEquals(
            "$online/#/overview?lang=zh",
            DocsUtils.getUrl(DocsUtils.Source.ONLINE, "/overview.html?lang=zh#usage"),
        )
        assertEquals("$online/#/app", DocsUtils.getUrl(DocsUtils.Source.ONLINE, "app"))
        assertEquals("$online/#/", DocsUtils.getUrl(DocsUtils.Source.ONLINE, DocsUtils.INDEX_URL_SUFFIX))
        assertEquals("$online/#/", DocsUtils.getUrl(DocsUtils.Source.ONLINE, ""))
        assertEquals("$online/#/app?id=x", DocsUtils.getUrl(DocsUtils.Source.ONLINE, "#/app?id=x"))
    }

    @Test
    fun `online URLs map back to the same page`() {
        listOf(
            "upgradeTo68.html" to "upgradeTo68.html",
            "automator.html#automator_restricted_settings" to "automator.html",
            "overview.html?lang=zh#usage" to "overview.html?lang=zh",
            DocsUtils.INDEX_URL_SUFFIX to DocsUtils.INDEX_URL_SUFFIX,
        ).forEach { (suffix, expected) ->
            assertEquals(expected, DocsUtils.extractUrlSuffix(DocsUtils.getUrl(DocsUtils.Source.ONLINE, suffix)))
        }
    }

    @Test
    fun `extracts routes from plugin online and legacy local origins`() {
        assertEquals(
            DocsUtils.INDEX_URL_SUFFIX,
            DocsUtils.extractUrlSuffix("https://offline-docs.systemhelper.local/"),
        )
        assertEquals(
            "overview.html?lang=zh#usage",
            DocsUtils.extractUrlSuffix("https://offline-docs.systemhelper.local/overview.html?lang=zh#usage"),
        )
        assertEquals(
            "api.html#methods",
            DocsUtils.extractUrlSuffix("file:///android_asset/docs/api.html#methods"),
        )
        assertEquals("events.html#listener", DocsUtils.extractUrlSuffix("$online/events.html#listener"))
        assertEquals(DocsUtils.INDEX_URL_SUFFIX, DocsUtils.extractUrlSuffix(online))
        assertEquals(DocsUtils.INDEX_URL_SUFFIX, DocsUtils.extractUrlSuffix("$online/"))
    }

    @Test
    fun `converts online hash routes to static plugin pages`() {
        assertEquals("overview.html?lang=zh", DocsUtils.extractUrlSuffix("$online/#/overview?lang=zh"))
        assertEquals("app.html?id=applaunch", DocsUtils.extractUrlSuffix("$online/#/app?id=applaunch"))
        assertEquals(DocsUtils.INDEX_URL_SUFFIX, DocsUtils.extractUrlSuffix("$online/#/"))
        assertEquals(DocsUtils.INDEX_URL_SUFFIX, DocsUtils.extractUrlSuffix("$online/index.html#/"))
    }

    @Test
    fun `rejects unrelated origins`() {
        assertNull(DocsUtils.extractUrlSuffix("https://example.com/index.html"))
        assertNull(DocsUtils.extractUrlSuffix("https://example.com/AutoJs4-Documentation/#/app"))
        assertNull(DocsUtils.extractUrlSuffix("$online-Draft/#/app"))
        assertNull(DocsUtils.extractUrlSuffix("https://systemhelper.010124.xyz.example/#/app"))
    }
}
