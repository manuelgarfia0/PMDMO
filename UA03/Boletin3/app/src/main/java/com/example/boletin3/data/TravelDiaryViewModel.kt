package com.example.boletin3.data

import androidx.annotation.DrawableRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.boletin3.R
import com.example.boletin3.model.Destination

data class DestinationFormValidation(
    val nameError: Boolean,
    val countryError: Boolean,
    val descriptionError: Boolean
) {
    val isValid: Boolean
        get() = !nameError && !countryError && !descriptionError
}

fun validateDestinationForm(
    name: String,
    country: String,
    description: String
): DestinationFormValidation {
    return DestinationFormValidation(
        nameError = name.isBlank(),
        countryError = country.isBlank(),
        descriptionError = description.isBlank()
    )
}

class TravelDiaryViewModel(
    initialDestinations: List<Destination>,
    @param:DrawableRes private val defaultImageRes: Int
) : ViewModel() {

    constructor() : this(
        initialDestinations = defaultDestinations(),
        defaultImageRes = R.drawable.dest_default
    )

    private val _destinations = mutableStateListOf<Destination>().apply {
        addAll(initialDestinations)
    }
    val destinations: List<Destination> get() = _destinations

    var isDarkMode by mutableStateOf(false)
        private set

    var notificationsEnabled by mutableStateOf(true)
        private set

    fun getDestinationById(destinationId: Int): Destination? {
        return _destinations.find { it.id == destinationId }
    }

    fun addDestination(
        name: String,
        country: String,
        description: String
    ): Destination? {
        val validation = validateDestinationForm(name, country, description)
        if (!validation.isValid) return null

        val nextId = (_destinations.maxOfOrNull { it.id } ?: 0) + 1
        val newDestination = Destination(
            id = nextId,
            name = name.trim(),
            country = country.trim(),
            description = description.trim(),
            imageRes = defaultImageRes
        )
        _destinations.add(newDestination)
        return newDestination
    }

    fun onDarkModeChange(enabled: Boolean) {
        isDarkMode = enabled
    }

    fun onNotificationsChange(enabled: Boolean) {
        notificationsEnabled = enabled
    }

    companion object {
        fun defaultDestinations(): List<Destination> = listOf(
            Destination(
                id = 1,
                name = "París",
                country = "Francia",
                description = "La Ciudad de la Luz enamora con la Torre Eiffel al atardecer, los paseos junto al río Sena, el Museo del Louvre y sus encantadores cafés en Montmartre.",
                imageRes = R.drawable.dest_paris
            ),
            Destination(
                id = 2,
                name = "Kioto",
                country = "Japón",
                description = "Antigua capital imperial repleta de templos centenarios, jardines zen, bosques de bambú y calles tradicionales de madera rodeadas de cerezos en flor.",
                imageRes = R.drawable.dest_kioto
            ),
            Destination(
                id = 3,
                name = "Roma",
                country = "Italia",
                description = "Un museo al aire libre donde conviven el Coliseo, el Foro Romano, la Fontana di Trevi y una gastronomía inolvidable en cada plaza histórica.",
                imageRes = R.drawable.dest_roma
            ),
            Destination(
                id = 4,
                name = "Machu Picchu",
                country = "Perú",
                description = "Ciudadela inca enclavada en lo alto de los Andes entre montañas cubiertas de neblina, famosa por su arquitectura de piedra y sus vistas sobrecogedoras.",
                imageRes = R.drawable.dest_machu_picchu
            ),
            Destination(
                id = 5,
                name = "Granada",
                country = "España",
                description = "Hogar de la majestuosa Alhambra y del barrio del Albaicín, con atardeceres inolvidables frente a Sierra Nevada y una mezcla única de historia y cultura.",
                imageRes = R.drawable.dest_granada
            )
        )
    }
}
