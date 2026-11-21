package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.ceil

// Sovelluksen pääaktiviteetti, joka käynnistyy sovellusta avattaessa
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asetetaan käyttöliittymän sisältö Jetpack Composella
        setContent {
            MaterialTheme {
                CostOfElectricityScreen()
            }
        }
    }
}

@Composable
fun CostOfElectricityScreen() {
    // Tilamuuttujat säilyttävät käyttäjän syötteen, hinnan ja alennetun ALV:n valinnan
    var consumptionInput by remember { mutableStateOf("") }
    var sliderValue by remember { mutableStateOf(25f) }
    var reducedVat by remember { mutableStateOf(false) }

    // Muutetaan kulutus numeroksi tai käytetään arvoa 0, jos syöte ei ole kelvollinen
    val consumption = consumptionInput.toFloatOrNull() ?: 0f
    // Slider antaa liukuluvun, joten hinta pyöristetään seuraavaan kokonaislukuun
    val priceInCents = ceil(sliderValue).toInt()
    val price = priceInCents / 100f

    // Lasketaan sähkön hinta sekä ALV 24 prosentilla tai valitulla 10 prosentilla
    val cost = consumption * price
    val vatPercentage = if (reducedVat) 10f else 24f
    val vat = cost * vatPercentage / 100f
    val payment = cost + vat

    // Column asettaa käyttöliittymän osat allekkain
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium
        )

        // Kenttä sähkön kulutuksen syöttämistä varten
        OutlinedTextField(
            value = consumptionInput,
            onValueChange = { consumptionInput = it },
            label = { Text(stringResource(R.string.consumption)) },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            modifier = Modifier.fillMaxWidth()
        )

        // Näytetään kilowattitunnin hinta ja säädetään sitä Slider-komponentilla
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(
                    R.string.price_per_kwh,
                    "%.2f".format(price)
                )
            )
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..100f,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // Row asettaa valintaruudun ja sen selitystekstin samalle riville
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(
                checked = reducedVat,
                onCheckedChange = { reducedVat = it }
            )
            Text(stringResource(R.string.reduced_vat))
        }

        // Surface korostaa lopullisen maksun omalla taustavärillään
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            shape = MaterialTheme.shapes.medium
        ) {
            Text(
                text = stringResource(R.string.payment, "%.2f".format(payment)),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.padding(20.dp)
            )
        }
    }
}

// Android Studion esikatselufunktio käyttöliittymälle
@Preview(showBackground = true)
@Composable
private fun CostOfElectricityPreview() {
    MaterialTheme {
        CostOfElectricityScreen()
    }
}
