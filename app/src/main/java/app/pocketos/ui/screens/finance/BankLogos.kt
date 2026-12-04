package app.pocketos.ui.screens.finance

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.pocketos.domain.finance.BankInfo
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Crisp vector emblem for every bank in [app.pocketos.domain.finance.BankCatalog],
 * drawn on its official brand gradient so every bank card and picker row has a
 * recognizable logo completely offline.
 */
@Composable
fun BankLogo(bank: BankInfo, size: Dp = 36.dp, modifier: Modifier = Modifier) {
    val primary = Color(bank.primaryColor)
    val secondary = Color(bank.secondaryColor)
    val shape = RoundedCornerShape(size * 0.28f)
    Box(
        modifier
            .size(size)
            .clip(shape)
            .background(Brush.linearGradient(listOf(primary, secondary)))
            .border(1.dp, Color.White.copy(alpha = 0.35f), shape)
            .padding(size * 0.16f),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            drawBankEmblem(bank.id)
        }
    }
}

private fun DrawScope.drawBankEmblem(bankId: String) {
    val w = size.width
    val h = size.height
    val cx = w / 2f
    val cy = h / 2f
    val r = minOf(w, h) / 2f
    val stroke = Stroke(width = r * 0.22f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val thinStroke = Stroke(width = r * 0.16f, cap = StrokeCap.Round, join = StrokeJoin.Round)
    val fg = Color.White

    when (bankId) {
        "melli" -> {
            // Three-arch lotus / crown emblem
            val path = Path().apply {
                moveTo(cx - r * 0.72f, cy + r * 0.45f)
                lineTo(cx - r * 0.72f, cy - r * 0.15f)
                quadraticTo(cx - r * 0.35f, cy - r * 0.55f, cx, cy - r * 0.05f)
                quadraticTo(cx + r * 0.35f, cy - r * 0.55f, cx + r * 0.72f, cy - r * 0.15f)
                lineTo(cx + r * 0.72f, cy + r * 0.45f)
                close()
            }
            drawPath(path, fg, style = stroke)
            drawCircle(fg, radius = r * 0.16f, center = Offset(cx, cy - r * 0.55f))
        }

        "mellat" -> {
            // Four-petal diamond cross
            val d = r * 0.42f
            for (angle in listOf(0f, 90f, 180f, 270f)) {
                rotate(angle, Offset(cx, cy)) {
                    drawOval(
                        fg,
                        topLeft = Offset(cx - r * 0.18f, cy - r * 0.85f),
                        size = Size(r * 0.36f, d * 1.25f),
                    )
                }
            }
        }

        "saderat" -> {
            // Crescent ring with inner dot
            drawArc(
                fg,
                startAngle = 35f,
                sweepAngle = 290f,
                useCenter = false,
                topLeft = Offset(cx - r * 0.72f, cy - r * 0.72f),
                size = Size(r * 1.44f, r * 1.44f),
                style = stroke,
            )
            drawCircle(fg, radius = r * 0.24f, center = Offset(cx + r * 0.18f, cy))
        }

        "tejarat" -> {
            // Interlocking tilted rings
            rotate(-25f, Offset(cx, cy)) {
                drawOval(
                    fg,
                    topLeft = Offset(cx - r * 0.78f, cy - r * 0.40f),
                    size = Size(r * 1.10f, r * 0.80f),
                    style = thinStroke,
                )
                drawOval(
                    fg,
                    topLeft = Offset(cx - r * 0.32f, cy - r * 0.40f),
                    size = Size(r * 1.10f, r * 0.80f),
                    style = thinStroke,
                )
            }
        }

        "sepah" -> {
            // Eight-point star / shield
            val p1 = regularPolygon(cx, cy, r * 0.78f, 4, 0f)
            val p2 = regularPolygon(cx, cy, r * 0.78f, 4, 45f)
            drawPath(p1, fg, style = thinStroke)
            drawPath(p2, fg, style = thinStroke)
            drawCircle(fg, radius = r * 0.18f, center = Offset(cx, cy))
        }

        "keshavarzi" -> {
            // Wheat / leaf sprout
            val leaf = Path().apply {
                moveTo(cx, cy + r * 0.75f)
                quadraticTo(cx - r * 0.75f, cy + r * 0.1f, cx, cy - r * 0.75f)
                quadraticTo(cx + r * 0.75f, cy + r * 0.1f, cx, cy + r * 0.75f)
                close()
            }
            drawPath(leaf, fg, style = stroke)
            drawLine(fg, Offset(cx, cy + r * 0.75f), Offset(cx, cy - r * 0.35f), strokeWidth = r * 0.14f, cap = StrokeCap.Round)
        }

        "maskan" -> {
            // House roof + base
            val house = Path().apply {
                moveTo(cx - r * 0.75f, cy - r * 0.05f)
                lineTo(cx, cy - r * 0.75f)
                lineTo(cx + r * 0.75f, cy - r * 0.05f)
            }
            drawPath(house, fg, style = stroke)
            drawRoundRect(
                fg,
                topLeft = Offset(cx - r * 0.48f, cy - r * 0.02f),
                size = Size(r * 0.96f, r * 0.68f),
                cornerRadius = CornerRadius(r * 0.14f),
                style = thinStroke,
            )
        }

        "blu" -> {
            // Stylized rounded "b" / drop
            drawCircle(fg, radius = r * 0.48f, center = Offset(cx, cy + r * 0.18f), style = stroke)
            drawLine(
                fg,
                Offset(cx - r * 0.48f, cy - r * 0.72f),
                Offset(cx - r * 0.48f, cy + r * 0.18f),
                strokeWidth = r * 0.22f,
                cap = StrokeCap.Round,
            )
        }

        "saman" -> {
            // Three parallel diagonal bars inside circle
            drawCircle(fg, radius = r * 0.78f, center = Offset(cx, cy), style = thinStroke)
            for (dx in listOf(-r * 0.28f, 0f, r * 0.28f)) {
                drawLine(
                    fg,
                    Offset(cx + dx - r * 0.18f, cy + r * 0.38f),
                    Offset(cx + dx + r * 0.18f, cy - r * 0.38f),
                    strokeWidth = r * 0.16f,
                    cap = StrokeCap.Round,
                )
            }
        }

        "pasargad" -> {
            // Sunburst / star inside ring
            drawCircle(fg, radius = r * 0.76f, center = Offset(cx, cy), style = thinStroke)
            drawCircle(fg, radius = r * 0.26f, center = Offset(cx, cy))
            for (i in 0 until 8) {
                val a = (i * 45.0) * PI / 180.0
                drawLine(
                    fg,
                    Offset(cx + (r * 0.36f * cos(a)).toFloat(), cy + (r * 0.36f * sin(a)).toFloat()),
                    Offset(cx + (r * 0.58f * cos(a)).toFloat(), cy + (r * 0.58f * sin(a)).toFloat()),
                    strokeWidth = r * 0.12f,
                    cap = StrokeCap.Round,
                )
            }
        }

        "parsian" -> {
            // Flame / lotus arch
            val flame = Path().apply {
                moveTo(cx, cy - r * 0.78f)
                cubicTo(cx + r * 0.75f, cy - r * 0.1f, cx + r * 0.55f, cy + r * 0.72f, cx, cy + r * 0.72f)
                cubicTo(cx - r * 0.55f, cy + r * 0.72f, cx - r * 0.75f, cy - r * 0.1f, cx, cy - r * 0.78f)
                close()
            }
            drawPath(flame, fg, style = stroke)
            drawCircle(fg, radius = r * 0.18f, center = Offset(cx, cy + r * 0.18f))
        }

        "eghtesad_novin" -> {
            // Symmetric twin triangles (hourglass/bow)
            val p = Path().apply {
                moveTo(cx - r * 0.65f, cy - r * 0.55f)
                lineTo(cx + r * 0.65f, cy - r * 0.55f)
                lineTo(cx - r * 0.65f, cy + r * 0.55f)
                lineTo(cx + r * 0.65f, cy + r * 0.55f)
                close()
            }
            drawPath(p, fg, style = stroke)
        }

        "shahr" -> {
            // City arch / gate
            drawArc(
                fg,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(cx - r * 0.65f, cy - r * 0.65f),
                size = Size(r * 1.30f, r * 1.30f),
                style = stroke,
            )
            drawLine(fg, Offset(cx - r * 0.65f, cy), Offset(cx - r * 0.65f, cy + r * 0.62f), strokeWidth = r * 0.22f, cap = StrokeCap.Round)
            drawLine(fg, Offset(cx + r * 0.65f, cy), Offset(cx + r * 0.65f, cy + r * 0.62f), strokeWidth = r * 0.22f, cap = StrokeCap.Round)
            drawLine(fg, Offset(cx - r * 0.25f, cy + r * 0.62f), Offset(cx + r * 0.25f, cy + r * 0.62f), strokeWidth = r * 0.20f, cap = StrokeCap.Round)
        }

        "sina" -> {
            // Winged crescent
            drawArc(
                fg,
                startAngle = -35f,
                sweepAngle = 250f,
                useCenter = false,
                topLeft = Offset(cx - r * 0.68f, cy - r * 0.68f),
                size = Size(r * 1.36f, r * 1.36f),
                style = stroke,
            )
            drawCircle(fg, radius = r * 0.22f, center = Offset(cx, cy - r * 0.15f))
        }

        "ayandeh" -> {
            // Double forward chevron
            for (dx in listOf(-r * 0.28f, r * 0.20f)) {
                val chevron = Path().apply {
                    moveTo(cx + dx - r * 0.28f, cy - r * 0.55f)
                    lineTo(cx + dx + r * 0.28f, cy)
                    lineTo(cx + dx - r * 0.28f, cy + r * 0.55f)
                }
                drawPath(chevron, fg, style = stroke)
            }
        }

        "resalat" -> {
            // Honeycomb hexagon
            drawPath(regularPolygon(cx, cy, r * 0.75f, 6, 30f), fg, style = stroke)
            drawPath(regularPolygon(cx, cy, r * 0.32f, 6, 30f), fg)
        }

        "mehr_iran" -> {
            // Two concentric caring arcs
            drawArc(fg, 195f, 150f, false, Offset(cx - r * 0.75f, cy - r * 0.75f), Size(r * 1.50f, r * 1.50f), style = stroke)
            drawArc(fg, 15f, 150f, false, Offset(cx - r * 0.75f, cy - r * 0.75f), Size(r * 1.50f, r * 1.50f), style = stroke)
            drawCircle(fg, radius = r * 0.22f, center = Offset(cx, cy))
        }

        "refah" -> {
            // Three ascending pillars
            drawLine(fg, Offset(cx - r * 0.50f, cy + r * 0.60f), Offset(cx - r * 0.50f, cy + r * 0.05f), strokeWidth = r * 0.22f, cap = StrokeCap.Round)
            drawLine(fg, Offset(cx, cy + r * 0.60f), Offset(cx, cy - r * 0.30f), strokeWidth = r * 0.22f, cap = StrokeCap.Round)
            drawLine(fg, Offset(cx + r * 0.50f, cy + r * 0.60f), Offset(cx + r * 0.50f, cy - r * 0.65f), strokeWidth = r * 0.22f, cap = StrokeCap.Round)
        }

        "post_bank" -> {
            // Envelope + wing chevron
            drawRoundRect(
                fg,
                topLeft = Offset(cx - r * 0.72f, cy - r * 0.48f),
                size = Size(r * 1.44f, r * 0.96f),
                cornerRadius = CornerRadius(r * 0.18f),
                style = thinStroke,
            )
            val flap = Path().apply {
                moveTo(cx - r * 0.65f, cy - r * 0.40f)
                lineTo(cx, cy + r * 0.12f)
                lineTo(cx + r * 0.65f, cy - r * 0.40f)
            }
            drawPath(flap, fg, style = thinStroke)
        }

        "karafarin" -> {
            // Infinity / double loop
            drawCircle(fg, radius = r * 0.36f, center = Offset(cx - r * 0.34f, cy), style = thinStroke)
            drawCircle(fg, radius = r * 0.36f, center = Offset(cx + r * 0.34f, cy), style = thinStroke)
        }

        "dey" -> {
            // Rising sun over horizon
            drawArc(
                fg,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(cx - r * 0.52f, cy - r * 0.32f),
                size = Size(r * 1.04f, r * 1.04f),
            )
            drawLine(fg, Offset(cx - r * 0.75f, cy + r * 0.35f), Offset(cx + r * 0.75f, cy + r * 0.35f), strokeWidth = r * 0.18f, cap = StrokeCap.Round)
        }

        "gardeshgari" -> {
            // 4-point compass star
            val star = Path().apply {
                moveTo(cx, cy - r * 0.80f)
                lineTo(cx + r * 0.24f, cy - r * 0.24f)
                lineTo(cx + r * 0.80f, cy)
                lineTo(cx + r * 0.24f, cy + r * 0.24f)
                lineTo(cx, cy + r * 0.80f)
                lineTo(cx - r * 0.24f, cy + r * 0.24f)
                lineTo(cx - r * 0.80f, cy)
                lineTo(cx - r * 0.24f, cy - r * 0.24f)
                close()
            }
            drawPath(star, fg)
        }

        "khavarmianeh" -> {
            // Globe with meridian
            drawCircle(fg, radius = r * 0.72f, center = Offset(cx, cy), style = thinStroke)
            drawOval(fg, topLeft = Offset(cx - r * 0.34f, cy - r * 0.72f), size = Size(r * 0.68f, r * 1.44f), style = thinStroke)
            drawLine(fg, Offset(cx - r * 0.72f, cy), Offset(cx + r * 0.72f, cy), strokeWidth = r * 0.14f)
        }

        "iranzamin" -> {
            // Hexagon + inner diamond
            drawPath(regularPolygon(cx, cy, r * 0.78f, 6, 0f), fg, style = thinStroke)
            drawPath(regularPolygon(cx, cy, r * 0.42f, 4, 0f), fg)
        }

        "tosee_taavon" -> {
            // Two interlocking chain links
            drawCircle(fg, radius = r * 0.42f, center = Offset(cx - r * 0.26f, cy - r * 0.12f), style = thinStroke)
            drawCircle(fg, radius = r * 0.42f, center = Offset(cx + r * 0.26f, cy + r * 0.12f), style = thinStroke)
        }

        "sanat_madan" -> {
            // Industrial hexagon gear
            drawPath(regularPolygon(cx, cy, r * 0.75f, 6, 0f), fg, style = stroke)
            drawCircle(fg, radius = r * 0.28f, center = Offset(cx, cy), style = thinStroke)
        }

        "melal" -> {
            // Triple wave / ribbon
            for (dy in listOf(-r * 0.38f, 0f, r * 0.38f)) {
                val wave = Path().apply {
                    moveTo(cx - r * 0.68f, cy + dy)
                    quadraticTo(cx - r * 0.22f, cy + dy - r * 0.22f, cx, cy + dy)
                    quadraticTo(cx + r * 0.22f, cy + dy + r * 0.22f, cx + r * 0.68f, cy + dy)
                }
                drawPath(wave, fg, style = thinStroke)
            }
        }

        else -> {
            drawCircle(fg, radius = r * 0.55f, center = Offset(cx, cy), style = stroke)
        }
    }
}

private fun regularPolygon(cx: Float, cy: Float, radius: Float, sides: Int, startDeg: Float): Path {
    return Path().apply {
        for (i in 0 until sides) {
            val angle = (startDeg + i * (360f / sides) - 90f) * PI / 180.0
            val x = cx + (radius * cos(angle)).toFloat()
            val y = cy + (radius * sin(angle)).toFloat()
            if (i == 0) moveTo(x, y) else lineTo(x, y)
        }
        close()
    }
}
