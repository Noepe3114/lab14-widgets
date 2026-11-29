package com.example.widgetlab

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.Action
import androidx.glance.action.ActionParameters
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.action.actionRunCallback
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle

private val CONSEJOS = listOf(
    "Limpia canaletas y desagües antes de la temporada de lluvias.",
    "Ten lista una mochila de emergencia con agua y linterna.",
    "Evita construir cerca de quebradas y cauces de ríos.",
    "Guarda agua potable y hiérvela o clórala antes de beber.",
    "Elimina el agua estancada para evitar criaderos de zancudos.",
    "Conoce tu ruta de evacuación y tu punto de reunión seguro.",
    "Infórmate solo en fuentes oficiales como SENAMHI e INDECI."
)

class AccesosWidget : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = AccesosWidgetContent()
}

class AccesosWidgetContent : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val consejo = CONSEJOS.random()
        val destino = context.packageManager
            .getLaunchIntentForPackage("com.ecoresilia.app")
            ?.component
        val abrir: Action = if (destino != null) {
            actionStartActivity(destino)
        } else {
            actionStartActivity<MainActivity>()
        }
        provideContent {
            GlanceTheme {
                Contenido(consejo, abrir)
            }
        }
    }

    @Composable
    private fun Contenido(consejo: String, abrir: Action) {
        Column(
            modifier = GlanceModifier.fillMaxSize()
                .background(GlanceTheme.colors.background)
                .cornerRadius(16.dp)
                .padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "AMPARA · Prevención El Niño",
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = GlanceTheme.colors.onBackground
                )
            )
            Spacer(modifier = GlanceModifier.height(6.dp))
            Text(
                text = consejo,
                style = TextStyle(
                    fontSize = 13.sp,
                    color = GlanceTheme.colors.onBackground
                )
            )
            Spacer(modifier = GlanceModifier.height(8.dp))
            Row(horizontalAlignment = Alignment.CenterHorizontally) {
                Button(
                    text = "Abrir AMPARA",
                    onClick = abrir
                )
                Spacer(modifier = GlanceModifier.width(8.dp))
                Button(
                    text = "Otro consejo",
                    onClick = actionRunCallback<RefreshAction>()
                )
            }
        }
    }
}
class RefreshAction : ActionCallback {
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        AccesosWidgetContent().update(context, glanceId)
    }
}