package com.iessanalberto.dam2.gestionies.viewmodels

import androidx.lifecycle.ViewModel
import com.iessanalberto.dam2.gestionies.states.AulasState
import com.iessanalberto.dam2.gestionies.states.HorariosState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class HorariosViewModel: ViewModel() {
    private val _horariosState = MutableStateFlow(HorariosState())
    val horariosState: StateFlow<HorariosState> = _horariosState.asStateFlow()

    fun onIsFilteredByGroupChanged(index: Int){
        _horariosState.update { currentState ->
            currentState.copy(isFilteredByGroups = (index == 0),
                isLoading = true)
        }
    }
}