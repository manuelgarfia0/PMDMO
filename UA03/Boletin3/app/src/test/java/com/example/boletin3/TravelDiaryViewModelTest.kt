package com.example.boletin3

import com.example.boletin3.data.TravelDiaryViewModel
import com.example.boletin3.data.validateDestinationForm
import com.example.boletin3.model.Destination
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TravelDiaryViewModelTest {

    private fun createTestViewModel(): TravelDiaryViewModel {
        val seed = listOf(
            Destination(1, "París", "Francia", "Torre Eiffel", 100),
            Destination(2, "Kioto", "Japón", "Templos", 101)
        )
        return TravelDiaryViewModel(
            initialDestinations = seed,
            defaultImageRes = 999
        )
    }

    @Test
    fun noArgConstructor_isAccessibleForViewModelProvider() {
        val noArgCtor = TravelDiaryViewModel::class.java.getDeclaredConstructor()
        val instance = noArgCtor.newInstance()
        assertEquals(5, instance.destinations.size)
        assertNotNull(instance.getDestinationById(1))
    }

    @Test
    fun getDestinationById_returnsMatchingDestinationOrNull() {
        val vm = createTestViewModel()
        assertEquals("París", vm.getDestinationById(1)?.name)
        assertEquals("Japón", vm.getDestinationById(2)?.country)
        assertNull(vm.getDestinationById(99))
    }

    @Test
    fun validateDestinationForm_detectsEmptyFields() {
        val allEmpty = validateDestinationForm("", "   ", "")
        assertFalse(allEmpty.isValid)
        assertTrue(allEmpty.nameError)
        assertTrue(allEmpty.countryError)
        assertTrue(allEmpty.descriptionError)

        val partial = validateDestinationForm("Lisboa", "", "Ciudad luminosa")
        assertFalse(partial.isValid)
        assertFalse(partial.nameError)
        assertTrue(partial.countryError)
        assertFalse(partial.descriptionError)

        val valid = validateDestinationForm("Lisboa", "Portugal", "Ciudad luminosa")
        assertTrue(valid.isValid)
    }

    @Test
    fun addDestination_rejectsBlankAndSavesTrimmedValidDestination() {
        val vm = createTestViewModel()

        val rejected = vm.addDestination("   ", "Grecia", "Playas")
        assertNull(rejected)
        assertEquals(2, vm.destinations.size)

        val added = vm.addDestination("  Santorini ", " Grecia ", " Casas blancas y atardeceres ")
        assertNotNull(added)
        assertEquals(3, added!!.id)
        assertEquals("Santorini", added.name)
        assertEquals("Grecia", added.country)
        assertEquals("Casas blancas y atardeceres", added.description)
        assertEquals(999, added.imageRes)
        assertEquals(3, vm.destinations.size)
        assertEquals(added, vm.getDestinationById(3))
    }

    @Test
    fun settingsPreferences_updateStateCorrectly() {
        val vm = createTestViewModel()
        assertFalse(vm.isDarkMode)
        assertTrue(vm.notificationsEnabled)

        vm.onDarkModeChange(true)
        vm.onNotificationsChange(false)

        assertTrue(vm.isDarkMode)
        assertFalse(vm.notificationsEnabled)
    }

    @Test
    fun routes_matchRequiredDefinitions() {
        assertEquals("home", Routes.HOME)
        assertEquals("detail/{destinationId}", Routes.DETAIL)
        assertEquals("detail/4", Routes.detail(4))
        assertEquals("add", Routes.ADD)
        assertEquals("settings", Routes.SETTINGS)
    }
}
