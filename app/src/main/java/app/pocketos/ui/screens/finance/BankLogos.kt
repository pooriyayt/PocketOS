package app.pocketos.ui.screens.finance

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.pocketos.R
import app.pocketos.domain.finance.BankInfo

@DrawableRes
fun bankLogoRes(bankId: String): Int = when (bankId) {
    "melli" -> R.drawable.bank_melli
    "mellat" -> R.drawable.bank_mellat
    "saderat" -> R.drawable.bank_saderat
    "tejarat" -> R.drawable.bank_tejarat
    "sepah" -> R.drawable.bank_sepah
    "keshavarzi" -> R.drawable.bank_keshavarzi
    "maskan" -> R.drawable.bank_maskan
    "blu" -> R.drawable.bank_blu
    "saman" -> R.drawable.bank_saman
    "pasargad" -> R.drawable.bank_pasargad
    "parsian" -> R.drawable.bank_parsian
    "eghtesad_novin" -> R.drawable.bank_eghtesad_novin
    "shahr" -> R.drawable.bank_shahr
    "sina" -> R.drawable.bank_sina
    "ayandeh" -> R.drawable.bank_ayandeh
    "resalat" -> R.drawable.bank_resalat
    "mehr_iran" -> R.drawable.bank_mehr_iran
    "refah" -> R.drawable.bank_refah
    "post_bank" -> R.drawable.bank_post_bank
    "karafarin" -> R.drawable.bank_karafarin
    "dey" -> R.drawable.bank_dey
    "gardeshgari" -> R.drawable.bank_gardeshgari
    "khavarmianeh" -> R.drawable.bank_khavarmianeh
    "iranzamin" -> R.drawable.bank_iranzamin
    "tosee_taavon" -> R.drawable.bank_tosee_taavon
    "sanat_madan" -> R.drawable.bank_sanat_madan
    "melal" -> R.drawable.bank_melal
    else -> R.drawable.bank_melli
}

/** Official full-color logo badge for every bank in [app.pocketos.domain.finance.BankCatalog]. */
@Composable
fun BankLogo(bank: BankInfo, size: Dp = 36.dp, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(size * 0.28f)
    Box(
        modifier
            .size(size)
            .clip(shape)
            .background(Color.White.copy(alpha = 0.94f))
            .border(1.dp, Color.White.copy(alpha = 0.65f), shape)
            .padding(size * 0.14f),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(bankLogoRes(bank.id)),
            contentDescription = bank.enName,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize(),
        )
    }
}
