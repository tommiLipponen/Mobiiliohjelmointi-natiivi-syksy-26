package com.example.tavoitesyke

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tavoitesyke.ui.theme.TavoitesykeTheme

// Sovelluksen pääaktiviteetti, joka käynnistyy kun sovellus avataan
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Mahdollistaa sisällön piirtämisen koko näytön alueelle (reunasta reunaan)
        enableEdgeToEdge()
        // Määritellään käyttöliittymän sisältö Jetpack Composella
        setContent {
            TavoitesykeTheme {
                // Scaffold tarjoaa Material Design -perusrakenteen ja huomioi järjestelmäpalkit (innerPadding)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HeartRateLimits(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

// Composable-funktio sykerajojen laskentanäkymälle
@Composable
fun HeartRateLimits(modifier: Modifier = Modifier) {
    // Tilamuuttuja (state) käyttäjän syöttämälle iälle.
    // remember säilyttää arvon uudelleenpiirtojen (recomposition) yli.
    var ageInput by remember { mutableStateOf("") }

    // Muunnetaan syötetty merkkijono kokonaisluvuksi; jos syöte ei ole kelvollinen luku, käytetään oletusarvoa 0 (?: oletusarvo-operaattori)
    val age = ageInput.toIntOrNull() ?: 0

    // Lasketaan ylä- ja alasykerajat vain, jos ikä on positiivinen luku (muuten 0)
    val upper = if (age > 0) (220 - age) * 0.85f else 0
    val lower = if (age > 0) (220 - age) * 0.65f else 0

    // Column asettelee sisällä olevat komponentit allekkain pystysuunnassa
    Column(
        modifier = modifier.padding(16.dp), // Lisätään 16 dp reunatila ympärille
        verticalArrangement = Arrangement.spacedBy(8.dp) // Lisätään 8 dp väli komponenttien välille
    ) {
        // Syöttökenttä käyttäjän iälle
        TextField(
            value = ageInput, // Kentässä näytetään tilamuuttujan nykyinen arvo
            onValueChange = { ageInput = it }, // Päivitetään tilamuuttuja, kun käyttäjä kirjoittaa kenttään
            label = { Text(text = "Age") }, // Kentän otsikkoteksti
            singleLine = true, // Rajoitetaan syöte yhdelle riville
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // Avataan numeronäppäimistö
            modifier = Modifier.fillMaxWidth() // Venytetään kenttä koko sarakkeen/näytön levyiseksi
        )
        // Tekstikomponentti, jossa näytetään lasketut ala- ja yläsykerajat
        Text(
            text = "Your heart rate limits are $lower - $upper"
        )
    }
}

// Esikatselufunktio Android Studion Design/Split-näkymää varten
@Preview(showBackground = true)
@Composable
fun HeartRateLimitsPreview() {
    TavoitesykeTheme {
        HeartRateLimits()
    }
}
