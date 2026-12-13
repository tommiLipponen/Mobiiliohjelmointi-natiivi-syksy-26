package com.example.bmi

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

// ViewModel säilyttää käyttöliittymän tiedot ja BMI-laskennan
class BmiViewModel : ViewModel() {
    // Käyttäjän pituus tallennetaan merkkijonona, jotta tekstikentän arvo säilyy
    var heightInput by mutableStateOf("")
        private set

    // Käyttäjän paino tallennetaan merkkijonona samaa käyttöä varten
    var weightInput by mutableStateOf("")
        private set

    // Päivittää pituuden aina, kun käyttäjä muokkaa pituuskenttää
    fun setHeight(value: String) {
        heightInput = value
    }

    // Päivittää painon aina, kun käyttäjä muokkaa painokenttää
    fun setWeight(value: String) {
        weightInput = value
    }

    // BMI lasketaan metreinä annetusta pituudesta ja kilogrammoina annetusta painosta
    val bmi: Double
        get() {
            // Muutetaan tekstisyötteet laskennassa tarvittaviksi numeroiksi
            val enteredHeight = heightInput.replace(',', '.').toDoubleOrNull() ?: 0.0
            val weight = weightInput.replace(',', '.').toDoubleOrNull() ?: 0.0
            // Pituus hyväksytään sekä senttimetreinä että metreinä
            val height = if (enteredHeight > 3.0) enteredHeight / 100.0 else enteredHeight

            // Tuloksena on 0, ellei pituus ja paino ole kelvollisia positiivisia arvoja
            return if (height > 0.0 && weight > 0.0) {
                weight / (height * height)
            } else {
                0.0
            }
        }
}
