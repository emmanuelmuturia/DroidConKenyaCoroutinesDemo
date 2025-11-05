package emmanuelmuturia.droidconkenyacoroutinesdemo.ui

import android.location.Location
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import emmanuelmuturia.droidconkenyacoroutinesdemo.domain.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onErrorReturn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed class LocationState {
    object Loading : LocationState()
    data class Error(val message: String) : LocationState()
    data class Success(val location: Location) : LocationState()
    object Idle : LocationState()

    data object RequestPermission : LocationState()
}

sealed class MainAction {
    data object RequestPermission : MainAction()
}

sealed class MainEvent {
    data class PermissionResult(val isGranted: Boolean) : MainEvent()
}

class MainViewModel(
    private val locationRepository: LocationRepository
) : ViewModel() {

    private val _locationState = MutableStateFlow<LocationState>(LocationState.Idle)
    val locationState = _locationState
        .onStart {
            startUpdate()
        }
        .catch { e ->
            emit(LocationState.Error("Unable to get location ${e.message}"))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = _locationState.value
        )

    private fun startUpdate() {
        viewModelScope.launch {
            locationRepository
                .getLiveLocation(300)
                .collectLatest {
                    _locationState.update { location ->
                        LocationState.Success(location)
                    }
                }
        }
    }

    fun emitEvent(event: MainEvent) {
        when(event)
    }

    fun onAction(action: MainAction) {
        when (action) {
            MainAction.RequestPermission -> {
                initPermissionRequest()
            }
        }
    }

    private fun initPermissionRequest() {

    }

}