package app.pocketos.domain

import app.pocketos.domain.finance.BankCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class BankCatalogTest {

    @Test
    fun detectsStandardIranianBanksByBin() {
        assertEquals("melli", BankCatalog.detectFromCardNumber("6037997112345678")?.id)
        assertEquals("mellat", BankCatalog.detectFromCardNumber("6104337812345678")?.id)
        assertEquals("pasargad", BankCatalog.detectFromCardNumber("5022291012345678")?.id)
    }

    @Test
    fun bluBankEightDigitBinOverridesSamanSixDigitBin() {
        assertEquals("blu", BankCatalog.detectFromCardNumber("6219861912345678")?.id)
        assertEquals("saman", BankCatalog.detectFromCardNumber("6219861012345678")?.id)
    }

    @Test
    fun normalizesPersianDigitsAndMasksCard() {
        val masked = BankCatalog.formatCardMasked("۶۰۳۷۹۹۷۱۱۱۲۲۳۳۴۴")
        assertEquals("6037  ••••  ••••  3344", masked)
    }

    @Test
    fun sanitizesShebaWithIrPrefix() {
        assertEquals("IR123456789012345678901234", BankCatalog.sanitizeSheba("ir۱۲۳۴۵۶۷۸۹۰۱۲۳۴۵۶۷۸۹۰۱۲۳۴۹۹"))
        assertEquals("", BankCatalog.sanitizeSheba(""))
    }

    @Test
    fun returnsNullForShortOrUnknownCardNumber() {
        assertNull(BankCatalog.detectFromCardNumber("60379"))
        assertNull(BankCatalog.detectFromCardNumber("9999990000000000"))
    }
}
